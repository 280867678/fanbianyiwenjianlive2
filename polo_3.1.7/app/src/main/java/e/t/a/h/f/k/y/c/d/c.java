package e.t.a.h.f.k.y.c.d;

import android.content.res.Resources;
import android.support.annotation.FloatRange;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

/* compiled from: BaseAnimationConfig.java */
/* loaded from: classes2.dex */
public abstract class c<T> {
    public static final long l = Resources.getSystem().getInteger(17694721);
    public static final Interpolator m = new AccelerateDecelerateInterpolator();

    /* renamed from: d  reason: collision with root package name */
    public float f13813d;

    /* renamed from: e  reason: collision with root package name */
    public float f13814e;

    /* renamed from: f  reason: collision with root package name */
    public float f13815f;

    /* renamed from: g  reason: collision with root package name */
    public float f13816g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13817h;
    public final boolean j;
    public final boolean k;

    /* renamed from: a  reason: collision with root package name */
    public String f13810a = getClass().getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    public Interpolator f13811b = m;

    /* renamed from: c  reason: collision with root package name */
    public long f13812c = l;

    /* renamed from: i  reason: collision with root package name */
    public boolean f13818i = true;

    public c(boolean z, boolean z2) {
        this.j = z;
        this.k = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T a(@FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        this.f13813d = f2;
        this.f13814e = f3;
        return this;
    }

    public abstract Animation b(boolean z);

    /* JADX WARN: Multi-variable type inference failed */
    public T b(@FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        this.f13815f = f2;
        this.f13816g = f3;
        return this;
    }

    public void c() {
        if (PopupLog.b()) {
            PopupLog.c(this.f13810a, a(), toString());
        }
    }

    public void d() {
        this.f13812c = l;
        this.f13811b = m;
        this.f13816g = 0.0f;
        this.f13814e = 0.0f;
        this.f13813d = 0.0f;
        this.f13817h = false;
        this.f13818i = true;
    }

    public void e() {
    }

    public void a(Animation animation) {
        if (animation != null) {
            animation.setFillBefore(this.f13817h);
            animation.setFillAfter(this.f13818i);
            animation.setDuration(this.f13812c);
            animation.setInterpolator(this.f13811b);
        }
    }

    public int b() {
        return String.valueOf(getClass()).hashCode();
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        sb.append("BaseConfig{interpolator=");
        Interpolator interpolator = this.f13811b;
        sb.append(interpolator == null ? "null" : interpolator.getClass().getSimpleName());
        sb.append(", duration=");
        sb.append(this.f13812c);
        sb.append(", pivotX=");
        sb.append(this.f13813d);
        sb.append(", pivotY=");
        sb.append(this.f13814e);
        sb.append(", fillBefore=");
        sb.append(this.f13817h);
        sb.append(", fillAfter=");
        sb.append(this.f13818i);
        sb.append('}');
        return sb.toString();
    }

    public final Animation a(boolean z) {
        c();
        Animation b2 = b(z);
        if (this.j) {
            d();
        }
        if (this.k) {
            e();
        }
        return b2;
    }
}
