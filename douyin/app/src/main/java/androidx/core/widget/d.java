package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.annotation.NonNull;

/* compiled from: EdgeEffectCompat.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private EdgeEffect f1225a;

    @Deprecated
    public d(Context context) {
        this.f1225a = new EdgeEffect(context);
    }

    @Deprecated
    public void a(int i, int i2) {
        this.f1225a.setSize(i, i2);
    }

    @Deprecated
    public boolean b() {
        return this.f1225a.isFinished();
    }

    @Deprecated
    public boolean c() {
        this.f1225a.onRelease();
        return this.f1225a.isFinished();
    }

    @Deprecated
    public void a() {
        this.f1225a.finish();
    }

    @Deprecated
    public boolean a(float f) {
        this.f1225a.onPull(f);
        return true;
    }

    @Deprecated
    public boolean a(float f, float f2) {
        a(this.f1225a, f, f2);
        return true;
    }

    public static void a(@NonNull EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f, f2);
        } else {
            edgeEffect.onPull(f);
        }
    }

    @Deprecated
    public boolean a(int i) {
        this.f1225a.onAbsorb(i);
        return true;
    }

    @Deprecated
    public boolean a(Canvas canvas) {
        return this.f1225a.draw(canvas);
    }
}
