package com.slzhibo.library.p018ui.view.widget.svga;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.Map;
import kotlin.TypeCastException;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGAClickAreaListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADrawable;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADynamicEntity;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.C5801b;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.C5804c;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;
import p509g.p521m.StringsJVM;

/* compiled from: SVGAImageView.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView */
/* loaded from: classes2.dex */
public class SVGAImageView extends ImageView {

    /* renamed from: b */
    public final String f9343b;

    /* renamed from: c */
    public boolean f9344c;

    /* renamed from: d */
    public int f9345d;

    /* renamed from: e */
    public boolean f9346e;

    /* renamed from: f */
    public boolean f9347f;

    /* renamed from: g */
    public FillMode f9348g;

    /* renamed from: h */
    public SVGACallback f9349h;

    /* renamed from: i */
    public ValueAnimator f9350i;

    /* renamed from: j */
    public SVGAClickAreaListener f9351j;

    /* renamed from: k */
    public boolean f9352k;

    /* renamed from: l */
    public boolean f9353l;

    /* renamed from: m */
    public final C3029a f9354m;

    /* renamed from: n */
    public final C3030b f9355n;

    /* renamed from: o */
    public int f9356o;

    /* renamed from: p */
    public int f9357p;

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$FillMode */
    /* loaded from: classes2.dex */
    public enum FillMode {
        Backward,
        Forward
    }

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$a */
    /* loaded from: classes2.dex */
    public static final class C3029a implements Animator.AnimatorListener {

        /* renamed from: b */
        public final WeakReference<SVGAImageView> f9358b;

