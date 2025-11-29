package p067e.slzhibo.library.ui.view.widget.p367m;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.Log;

/* renamed from: e.t.a.h.f.k.m.a */
/* loaded from: classes2.dex */
public class Unit implements Comparable<Unit>, Cloneable {

    /* renamed from: c */
    public float f19177c;

    /* renamed from: d */
    public String f19178d;

    /* renamed from: e */
    public PointF f19179e;

    /* renamed from: b */
    public ValueAnimator f19176b = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* renamed from: f */
    public float f19180f = 1.0f;

    public Unit(float f) {
        this.f19177c = f;
    }

    /* renamed from: a */
    public void m2690a(PointF pointF) {
        this.f19179e = pointF;
    }

    /* renamed from: b */
    public int m2688b() {
        Log.i("meme", "原始值：" + this.f19177c);
        return Math.round(this.f19177c);
    }

    /* renamed from: c */
    public float m2687c() {
        return this.f19180f;
    }

    /* renamed from: d */
    public float m2686d() {
        return this.f19177c;
    }

    /* renamed from: e */
    public PointF m2685e() {
        return this.f19179e;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof Unit)) {
            return false;
        }
        Unit aVar = (Unit) obj;
        return (this.f19177c == aVar.f19177c && this.f19178d == aVar.f19178d) || ((str = this.f19178d) != null && str.equals(aVar.f19178d));
    }

    public String toString() {
        return "Unit{xy=" + this.f19179e + ",value =" + this.f19177c + '}';
    }

    /* renamed from: a */
    public void m2691a() {
        if (this.f19176b.isRunning()) {
            this.f19176b.cancel();
        }
        this.f19180f = 1.0f;
    }

    public Unit clone() {
        try {
            return (Unit) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public int compareTo(Unit aVar) {
        float f = this.f19177c;
        float f2 = aVar.f19177c;
        if (f == f2) {
            return 0;
        }
        return f > f2 ? 1 : -1;
    }
}
