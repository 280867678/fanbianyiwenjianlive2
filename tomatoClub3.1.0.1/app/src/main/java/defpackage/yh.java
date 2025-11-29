package defpackage;

import android.view.animation.Interpolator;

/* compiled from: Keyframe.java */
/* renamed from: yh  reason: default package */
/* loaded from: classes.dex */
public abstract class yh implements Cloneable {
    float a;
    private Interpolator b = null;

    public static yh a(float f, float f2) {
        return new a(f, f2);
    }

    public Interpolator b() {
        return this.b;
    }

    public abstract Object c();

    public abstract yh clone();

    /* compiled from: Keyframe.java */
    /* renamed from: yh$a */
    /* loaded from: classes.dex */
    static class a extends yh {
        float c;

        a(float f, float f2) {
            this.a = f;
            this.c = f2;
            Class cls = Float.TYPE;
        }

        @Override // defpackage.yh
        public Object c() {
            return Float.valueOf(this.c);
        }

        public float d() {
            return this.c;
        }

        @Override // defpackage.yh
        public a clone() {
            a aVar = new a(a(), this.c);
            aVar.a(b());
            return aVar;
        }

        a(float f) {
            this.a = f;
            Class cls = Float.TYPE;
        }
    }

    public static yh a(float f) {
        return new a(f);
    }

    public float a() {
        return this.a;
    }

    public void a(Interpolator interpolator) {
        this.b = interpolator;
    }
}
