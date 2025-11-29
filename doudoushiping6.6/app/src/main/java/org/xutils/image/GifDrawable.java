package org.xutils.image;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import org.xutils.common.util.LogUtil;

/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements Animatable, Runnable {

    /* renamed from: a */
    private int f67008a;

    /* renamed from: c */
    private volatile boolean f67010c;

    /* renamed from: d */
    private final Movie f67011d;

    /* renamed from: e */
    private final int f67012e;

    /* renamed from: b */
    private int f67009b = 300;

    /* renamed from: f */
    private final long f67013f = SystemClock.uptimeMillis();

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public GifDrawable(Movie movie, int i) {
        this.f67011d = movie;
        this.f67008a = i;
        this.f67012e = movie.duration();
    }

    public int getDuration() {
        return this.f67012e;
    }

    public Movie getMovie() {
        return this.f67011d;
    }

    public int getByteCount() {
        if (this.f67008a == 0) {
            this.f67008a = this.f67011d.width() * this.f67011d.height() * 3 * 5;
        }
        return this.f67008a;
    }

    public int getRate() {
        return this.f67009b;
    }

    public void setRate(int i) {
        this.f67009b = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        try {
            this.f67011d.setTime(this.f67012e > 0 ? ((int) (SystemClock.uptimeMillis() - this.f67013f)) % this.f67012e : 0);
            this.f67011d.draw(canvas, 0.0f, 0.0f);
            start();
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!isRunning()) {
            this.f67010c = true;
            run();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            unscheduleSelf(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f67010c && this.f67012e > 0;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f67012e > 0) {
            invalidateSelf();
            scheduleSelf(this, SystemClock.uptimeMillis() + this.f67009b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f67011d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f67011d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f67011d.isOpaque() ? -1 : -3;
    }
}
