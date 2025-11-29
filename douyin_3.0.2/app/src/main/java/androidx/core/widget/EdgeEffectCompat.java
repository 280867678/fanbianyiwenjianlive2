package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.widget.d */
/* loaded from: classes.dex */
public final class EdgeEffectCompat {

    /* renamed from: a */
    private EdgeEffect f4309a;

    @Deprecated
    public EdgeEffectCompat(Context context) {
        this.f4309a = new EdgeEffect(context);
    }

    @Deprecated
    /* renamed from: a */
    public void m34480a(int i, int i2) {
        this.f4309a.setSize(i, i2);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34484a() {
        return this.f4309a.isFinished();
    }

    @Deprecated
    /* renamed from: b */
    public void m34477b() {
        this.f4309a.finish();
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34483a(float f) {
        this.f4309a.onPull(f);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34482a(float f, float f2) {
        m34478a(this.f4309a, f, f2);
        return true;
    }

    /* renamed from: a */
    public static void m34478a(@NonNull EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f, f2);
        } else {
            edgeEffect.onPull(f);
        }
    }

    @Deprecated
    /* renamed from: c */
    public boolean m34476c() {
        this.f4309a.onRelease();
        return this.f4309a.isFinished();
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34481a(int i) {
        this.f4309a.onAbsorb(i);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34479a(Canvas canvas) {
        return this.f4309a.draw(canvas);
    }
}
