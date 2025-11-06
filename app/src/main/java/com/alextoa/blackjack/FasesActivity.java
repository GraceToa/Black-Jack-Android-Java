package com.alextoa.blackjack;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;
import java.util.Random;

public class FasesActivity extends AppCompatActivity {
    private ImageView img1D, img2D, img3D, img4D, img5D;
    private ImageView img1P, img2P, img3P, img4P, img5P;
    private ImageView iconPlayer, iconDealer, iconCopa;
    private TextView scoreDealerTextV,scorePlayerTextV,messageResult,totalMoneyPlayerTV;
    private TextView challengeValueTV;
    private Button replayBtn,standBtn, cardBtn;
    private ArrayList<Card> cards,corazones,picas,treboles,diamantes;
    ArrayList<Integer> valuesCardDealer = new ArrayList<>(),valuesCardPlayer = new ArrayList<>();
    ArrayList<String> typeCardDealer = new ArrayList<>(),typeCardPlayer = new ArrayList<>();
    private Boolean isFirstLoadCards = true;
    private Boolean isPosImg3P = false, isPosImg4P = false,isPosImg5P = false;
    private Boolean isPosImg3D = false,isPosImg4D = false;
    private Integer scoreDealer = 0, scorePlayer = 0;
    private Spinner challengeSpinner,moneySpinner, betSpinner;
    private Integer challengeValue, moneyValue = 5000, betValue;
    private int challlengeTotalValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fases);
        initializeObjectsForID();
        createCardsList();
        configureIcons();
        actionCard();
        getMoneySpinner();
        getBetSpinner();
        getChallengeSpinner();
    }
    public void initializeObjectsForID() {
        img1D = findViewById(R.id.imageView1D);
        img2D = findViewById(R.id.imageView2D);
        img3D = findViewById(R.id.imageView3D);
        img4D = findViewById(R.id.imageView4D);
        img5D = findViewById(R.id.imageView5D);
        img1P = findViewById(R.id.imageView1P);
        img2P = findViewById(R.id.imageView2P);
        img3P = findViewById(R.id.imageView3P);
        img4P = findViewById(R.id.imageView4P);
        img5P = findViewById(R.id.imageView5P);
        iconPlayer = findViewById(R.id.iconPlayer);
        iconDealer = findViewById(R.id.iconDealer);
        iconCopa = findViewById(R.id.iconCopa);
        scoreDealerTextV = findViewById(R.id.scoreDealer);
        scorePlayerTextV = findViewById(R.id.scorePlayer);
        totalMoneyPlayerTV = findViewById(R.id.totalMoneyPlayerTV);
        challengeValueTV = findViewById(R.id.challengeValueTV);
        messageResult = findViewById(R.id.messageResultGame);
        challengeSpinner = findViewById(R.id.challengeSpinner);
        moneySpinner = findViewById(R.id.moneySpinner);
        betSpinner = findViewById(R.id.betSpinner);
        replayBtn = findViewById(R.id.rePlayBtn);
        standBtn = findViewById(R.id.standBtn);
        cardBtn = findViewById(R.id.cardBtn);
    }
    private void createCardsList(){
        corazones = Utils.corazones();
        picas = Utils.picas();
        diamantes = Utils.diamantes();
        treboles = Utils.treboles();
        cards = getCards();
    }
    private ArrayList<Card> getCards(){
        ArrayList<Card> cards = new ArrayList<>(corazones);
        cards.addAll(picas);
        cards.addAll(diamantes);
        cards.addAll(treboles);
        return cards;
    }

    public void configureIcons(){
        Glide.with(this)
                .load(R.drawable.dealericon)
                .apply(RequestOptions.circleCropTransform())
                .into(iconDealer);
        Glide.with(this)
                .load(R.drawable.playericon)
                .apply(RequestOptions.circleCropTransform())
                .into(iconPlayer);
    }
    private void actionCard() {
        replayBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reset();
                replayUpdateBtns();
            }
        });

        standBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getCardsDealer();
                checkedResultScoreDealer();
                checkedIfWinnerCopa();
            }
        });

        cardBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isFirstLoadCards) {
                    getCardsDealerFirstLoad();
                    getCardsPlayerFirstLoad();
                    addScorePlayer();
                    isFirstLoadCards = false;
                } else {
                    getCardPlayer();
                    addScorePlayer();
                }
                checkedIfWinnerCopa();
            }
        });
    }
    /**
     * Methods for Dealer
     */
    public void getCardsDealerFirstLoad() {
        valuesCardDealer.clear();
        typeCardDealer.clear();
        Card randomCard = getRandomImage();
        img1D.setImageBitmap(combineImagesForCard(randomCard));
        img2D.setImageResource(R.drawable.back);
        valuesCardDealer.add(randomCard.getValue());
        typeCardDealer.add(randomCard.getType());
        addScoreDealer();
    }
    public void getCardsDealer() {
        Card randomCard2 = getCardIfNoExistIntoGame();
        img2D.setImageBitmap(combineImagesForCard(randomCard2));
        valuesCardDealer.add(randomCard2.getValue());
        typeCardDealer.add(randomCard2.getType());
        addScoreDealer();
        int count = 0;
        boolean nexCard = true;

        do {
            Card card = getCardIfNoExistIntoGame();
            if (!isPosImg3D){
                img3D.setImageBitmap(combineImagesForCard(card));
                isPosImg3D = true;
            }else if (!isPosImg4D) {
                img4D.setImageBitmap(combineImagesForCard(card));
                isPosImg4D = true;
            }else if (isPosImg3D && isPosImg4D) {
                card = getCardIfLastCardImage();
                img5D.setImageBitmap(combineImagesForCard(card));
            }
            typeCardDealer.add(card.getType());
            scoreDealer += card.getValue();
            scoreDealerTextV.setText(Integer.toString(scoreDealer));
            count++;
            if (count == 3 || scoreDealer > 21) {
                nexCard = false;
            }
        }while ( scoreDealer == 21 || nexCard);
    }

    /**
     * Methods for Player
     */
    public void getCardsPlayerFirstLoad(){
        valuesCardPlayer.clear();
        typeCardPlayer.clear();
        Card randomCard1 = getCardIfNoExistIntoGame();
        Card randomCard2 = getCardIfNoExistIntoGame();
        img1P.setImageBitmap(combineImagesForCard(randomCard1));
        img2P.setImageBitmap(combineImagesForCard(randomCard2));
        valuesCardPlayer.add(randomCard1.getValue());
        valuesCardPlayer.add(randomCard2.getValue());
        typeCardPlayer.add(randomCard1.getType());
        typeCardPlayer.add(randomCard2.getType());
    }
    public void getCardPlayer(){
        if (scorePlayer < 21){
            Card card = getCardIfNoExistIntoGame();
            if (!isPosImg3P) {
                img3P.setImageBitmap(combineImagesForCard(card));
                isPosImg3P = true;
            } else if (!isPosImg4P) {
                img4P.setImageBitmap(combineImagesForCard(card));
                isPosImg4P = true;
            }else if (isPosImg3P && isPosImg4P) {
                card = getCardIfLastCardImage();
                img5P.setImageBitmap(combineImagesForCard(card));
                isPosImg5P = true;
            }
            valuesCardPlayer.add(card.getValue());
            typeCardPlayer.add(card.getType());
        }
    }
    /**
     * Methods for Game, get Cards Random, check Result Scores
     */
    public Card getCardIfNoExistIntoGame(){
        Card randomCard;
        do {
            randomCard = getRandomImage();
        }while (existCardInGame(randomCard.getType()));
        return randomCard;
    }
    public Card getCardIfLastCardImage(){
        Card randomCard;
        do {
            randomCard = getRandomImage();
        }while (randomCard.getValue() == 10 || randomCard.getValue() == 11);
        return randomCard;
    }
    public Boolean existCardInGame(String type){
        if (typeCardDealer.contains(type)){
            return true;
        } else  if (typeCardPlayer.contains(type)){
            return true;
        }
        return  false;
    }
    private Card getRandomImage() {
        Random random = new Random();
        int randomIndex = random.nextInt(cards.size());
        return cards.get(randomIndex);
    }
    private void addScoreDealer(){
        scoreDealer = 0;
        if (valuesCardDealer.size() > 0) {
            for (Integer num: valuesCardDealer) {
                scoreDealer += num;
            }
            scoreDealerTextV.setText(Integer.toString(scoreDealer));
        }
    }

    private void addScorePlayer(){
        scorePlayer = 0;
        if (valuesCardPlayer.size() > 0) {
            for (Integer num: valuesCardPlayer) {
                scorePlayer += num;
            }
            scorePlayerTextV.setText(Integer.toString(scorePlayer));
        }
        checkedResultScorePlayer();
    }
    private void checkedResultScoreDealer() {
        if (scoreDealer != 0) {
            if (scoreDealer == 21) {
                messageResult.setText("Dealer won¡");
                updateTotalMoneyPlayer(false);
                checkedResUpdateBtns();
            }else if(scoreDealer > 21){
                messageResult.setText("You WON¡¡ Dealer lost");
                updateTotalMoneyPlayer(true);
                checkedResUpdateBtns();
            }else if (scoreDealer == scorePlayer){
                messageResult.setText("TIE¡¡");
                checkedResUpdateBtns();
            }else if (scoreDealer < 21) {
                messageResult.setText("You WON¡¡ Dealer consume cards");
                updateTotalMoneyPlayer(true);
                checkedResUpdateBtns();
            }
        }
    }
    private void checkedResultScorePlayer() {
        if (scorePlayer != 0) {
            if (scorePlayer == 21) {
                messageResult.setText("Amazing¡¡ You WON");
                updateTotalMoneyPlayer(true);
                checkedResUpdateBtns();
            }else if(scorePlayer > 21){
                messageResult.setText("Ohhh¡, You lost ");
                updateTotalMoneyPlayer(false);
                checkedResUpdateBtns();
            }else if (scorePlayer < 21 &&  isPosImg5P) {
                messageResult.setText("You lost¡, consumed cards¡");
                updateTotalMoneyPlayer(false);
                checkedResUpdateBtns();
            }
        }
    }

    private void checkedIfWinnerCopa(){
        if (moneyValue >= challlengeTotalValue) {
            messageResult.setText("AMAIZING WINNER ¡¡¡");
            iconCopa.setAlpha(1.0f);
            checkedResUpdateBtns();
        }
    }

    public void updateTotalMoneyPlayer(Boolean isAdd){
        if (isAdd){
            moneyValue += betValue;
        }else {
            moneyValue -= betValue;
        }
        totalMoneyPlayerTV.setText("$" + Integer.toString(moneyValue));
    }
    public void checkedResUpdateBtns(){
        cardBtn.setEnabled(false);
        standBtn.setEnabled(false);
        replayBtn.setEnabled(true);
    }

    public void replayUpdateBtns(){
        cardBtn.setEnabled(true);
        standBtn.setEnabled(true);
        replayBtn.setEnabled(false);
    }

    /**
     * Methods Replay, clean Input
     */
    public void reset(){
        valuesCardDealer.clear();
        valuesCardPlayer.clear();
        typeCardDealer.clear();
        typeCardPlayer.clear();
        isFirstLoadCards = true;
        isPosImg3D = false;isPosImg4D = false;
        isPosImg3P = false; isPosImg4P = false; isPosImg5P = false;
        scoreDealer = 0; scorePlayer = 0;
        scoreDealerTextV.setText("0");
        scorePlayerTextV.setText("0");
        messageResult.setText("");
        resetImages();
    }

    public void resetImages(){
        img1D.setImageDrawable(null);
        img2D.setImageDrawable(null);
        img3D.setImageDrawable(null);
        img4D.setImageDrawable(null);
        img5D.setImageDrawable(null);
        img1P.setImageDrawable(null);
        img2P.setImageDrawable(null);
        img3P.setImageDrawable(null);
        img4P.setImageDrawable(null);
        img5P.setImageDrawable(null);
    }

    /**
     * Methods Challenge, Money, Bet Spinner
     */
    public void getChallengeSpinner(){
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.challenge_spinner, R.layout.spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        challengeSpinner.setAdapter(adapter);
        challengeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                String selection = parentView.getItemAtPosition(position).toString();
                challengeValue = Integer.parseInt(selection);
                challlengeTotalValue =  challengeValue.intValue() + moneyValue.intValue();
                challengeValueTV.setText("$" + Integer.toString( challlengeTotalValue));
            }
            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
            }
        });
    }
    public void getMoneySpinner(){
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.money_spinner, R.layout.spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        moneySpinner.setAdapter(adapter);
        moneySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                String selection = parentView.getItemAtPosition(position).toString();
                moneyValue = Integer.parseInt(selection);
                challlengeTotalValue =  challengeValue.intValue() + moneyValue.intValue();
                totalMoneyPlayerTV.setText("$" + selection);
                challengeValueTV.setText("$" + Integer.toString( challlengeTotalValue));
            }
            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // No hacer nada
            }
        });
    }

    public void getBetSpinner(){
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.bet_spinner, R.layout.spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        betSpinner.setAdapter(adapter);
        betSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                String selection = parentView.getItemAtPosition(position).toString();
                betValue = Integer.parseInt(selection);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
            }
        });
    }

    /**
     * Methods for Combine 3 images(front,symbol,number) with Bitmap i canvas
     */
    private Bitmap combineImagesForCard(Card card) {
        Drawable number = getResources().getDrawable(card.getImageResource());
        Drawable pica = ContextCompat.getDrawable(this,R.drawable.spades);
        Drawable corazon = ContextCompat.getDrawable(this,R.drawable.hearts);
        Drawable diamante = ContextCompat.getDrawable(this,R.drawable.diamond);
        Drawable trebol = ContextCompat.getDrawable(this,R.drawable.clubs);
        Drawable front = ContextCompat.getDrawable(this,R.drawable.front);

        Drawable symbol;
        if (card.getName().equals("C")) {
            symbol = corazon;
        } else if (card.getName().equals("P")) {
            symbol = pica;
        }else if (card.getName().equals("D")) {
            symbol = diamante;
        }else {symbol = trebol;}

        Bitmap bitmapFront = ((BitmapDrawable) front).getBitmap();
        Bitmap bitmapSymbol = ((BitmapDrawable) symbol).getBitmap();
        Bitmap bitmapNumber = ((BitmapDrawable) number).getBitmap();
        int width = bitmapFront.getWidth() ;
        int height = bitmapFront.getHeight();
        Bitmap scaledBitmapPica = Bitmap.createScaledBitmap(bitmapSymbol,40,40,true);
        Bitmap scaledBitmapNumber = Bitmap.createScaledBitmap(bitmapNumber,40,60,true);
        Bitmap combinedBitmap = Bitmap.createBitmap(width, height, bitmapFront.getConfig());
        Canvas canvas = new Canvas(combinedBitmap);
        canvas.drawBitmap(bitmapFront, new Matrix(), null);
        canvas.drawBitmap(scaledBitmapPica,110,80,null);
        canvas.drawBitmap(scaledBitmapNumber,120,240,null);
        return combinedBitmap;
    }

}
