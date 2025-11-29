package defpackage;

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

/* compiled from: GifDrawable.java */
/* renamed from: wp  reason: default package */
/* loaded from: classes2.dex */
public class wp extends Drawable {
    private Movie a;
    private long b;
    private int c;
    private int d;
    private boolean e;
    private TextView f;
    private float h = 1.0f;
    private float g = 1.0f;
    private Paint i = new Paint();
    private Handler j = new a(Looper.getMainLooper());

    /* compiled from: GifDrawable.java */
    /* renamed from: wp$a */
    /* loaded from: classes2.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 855 && wp.this.e && wp.this.f != null) {
                wp.this.f.invalidate();
                sendEmptyMessageDelayed(855, 33L);
            }
        }
    }

    public wp(Movie movie, int i, int i2) {
        this.a = movie;
        this.c = i;
        this.d = i2;
        setBounds(0, 0, i2, i);
    }

    private void c() {
        this.g = getBounds().width() / this.d;
        this.h = getBounds().height() / this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.b == 0) {
            this.b = uptimeMillis;
        }
        Movie movie = this.a;
        if (movie != null) {
            int duration = movie.duration();
            if (duration == 0) {
                duration = 1000;
            }
            this.a.setTime((int) ((uptimeMillis - this.b) % duration));
            Rect bounds = getBounds();
            canvas.scale(this.g, this.h);
            this.a.draw(canvas, bounds.left, bounds.top);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.i.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@NonNull Rect rect) {
        super.setBounds(rect);
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.i.setColorFilter(colorFilter);
    }

    public void a(TextView textView) {
        this.e = true;
        this.f = textView;
        this.j.sendEmptyMessage(855);
    }

    public int b() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        c();
    }

    public int a() {
        return this.c;
    }
}
