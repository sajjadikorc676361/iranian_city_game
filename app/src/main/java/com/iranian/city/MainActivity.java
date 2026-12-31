package com.iranian.city;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(5894);
        setContentView(new GameView());
    }

    class GameView extends View {
        Paint p = new Paint(3);

        GameView() {
            super(MainActivity.this);
        }

        @Override
        protected void onDraw(Canvas c) {
            super.onDraw(c);

            float w = getWidth();
            float h = getHeight();

            c.drawColor(Color.rgb(120, 180, 210));

            p.setColor(Color.rgb(70, 145, 75));
            c.drawRect(0, h * .48f, w, h, p);

            p.setColor(Color.DKGRAY);
            c.drawRect(w * .25f, h * .48f,
                    w * .75f, h, p);

            p.setColor(Color.WHITE);
            p.setStrokeWidth(7);
            c.drawLine(w * .5f, h * .55f,
                    w * .5f, h, p);

            p.setColor(Color.WHITE);
            c.drawRect(w * .39f, h * .68f,
                    w * .61f, h * .87f, p);

            p.setColor(Color.BLACK);
            c.drawRect(w * .41f, h * .70f,
                    w * .59f, h * .85f, p);

            p.setColor(Color.WHITE);
            p.setTextSize(35);
            c.drawText("شهر ایرانی", 30, 55, p);

            p.setTextSize(20);
            c.drawText("نسخه آزمایشی - اراک", 30, 85, p);
        }
    }
}
