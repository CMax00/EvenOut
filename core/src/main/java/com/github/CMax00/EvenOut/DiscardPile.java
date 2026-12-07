package com.github.CMax00.EvenOut;

import com.badlogic.gdx.scenes.scene2d.actions.Actions;

import java.util.ArrayList;
import java.util.List;

public class DiscardPile {
    private float posX;
    private float posY;
    private float Width;
    private float Weight;
    private float PileCardWidth;
    private float PileCardHeight;
    private ArrayList<Card> cardsInDiscardPile = new ArrayList<Card>();



    public void addCard(Card card) {
        float newCardWidth = card.getWidth() * 2 / 3;
        float newCardHeight = card.getHeight() * 2 / 3;
        float newCardX = getX() + getWidth() - paddingX - (cardsInBox.size() * (paddingX + newCardWidth)) - newCardWidth - paddingSideX;
        float newCardY = getY() + paddingY;

        card.addAction(Actions.parallel(
            // position just uses the calculation from createDiscardPile
            Actions.moveTo(discardPileX - 4 * pileCardWidth * 0.015f, discardPileY + 4 * pileCardHeight * 0.035f, 0.25f),
            Actions.sizeTo(pileCardWidth, pileCardHeight, 0.25f)
        ));

        cardsInDiscardPile.add(card);
    }
}
