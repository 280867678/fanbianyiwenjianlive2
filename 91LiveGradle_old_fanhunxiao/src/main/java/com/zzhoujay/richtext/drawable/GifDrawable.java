package com.zzhoujay.richtext.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.widget.TextView;

public class GifDrawable extends Drawable {
    private Handler handler = new Handler(Looper.getMainLooper()) {
        /* class com.zzhoujay.richtext.drawable.GifDrawable.HandlerC48631 */

        public void handleMessage(Message message) {
            if (message.what == 855 && GifDrawable.this.running && GifDrawable.this.textView != null) {
                GifDrawable.this.textView.invalidate();
                sendEmptyMessageDelayed(855, 33);
            }
        }
    };
    private int height;
    private Movie movie;
    private Paint paint = new Paint();
    private boolean running;
    private float scaleX = 1.0f;
    private float scaleY = 1.0f;
    private long start;
    private TextView textView;
    private int width;

    public int getOpacity() {
        return -3;
    }

    public GifDrawable(Movie movie2, int i, int i2) {
        this.movie = movie2;
        this.height = i;
        this.width = i2;
        setBounds(0, 0, i2, i);
    }

    public void draw(@NonNull Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.start == 0) {
            this.start = uptimeMillis;
        }
        Movie movie2 = this.movie;
        if (movie2 != null) {
            int duration = movie2.duration();
            if (duration == 0) {
                duration = 1000;
            }
            this.movie.setTime((int) ((uptimeMillis - this.start) % ((long) duration)));
            Rect bounds = getBounds();
            canvas.scale(this.scaleX, this.scaleY);
            this.movie.draw(canvas, (float) bounds.left, (float) bounds.top);
        }
    }

    public void setBounds(@NonNull Rect rect) {
        super.setBounds(rect);
        calculateScale();
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        calculateScale();
    }

    private void calculateScale() {
        this.scaleX = ((float) getBounds().width()) / ((float) this.width);
        this.scaleY = ((float) getBounds().height()) / ((float) this.height);
    }

    public void start(TextView textView2) {
        this.running = true;
        this.textView = textView2;
        this.handler.sendEmptyMessage(855);
    }

    public void setAlpha(int i) {
        this.paint.setAlpha(i);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    public int getIntrinsicHeight() {
        return this.height;
    }

    public int getIntrinsicWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
