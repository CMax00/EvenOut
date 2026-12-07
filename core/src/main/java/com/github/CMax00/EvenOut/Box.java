package com.github.CMax00.EvenOut;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

import java.util.ArrayList;
import java.util.Arrays;

public class Box extends Actor {
    private final Texture texture;
    private ArrayList<Card> cardsInBox = new ArrayList<Card>();
    private float paddingX;
    private float paddingSideX;
    private float paddingY;
    private float discardPileX;
    private float discardPileY;
    private float pileCardWidth;
    private float pileCardHeight;
    private float baseCardWidth;
    private float baseCardHeight;
    private float boxCardWidth;
    private float boxCardHeight;

    public Box(Texture texture,float baseCardWidth, float baseCardHeight, float discardPileX, float discardPileY, float pileCardWidth, float pileCardHeight) {
        this.baseCardWidth = baseCardWidth;
        this.baseCardHeight = baseCardHeight;
        calculateSize();

        this.texture = texture;
        this.discardPileX = discardPileX;
        this.discardPileY = discardPileY;
        this.pileCardWidth = pileCardWidth;
        this.pileCardHeight = pileCardHeight;

    }

    private void calculateSize() {
        boxCardWidth = (2f / 3f) * baseCardWidth;
        boxCardHeight = (2f / 3f) * baseCardHeight;
        paddingX = boxCardWidth * 0.05f;
        paddingY = boxCardHeight * 0.13f;
        paddingSideX = 13;
        setSize( (7 * boxCardWidth) + (8 * paddingX) + 2 * paddingSideX, boxCardHeight + (2 * paddingY));
    }

    public void addCard(Card card) {
        float newCardWidth = card.getWidth() * 2 / 3;
        float newCardHeight = card.getHeight() * 2 / 3;
        float newCardX = getX() + getWidth() - paddingX - (cardsInBox.size() * (paddingX + newCardWidth)) - newCardWidth - paddingSideX;
        float newCardY = getY() + paddingY;

        card.addAction(Actions.parallel(
            Actions.moveTo(newCardX, newCardY, 0.25f),
            Actions.sizeTo(newCardWidth, newCardHeight, 0.25f)
        ));

        cardsInBox.add(card);
    }

    public void removeCard(Card card) {
        cardsInBox.removeIf(c -> c.equals(card));
        //fill place between the remaining cards
        for (int i = 0; i < cardsInBox.size(); i++) {
            Card c = cardsInBox.get(i);
            float newCardX = getX() + getWidth() - paddingX - (i * (paddingX + c.getWidth())) - c.getWidth() - paddingSideX;
            float newCardY = getY() + paddingY;
            c.addAction(Actions.moveTo(newCardX, newCardY, 0.25f));
        }
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }

    public boolean isBoxFull() {
        return cardsInBox.size() >= 7;
    }

    public void checkAllEven() {
        // count each item
        int[] items = new int[6];
        for (Card card : cardsInBox) {
            for (int i = 0; i < 6; i++) {
                if (card.getItems()[i]) {
                    items[i] += 1;
                }
            }
        }
        // check if all are even
        for (int item : items) {
            if (item % 2 != 0) {
                return;
            }
        }
        discardCards();
    }

    public void discardCards() {
        for (Card card : cardsInBox) {
            card.addAction(Actions.parallel(
                // position just uses the calculation from createDiscardPile
                Actions.moveTo(discardPileX - 4 * pileCardWidth * 0.015f, discardPileY + 4 * pileCardHeight * 0.035f, 0.25f),
                Actions.sizeTo(pileCardWidth, pileCardHeight, 0.25f)
            ));
            card.deactivate();
        }
    }

}
