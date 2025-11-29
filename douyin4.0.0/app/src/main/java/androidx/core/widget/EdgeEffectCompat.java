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
    private EdgeEffect f5714a;

    @Deprecated
    public EdgeEffectCompat(Context context) {
        this.f5714a = new EdgeEffect(context);
    }

    @Deprecated
    /* renamed from: a */
    public void m38184a(int i, int i2) {
        this.f5714a.setSize(i, i2);
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38188a() {
        return this.f5714a.isFinished();
    }

    @Deprecated
    /* renamed from: b */
    public void m38181b() {
        this.f5714a.finish();
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38187a(float f) {
        this.f5714a.onPull(f);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38186a(float f, float f2) {
        m38182a(this.f5714a, f, f2);
        return true;
    }

    /* renamed from: a */
    public static void m38182a(@NonNull EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f, f2);
        } else {
            edgeEffect.onPull(f);
        }
    }

    @Deprecated
    /* renamed from: c */
    public boolean m38180c() {
        this.f5714a.onRelease();
        return this.f5714a.isFinished();
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38185a(int i) {
        this.f5714a.onAbsorb(i);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38183a(Canvas canvas) {
        return this.f5714a.draw(canvas);
    }
}
