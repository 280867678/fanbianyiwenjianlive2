package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.AbstractC1222ar;
import com.google.android.exoplayer2.util.AbstractC1259br;
import com.google.android.exoplayer2.util.AbstractC1296cr;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1369er;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1508ir;
import com.google.android.exoplayer2.util.AbstractC1793qq;
import com.google.android.exoplayer2.util.AbstractC1829rq;
import com.google.android.exoplayer2.util.AbstractC1866sq;
import com.google.android.exoplayer2.util.AbstractC1901tq;
import com.google.android.exoplayer2.util.AbstractC1937uq;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.C1686nr;
import com.google.android.exoplayer2.util.C2010wq;
import com.google.android.exoplayer2.util.C2084yq;
import com.google.android.exoplayer2.util.EnumC2047xq;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.scwang.smart.refresh.layout.kernel.R$id;
import com.scwang.smart.refresh.layout.kernel.R$string;
import com.scwang.smart.refresh.layout.kernel.R$styleable;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes3.dex */
public class SmartRefreshLayout extends ViewGroup implements AbstractC1974vq, NestedScrollingParent {
    public static AbstractC1259br o0000;
    public static AbstractC1222ar o00000oo;
    public static AbstractC1296cr o0000O00;
    public static ViewGroup.MarginLayoutParams o0000oo = new ViewGroup.MarginLayoutParams(-1, -1);
    public int OooO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooOO0;
    public float OooOO0O;
    public float OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public float OooOOOO;
    public boolean OooOOo;
    public boolean OooOOo0;
    public boolean OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public Scroller OooOoOO;
    public int[] OooOooO;
    public boolean OooOooo;
    public boolean Oooo;
    public boolean Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public boolean Oooo0O0;
    public boolean Oooo0OO;
    public boolean Oooo0o;
    public boolean Oooo0o0;
    public boolean Oooo0oO;
    public boolean Oooo0oo;
    public boolean OoooO;
    public boolean OoooO0;
    public boolean OoooO00;
    public boolean OoooO0O;
    public boolean OoooOO0;
    public boolean OoooOo0;
    public boolean OoooOoO;
    public boolean OoooOoo;
    public AbstractC1404fr Ooooo00;
    public AbstractC1332dr Ooooo0o;
    public AbstractC1369er OooooO0;
    public AbstractC1508ir OooooOO;
    public int OooooOo;
    public boolean Oooooo0;
    public boolean o00000;
    public boolean o00000O;
    public boolean o00000O0;
    public ValueAnimator o00000oO;
    public Runnable o0000Ooo;
    public EnumC2047xq o000OOo;
    public boolean o000oOoO;
    public int o00O0O;
    public C2010wq o00Oo0;
    public int o00Ooo;
    public int o00o0O;
    public float o00oO0O;
    public float o00oO0o;
    public float o00ooo;
    public EnumC2047xq o0O0O00;
    public AbstractC1829rq o0OOO0o;
    public Paint o0Oo0oo;
    public int o0OoOo0;
    public AbstractC1793qq o0ooOOo;
    public AbstractC1793qq o0ooOoO;
    public float oo000o;
    public C2010wq ooOO;
    public int OooO0oo = 300;
    public char OooOOOo = 'n';
    public boolean OoooOOO = false;
    public boolean OoooOOo = false;
    public int[] Oooooo = new int[2];
    public NestedScrollingChildHelper OoooooO = new NestedScrollingChildHelper(this);
    public NestedScrollingParentHelper Ooooooo = new NestedScrollingParentHelper(this);
    public float o0ooOO0 = 0.16666667f;
    public AbstractC1937uq oo0o0Oo = new Oooo000();
    public long o000000 = 0;
    public int o000000O = 0;
    public int o000000o = 0;
    public boolean o00000OO = false;
    public boolean o00000Oo = false;
    public MotionEvent o00000o0 = null;
    public Handler o0OO00O = new Handler(Looper.getMainLooper());
    public VelocityTracker OooOoo0 = VelocityTracker.obtain();
    public Interpolator OooOoo = new animationInterpolatorC1650mr(animationInterpolatorC1650mr.OooO0O0);

