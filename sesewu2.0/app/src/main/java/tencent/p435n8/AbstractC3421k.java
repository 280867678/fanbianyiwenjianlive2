package tencent.p435n8;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.List;
import tencent.p490p1.Animatable2Compat;
import tencent.p682v7.AnimationUtils;

/* compiled from: DrawableWithAnimatedVisibilityChange.java */
/* renamed from: tencent.n8.k */
/* loaded from: classes.dex */
public abstract class AbstractC3421k extends Drawable implements Animatable {

    /* renamed from: k */
    public static final Property<AbstractC3421k, Float> f14703k = new C3422a(Float.class, "growFraction");

    /* renamed from: a */
    public final Context f14704a;

    /* renamed from: b */
    public final BaseProgressIndicatorSpec f14705b;

    /* renamed from: d */
    public ValueAnimator f14707d;

    /* renamed from: e */
    public ValueAnimator f14708e;

    /* renamed from: f */
    public List<Animatable2Compat> f14709f;

    /* renamed from: g */
    public boolean f14710g;

    /* renamed from: h */
    public float f14711h;

    /* renamed from: i */
    public final Paint f14712i = new Paint();

    /* renamed from: c */
    public AnimatorDurationScaleProvider f14706c = new AnimatorDurationScaleProvider();

    /* renamed from: j */
    public int f14713j = NeuQuant.maxnetpos;

    /* compiled from: DrawableWithAnimatedVisibilityChange.java */
    /* renamed from: tencent.n8.k$a */
    /* loaded from: classes.dex */
    public static class C3422a extends Property<AbstractC3421k, Float> {
        public C3422a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(AbstractC3421k kVar) {
            return Float.valueOf(kVar.m6816c());
        }

        @Override // android.util.Property
        public void set(AbstractC3421k kVar, Float f) {
            AbstractC3421k kVar2 = kVar;
            float floatValue = f.floatValue();
            if (kVar2.f14711h != floatValue) {
                kVar2.f14711h = floatValue;
                kVar2.invalidateSelf();
            }
        }
    }

    public AbstractC3421k(Context context, BaseProgressIndicatorSpec bVar) {
        this.f14704a = context;
        this.f14705b = bVar;
        invalidateSelf();
    }

    /* renamed from: b */
    public final void m6817b(ValueAnimator... valueAnimatorArr) {
        boolean z = this.f14710g;
        this.f14710g = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f14710g = z;
    }

    /* renamed from: c */
    public float m6816c() {
        BaseProgressIndicatorSpec bVar = this.f14705b;
        boolean z = true;
        if (!(bVar.f14675e != 0)) {
            if (bVar.f14676f == 0) {
                z = false;
            }
            if (!z) {
                return 1.0f;
            }
        }
        return this.f14711h;
    }

    /* renamed from: d */
    public boolean m6815d() {
        return m6811h(false, false, false);
    }

    /* renamed from: e */
    public boolean m6814e() {
        ValueAnimator valueAnimator = this.f14708e;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    /* renamed from: f */
    public boolean m6813f() {
        ValueAnimator valueAnimator = this.f14707d;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    /* renamed from: g */
    public void m6812g(Animatable2Compat aVar) {
        if (this.f14709f == null) {
            this.f14709f = new ArrayList();
        }
        if (!this.f14709f.contains(aVar)) {
            this.f14709f.add(aVar);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f14713j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public boolean m6811h(boolean z, boolean z2, boolean z3) {
        return mo6808i(z, z2, z3 && this.f14706c.m6821a(this.f14704a.getContentResolver()) > 0.0f);
    }

    /* renamed from: i */
    public boolean mo6808i(boolean z, boolean z2, boolean z3) {
        if (this.f14707d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f14703k, 0.0f, 1.0f);
            this.f14707d = ofFloat;
            ofFloat.setDuration(500L);
            this.f14707d.setInterpolator(AnimationUtils.f22476b);
            ValueAnimator valueAnimator = this.f14707d;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                this.f14707d = valueAnimator;
                valueAnimator.addListener(new DrawableWithAnimatedVisibilityChange(this));
            } else {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
        }
        if (this.f14708e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f14703k, 1.0f, 0.0f);
            this.f14708e = ofFloat2;
            ofFloat2.setDuration(500L);
            this.f14708e.setInterpolator(AnimationUtils.f22476b);
            ValueAnimator valueAnimator2 = this.f14708e;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                this.f14708e = valueAnimator2;
                valueAnimator2.addListener(new C3420j(this));
            } else {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
        }
        if (!isVisible() && !z) {
            return false;
        }
        ValueAnimator valueAnimator3 = z ? this.f14707d : this.f14708e;
        if (!z3) {
            if (valueAnimator3.isRunning()) {
                valueAnimator3.end();
            } else {
                m6817b(valueAnimator3);
            }
            return super.setVisible(z, false);
        } else if (z3 && valueAnimator3.isRunning()) {
            return false;
        } else {
            boolean z4 = !z || super.setVisible(z, false);
            if (!(!z ? this.f14705b.f14676f != 0 : this.f14705b.f14675e != 0)) {
                m6817b(valueAnimator3);
                return z4;
            }
            if (z2 || !valueAnimator3.isPaused()) {
                valueAnimator3.start();
            } else {
                valueAnimator3.resume();
            }
            return z4;
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m6813f() || m6814e();
    }

    /* renamed from: j */
    public boolean m6810j(Animatable2Compat aVar) {
        List<Animatable2Compat> list = this.f14709f;
        if (list == null || !list.contains(aVar)) {
            return false;
        }
        this.f14709f.remove(aVar);
        if (!this.f14709f.isEmpty()) {
            return true;
        }
        this.f14709f = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f14713j = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14712i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return m6811h(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        mo6808i(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        mo6808i(false, true, false);
    }
}
