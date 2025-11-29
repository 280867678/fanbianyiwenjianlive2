package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d;

import android.content.res.Resources;
import android.support.annotation.FloatRange;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;

/* renamed from: e.t.a.h.f.k.y.c.d.c */
/* loaded from: classes2.dex */
public abstract class BaseAnimationConfig<T> {

    /* renamed from: l */
    public static final long f20000l = Resources.getSystem().getInteger(17694721);

    /* renamed from: m */
    public static final Interpolator f20001m = new AccelerateDecelerateInterpolator();

    /* renamed from: d */
    public float f20005d;

    /* renamed from: e */
    public float f20006e;

    /* renamed from: f */
    public float f20007f;

    /* renamed from: g */
    public float f20008g;

    /* renamed from: h */
    public boolean f20009h;

    /* renamed from: j */
    public final boolean f20011j;

    /* renamed from: k */
    public final boolean f20012k;

    /* renamed from: a */
    public String f20002a = getClass().getSimpleName();

    /* renamed from: b */
    public Interpolator f20003b = f20001m;

    /* renamed from: c */
    public long f20004c = f20000l;

    /* renamed from: i */
    public boolean f20010i = true;

    public BaseAnimationConfig(boolean z, boolean z2) {
        this.f20011j = z;
        this.f20012k = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public T m1660a(@FloatRange(from = 0.0d, m21587to = 1.0d) float f, @FloatRange(from = 0.0d, m21587to = 1.0d) float f2) {
        this.f20005d = f;
        this.f20006e = f2;
        return this;
    }

    /* renamed from: b */
    public abstract Animation mo1652b(boolean z);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public T m1656b(@FloatRange(from = 0.0d, m21587to = 1.0d) float f, @FloatRange(from = 0.0d, m21587to = 1.0d) float f2) {
        this.f20007f = f;
        this.f20008g = f2;
        return this;
    }

    /* renamed from: c */
    public void m1655c() {
        if (PopupLog.m13480b()) {
            PopupLog.m13476c(this.f20002a, m1661a(), toString());
        }
    }

    /* renamed from: d */
    public void m1654d() {
        this.f20004c = f20000l;
        this.f20003b = f20001m;
        this.f20008g = 0.0f;
        this.f20006e = 0.0f;
        this.f20005d = 0.0f;
        this.f20009h = false;
        this.f20010i = true;
    }

    /* renamed from: e */
    public void mo1649e() {
    }

    /* renamed from: a */
    public void m1659a(Animation animation) {
        if (animation != null) {
            animation.setFillBefore(this.f20009h);
            animation.setFillAfter(this.f20010i);
            animation.setDuration(this.f20004c);
            animation.setInterpolator(this.f20003b);
        }
    }

    /* renamed from: b */
    public int m1657b() {
        return String.valueOf(getClass()).hashCode();
    }

    /* renamed from: a */
    public String m1661a() {
        StringBuilder sb = new StringBuilder();
        sb.append("BaseConfig{interpolator=");
        Interpolator interpolator = this.f20003b;
        sb.append(interpolator == null ? "null" : interpolator.getClass().getSimpleName());
        sb.append(", duration=");
        sb.append(this.f20004c);
        sb.append(", pivotX=");
        sb.append(this.f20005d);
        sb.append(", pivotY=");
        sb.append(this.f20006e);
        sb.append(", fillBefore=");
        sb.append(this.f20009h);
        sb.append(", fillAfter=");
        sb.append(this.f20010i);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public final Animation m1658a(boolean z) {
        m1655c();
        Animation b = mo1652b(z);
        if (this.f20011j) {
            m1654d();
        }
        if (this.f20012k) {
            mo1649e();
        }
        return b;
    }
}