    /* loaded from: classes3.dex */
    public class OooO implements ValueAnimator.AnimatorUpdateListener {
        public OooO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.oo0o0Oo.OooO0Oo(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC2047xq.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC2047xq.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC2047xq.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC2047xq.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC2047xq.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[EnumC2047xq.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[EnumC2047xq.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[EnumC2047xq.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[EnumC2047xq.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[EnumC2047xq.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[EnumC2047xq.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                OooO00o[EnumC2047xq.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                OooO00o[EnumC2047xq.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO0Oo;

        public OooO0O0(boolean z) {
            this.OooO0Oo = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.OooO0Oo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0OO extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO0Oo;

        public OooO0OO(boolean z) {
            this.OooO0Oo = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.o000000 = System.currentTimeMillis();
                SmartRefreshLayout.this.OooOoo0(EnumC2047xq.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                AbstractC1404fr frVar = smartRefreshLayout.Ooooo00;
                if (frVar != null) {
                    if (this.OooO0Oo) {
                        frVar.OooO00o(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.OooooO0 == null) {
                    smartRefreshLayout.OooOOo(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (smartRefreshLayout2.o0ooOOo != null) {
                    float f = smartRefreshLayout2.o00ooo;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.o0OoOo0;
                    }
                    int i = (int) f;
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    smartRefreshLayout3.o0ooOOo.OooOOo0(smartRefreshLayout3, smartRefreshLayout3.o0OoOo0, i);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                AbstractC1369er erVar = smartRefreshLayout4.OooooO0;
                if (erVar != null && (smartRefreshLayout4.o0ooOOo instanceof AbstractC1901tq)) {
                    if (this.OooO0Oo) {
                        erVar.OooO00o(smartRefreshLayout4);
                    }
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    float f2 = smartRefreshLayout5.o00ooo;
                    if (f2 < 10.0f) {
                        f2 *= smartRefreshLayout5.o0OoOo0;
                    }
                    int i2 = (int) f2;
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    smartRefreshLayout6.OooooO0.OooO0O0((AbstractC1901tq) smartRefreshLayout6.o0ooOOo, smartRefreshLayout6.o0OoOo0, i2);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0o extends AnimatorListenerAdapter {
        public OooO0o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC2047xq xqVar;
            EnumC2047xq xqVar2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.o00000oO = null;
                if (smartRefreshLayout.OooO0o0 != 0 || (xqVar = smartRefreshLayout.o0O0O00) == (xqVar2 = EnumC2047xq.None) || xqVar.OooO0oo || xqVar.OooO0oO) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    EnumC2047xq xqVar3 = smartRefreshLayout2.o0O0O00;
                    if (xqVar3 != smartRefreshLayout2.o000OOo) {
                        smartRefreshLayout2.setViceState(xqVar3);
                        return;
                    }
                    return;
                }
                smartRefreshLayout.OooOoo0(xqVar2);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooOO0 implements Runnable {
        public OooOO0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            AbstractC1332dr drVar = smartRefreshLayout.Ooooo0o;
            if (drVar != null) {
                drVar.OooO0OO(smartRefreshLayout);
            } else if (smartRefreshLayout.OooooO0 == null) {
                smartRefreshLayout.OooOOO0(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            AbstractC1369er erVar = smartRefreshLayout2.OooooO0;
            if (erVar != null) {
                erVar.OooO0OO(smartRefreshLayout2);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooOO0O implements Runnable {
        public int OooO0Oo = 0;
        public final /* synthetic */ Boolean OooO0o;
        public final /* synthetic */ int OooO0o0;
        public final /* synthetic */ boolean OooO0oO;

        public OooOO0O(int i, Boolean bool, boolean z) {
            this.OooO0o0 = i;
            this.OooO0o = bool;
            this.OooO0oO = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (this.OooO0Oo == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.o0O0O00 == EnumC2047xq.None && smartRefreshLayout.o000OOo == EnumC2047xq.Refreshing) {
                    smartRefreshLayout.o000OOo = EnumC2047xq.None;
                } else {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.o00000oO != null) {
                        EnumC2047xq xqVar = smartRefreshLayout2.o0O0O00;
                        if (xqVar.OooO0Oo && (xqVar.OooO0oO || xqVar == EnumC2047xq.RefreshReleased)) {
                            SmartRefreshLayout.this.o00000oO.setDuration(0L);
                            SmartRefreshLayout.this.o00000oO.cancel();
                            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                            smartRefreshLayout3.o00000oO = null;
                            if (smartRefreshLayout3.oo0o0Oo.OooO0O0(0) == null) {
                                SmartRefreshLayout.this.OooOoo0(EnumC2047xq.None);
                            } else {
                                SmartRefreshLayout.this.OooOoo0(EnumC2047xq.PullDownCanceled);
                            }
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (!(smartRefreshLayout4.o0O0O00 != EnumC2047xq.Refreshing || smartRefreshLayout4.o0ooOOo == null || smartRefreshLayout4.o0OOO0o == null)) {
                        this.OooO0Oo++;
                        smartRefreshLayout4.o0OO00O.postDelayed(this, this.OooO0o0);
                        SmartRefreshLayout.this.OooOoo0(EnumC2047xq.RefreshFinish);
                        if (this.OooO0o == Boolean.FALSE) {
                            SmartRefreshLayout.this.Oooo00O(false);
                        }
                    }
                }
                if (this.OooO0o == Boolean.TRUE) {
                    SmartRefreshLayout.this.Oooo00O(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
            int OooOOO0 = smartRefreshLayout5.o0ooOOo.OooOOO0(smartRefreshLayout5, this.OooO0oO);
            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
            AbstractC1369er erVar = smartRefreshLayout6.OooooO0;
            if (erVar != null) {
                AbstractC1793qq qqVar = smartRefreshLayout6.o0ooOOo;
                if (qqVar instanceof AbstractC1901tq) {
                    erVar.OooO0oO((AbstractC1901tq) qqVar, this.OooO0oO);
                }
            }
            if (OooOOO0 < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.OooOOo0 || smartRefreshLayout7.Oooooo0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.OooOOo0) {
                        float f = smartRefreshLayout8.OooOOO;
                        smartRefreshLayout8.OooOO0o = f;
                        smartRefreshLayout8.OooO0oO = 0;
                        smartRefreshLayout8.OooOOo0 = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout8.OooOOO0, (f + smartRefreshLayout8.OooO0o0) - (smartRefreshLayout8.OooO0Oo * 2), 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout9.OooOOO0, smartRefreshLayout9.OooOOO + smartRefreshLayout9.OooO0o0, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.Oooooo0) {
                        smartRefreshLayout10.OooooOo = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout10.OooOOO0, smartRefreshLayout10.OooOOO, 0));
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        smartRefreshLayout11.Oooooo0 = false;
                        smartRefreshLayout11.OooO0oO = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                int i = smartRefreshLayout12.OooO0o0;
                if (i > 0) {
                    ValueAnimator OooO0oo = smartRefreshLayout12.OooO0oo(0, OooOOO0, smartRefreshLayout12.OooOoo, smartRefreshLayout12.OooO);
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.OoooO0) {
                        animatorUpdateListener = smartRefreshLayout13.o0OOO0o.OooO0oO(smartRefreshLayout13.OooO0o0);
                    }
                    if (OooO0oo != null && animatorUpdateListener != null) {
                        OooO0oo.addUpdateListener(animatorUpdateListener);
                    }
                } else if (i < 0) {
                    smartRefreshLayout12.OooO0oo(0, OooOOO0, smartRefreshLayout12.OooOoo, smartRefreshLayout12.OooO);
                } else {
                    smartRefreshLayout12.oo0o0Oo.OooO0Oo(0, false);
                    SmartRefreshLayout.this.oo0o0Oo.OooO0o(EnumC2047xq.None);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooOOO implements Runnable {
        public final /* synthetic */ float OooO0Oo;
        public final /* synthetic */ boolean OooO0o;
        public final /* synthetic */ int OooO0o0;

        /* loaded from: classes3.dex */
        public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
            public OooO00o() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.o00000oO != null && smartRefreshLayout.o0ooOOo != null) {
                    smartRefreshLayout.oo0o0Oo.OooO0Oo(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
            }
        }

        /* loaded from: classes3.dex */
        public class OooO0O0 extends AnimatorListenerAdapter {
            public OooO0O0() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.o00000oO = null;
                    if (smartRefreshLayout.o0ooOOo != null) {
                        EnumC2047xq xqVar = smartRefreshLayout.o0O0O00;
                        EnumC2047xq xqVar2 = EnumC2047xq.ReleaseToRefresh;
                        if (xqVar != xqVar2) {
                            smartRefreshLayout.oo0o0Oo.OooO0o(xqVar2);
                        }
                        OooOOO oooOOO = OooOOO.this;
                        SmartRefreshLayout.this.setStateRefreshing(!oooOOO.OooO0o);
                        return;
                    }
                    smartRefreshLayout.oo0o0Oo.OooO0o(EnumC2047xq.None);
                }
            }
        }

        public OooOOO(float f, int i, boolean z) {
            this.OooO0Oo = f;
            this.OooO0o0 = i;
            this.OooO0o = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.o000OOo == EnumC2047xq.Refreshing) {
                ValueAnimator valueAnimator = smartRefreshLayout.o00000oO;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0L);
                    SmartRefreshLayout.this.o00000oO.cancel();
                    SmartRefreshLayout.this.o00000oO = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.OooOOO0 = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
                SmartRefreshLayout.this.oo0o0Oo.OooO0o(EnumC2047xq.PullDownToRefresh);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int i = smartRefreshLayout3.o0OoOo0;
                float f = i == 0 ? smartRefreshLayout3.o00oO0o : i;
                float f2 = this.OooO0Oo;
                if (f2 < 10.0f) {
                    f2 *= f;
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.o00000oO = ValueAnimator.ofInt(smartRefreshLayout4.OooO0o0, (int) f2);
                SmartRefreshLayout.this.o00000oO.setDuration(this.OooO0o0);
                SmartRefreshLayout.this.o00000oO.setInterpolator(new animationInterpolatorC1650mr(animationInterpolatorC1650mr.OooO0O0));
                SmartRefreshLayout.this.o00000oO.addUpdateListener(new OooO00o());
                SmartRefreshLayout.this.o00000oO.addListener(new OooO0O0());
                SmartRefreshLayout.this.o00000oO.start();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooOOO0 implements Runnable {
        public int OooO0Oo = 0;
        public final /* synthetic */ boolean OooO0o;
        public final /* synthetic */ int OooO0o0;
        public final /* synthetic */ boolean OooO0oO;

        /* loaded from: classes3.dex */
        public class OooO00o implements Runnable {
            public final /* synthetic */ int OooO0Oo;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$OooOOO0$OooO00o$OooO00o  reason: collision with other inner class name */
            /* loaded from: classes3.dex */
            public class C3041OooO00o extends AnimatorListenerAdapter {
                public C3041OooO00o() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        OooOOO0 oooOOO0 = OooOOO0.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.o00000OO = false;
                        if (oooOOO0.OooO0o) {
                            smartRefreshLayout.Oooo00O(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.o0O0O00 == EnumC2047xq.LoadFinish) {
                            smartRefreshLayout2.OooOoo0(EnumC2047xq.None);
                        }
                    }
                }
            }

            public OooO00o(int i) {
                this.OooO0Oo = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.OoooO00 || this.OooO0Oo >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.o0OOO0o.OooO0oO(smartRefreshLayout.OooO0o0);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C3041OooO00o oooO00o = new C3041OooO00o();
                OooOOO0 oooOOO0 = OooOOO0.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.OooO0o0;
                if (i > 0) {
                    valueAnimator = smartRefreshLayout2.oo0o0Oo.OooO0O0(0);
                } else {
                    if (animatorUpdateListener != null || i == 0) {
                        ValueAnimator valueAnimator2 = SmartRefreshLayout.this.o00000oO;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.o00000oO.cancel();
                            SmartRefreshLayout.this.o00000oO = null;
                        }
                        SmartRefreshLayout.this.oo0o0Oo.OooO0Oo(0, false);
                        SmartRefreshLayout.this.oo0o0Oo.OooO0o(EnumC2047xq.None);
                    } else if (!oooOOO0.OooO0o || !smartRefreshLayout2.Oooo0OO) {
                        valueAnimator = SmartRefreshLayout.this.oo0o0Oo.OooO0O0(0);
                    } else {
                        int i2 = smartRefreshLayout2.o00O0O;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.OooOoo0(EnumC2047xq.None);
                        } else {
                            valueAnimator = smartRefreshLayout2.oo0o0Oo.OooO0O0(-i2);
                        }
                    }
                    valueAnimator = null;
                }
                if (valueAnimator != null) {
                    valueAnimator.addListener(oooO00o);
                } else {
                    oooO00o.onAnimationEnd(null);
                }
            }
        }

        public OooOOO0(int i, boolean z, boolean z2) {
            this.OooO0o0 = i;
            this.OooO0o = z;
            this.OooO0oO = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c4, code lost:
            if (r6.o0OOO0o.OooO0oo() != false) goto L48;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 351
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.OooOOO0.run():void");
        }
    }

    /* loaded from: classes3.dex */
    public class OooOOOO implements Runnable {
        public float OooO;
        public int OooO0o;
        public int OooO0Oo = 0;
        public int OooO0o0 = 10;
        public float OooO0oo = 0.0f;
        public long OooO0oO = AnimationUtils.currentAnimationTimeMillis();

        public OooOOOO(float f, int i) {
            this.OooO = f;
            this.OooO0o = i;
            SmartRefreshLayout.this.o0OO00O.postDelayed(this, this.OooO0o0);
            if (f > 0.0f) {
                SmartRefreshLayout.this.oo0o0Oo.OooO0o(EnumC2047xq.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.oo0o0Oo.OooO0o(EnumC2047xq.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.o0000Ooo == this && !smartRefreshLayout.o0O0O00.OooO) {
                if (Math.abs(smartRefreshLayout.OooO0o0) < Math.abs(this.OooO0o)) {
                    int i = this.OooO0Oo + 1;
                    this.OooO0Oo = i;
                    this.OooO = (float) (this.OooO * Math.pow(0.949999988079071d, i * 2));
                } else if (this.OooO0o != 0) {
                    int i2 = this.OooO0Oo + 1;
                    this.OooO0Oo = i2;
                    this.OooO = (float) (this.OooO * Math.pow(0.44999998807907104d, i2 * 2));
                } else {
                    int i3 = this.OooO0Oo + 1;
                    this.OooO0Oo = i3;
                    this.OooO = (float) (this.OooO * Math.pow(0.8500000238418579d, i3 * 2));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.OooO * ((((float) (currentAnimationTimeMillis - this.OooO0oO)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.OooO0oO = currentAnimationTimeMillis;
                    float f2 = this.OooO0oo + f;
                    this.OooO0oo = f2;
                    SmartRefreshLayout.this.OooOoOO(f2);
                    SmartRefreshLayout.this.o0OO00O.postDelayed(this, this.OooO0o0);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                EnumC2047xq xqVar = smartRefreshLayout2.o000OOo;
                if (!xqVar.OooO0oO || !xqVar.OooO0Oo) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    EnumC2047xq xqVar2 = smartRefreshLayout3.o000OOo;
                    if (xqVar2.OooO0oO && xqVar2.OooO0o0) {
                        smartRefreshLayout3.oo0o0Oo.OooO0o(EnumC2047xq.PullUpCanceled);
                    }
                } else {
                    smartRefreshLayout2.oo0o0Oo.OooO0o(EnumC2047xq.PullDownCanceled);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.o0000Ooo = null;
                if (Math.abs(smartRefreshLayout4.OooO0o0) >= Math.abs(this.OooO0o)) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    smartRefreshLayout5.OooO0oo(this.OooO0o, 0, smartRefreshLayout5.OooOoo, Math.min(Math.max((int) animationInterpolatorC1650mr.OooO(Math.abs(SmartRefreshLayout.this.OooO0o0 - this.OooO0o)), 30), 100) * 10);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class OooOo00 implements Runnable {
        public int OooO0Oo;
        public float OooO0o;
        public int OooO0o0 = 10;
        public float OooO0oO = 0.98f;
        public long OooO0oo = 0;
        public long OooO = AnimationUtils.currentAnimationTimeMillis();

        public OooOo00(float f) {
            this.OooO0o = f;
            this.OooO0Oo = SmartRefreshLayout.this.OooO0o0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
            if (r0.OooO0o0 >= (-r0.o00O0O)) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
            if (r0.OooO0o0 > r0.o0OoOo0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00aa, code lost:
            if (r4 < (-r0.o00O0O)) goto L48;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable OooO00o() {
            /*
                Method dump skipped, instructions count: 194
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.OooOo00.OooO00o():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.o0000Ooo == this && !smartRefreshLayout.o0O0O00.OooO) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float pow = (float) (this.OooO0o * Math.pow(this.OooO0oO, ((float) (currentAnimationTimeMillis - this.OooO0oo)) / (1000.0f / this.OooO0o0)));
                this.OooO0o = pow;
                float f = pow * ((((float) (currentAnimationTimeMillis - this.OooO)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.OooO = currentAnimationTimeMillis;
                    int i = (int) (this.OooO0Oo + f);
                    this.OooO0Oo = i;
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.OooO0o0 * i > 0) {
                        smartRefreshLayout2.oo0o0Oo.OooO0Oo(i, true);
                        SmartRefreshLayout.this.o0OO00O.postDelayed(this, this.OooO0o0);
                        return;
                    }
                    smartRefreshLayout2.o0000Ooo = null;
                    smartRefreshLayout2.oo0o0Oo.OooO0Oo(0, true);
                    animationInterpolatorC1650mr.OooO0Oo(SmartRefreshLayout.this.o0OOO0o.OooOO0(), (int) (-this.OooO0o));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.o00000OO && f > 0.0f) {
                        smartRefreshLayout3.o00000OO = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.o0000Ooo = null;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class Oooo000 implements AbstractC1937uq {
        public Oooo000() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1937uq
        public AbstractC1937uq OooO00o() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.o0O0O00 == EnumC2047xq.TwoLevel) {
                smartRefreshLayout.oo0o0Oo.OooO0o(EnumC2047xq.TwoLevelFinish);
                if (SmartRefreshLayout.this.OooO0o0 == 0) {
                    OooO0Oo(0, false);
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.None);
                } else {
                    OooO0O0(0).setDuration(SmartRefreshLayout.this.OooO0oo);
                }
            }
            return this;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1937uq
        public ValueAnimator OooO0O0(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.OooO0oo(i, 0, smartRefreshLayout.OooOoo, smartRefreshLayout.OooO);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1937uq
        @NonNull
        public AbstractC1974vq OooO0OO() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00ce  */
        @Override // com.google.android.exoplayer2.util.AbstractC1937uq
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.util.AbstractC1937uq OooO0Oo(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 957
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.Oooo000.OooO0Oo(int, boolean):com.google.android.exoplayer2.util.uq");
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1937uq
        public AbstractC1937uq OooO0o(@NonNull EnumC2047xq xqVar) {
            switch (OooO00o.OooO00o[xqVar.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    EnumC2047xq xqVar2 = smartRefreshLayout.o0O0O00;
                    EnumC2047xq xqVar3 = EnumC2047xq.None;
                    if (xqVar2 != xqVar3 && smartRefreshLayout.OooO0o0 == 0) {
                        smartRefreshLayout.OooOoo0(xqVar3);
                        return null;
                    } else if (SmartRefreshLayout.this.OooO0o0 == 0) {
                        return null;
                    } else {
                        OooO0O0(0);
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.o0O0O00.OooO0oo || !smartRefreshLayout2.OooOo0o(smartRefreshLayout2.OooOooo)) {
                        SmartRefreshLayout.this.setViceState(EnumC2047xq.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.OooOo0o(smartRefreshLayout3.Oooo000)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        EnumC2047xq xqVar4 = smartRefreshLayout4.o0O0O00;
                        if (!xqVar4.OooO0oo && !xqVar4.OooO && (!smartRefreshLayout4.OoooOOO || !smartRefreshLayout4.Oooo0OO || !smartRefreshLayout4.OoooOOo)) {
                            SmartRefreshLayout.this.OooOoo0(EnumC2047xq.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC2047xq.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.o0O0O00.OooO0oo || !smartRefreshLayout5.OooOo0o(smartRefreshLayout5.OooOooo)) {
                        SmartRefreshLayout.this.setViceState(EnumC2047xq.PullDownCanceled);
                        return null;
                    }
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.PullDownCanceled);
                    OooO0o(EnumC2047xq.None);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.OooOo0o(smartRefreshLayout6.Oooo000)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.o0O0O00.OooO0oo && (!smartRefreshLayout7.OoooOOO || !smartRefreshLayout7.Oooo0OO || !smartRefreshLayout7.OoooOOo)) {
                            SmartRefreshLayout.this.OooOoo0(EnumC2047xq.PullUpCanceled);
                            OooO0o(EnumC2047xq.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC2047xq.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.o0O0O00.OooO0oo || !smartRefreshLayout8.OooOo0o(smartRefreshLayout8.OooOooo)) {
                        SmartRefreshLayout.this.setViceState(EnumC2047xq.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.OooOo0o(smartRefreshLayout9.Oooo000)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        EnumC2047xq xqVar5 = smartRefreshLayout10.o0O0O00;
                        if (!xqVar5.OooO0oo && !xqVar5.OooO && (!smartRefreshLayout10.OoooOOO || !smartRefreshLayout10.Oooo0OO || !smartRefreshLayout10.OoooOOo)) {
                            SmartRefreshLayout.this.OooOoo0(EnumC2047xq.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC2047xq.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.o0O0O00.OooO0oo || !smartRefreshLayout11.OooOo0o(smartRefreshLayout11.OooOooo)) {
                        SmartRefreshLayout.this.setViceState(EnumC2047xq.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (smartRefreshLayout12.o0O0O00.OooO0oo || !smartRefreshLayout12.OooOo0o(smartRefreshLayout12.OooOooo)) {
                        SmartRefreshLayout.this.setViceState(EnumC2047xq.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (smartRefreshLayout13.o0O0O00.OooO0oo || !smartRefreshLayout13.OooOo0o(smartRefreshLayout13.Oooo000)) {
                        SmartRefreshLayout.this.setViceState(EnumC2047xq.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.OooOoo0(EnumC2047xq.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.OooOoo0(xqVar);
                    return null;
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1937uq
        public AbstractC1937uq OooO0o0(@NonNull AbstractC1793qq qqVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.o0Oo0oo == null && i != 0) {
                smartRefreshLayout.o0Oo0oo = new Paint();
            }
            if (qqVar.equals(SmartRefreshLayout.this.o0ooOOo)) {
                SmartRefreshLayout.this.o000000O = i;
            } else if (qqVar.equals(SmartRefreshLayout.this.o0ooOoO)) {
                SmartRefreshLayout.this.o000000o = i;
            }
            return this;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooO = 300;
        this.OooOOOO = 0.5f;
        this.OooOo00 = -1;
        this.OooOo0 = -1;
        this.OooOo0O = -1;
        this.OooOo0o = -1;
        this.OooOooo = true;
        this.Oooo000 = false;
        this.Oooo00O = true;
        this.Oooo00o = true;
        this.Oooo0 = true;
        this.Oooo0O0 = true;
        this.Oooo0OO = false;
        this.Oooo0o0 = true;
        this.Oooo0o = true;
        this.Oooo0oO = false;
        this.Oooo0oo = true;
        this.Oooo = false;
        this.OoooO00 = true;
        this.OoooO0 = true;
        this.OoooO0O = true;
        this.OoooO = true;
        this.OoooOO0 = false;
        this.o000oOoO = false;
        this.OoooOo0 = false;
        this.OoooOoO = false;
        this.OoooOoo = false;
        C2010wq wqVar = C2010wq.OooO0OO;
        this.ooOO = wqVar;
        this.o00Oo0 = wqVar;
        this.o00ooo = 2.5f;
        this.oo000o = 2.5f;
        this.o00oO0o = 1.0f;
        this.o00oO0O = 1.0f;
        EnumC2047xq xqVar = EnumC2047xq.None;
        this.o0O0O00 = xqVar;
        this.o000OOo = xqVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.OooOoOO = new Scroller(context);
        this.OooOO0 = context.getResources().getDisplayMetrics().heightPixels;
        this.OooO0Oo = viewConfiguration.getScaledTouchSlop();
        this.OooOo = viewConfiguration.getScaledMinimumFlingVelocity();
        this.OooOoO0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.o00O0O = animationInterpolatorC1650mr.OooO0OO(60.0f);
        this.o0OoOo0 = animationInterpolatorC1650mr.OooO0OO(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        AbstractC1296cr crVar = o0000O00;
        if (crVar != null) {
            crVar.OooO00o(context, this);
        }
        this.OooOOOO = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.OooOOOO);
        this.o00ooo = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.o00ooo);
        this.oo000o = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.oo000o);
        this.o00oO0o = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.o00oO0o);
        this.o00oO0O = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.o00oO0O);
        this.OooOooo = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.OooOooo);
        this.OooO = obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.OooO);
        this.Oooo000 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMore, this.Oooo000);
        this.o0OoOo0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderHeight, this.o0OoOo0);
        this.o00O0O = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterHeight, this.o00O0O);
        this.o00Ooo = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.o00Ooo);
        this.o00o0O = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.o00o0O);
        this.OoooOO0 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.OoooOO0);
        this.o000oOoO = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.o000oOoO);
        this.Oooo0 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.Oooo0);
        this.Oooo0O0 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.Oooo0O0);
        this.Oooo0o0 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.Oooo0o0);
        this.Oooo0oo = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.Oooo0oo);
        this.Oooo0o = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.Oooo0o);
        this.Oooo = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.Oooo);
        this.OoooO00 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.OoooO00);
        this.OoooO0 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.OoooO0);
        this.OoooO0O = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.OoooO0O);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.Oooo0OO);
        this.Oooo0OO = z;
        this.Oooo0OO = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z);
        this.Oooo00O = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.Oooo00O);
        this.Oooo00o = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.Oooo00o);
        this.Oooo0oO = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.Oooo0oO);
        this.OooOo00 = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.OooOo00);
        this.OooOo0 = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.OooOo0);
        this.OooOo0O = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.OooOo0O);
        this.OooOo0o = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.OooOo0o);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.OoooO);
        this.OoooO = z2;
        this.OoooooO.setNestedScrollingEnabled(z2);
        this.OoooOo0 = this.OoooOo0 || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.OoooOoO = this.OoooOoO || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.OoooOoo = this.OoooOoo || obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.ooOO = obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlHeaderHeight) ? C2010wq.OooO : this.ooOO;
        this.o00Oo0 = obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlFooterHeight) ? C2010wq.OooO : this.o00Oo0;
        int color = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.OooOooO = new int[]{color2, color};
            } else {
                this.OooOooO = new int[]{color2};
            }
        } else if (color != 0) {
            this.OooOooO = new int[]{0, color};
        }
        if (this.Oooo && !this.OoooOo0 && !this.Oooo000) {
            this.Oooo000 = true;
        }
        obtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(@NonNull AbstractC1222ar arVar) {
        o00000oo = arVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull AbstractC1259br brVar) {
        o0000 = brVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull AbstractC1296cr crVar) {
        o0000O00 = crVar;
    }

    public void OooO(float f) {
        EnumC2047xq xqVar;
        if (this.o00000oO != null) {
            return;
        }
        if (f > 0.0f && ((xqVar = this.o0O0O00) == EnumC2047xq.Refreshing || xqVar == EnumC2047xq.TwoLevel)) {
            this.o0000Ooo = new OooOOOO(f, this.o0OoOo0);
        } else if (f < 0.0f && (this.o0O0O00 == EnumC2047xq.Loading || ((this.Oooo0OO && this.OoooOOO && this.OoooOOo && OooOo0o(this.Oooo000)) || (this.Oooo0oo && !this.OoooOOO && OooOo0o(this.Oooo000) && this.o0O0O00 != EnumC2047xq.Refreshing)))) {
            this.o0000Ooo = new OooOOOO(f, -this.o00O0O);
        } else if (this.OooO0o0 == 0 && this.Oooo0o) {
            this.o0000Ooo = new OooOOOO(f, 0);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1974vq
    public AbstractC1974vq OooO00o(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    public ValueAnimator OooO0oo(int i, int i2, Interpolator interpolator, int i3) {
        if (this.OooO0o0 == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.o00000oO;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.o00000oO.cancel();
            this.o00000oO = null;
        }
        this.o0000Ooo = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.OooO0o0, i);
        this.o00000oO = ofInt;
        ofInt.setDuration(i3);
        this.o00000oO.setInterpolator(interpolator);
        this.o00000oO.addListener(new OooO0o());
        this.o00000oO.addUpdateListener(new OooO());
        this.o00000oO.setStartDelay(i2);
        this.o00000oO.start();
        return this.o00000oO;
    }

    public boolean OooOO0() {
        return OooOO0O(this.o00000O ? 0 : 400, this.OooO, (this.o00ooo + this.o00oO0o) / 2.0f, false);
    }

    public boolean OooOO0O(int i, int i2, float f, boolean z) {
        if (this.o0O0O00 != EnumC2047xq.None || !OooOo0o(this.OooOooo)) {
            return false;
        }
        OooOOO oooOOO = new OooOOO(f, i2, z);
        setViceState(EnumC2047xq.Refreshing);
        if (i > 0) {
            this.o0OO00O.postDelayed(oooOOO, i);
            return true;
        }
        oooOOO.run();
        return true;
    }

    public AbstractC1974vq OooOO0o() {
        OooOOOO(true);
        return this;
    }

    public AbstractC1974vq OooOOO(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        OooOOO0 oooOOO0 = new OooOOO0(i2, z2, z);
        if (i3 > 0) {
            this.o0OO00O.postDelayed(oooOOO0, i3);
        } else {
            oooOOO0.run();
        }
        return this;
    }

    public AbstractC1974vq OooOOO0(int i) {
        OooOOO(i, true, false);
        return this;
    }

    public AbstractC1974vq OooOOOO(boolean z) {
        OooOOO(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.o000000))), 300) << 16 : 0, z, false);
        return this;
    }

    public AbstractC1974vq OooOOOo() {
        OooOOO(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.o000000))), 300) << 16, true, true);
        return this;
    }

    public AbstractC1974vq OooOOo(int i) {
        OooOOoo(i, true, Boolean.FALSE);
        return this;
    }

    public AbstractC1974vq OooOOo0() {
        OooOo00(true);
        return this;
    }

    public AbstractC1974vq OooOOoo(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        OooOO0O oooOO0O = new OooOO0O(i2, bool, z);
        if (i3 > 0) {
            this.o0OO00O.postDelayed(oooOO0O, i3);
        } else {
            oooOO0O.run();
        }
        return this;
    }

    public boolean OooOo(boolean z, @Nullable AbstractC1793qq qqVar) {
        return z || this.Oooo || qqVar == null || qqVar.getSpinnerStyle() == C2084yq.OooO0o;
    }

    public AbstractC1974vq OooOo0() {
        OooOOoo(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.o000000))), 300) << 16, true, Boolean.TRUE);
        return this;
    }

    public AbstractC1974vq OooOo00(boolean z) {
        if (z) {
            OooOOoo(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.o000000))), 300) << 16, true, Boolean.FALSE);
            return this;
        }
        OooOOoo(0, false, null);
        return this;
    }

