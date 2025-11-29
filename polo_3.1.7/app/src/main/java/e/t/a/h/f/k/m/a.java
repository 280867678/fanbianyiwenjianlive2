package e.t.a.h.f.k.m;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.Log;

/* compiled from: Unit.java */
/* loaded from: classes2.dex */
public class a implements Comparable<a>, Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public float f13252c;

    /* renamed from: d  reason: collision with root package name */
    public String f13253d;

    /* renamed from: e  reason: collision with root package name */
    public PointF f13254e;

    /* renamed from: b  reason: collision with root package name */
    public ValueAnimator f13251b = ValueAnimator.ofFloat(0.0f, 1.0f);

    /* renamed from: f  reason: collision with root package name */
    public float f13255f = 1.0f;

    public a(float f2) {
        this.f13252c = f2;
    }

    public void a(PointF pointF) {
        this.f13254e = pointF;
    }

    public int b() {
        Log.i("meme", "原始值：" + this.f13252c);
        return Math.round(this.f13252c);
    }

    public float c() {
        return this.f13255f;
    }

    public float d() {
        return this.f13252c;
    }

    public PointF e() {
        return this.f13254e;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return (this.f13252c == aVar.f13252c && this.f13253d == aVar.f13253d) || ((str = this.f13253d) != null && str.equals(aVar.f13253d));
    }

    public String toString() {
        return "Unit{xy=" + this.f13254e + ",value =" + this.f13252c + '}';
    }

    public void a() {
        if (this.f13251b.isRunning()) {
            this.f13251b.cancel();
        }
        this.f13255f = 1.0f;
    }

    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        float f2 = this.f13252c;
        float f3 = aVar.f13252c;
        if (f2 == f3) {
            return 0;
        }
        return f2 > f3 ? 1 : -1;
    }
}
