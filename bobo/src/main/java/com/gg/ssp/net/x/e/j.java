package com.gg.ssp.net.x.e;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.gg.ssp.net.x.a;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor", "AppCompatCustomView"})
/* compiled from: ImageLoader */
public final class j extends ImageView {
    private static final AtomicInteger c = new AtomicInteger(0);
    private final int a = c.incrementAndGet();
    private Drawable b;

    public void setLayerType(int i, Paint paint) {
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public void startAnimation(Animation animation) {
    }

    public j() {
        super(a.b());
    }

    public int hashCode() {
        return this.a;
    }

    public void setImageDrawable(Drawable drawable) {
        this.b = drawable;
    }

    public Drawable getDrawable() {
        return this.b;
    }
}
