package net.lucode.hackware.magicindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

@TargetApi(11)
/* renamed from: net.lucode.hackware.magicindicator.b */
/* loaded from: classes.dex */
public class C19947b {

    /* renamed from: b */
    private ValueAnimator f61180b;

    /* renamed from: c */
    private int f61181c;

    /* renamed from: a */
    private List<MagicIndicator> f61179a = new ArrayList();

    /* renamed from: d */
    private int f61182d = 150;

    /* renamed from: e */
    private Interpolator f61183e = new AccelerateDecelerateInterpolator();

    /* renamed from: f */
    private Animator.AnimatorListener f61184f = new AnimatorListenerAdapter() { // from class: net.lucode.hackware.magicindicator.b.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C19947b.this.m8673d(0);
            C19947b.this.f61180b = null;
        }
    };

    /* renamed from: g */
    private ValueAnimator.AnimatorUpdateListener f61185g = new ValueAnimator.AnimatorUpdateListener() { // from class: net.lucode.hackware.magicindicator.b.2
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = (int) floatValue;
            float f = floatValue - i;
            if (floatValue < 0.0f) {
                i--;
                f += 1.0f;
            }
            C19947b.this.m8683a(i, f, 0);
        }
    };

    public C19947b() {
    }

    public C19947b(MagicIndicator magicIndicator) {
        this.f61179a.add(magicIndicator);
    }

    /* renamed from: a */
    public static C19958a m8680a(List<C19958a> list, int i) {
        C19958a aVar;
        if (i >= 0 && i <= list.size() - 1) {
            return list.get(i);
        }
        C19958a aVar2 = new C19958a();
        if (i < 0) {
            aVar = list.get(0);
        } else {
            i = (i - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f61223a = aVar.f61223a + (aVar.m8640a() * i);
        aVar2.f61224b = aVar.f61224b;
        aVar2.f61225c = aVar.f61225c + (aVar.m8640a() * i);
        aVar2.f61226d = aVar.f61226d;
        aVar2.f61227e = aVar.f61227e + (aVar.m8640a() * i);
        aVar2.f61228f = aVar.f61228f;
        aVar2.f61229g = aVar.f61229g + (i * aVar.m8640a());
        aVar2.f61230h = aVar.f61230h;
        return aVar2;
    }

    /* renamed from: a */
    public void m8684a(int i) {
        m8682a(i, true);
    }

    /* renamed from: a */
    public void m8682a(int i, boolean z) {
        if (this.f61181c != i) {
            if (z) {
                ValueAnimator valueAnimator = this.f61180b;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    m8673d(2);
                }
                m8674c(i);
                float f = this.f61181c;
                ValueAnimator valueAnimator2 = this.f61180b;
                if (valueAnimator2 != null) {
                    f = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    this.f61180b.cancel();
                    this.f61180b = null;
                }
                this.f61180b = new ValueAnimator();
                this.f61180b.setFloatValues(f, i);
                this.f61180b.addUpdateListener(this.f61185g);
                this.f61180b.addListener(this.f61184f);
                this.f61180b.setInterpolator(this.f61183e);
                this.f61180b.setDuration(this.f61182d);
                this.f61180b.start();
            } else {
                m8674c(i);
                ValueAnimator valueAnimator3 = this.f61180b;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    m8683a(this.f61181c, 0.0f, 0);
                }
                m8673d(0);
                m8683a(i, 0.0f, 0);
            }
            this.f61181c = i;
        }
    }

    /* renamed from: b */
    public void m8675b(int i) {
        this.f61182d = i;
    }

    /* renamed from: a */
    public void m8681a(Interpolator interpolator) {
        if (interpolator == null) {
            this.f61183e = new AccelerateDecelerateInterpolator();
        } else {
            this.f61183e = interpolator;
        }
    }

    /* renamed from: a */
    public void m8679a(MagicIndicator magicIndicator) {
        this.f61179a.add(magicIndicator);
    }

    /* renamed from: c */
    private void m8674c(int i) {
        for (MagicIndicator magicIndicator : this.f61179a) {
            magicIndicator.m8687a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m8673d(int i) {
        for (MagicIndicator magicIndicator : this.f61179a) {
            magicIndicator.m8685b(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8683a(int i, float f, int i2) {
        for (MagicIndicator magicIndicator : this.f61179a) {
            magicIndicator.m8686a(i, f, i2);
        }
    }
}
