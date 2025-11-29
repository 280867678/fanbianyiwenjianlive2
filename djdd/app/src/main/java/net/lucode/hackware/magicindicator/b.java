package net.lucode.hackware.magicindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FragmentContainerHelper.java */
@TargetApi(11)
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private ValueAnimator f13003b;

    /* renamed from: c  reason: collision with root package name */
    private int f13004c;

    /* renamed from: a  reason: collision with root package name */
    private List<MagicIndicator> f13002a = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private int f13005d = 150;

    /* renamed from: e  reason: collision with root package name */
    private Interpolator f13006e = new AccelerateDecelerateInterpolator();

    /* renamed from: f  reason: collision with root package name */
    private Animator.AnimatorListener f13007f = new a();

    /* renamed from: g  reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f13008g = new C0351b();

    /* compiled from: FragmentContainerHelper.java */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.c(0);
            b.this.f13003b = null;
        }
    }

    /* compiled from: FragmentContainerHelper.java */
    /* renamed from: net.lucode.hackware.magicindicator.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0351b implements ValueAnimator.AnimatorUpdateListener {
        C0351b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i2 = (int) floatValue;
            float f2 = floatValue - i2;
            if (floatValue < CropImageView.DEFAULT_ASPECT_RATIO) {
                i2--;
                f2 += 1.0f;
            }
            b.this.a(i2, f2, 0);
        }
    }

    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i2) {
        for (MagicIndicator magicIndicator : this.f13002a) {
            magicIndicator.a(i2);
        }
    }

    private void d(int i2) {
        for (MagicIndicator magicIndicator : this.f13002a) {
            magicIndicator.b(i2);
        }
    }

    public void b(int i2) {
        this.f13005d = i2;
    }

    public static net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a a(List<net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a> list, int i2) {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a aVar;
        if (i2 >= 0 && i2 <= list.size() - 1) {
            return list.get(i2);
        }
        net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a aVar2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a();
        if (i2 < 0) {
            aVar = list.get(0);
        } else {
            i2 = (i2 - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f13035a = aVar.f13035a + (aVar.f() * i2);
        aVar2.f13036b = aVar.f13036b;
        aVar2.f13037c = aVar.f13037c + (aVar.f() * i2);
        aVar2.f13038d = aVar.f13038d;
        aVar2.f13039e = aVar.f13039e + (aVar.f() * i2);
        aVar2.f13040f = aVar.f13040f;
        aVar2.f13041g = aVar.f13041g + (i2 * aVar.f());
        aVar2.f13042h = aVar.f13042h;
        return aVar2;
    }

    public b(MagicIndicator magicIndicator) {
        this.f13002a.add(magicIndicator);
    }

    public void a(int i2) {
        a(i2, true);
    }

    public void a(int i2, boolean z) {
        if (this.f13004c != i2) {
            if (z) {
                ValueAnimator valueAnimator = this.f13003b;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    c(2);
                }
                d(i2);
                float f2 = this.f13004c;
                ValueAnimator valueAnimator2 = this.f13003b;
                if (valueAnimator2 != null) {
                    f2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    this.f13003b.cancel();
                    this.f13003b = null;
                }
                this.f13003b = new ValueAnimator();
                this.f13003b.setFloatValues(f2, i2);
                this.f13003b.addUpdateListener(this.f13008g);
                this.f13003b.addListener(this.f13007f);
                this.f13003b.setInterpolator(this.f13006e);
                this.f13003b.setDuration(this.f13005d);
                this.f13003b.start();
            } else {
                d(i2);
                ValueAnimator valueAnimator3 = this.f13003b;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    a(this.f13004c, CropImageView.DEFAULT_ASPECT_RATIO, 0);
                }
                c(0);
                a(i2, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            }
            this.f13004c = i2;
        }
    }

    public void a(Interpolator interpolator) {
        if (interpolator == null) {
            this.f13006e = new AccelerateDecelerateInterpolator();
        } else {
            this.f13006e = interpolator;
        }
    }

    public void a(MagicIndicator magicIndicator) {
        this.f13002a.add(magicIndicator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, float f2, int i3) {
        for (MagicIndicator magicIndicator : this.f13002a) {
            magicIndicator.a(i2, f2, i3);
        }
    }
}