    public boolean OooOo0O(int i) {
        if (i == 0) {
            if (this.o00000oO != null) {
                EnumC2047xq xqVar = this.o0O0O00;
                if (xqVar.OooO || xqVar == EnumC2047xq.TwoLevelReleased || xqVar == EnumC2047xq.RefreshReleased || xqVar == EnumC2047xq.LoadReleased) {
                    return true;
                }
                if (xqVar == EnumC2047xq.PullDownCanceled) {
                    this.oo0o0Oo.OooO0o(EnumC2047xq.PullDownToRefresh);
                } else if (xqVar == EnumC2047xq.PullUpCanceled) {
                    this.oo0o0Oo.OooO0o(EnumC2047xq.PullUpToLoad);
                }
                this.o00000oO.setDuration(0L);
                this.o00000oO.cancel();
                this.o00000oO = null;
            }
            this.o0000Ooo = null;
        }
        return this.o00000oO != null;
    }

    public boolean OooOo0o(boolean z) {
        return z && !this.Oooo;
    }

    public boolean OooOoO() {
        return this.o0O0O00 == EnumC2047xq.Refreshing;
    }

    public boolean OooOoO0() {
        return this.o0O0O00 == EnumC2047xq.Loading;
    }

    public void OooOoOO(float f) {
        EnumC2047xq xqVar;
        float f2 = (!this.Oooooo0 || this.OoooO0O || f >= 0.0f || this.o0OOO0o.OooO0oo()) ? f : 0.0f;
        if (f2 > this.OooOO0 * 5 && getTag() == null && getTag(R$id.srl_tag) == null) {
            float f3 = this.OooOOO;
            int i = this.OooOO0;
            if (f3 < i / 6.0f && this.OooOOO0 < i / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R$id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        if (this.o0O0O00 == EnumC2047xq.TwoLevel && f2 > 0.0f) {
            this.oo0o0Oo.OooO0Oo(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.o0O0O00 == EnumC2047xq.Refreshing && f2 >= 0.0f) {
            int i2 = this.o0OoOo0;
            if (f2 < i2) {
                this.oo0o0Oo.OooO0Oo((int) f2, true);
            } else {
                float f4 = this.o00ooo;
                if (f4 < 10.0f) {
                    f4 *= i2;
                }
                double d = f4 - this.o0OoOo0;
                int max = Math.max((this.OooOO0 * 4) / 3, getHeight());
                int i3 = this.o0OoOo0;
                double d2 = max - i3;
                double max2 = Math.max(0.0f, (f2 - i3) * this.OooOOOO);
                double d3 = -max2;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.oo0o0Oo.OooO0Oo(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), max2)) + this.o0OoOo0, true);
            }
        } else if (f2 < 0.0f && (this.o0O0O00 == EnumC2047xq.Loading || ((this.Oooo0OO && this.OoooOOO && this.OoooOOo && OooOo0o(this.Oooo000)) || (this.Oooo0oo && !this.OoooOOO && OooOo0o(this.Oooo000))))) {
            int i4 = this.o00O0O;
            if (f2 > (-i4)) {
                this.oo0o0Oo.OooO0Oo((int) f2, true);
            } else {
                float f5 = this.oo000o;
                if (f5 < 10.0f) {
                    f5 *= i4;
                }
                double d4 = f5 - this.o00O0O;
                int max3 = Math.max((this.OooOO0 * 4) / 3, getHeight());
                int i5 = this.o00O0O;
                double d5 = max3 - i5;
                double d6 = -Math.min(0.0f, (i5 + f2) * this.OooOOOO);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.oo0o0Oo.OooO0Oo(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.o00O0O, true);
            }
        } else if (f2 >= 0.0f) {
            float f6 = this.o00ooo;
            double d8 = f6 < 10.0f ? this.o0OoOo0 * f6 : f6;
            double max4 = Math.max(this.OooOO0 / 2, getHeight());
            double max5 = Math.max(0.0f, this.OooOOOO * f2);
            double d9 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.oo0o0Oo.OooO0Oo((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / max4)), max5), true);
        } else {
            float f7 = this.oo000o;
            double d10 = f7 < 10.0f ? this.o00O0O * f7 : f7;
            double max6 = Math.max(this.OooOO0 / 2, getHeight());
            double d11 = -Math.min(0.0f, this.OooOOOO * f2);
            this.oo0o0Oo.OooO0Oo((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, (-d11) / (max6 == 0.0d ? 1.0d : max6))), d11)), true);
        }
        if (this.Oooo0oo && !this.OoooOOO && OooOo0o(this.Oooo000) && f2 < 0.0f && (xqVar = this.o0O0O00) != EnumC2047xq.Refreshing && xqVar != EnumC2047xq.Loading && xqVar != EnumC2047xq.LoadFinish) {
            if (this.o000oOoO) {
                this.o0000Ooo = null;
                this.oo0o0Oo.OooO0O0(-this.o00O0O);
            }
            setStateDirectLoading(false);
            this.o0OO00O.postDelayed(new OooOO0(), this.OooO);
        }
    }

    public void OooOoo() {
        EnumC2047xq xqVar = this.o0O0O00;
        if (xqVar == EnumC2047xq.TwoLevel) {
            if (this.OooOoO > -1000 && this.OooO0o0 > getHeight() / 2) {
                ValueAnimator OooO0O02 = this.oo0o0Oo.OooO0O0(getHeight());
                if (OooO0O02 != null) {
                    OooO0O02.setDuration(this.OooO0oo);
                }
            } else if (this.OooOOo0) {
                this.oo0o0Oo.OooO00o();
            }
        } else if (xqVar == EnumC2047xq.Loading || (this.Oooo0OO && this.OoooOOO && this.OoooOOo && this.OooO0o0 < 0 && OooOo0o(this.Oooo000))) {
            int i = this.OooO0o0;
            int i2 = this.o00O0O;
            if (i < (-i2)) {
                this.oo0o0Oo.OooO0O0(-i2);
            } else if (i > 0) {
                this.oo0o0Oo.OooO0O0(0);
            }
        } else {
            EnumC2047xq xqVar2 = this.o0O0O00;
            if (xqVar2 == EnumC2047xq.Refreshing) {
                int i3 = this.OooO0o0;
                int i4 = this.o0OoOo0;
                if (i3 > i4) {
                    this.oo0o0Oo.OooO0O0(i4);
                } else if (i3 < 0) {
                    this.oo0o0Oo.OooO0O0(0);
                }
            } else if (xqVar2 == EnumC2047xq.PullDownToRefresh) {
                this.oo0o0Oo.OooO0o(EnumC2047xq.PullDownCanceled);
            } else if (xqVar2 == EnumC2047xq.PullUpToLoad) {
                this.oo0o0Oo.OooO0o(EnumC2047xq.PullUpCanceled);
            } else if (xqVar2 == EnumC2047xq.ReleaseToRefresh) {
                this.oo0o0Oo.OooO0o(EnumC2047xq.Refreshing);
            } else if (xqVar2 == EnumC2047xq.ReleaseToLoad) {
                this.oo0o0Oo.OooO0o(EnumC2047xq.Loading);
            } else if (xqVar2 == EnumC2047xq.ReleaseToTwoLevel) {
                this.oo0o0Oo.OooO0o(EnumC2047xq.TwoLevelReleased);
            } else if (xqVar2 == EnumC2047xq.RefreshReleased) {
                if (this.o00000oO == null) {
                    this.oo0o0Oo.OooO0O0(this.o0OoOo0);
                }
            } else if (xqVar2 == EnumC2047xq.LoadReleased) {
                if (this.o00000oO == null) {
                    this.oo0o0Oo.OooO0O0(-this.o00O0O);
                }
            } else if (xqVar2 != EnumC2047xq.LoadFinish && this.OooO0o0 != 0) {
                this.oo0o0Oo.OooO0O0(0);
            }
        }
    }

    public void OooOoo0(EnumC2047xq xqVar) {
        EnumC2047xq xqVar2 = this.o0O0O00;
        if (xqVar2 != xqVar) {
            this.o0O0O00 = xqVar;
            this.o000OOo = xqVar;
            AbstractC1793qq qqVar = this.o0ooOOo;
            AbstractC1793qq qqVar2 = this.o0ooOoO;
            AbstractC1369er erVar = this.OooooO0;
            if (qqVar != null) {
                qqVar.OooOOOo(this, xqVar2, xqVar);
            }
            if (qqVar2 != null) {
                qqVar2.OooOOOo(this, xqVar2, xqVar);
            }
            if (erVar != null) {
                erVar.OooOOOo(this, xqVar2, xqVar);
            }
            if (xqVar == EnumC2047xq.LoadFinish) {
                this.o00000OO = false;
            }
        } else if (this.o000OOo != xqVar2) {
            this.o000OOo = xqVar2;
        }
    }

    public AbstractC1974vq OooOooO(boolean z) {
        this.OoooOo0 = true;
        this.Oooo000 = z;
        return this;
    }

    public AbstractC1974vq OooOooo(boolean z) {
        this.OooOooo = z;
        return this;
    }

    public AbstractC1974vq Oooo0(AbstractC1404fr frVar) {
        this.Ooooo00 = frVar;
        return this;
    }

    public AbstractC1974vq Oooo000(boolean z) {
        this.OoooO0 = z;
        return this;
    }

    public AbstractC1974vq Oooo00O(boolean z) {
        if (this.o0O0O00 == EnumC2047xq.Refreshing && z) {
            OooOo0();
        } else if (this.o0O0O00 == EnumC2047xq.Loading && z) {
            OooOOOo();
        } else if (this.OoooOOO != z) {
            this.OoooOOO = z;
            AbstractC1793qq qqVar = this.o0ooOoO;
            if (qqVar instanceof AbstractC1866sq) {
                if (((AbstractC1866sq) qqVar).OooO0OO(z)) {
                    this.OoooOOo = true;
                    if (this.OoooOOO && this.Oooo0OO && this.OooO0o0 > 0 && this.o0ooOoO.getSpinnerStyle() == C2084yq.OooO0Oo && OooOo0o(this.Oooo000) && OooOo(this.OooOooo, this.o0ooOOo)) {
                        this.o0ooOoO.getView().setTranslationY(this.OooO0o0);
                    }
                } else {
                    this.OoooOOo = false;
                    new RuntimeException("Footer:" + this.o0ooOoO + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public AbstractC1974vq Oooo00o(AbstractC1332dr drVar) {
        this.Ooooo0o = drVar;
        this.Oooo000 = this.Oooo000 || (!this.OoooOo0 && drVar != null);
        return this;
    }

    public AbstractC1974vq Oooo0O0(AbstractC1439gr grVar) {
        this.Ooooo00 = grVar;
        this.Ooooo0o = grVar;
        this.Oooo000 = this.Oooo000 || (!this.OoooOo0 && grVar != null);
        return this;
    }

    public AbstractC1974vq Oooo0OO(@NonNull AbstractC1866sq sqVar) {
        Oooo0o0(sqVar, 0, 0);
        return this;
    }

    public AbstractC1974vq Oooo0o(@NonNull AbstractC1901tq tqVar) {
        Oooo0oO(tqVar, 0, 0);
        return this;
    }

    public AbstractC1974vq Oooo0o0(@NonNull AbstractC1866sq sqVar, int i, int i2) {
        AbstractC1793qq qqVar;
        AbstractC1793qq qqVar2 = this.o0ooOoO;
        if (qqVar2 != null) {
            super.removeView(qqVar2.getView());
        }
        this.o0ooOoO = sqVar;
        this.o00000OO = false;
        this.o000000o = 0;
        this.OoooOOo = false;
        this.o00000O0 = false;
        this.o00Oo0 = C2010wq.OooO0OO;
        this.Oooo000 = !this.OoooOo0 || this.Oooo000;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        OooOo oooOo = new OooOo(i, i2);
        ViewGroup.LayoutParams layoutParams = sqVar.getView().getLayoutParams();
        if (layoutParams instanceof OooOo) {
            oooOo = (OooOo) layoutParams;
        }
        if (this.o0ooOoO.getSpinnerStyle().OooO0O0) {
            super.addView(this.o0ooOoO.getView(), getChildCount(), oooOo);
        } else {
            super.addView(this.o0ooOoO.getView(), 0, oooOo);
        }
        int[] iArr = this.OooOooO;
        if (!(iArr == null || (qqVar = this.o0ooOoO) == null)) {
            qqVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public AbstractC1974vq Oooo0oO(@NonNull AbstractC1901tq tqVar, int i, int i2) {
        AbstractC1793qq qqVar;
        AbstractC1793qq qqVar2 = this.o0ooOOo;
        if (qqVar2 != null) {
            super.removeView(qqVar2.getView());
        }
        this.o0ooOOo = tqVar;
        this.o000000O = 0;
        this.o00000 = false;
        this.ooOO = C2010wq.OooO0OO;
        if (i == 0) {
            i = -1;
        }
        if (i2 == 0) {
            i2 = -2;
        }
        OooOo oooOo = new OooOo(i, i2);
        ViewGroup.LayoutParams layoutParams = tqVar.getView().getLayoutParams();
        if (layoutParams instanceof OooOo) {
            oooOo = (OooOo) layoutParams;
        }
        if (this.o0ooOOo.getSpinnerStyle().OooO0O0) {
            super.addView(this.o0ooOOo.getView(), getChildCount(), oooOo);
        } else {
            super.addView(this.o0ooOOo.getView(), 0, oooOo);
        }
        int[] iArr = this.OooOooO;
        if (!(iArr == null || (qqVar = this.o0ooOOo) == null)) {
            qqVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public boolean Oooo0oo(float f) {
        if (f == 0.0f) {
            f = this.OooOoO;
        }
        if (Math.abs(f) > this.OooOo) {
            int i = this.OooO0o0;
            if (i * f < 0.0f) {
                EnumC2047xq xqVar = this.o0O0O00;
                if (xqVar == EnumC2047xq.Refreshing || xqVar == EnumC2047xq.Loading || (i < 0 && this.OoooOOO)) {
                    this.o0000Ooo = new OooOo00(f).OooO00o();
                    return true;
                } else if (this.o0O0O00.OooOO0) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.Oooo0o && (this.Oooo000 || this.Oooo0oO)) || ((this.o0O0O00 == EnumC2047xq.Loading && this.OooO0o0 >= 0) || (this.Oooo0oo && OooOo0o(this.Oooo000))))) || (f > 0.0f && ((this.Oooo0o && this.OooOooo) || this.Oooo0oO || (this.o0O0O00 == EnumC2047xq.Refreshing && this.OooO0o0 <= 0)))) {
                this.o00000Oo = false;
                this.OooOoOO.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.OooOoOO.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.OooOoOO.getCurrY();
        if (this.OooOoOO.computeScrollOffset()) {
            int finalY = this.OooOoOO.getFinalY();
            if ((finalY >= 0 || ((!this.OooOooo && !this.Oooo0oO) || !this.o0OOO0o.OooO0O0())) && (finalY <= 0 || ((!this.Oooo000 && !this.Oooo0oO) || !this.o0OOO0o.OooO0oo()))) {
                this.o00000Oo = true;
                invalidate();
                return;
            }
            if (this.o00000Oo) {
                OooO(finalY > 0 ? -this.OooOoOO.getCurrVelocity() : this.OooOoOO.getCurrVelocity());
            }
            this.OooOoOO.forceFinished(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c6, code lost:
        if (r2.OooO == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cc, code lost:
        if (r22.o0O0O00.OooO0Oo == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00da, code lost:
        if (r2.OooO == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
        if (r22.o0O0O00.OooO0o0 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x010e, code lost:
        if (r6 != 3) goto L226;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        AbstractC1829rq rqVar = this.o0OOO0o;
        View view2 = rqVar != null ? rqVar.getView() : null;
        AbstractC1793qq qqVar = this.o0ooOOo;
        if (qqVar != null && qqVar.getView() == view) {
            if (!OooOo0o(this.OooOooo) || (!this.Oooo0o0 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.OooO0o0, view.getTop());
                int i = this.o000000O;
                if (!(i == 0 || (paint2 = this.o0Oo0oo) == null)) {
                    paint2.setColor(i);
                    if (this.o0ooOOo.getSpinnerStyle().OooO0OO) {
                        max = view.getBottom();
                    } else if (this.o0ooOOo.getSpinnerStyle() == C2084yq.OooO0Oo) {
                        max = view.getBottom() + this.OooO0o0;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.o0Oo0oo);
                }
                if ((this.Oooo00O && this.o0ooOOo.getSpinnerStyle() == C2084yq.OooO0o) || this.o0ooOOo.getSpinnerStyle().OooO0OO) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        AbstractC1793qq qqVar2 = this.o0ooOoO;
        if (qqVar2 != null && qqVar2.getView() == view) {
            if (!OooOo0o(this.Oooo000) || (!this.Oooo0o0 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.OooO0o0, view.getBottom());
                int i2 = this.o000000o;
                if (!(i2 == 0 || (paint = this.o0Oo0oo) == null)) {
                    paint.setColor(i2);
                    if (this.o0ooOoO.getSpinnerStyle().OooO0OO) {
                        min = view.getTop();
                    } else if (this.o0ooOoO.getSpinnerStyle() == C2084yq.OooO0Oo) {
                        min = view.getTop() + this.OooO0o0;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.o0Oo0oo);
                }
                if ((this.Oooo00o && this.o0ooOoO.getSpinnerStyle() == C2084yq.OooO0o) || this.o0ooOoO.getSpinnerStyle().OooO0OO) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new OooOo(getContext(), attributeSet);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1974vq
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.Ooooooo.getNestedScrollAxes();
    }

    @Nullable
    public AbstractC1866sq getRefreshFooter() {
        AbstractC1793qq qqVar = this.o0ooOoO;
        if (qqVar instanceof AbstractC1866sq) {
            return (AbstractC1866sq) qqVar;
        }
        return null;
    }

    @Nullable
    public AbstractC1901tq getRefreshHeader() {
        AbstractC1793qq qqVar = this.o0ooOOo;
        if (qqVar instanceof AbstractC1901tq) {
            return (AbstractC1901tq) qqVar;
        }
        return null;
    }

    @NonNull
    public EnumC2047xq getState() {
        return this.o0O0O00;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.OoooO && (this.Oooo0oO || this.OooOooo || this.Oooo000);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AbstractC1793qq qqVar;
        AbstractC1259br brVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.o00000O = true;
        if (!isInEditMode()) {
            if (this.o0ooOOo == null && (brVar = o0000) != null) {
                AbstractC1901tq OooO00o2 = brVar.OooO00o(getContext(), this);
                if (OooO00o2 != null) {
                    Oooo0o(OooO00o2);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.o0ooOoO == null) {
                AbstractC1222ar arVar = o00000oo;
                if (arVar != null) {
                    AbstractC1866sq OooO00o3 = arVar.OooO00o(getContext(), this);
                    if (OooO00o3 != null) {
                        Oooo0OO(OooO00o3);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                if (!this.Oooo000 && this.OoooOo0) {
                    z = false;
                }
                this.Oooo000 = z;
            }
            if (this.o0OOO0o == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    AbstractC1793qq qqVar2 = this.o0ooOOo;
                    if ((qqVar2 == null || childAt != qqVar2.getView()) && ((qqVar = this.o0ooOoO) == null || childAt != qqVar.getView())) {
                        this.o0OOO0o = new C1686nr(childAt);
                    }
                }
            }
            if (this.o0OOO0o == null) {
                int OooO0OO2 = animationInterpolatorC1650mr.OooO0OO(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new OooOo(-1, -1));
                C1686nr nrVar = new C1686nr(textView);
                this.o0OOO0o = nrVar;
                nrVar.getView().setPadding(OooO0OO2, OooO0OO2, OooO0OO2, OooO0OO2);
            }
            View findViewById = findViewById(this.OooOo00);
            View findViewById2 = findViewById(this.OooOo0);
            this.o0OOO0o.OooO00o(this.OooooOO);
            this.o0OOO0o.OooO0o(this.OoooO0O);
            this.o0OOO0o.OooO0Oo(this.oo0o0Oo, findViewById, findViewById2);
            if (this.OooO0o0 != 0) {
                OooOoo0(EnumC2047xq.None);
                AbstractC1829rq rqVar = this.o0OOO0o;
                this.OooO0o0 = 0;
                rqVar.OooO0o0(0, this.OooOo0O, this.OooOo0o);
            }
        }
        int[] iArr = this.OooOooO;
        if (iArr != null) {
            AbstractC1793qq qqVar3 = this.o0ooOOo;
            if (qqVar3 != null) {
                qqVar3.setPrimaryColors(iArr);
            }
            AbstractC1793qq qqVar4 = this.o0ooOoO;
            if (qqVar4 != null) {
                qqVar4.setPrimaryColors(this.OooOooO);
            }
        }
        AbstractC1829rq rqVar2 = this.o0OOO0o;
        if (rqVar2 != null) {
            super.bringChildToFront(rqVar2.getView());
        }
        AbstractC1793qq qqVar5 = this.o0ooOOo;
        if (qqVar5 != null && qqVar5.getSpinnerStyle().OooO0O0) {
            super.bringChildToFront(this.o0ooOOo.getView());
        }
        AbstractC1793qq qqVar6 = this.o0ooOoO;
        if (qqVar6 != null && qqVar6.getSpinnerStyle().OooO0O0) {
            super.bringChildToFront(this.o0ooOoO.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o00000O = false;
        this.OoooOo0 = true;
        this.o0000Ooo = null;
        ValueAnimator valueAnimator = this.o00000oO;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.o00000oO.removeAllUpdateListeners();
            this.o00000oO.setDuration(0L);
            this.o00000oO.cancel();
            this.o00000oO = null;
        }
        AbstractC1793qq qqVar = this.o0ooOOo;
        if (qqVar != null && this.o0O0O00 == EnumC2047xq.Refreshing) {
            qqVar.OooOOO0(this, false);
        }
        AbstractC1793qq qqVar2 = this.o0ooOoO;
        if (qqVar2 != null && this.o0O0O00 == EnumC2047xq.Loading) {
            qqVar2.OooOOO0(this, false);
        }
        if (this.OooO0o0 != 0) {
            this.oo0o0Oo.OooO0Oo(0, true);
        }
        EnumC2047xq xqVar = this.o0O0O00;
        EnumC2047xq xqVar2 = EnumC2047xq.None;
        if (xqVar != xqVar2) {
            OooOoo0(xqVar2);
        }
        Handler handler = this.o0OO00O;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.o00000OO = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = 0
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = com.google.android.exoplayer2.util.animationInterpolatorC1650mr.OooO0o0(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = 2
            goto L30
        L24:
            boolean r7 = r9 instanceof com.google.android.exoplayer2.util.AbstractC1793qq
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = 1
            goto L2f
        L2e:
            r6 = 0
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            com.google.android.exoplayer2.util.nr r4 = new com.google.android.exoplayer2.util.nr
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.o0OOO0o = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L46
            r1 = 0
            goto L4f
        L46:
            r1 = 0
            goto L4e
        L48:
            if (r0 != r7) goto L4d
            r1 = -1
            r7 = 1
            goto L4f
        L4d:
            r1 = -1
        L4e:
            r7 = -1
        L4f:
            r4 = 0
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            com.google.android.exoplayer2.util.qq r6 = r11.o0ooOOo
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof com.google.android.exoplayer2.util.AbstractC1901tq
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof com.google.android.exoplayer2.util.AbstractC1866sq
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.Oooo000
            if (r6 != 0) goto L78
            boolean r6 = r11.OoooOo0
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = 0
            goto L79
        L78:
            r6 = 1
        L79:
            r11.Oooo000 = r6
            boolean r6 = r5 instanceof com.google.android.exoplayer2.util.AbstractC1866sq
            if (r6 == 0) goto L82
            com.google.android.exoplayer2.util.sq r5 = (com.google.android.exoplayer2.util.AbstractC1866sq) r5
            goto L88
        L82:
            com.google.android.exoplayer2.util.or r6 = new com.google.android.exoplayer2.util.or
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.o0ooOoO = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof com.google.android.exoplayer2.util.AbstractC1901tq
            if (r6 == 0) goto L92
            com.google.android.exoplayer2.util.tq r5 = (com.google.android.exoplayer2.util.AbstractC1901tq) r5
            goto L98
        L92:
            com.google.android.exoplayer2.util.pr r6 = new com.google.android.exoplayer2.util.pr
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.o0ooOOo = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R$id.srl_tag))) {
                AbstractC1829rq rqVar = this.o0OOO0o;
                boolean z2 = true;
                if (rqVar != null && rqVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.Oooo0o0 && OooOo0o(this.OooOooo) && this.o0ooOOo != null;
                    View view = this.o0OOO0o.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : o0000oo;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z3 && OooOo(this.Oooo0, this.o0ooOOo)) {
                        int i9 = this.o0OoOo0;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                AbstractC1793qq qqVar = this.o0ooOOo;
                if (qqVar != null && qqVar.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.Oooo0o0 && OooOo0o(this.OooOooo);
                    View view2 = this.o0ooOOo.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : o0000oo;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.o00Ooo;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z4 && this.o0ooOOo.getSpinnerStyle() == C2084yq.OooO0Oo) {
                        int i12 = this.o0OoOo0;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                AbstractC1793qq qqVar2 = this.o0ooOoO;
                if (qqVar2 != null && qqVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.Oooo0o0 || !OooOo0o(this.Oooo000)) {
                        z2 = false;
                    }
                    View view3 = this.o0ooOoO.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : o0000oo;
                    C2084yq spinnerStyle = this.o0ooOoO.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.o00o0O;
                    if (this.OoooOOO && this.OoooOOo && this.Oooo0OO && this.o0OOO0o != null && this.o0ooOoO.getSpinnerStyle() == C2084yq.OooO0Oo && OooOo0o(this.Oooo000)) {
                        View view4 = this.o0OOO0o.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == C2084yq.OooO0oo) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.o00o0O;
                    } else {
                        if (z2 || spinnerStyle == C2084yq.OooO0oO || spinnerStyle == C2084yq.OooO0o) {
                            i5 = this.o00O0O;
                        } else if (spinnerStyle.OooO0OO && this.OooO0o0 < 0) {
                            i5 = Math.max(OooOo0o(this.Oooo000) ? -this.OooO0o0 : 0, 0);
                        }
                        measuredHeight3 -= i5;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x026a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return this.OoooooO.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return (this.o00000OO && f2 > 0.0f) || Oooo0oo(-f2) || this.OoooooO.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        int i3 = this.OooooOo;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.OooooOo)) {
                int i5 = this.OooooOo;
                this.OooooOo = 0;
                i4 = i5;
            } else {
                this.OooooOo -= i2;
                i4 = i2;
            }
            OooOoOO(this.OooooOo);
        } else if (i2 > 0 && this.o00000OO) {
            int i6 = i3 - i2;
            this.OooooOo = i6;
            OooOoOO(i6);
            i4 = i2;
        }
        this.OoooooO.dispatchNestedPreScroll(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        ViewParent parent;
        AbstractC1508ir irVar;
        AbstractC1508ir irVar2;
        boolean dispatchNestedScroll = this.OoooooO.dispatchNestedScroll(i, i2, i3, i4, this.Oooooo);
        int i5 = i4 + this.Oooooo[1];
        if ((i5 < 0 && ((this.OooOooo || this.Oooo0oO) && (this.OooooOo != 0 || (irVar2 = this.OooooOO) == null || irVar2.OooO00o(this.o0OOO0o.getView())))) || (i5 > 0 && ((this.Oooo000 || this.Oooo0oO) && (this.OooooOo != 0 || (irVar = this.OooooOO) == null || irVar.OooO0O0(this.o0OOO0o.getView()))))) {
            EnumC2047xq xqVar = this.o000OOo;
            if (xqVar == EnumC2047xq.None || xqVar.OooO0oo) {
                this.oo0o0Oo.OooO0o(i5 > 0 ? EnumC2047xq.PullUpToLoad : EnumC2047xq.PullDownToRefresh);
                if (!dispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i6 = this.OooooOo - i5;
            this.OooooOo = i6;
            OooOoOO(i6);
        }
        if (this.o00000OO && i2 < 0) {
            this.o00000OO = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        this.Ooooooo.onNestedScrollAccepted(view, view2, i);
        this.OoooooO.startNestedScroll(i & 2);
        this.OooooOo = this.OooO0o0;
        this.Oooooo0 = true;
        OooOo0O(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.Oooo0oO || this.OooOooo || this.Oooo000);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.Ooooooo.onStopNestedScroll(view);
        this.Oooooo0 = false;
        this.OooooOo = 0;
        OooOoo();
        this.OoooooO.stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View OooOO02 = this.o0OOO0o.OooOO0();
        if ((Build.VERSION.SDK_INT >= 21 || !(OooOO02 instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(OooOO02)) {
            this.OooOOoo = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.OoooO = z;
        this.OoooooO.setNestedScrollingEnabled(z);
    }

    public void setStateDirectLoading(boolean z) {
        if (this.o0O0O00 != EnumC2047xq.Loading) {
            this.o000000 = System.currentTimeMillis();
            this.o00000OO = true;
            OooOoo0(EnumC2047xq.Loading);
            AbstractC1332dr drVar = this.Ooooo0o;
            if (drVar != null) {
                if (z) {
                    drVar.OooO0OO(this);
                }
            } else if (this.OooooO0 == null) {
                OooOOO0(2000);
            }
            if (this.o0ooOoO != null) {
                float f = this.oo000o;
                if (f < 10.0f) {
                    f *= this.o00O0O;
                }
                this.o0ooOoO.OooOOo0(this, this.o00O0O, (int) f);
            }
            AbstractC1369er erVar = this.OooooO0;
            if (erVar != null && (this.o0ooOoO instanceof AbstractC1866sq)) {
                if (z) {
                    erVar.OooO0OO(this);
                }
                float f2 = this.oo000o;
                if (f2 < 10.0f) {
                    f2 *= this.o00O0O;
                }
                this.OooooO0.OooOO0O((AbstractC1866sq) this.o0ooOoO, this.o00O0O, (int) f2);
            }
        }
    }

    public void setStateLoading(boolean z) {
        OooO0O0 oooO0O0 = new OooO0O0(z);
        OooOoo0(EnumC2047xq.LoadReleased);
        ValueAnimator OooO0O02 = this.oo0o0Oo.OooO0O0(-this.o00O0O);
        if (OooO0O02 != null) {
            OooO0O02.addListener(oooO0O0);
        }
        if (this.o0ooOoO != null) {
            float f = this.oo000o;
            if (f < 10.0f) {
                f *= this.o00O0O;
            }
            this.o0ooOoO.OooO00o(this, this.o00O0O, (int) f);
        }
        if (this.OooooO0 != null && (this.o0ooOoO instanceof AbstractC1866sq)) {
            float f2 = this.oo000o;
            if (f2 < 10.0f) {
                f2 *= this.o00O0O;
            }
            this.OooooO0.OooOO0o((AbstractC1866sq) this.o0ooOoO, this.o00O0O, (int) f2);
        }
        if (OooO0O02 == null) {
            oooO0O0.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        OooO0OO oooO0OO = new OooO0OO(z);
        OooOoo0(EnumC2047xq.RefreshReleased);
        ValueAnimator OooO0O02 = this.oo0o0Oo.OooO0O0(this.o0OoOo0);
        if (OooO0O02 != null) {
            OooO0O02.addListener(oooO0OO);
        }
        if (this.o0ooOOo != null) {
            float f = this.o00ooo;
            if (f < 10.0f) {
                f *= this.o0OoOo0;
            }
            this.o0ooOOo.OooO00o(this, this.o0OoOo0, (int) f);
        }
        if (this.OooooO0 != null && (this.o0ooOOo instanceof AbstractC1901tq)) {
            float f2 = this.o00ooo;
            if (f2 < 10.0f) {
                f2 *= this.o0OoOo0;
            }
            this.OooooO0.OooO((AbstractC1901tq) this.o0ooOOo, this.o0OoOo0, (int) f2);
        }
        if (OooO0O02 == null) {
            oooO0OO.onAnimationEnd(null);
        }
    }

    public void setViceState(EnumC2047xq xqVar) {
        EnumC2047xq xqVar2 = this.o0O0O00;
        if (xqVar2.OooO0oO && xqVar2.OooO0Oo != xqVar.OooO0Oo) {
            OooOoo0(EnumC2047xq.None);
        }
        if (this.o000OOo != xqVar) {
            this.o000OOo = xqVar;
        }
    }

    /* loaded from: classes3.dex */
    public static class OooOo extends ViewGroup.MarginLayoutParams {
        public int OooO00o;
        public C2084yq OooO0O0;

        public OooOo(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO00o = 0;
            this.OooO0O0 = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.OooO00o = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.OooO00o);
            if (obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.OooO0O0 = C2084yq.OooO[obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, C2084yq.OooO0Oo.OooO00o)];
            }
            obtainStyledAttributes.recycle();
        }

        public OooOo(int i, int i2) {
            super(i, i2);
            this.OooO00o = 0;
            this.OooO0O0 = null;
        }
    }
}