        public C3029a(SVGAImageView sVGAImageView) {
            Intrinsics.m373b(sVGAImageView, "view");
            this.f9358b = new WeakReference<>(sVGAImageView);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SVGAImageView sVGAImageView = this.f9358b.get();
            if (sVGAImageView != null) {
                sVGAImageView.f9344c = false;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SVGAImageView sVGAImageView = this.f9358b.get();
            if (sVGAImageView != null) {
                sVGAImageView.m13387a(animator);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            SVGACallback callback;
            SVGAImageView sVGAImageView = this.f9358b.get();
            if (sVGAImageView != null && (callback = sVGAImageView.getCallback()) != null) {
                callback.mo2831b();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SVGAImageView sVGAImageView = this.f9358b.get();
            if (sVGAImageView != null) {
                sVGAImageView.f9344c = true;
            }
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$b */
    /* loaded from: classes2.dex */
    public static final class C3030b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final WeakReference<SVGAImageView> f9359b;

        public C3030b(SVGAImageView sVGAImageView) {
            Intrinsics.m373b(sVGAImageView, "view");
            this.f9359b = new WeakReference<>(sVGAImageView);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SVGAImageView sVGAImageView = this.f9359b.get();
            if (sVGAImageView != null) {
                sVGAImageView.m13386a(valueAnimator);
            }
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$c */
    /* loaded from: classes2.dex */
    public static final class C3031c implements SVGAParser.AbstractC3036c {

        /* renamed from: a */
        public final /* synthetic */ WeakReference f9360a;

        public C3031c(WeakReference weakReference) {
            this.f9360a = weakReference;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            Intrinsics.m373b(sVGAVideoEntity, "videoItem");
            SVGAImageView sVGAImageView = (SVGAImageView) this.f9360a.get();
            if (sVGAImageView != null) {
                sVGAImageView.m13379a(sVGAVideoEntity);
            }
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC3032d implements Runnable {

        /* renamed from: c */
        public final /* synthetic */ SVGAVideoEntity f9362c;

        public RunnableC3032d(SVGAVideoEntity sVGAVideoEntity) {
            this.f9362c = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f9362c.m13329a(SVGAImageView.this.f9352k);
            SVGAImageView.this.setVideoItem(this.f9362c);
            SVGADrawable sVGADrawable = SVGAImageView.this.getSVGADrawable();
            if (sVGADrawable != null) {
                ImageView.ScaleType scaleType = SVGAImageView.this.getScaleType();
                Intrinsics.m377a((Object) scaleType, "scaleType");
                sVGADrawable.m2827a(scaleType);
            }
            if (SVGAImageView.this.f9353l) {
                SVGAImageView.this.m13368e();
            }
        }
    }

    public SVGAImageView(Context context) {
        this(context, null, 0, 6, null);
    }

    public SVGAImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SVGAImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker bVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SVGADrawable getSVGADrawable() {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof SVGADrawable)) {
            drawable = null;
        }
        return (SVGADrawable) drawable;
    }

    /* renamed from: d */
    public final void m13369d() {
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.m2826a(false);
            ImageView.ScaleType scaleType = getScaleType();
            Intrinsics.m377a((Object) scaleType, "scaleType");
            sVGADrawable.m2827a(scaleType);
        }
    }

    /* renamed from: e */
    public final void m13368e() {
        m13372b(null, false);
    }

    /* renamed from: f */
    public final void m13367f() {
        m13375a(this.f9346e);
    }

    public final SVGACallback getCallback() {
        return this.f9349h;
    }

    public final boolean getClearsAfterDetached() {
        return this.f9347f;
    }

    public final boolean getClearsAfterStop() {
        return this.f9346e;
    }

    public final FillMode getFillMode() {
        return this.f9348g;
    }

    public final int getLoops() {
        return this.f9345d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m13375a(true);
        if (this.f9347f) {
            m13388a();
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SVGAClickAreaListener cVar;
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable == null) {
            return false;
        }
        for (Map.Entry<String, int[]> entry : sVGADrawable.m2824c().m2810j().entrySet()) {
            String key = entry.getKey();
            int[] value = entry.getValue();
            if (motionEvent.getX() >= value[0] && motionEvent.getX() <= value[2] && motionEvent.getY() >= value[1] && motionEvent.getY() <= value[3] && (cVar = this.f9351j) != null) {
                cVar.m2830a(key);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setCallback(SVGACallback bVar) {
        this.f9349h = bVar;
    }

    public final void setClearsAfterDetached(boolean z) {
        this.f9347f = z;
    }

    public final void setClearsAfterStop(boolean z) {
        this.f9346e = z;
    }

    public final void setFillMode(FillMode fillMode) {
        Intrinsics.m373b(fillMode, "<set-?>");
        this.f9348g = fillMode;
    }

    public final void setLoops(int i) {
        this.f9345d = i;
    }

    public final void setOnAnimKeyClickListener(SVGAClickAreaListener cVar) {
        Intrinsics.m373b(cVar, "clickListener");
        this.f9351j = cVar;
    }

    public final void setVideoItem(SVGAVideoEntity sVGAVideoEntity) {
        setVideoItem(sVGAVideoEntity, new SVGADynamicEntity());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.m373b(context, "context");
        this.f9343b = "SVGAImageView";
        this.f9346e = true;
        this.f9347f = true;
        this.f9348g = FillMode.Forward;
        this.f9352k = true;
        this.f9353l = true;
        this.f9354m = new C3029a(this);
        this.f9355n = new C3030b(this);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
        if (attributeSet != null) {
            m13385a(attributeSet);
        }
    }

    /* renamed from: b */
    public final void m13372b(C5801b bVar, boolean z) {
        m13375a(false);
        m13378a(bVar, z);
    }

    /* renamed from: c */
    public final boolean m13371c() {
        return this.f9344c;
    }

    public final void setVideoItem(SVGAVideoEntity sVGAVideoEntity, SVGADynamicEntity eVar) {
        if (sVGAVideoEntity == null) {
            setImageDrawable(null);
            return;
        }
        if (eVar == null) {
            eVar = new SVGADynamicEntity();
        }
        SVGADrawable dVar = new SVGADrawable(sVGAVideoEntity, eVar);
        dVar.m2826a(this.f9346e);
        setImageDrawable(dVar);
    }

    /* renamed from: b */
    public final double m13374b() {
        Field declaredField;
        try {
            Class<?> cls = Class.forName("android.animation.ValueAnimator");
            if (cls == null || (declaredField = cls.getDeclaredField("sDurationScale")) == null) {
                return 1.0d;
            }
            declaredField.setAccessible(true);
            double d = declaredField.getFloat(cls);
            if (d == 0.0d) {
                try {
                    declaredField.setFloat(cls, 1.0f);
                    C5804c.f19144a.m2733c(this.f9343b, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
                    return 1.0d;
                } catch (Exception unused) {
                }
            }
            return d;
        } catch (Exception unused2) {
            return 1.0d;
        }
    }

    /* renamed from: a */
    public final void m13385a(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.m377a((Object) context, "context");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.fq_base_SVGAImageView, 0, 0);
        Intrinsics.m377a((Object) obtainStyledAttributes, "context.theme.obtainStyl…base_SVGAImageView, 0, 0)");
        this.f9345d = obtainStyledAttributes.getInt(R$styleable.fq_base_SVGAImageView_fq_base_loopCount, 0);
        this.f9346e = obtainStyledAttributes.getBoolean(R$styleable.fq_base_SVGAImageView_fq_base_clearsAfterStop, true);
        this.f9352k = obtainStyledAttributes.getBoolean(R$styleable.fq_base_SVGAImageView_fq_base_antiAlias, true);
        this.f9353l = obtainStyledAttributes.getBoolean(R$styleable.fq_base_SVGAImageView_fq_base_autoPlay, true);
        String string = obtainStyledAttributes.getString(R$styleable.fq_base_SVGAImageView_fq_base_fillMode);
        if (string != null) {
            if (Intrinsics.m378a((Object) string, (Object) "0")) {
                this.f9348g = FillMode.Backward;
            } else if (Intrinsics.m378a((Object) string, (Object) "1")) {
                this.f9348g = FillMode.Forward;
            }
        }
        String string2 = obtainStyledAttributes.getString(R$styleable.fq_base_SVGAImageView_fq_base_source);
        if (string2 != null) {
            Intrinsics.m377a((Object) string2, "it");
            m13377a(string2);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m13377a(String str) {
        WeakReference<SVGAImageView> weakReference = new WeakReference<>(this);
        SVGAParser sVGAParser = new SVGAParser(getContext());
        if (StringsJVM.m328b(str, "http://", false, 2, null) || StringsJVM.m328b(str, "https://", false, 2, null)) {
            sVGAParser.m13350a(new URL(str), m13376a(weakReference));
        } else {
            sVGAParser.m13346b(str, m13376a(weakReference));
        }
    }

    /* renamed from: a */
    public final SVGAParser.AbstractC3036c m13376a(WeakReference<SVGAImageView> weakReference) {
        return new C3031c(weakReference);
    }

    /* renamed from: a */
    public final void m13379a(SVGAVideoEntity sVGAVideoEntity) {
        post(new RunnableC3032d(sVGAVideoEntity));
    }

    /* renamed from: a */
    public final void m13378a(C5801b bVar, boolean z) {
        C5804c.f19144a.m2733c(this.f9343b, "================ start animation ================");
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            m13369d();
            if (bVar == null) {
                this.f9356o = Math.max(0, 0);
                SVGAVideoEntity d = sVGADrawable.m2823d();
                int e = d.m13318e() - 1;
                if (bVar != null) {
                    bVar.m2751b();
                    throw null;
                } else if (bVar == null) {
                    this.f9357p = Math.min(e, (Integer.MAX_VALUE + 0) - 1);
                    ValueAnimator ofInt = ValueAnimator.ofInt(this.f9356o, this.f9357p);
                    Intrinsics.m377a((Object) ofInt, "animator");
                    ofInt.setInterpolator(new LinearInterpolator());
                    double d2 = ((this.f9357p - this.f9356o) + 1) * (1000 / d.m13320d());
                    double b = m13374b();
                    Double.isNaN(d2);
                    ofInt.setDuration((long) (d2 / b));
                    int i = this.f9345d;
                    ofInt.setRepeatCount(i <= 0 ? 99999 : i - 1);
                    ofInt.addUpdateListener(this.f9355n);
                    ofInt.addListener(this.f9354m);
                    if (z) {
                        ofInt.reverse();
                    } else {
                        ofInt.start();
                    }
                    this.f9350i = ofInt;
                } else {
                    bVar.m2752a();
                    throw null;
                }
            } else {
                bVar.m2751b();
                throw null;
            }
        }
    }

    /* renamed from: a */
    public final void m13386a(ValueAnimator valueAnimator) {
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            if (animatedValue != null) {
                sVGADrawable.m2828a(((Integer) animatedValue).intValue());
                double b = sVGADrawable.m2825b() + 1;
                double e = sVGADrawable.m2823d().m13318e();
                Double.isNaN(b);
                Double.isNaN(e);
                double d = b / e;
                SVGACallback bVar = this.f9349h;
                if (bVar != null) {
                    bVar.mo2832a(sVGADrawable.m2825b(), d);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* renamed from: a */
    public final void m13387a(Animator animator) {
        this.f9344c = false;
        m13367f();
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (!this.f9346e && sVGADrawable != null) {
            FillMode fillMode = this.f9348g;
            if (fillMode == FillMode.Backward) {
                sVGADrawable.m2828a(this.f9356o);
            } else if (fillMode == FillMode.Forward) {
                sVGADrawable.m2828a(this.f9357p);
            }
        }
        if (this.f9346e) {
            if (animator == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.animation.ValueAnimator");
            } else if (((ValueAnimator) animator).getRepeatCount() <= 0) {
                m13388a();
            }
        }
        SVGACallback bVar = this.f9349h;
        if (bVar != null) {
            bVar.mo2833a();
        }
    }

    /* renamed from: a */
    public final void m13388a() {
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.m2826a(true);
        }
        SVGADrawable sVGADrawable2 = getSVGADrawable();
        if (sVGADrawable2 != null) {
            sVGADrawable2.m2829a();
        }
        setImageDrawable(null);
    }

    /* renamed from: a */
    public final void m13375a(boolean z) {
        ValueAnimator valueAnimator = this.f9350i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f9350i;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f9350i;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.m2826a(z);
        }
    }
}
