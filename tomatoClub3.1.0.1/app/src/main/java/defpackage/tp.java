package defpackage;

import android.support.annotation.ColorInt;
import android.support.v4.view.ViewCompat;

/* compiled from: DrawableBorderHolder.java */
/* renamed from: tp  reason: default package */
/* loaded from: classes2.dex */
public class tp {
    private boolean a;
    private float b;
    @ColorInt
    private int c;
    private float d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public tp(boolean z, float f, @ColorInt int i, float f2) {
        this.a = z;
        this.b = f;
        this.c = i;
        this.d = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    public int a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) obj;
        return this.a == tpVar.a && Float.compare(tpVar.b, this.b) == 0 && this.c == tpVar.c && Float.compare(tpVar.d, this.d) == 0;
    }

    public int hashCode() {
        int i = (this.a ? 1 : 0) * 31;
        float f = this.b;
        int i2 = 0;
        int floatToIntBits = (((i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.c) * 31;
        float f2 = this.d;
        if (f2 != 0.0f) {
            i2 = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(tp tpVar) {
        this.a = tpVar.a;
        this.b = tpVar.b;
        this.c = tpVar.c;
        this.d = tpVar.d;
    }

    public tp() {
        this(false, 5.0f, ViewCompat.MEASURED_STATE_MASK, 0.0f);
    }

    public tp(tp tpVar) {
        this(tpVar.a, tpVar.b, tpVar.c, tpVar.d);
    }
}
