package com.github.CMax00.EvenOut;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.util.ArrayList;

public class GameScreen implements Screen {
    private final Main game;
    private Stage stage;
    private Viewport viewport;

    private Texture cardTexture;
    private Texture boxTexture;
    private Texture item1Texture;
    private Texture item2Texture;
    private Texture item3Texture;
    private Texture item4Texture;
    private Texture item5Texture;
    private Texture item6Texture;
    private final ArrayList<Texture> cardTextures = new ArrayList<>();

    private final ArrayList<Card> cards = new ArrayList<Card>();
    private final ArrayList<Card> drawPileTextureCards = new ArrayList<Card>();
    private final ArrayList<Card> discardPileTextureCards = new ArrayList<Card>();
    private Box box;
    private DrawPile drawPile;

    private float cardWidth;
    private float cardHeight;
    private float drawPileHeight;
    private float drawPileWidth;
    private float drawPileY;
    private float drawPileX;
    private float discardPileX;
    private float discardPileY;
    private float pileCardWidth;
    private float pileCardHeight;


    public GameScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        viewport = new ExtendViewport(1280, 720);
        stage = new Stage(viewport);
        Gdx.input.setInputProcessor(stage);

        initializeTextures();
        drawPile = new DrawPile();

        // Cards
        cardWidth = cardTexture.getWidth() * 4f;
        cardHeight = cardTexture.getHeight() * 4f;

        //Box
        // Calculates the size of the Box in proportion to the cards
        float targetCardWidth = (2f / 3f) * cardWidth;
        float targetCardHeight = (2f / 3f) * cardHeight;
        float paddingX = targetCardWidth * 0.05f;
        float paddingY = targetCardHeight * 0.13f;
        float paddingSideX = 13;
        float boxWidth = (7 * targetCardWidth) + (8 * paddingX) + 2 * paddingSideX;
        float boxHeight = targetCardHeight + (2 * paddingY);
        float boxX = stage.getWidth() - boxWidth - 8;
        float boxY = stage.getHeight() - boxHeight - 8;
        box = new Box(boxTexture, boxX, boxY, boxWidth, boxHeight, paddingX, paddingY, paddingSideX);

        //DrawPileTexture Cards
        //This are just th displayed cards not the actual pile
        drawPileHeight = boxHeight;
        drawPileWidth = boxHeight * 40 / 56;
        drawPileY = boxY;
        drawPileX = boxX + 2 * (-drawPileWidth - 10);

        discardPileX = drawPileX + drawPileWidth + 10;
        discardPileY = drawPileY;

        pileCardWidth = (drawPileHeight - 4 * drawPileHeight * 0.035f) * 40 / 56;
        pileCardHeight = drawPileHeight - 4 * drawPileHeight * 0.035f;
        createDrawPileTexture();
        drawCards();
        createDiscardPile();

        // Add Actors
        stage.addActor(box);

        for (Card card : drawPileTextureCards) {
            stage.addActor(card);
        }
    }

    private void initializeTextures() {
        // Textures
        boxTexture = new Texture(Gdx.files.internal("Box.png"));
        cardTextures.add(cardTexture = new Texture(Gdx.files.internal("Card_BG.png")));
        cardTextures.add(item1Texture = new Texture(Gdx.files.internal("Card_0000_Lightning.png")));
        cardTextures.add(item2Texture = new Texture(Gdx.files.internal("Card_0001_Flower.png")));
        cardTextures.add(item3Texture = new Texture(Gdx.files.internal("Card_0002_Crescent Moon.png")));
        cardTextures.add(item4Texture = new Texture(Gdx.files.internal("Card_0003_Raindrop.png")));
        cardTextures.add(item5Texture = new Texture(Gdx.files.internal("Card_0004_Tree.png")));
        cardTextures.add(item6Texture = new Texture(Gdx.files.internal("Card_0005_Heart.png")));
    }

    @Override
    public void render(float delta) {
        box.checkAllEven();
        if (drawPile.getCurrentCard() >= 63) {
            drawPileTextureCards.clear();
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        stage.act(delta);
        stage.draw();
    }

    public void drawCards() {
        int currentCards = cards.size();
        for (int i = 0; i < 7 - currentCards; i++) {
            cards.add(new Card(cardTextures,
                100 + i * cardWidth,
                100,
                cardWidth,
                cardHeight,
                box, true, drawPile.drawCard()));
        }

        for (Card card : cards) {
            stage.addActor(card);
        }
    }

    private void createDrawPileTexture() {
        // Somehow the calculations work
        for (int i = 0; i < 4; i++) {
            drawPileTextureCards.add(new Card(cardTextures,
                drawPileX - i * drawPileWidth * 0.015f,
                drawPileY + i * drawPileHeight * 0.035f,
                pileCardWidth,
                pileCardHeight,
                box, false));
        }
    }

    public void createDiscardPile() {
        // discard Pile is same as drawPile but shifted
        for (int i = 0; i < 4; i++) {
            discardPileTextureCards.add(new Card(cardTextures,
                discardPileX - i * drawPileWidth * 0.015f,
                discardPileY + i * drawPileHeight * 0.035f,
                pileCardWidth,
                pileCardHeight,
                box, false));
        }
        for (Card card : discardPileTextureCards) {
            stage.addActor(card);
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        stage.dispose();
    }

}
