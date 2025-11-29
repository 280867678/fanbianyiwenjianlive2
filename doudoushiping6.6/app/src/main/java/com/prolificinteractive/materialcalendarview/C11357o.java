package com.prolificinteractive.materialcalendarview;

import android.animation.Animator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.prolificinteractive.materialcalendarview.o */
/* loaded from: classes4.dex */
public class C11357o {

    /* renamed from: a */
    public static final int f38890a = 400;

    /* renamed from: b */
    public static final int f38891b = 20;

    /* renamed from: c */
    private final TextView f38892c;

    /* renamed from: d */
    private AbstractC11339g f38893d;

    /* renamed from: f */
    private final int f38895f;

    /* renamed from: g */
    private final int f38896g;

    /* renamed from: h */
    private final Interpolator f38897h = new DecelerateInterpolator(2.0f);

    /* renamed from: i */
    private int f38898i = 0;

    /* renamed from: j */
    private long f38899j = 0;

    /* renamed from: k */
    private CalendarDay f38900k = null;

    /* renamed from: e */
    private final int f38894e = 400;

    public C11357o(TextView textView) {
        this.f38892c = textView;
        Resources resources = textView.getResources();
        this.f38895f = resources.getInteger(17694720) / 2;
        this.f38896g = (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics());
    }

    /* renamed from: a */
    public void m33759a(CalendarDay calendarDay) {
        long currentTimeMillis = System.currentTimeMillis();
        if (calendarDay != null) {
            if (TextUtils.isEmpty(this.f38892c.getText()) || currentTimeMillis - this.f38899j < this.f38894e) {
                m33761a(currentTimeMillis, calendarDay, false);
            }
            if (calendarDay.equals(this.f38900k)) {
                return;
            }
            if (calendarDay.m33943c() != this.f38900k.m33943c() || calendarDay.m33947b() != this.f38900k.m33947b()) {
                m33761a(currentTimeMillis, calendarDay, true);
            }
        }
    }

    /* renamed from: a */
    private void m33761a(long j, CalendarDay calendarDay, boolean z) {
        this.f38892c.animate().cancel();
        m33760a(this.f38892c, 0);
        this.f38892c.setAlpha(1.0f);
        this.f38899j = j;
        final CharSequence a = this.f38893d.mo33825a(calendarDay);
        if (!z) {
            this.f38892c.setText(a);
        } else {
            final int i = this.f38896g * (this.f38900k.m33951a(calendarDay) ? 1 : -1);
            ViewPropertyAnimator animate = this.f38892c.animate();
            if (this.f38898i == 1) {
                animate.translationX(i * (-1));
            } else {
                animate.translationY(i * (-1));
            }
            animate.alpha(0.0f).setDuration(this.f38895f).setInterpolator(this.f38897h).setListener(new C11332a() { // from class: com.prolificinteractive.materialcalendarview.o.1
                @Override // com.prolificinteractive.materialcalendarview.C11332a, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    C11357o oVar = C11357o.this;
                    oVar.m33760a(oVar.f38892c, 0);
                    C11357o.this.f38892c.setAlpha(1.0f);
                }

                @Override // com.prolificinteractive.materialcalendarview.C11332a, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    C11357o.this.f38892c.setText(a);
                    C11357o oVar = C11357o.this;
                    oVar.m33760a(oVar.f38892c, i);
                    ViewPropertyAnimator animate2 = C11357o.this.f38892c.animate();
                    if (C11357o.this.f38898i == 1) {
                        animate2.translationX(0.0f);
                    } else {
                        animate2.translationY(0.0f);
                    }
                    animate2.alpha(1.0f).setDuration(C11357o.this.f38895f).setInterpolator(C11357o.this.f38897h).setListener(new C11332a()).start();
                }
            }).start();
        }
        this.f38900k = calendarDay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m33760a(TextView textView, int i) {
        if (this.f38898i == 1) {
            textView.setTranslationX(i);
        } else {
            textView.setTranslationY(i);
        }
    }

    /* renamed from: a */
    public AbstractC11339g m33763a() {
        return this.f38893d;
    }

    /* renamed from: a */
    public void m33758a(AbstractC11339g gVar) {
        this.f38893d = gVar;
    }

    /* renamed from: a */
    public void m33762a(int i) {
        this.f38898i = i;
    }

    /* renamed from: b */
    public int m33755b() {
        return this.f38898i;
    }

    /* renamed from: b */
    public void m33754b(CalendarDay calendarDay) {
        this.f38900k = calendarDay;
    }
}
