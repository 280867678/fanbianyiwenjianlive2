package com.opensource.svgaplayer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import cn.jpush.android.local.JPushConstants;
import com.opensource.svgaplayer.C3657a;
import com.opensource.svgaplayer.SVGAParser;
import com.p416ut.device.AidConstants;
import java.lang.reflect.Field;
import java.net.URL;
import p044b.TypeCastException;
import p044b.Unit;
import p044b.p047c.p049b.Intrinsics;
import p044b.p047c.p049b.Ref;
import p044b.p052f.C0823h;

/* compiled from: SVGAImageView.kt */
/* loaded from: classes.dex */
public class SVGAImageView extends ImageView {

    /* renamed from: a */
    private int f16984a;

    /* renamed from: b */
    private boolean f16985b = true;

    /* renamed from: c */
    private EnumC3649a f16986c = EnumC3649a.Forward;

    /* renamed from: d */
    private SVGACallback f16987d;

    /* renamed from: e */
    private ValueAnimator f16988e;

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$a */
    /* loaded from: classes.dex */
    public enum EnumC3649a {
        Backward,
        Forward
    }

    public final int getLoops() {
        return this.f16984a;
    }

    public final void setLoops(int i) {
        this.f16984a = i;
    }

    public final boolean getClearsAfterStop() {
        return this.f16985b;
    }

    public final void setClearsAfterStop(boolean z) {
        this.f16985b = z;
    }

    public final EnumC3649a getFillMode() {
        return this.f16986c;
    }

    public final void setFillMode(EnumC3649a aVar) {
        Intrinsics.m21617b(aVar, "<set-?>");
        this.f16986c = aVar;
    }

    public final SVGACallback getCallback() {
        return this.f16987d;
    }

    public final void setCallback(SVGACallback cVar) {
        this.f16987d = cVar;
    }

    public SVGAImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7005d();
        if (attributeSet != null) {
            m7010a(attributeSet);
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: d */
    private final void m7005d() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f16988e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f16988e;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
    }

    /* renamed from: a */
    public final void m7010a(AttributeSet attributeSet) {
        Intrinsics.m21617b(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, C3657a.C3658a.SVGAImageView, 0, 0);
        this.f16984a = obtainStyledAttributes.getInt(C3657a.C3658a.SVGAImageView_loopCount, 0);
        this.f16985b = obtainStyledAttributes.getBoolean(C3657a.C3658a.SVGAImageView_clearsAfterStop, true);
        boolean z = obtainStyledAttributes.getBoolean(C3657a.C3658a.SVGAImageView_antiAlias, false);
        String string = obtainStyledAttributes.getString(C3657a.C3658a.SVGAImageView_source);
        if (string != null) {
            String str = string;
            Context context = getContext();
            Intrinsics.m21621a((Object) context, "context");
            new Thread(new RunnableC3650b(str, new SVGAParser(context), this, z, obtainStyledAttributes)).start();
            Unit cVar = Unit.f4363a;
        }
        String string2 = obtainStyledAttributes.getString(C3657a.C3658a.SVGAImageView_fillMode);
        if (string2 != null) {
            String str2 = string2;
            if (str2.equals("0")) {
                this.f16986c = EnumC3649a.Backward;
            } else if (str2.equals("1")) {
                this.f16986c = EnumC3649a.Forward;
            }
            Unit cVar2 = Unit.f4363a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$b */
    /* loaded from: classes.dex */
    public static final class RunnableC3650b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16992a;

        /* renamed from: b */
        final /* synthetic */ SVGAParser f16993b;

        /* renamed from: c */
        final /* synthetic */ SVGAImageView f16994c;

        /* renamed from: d */
        final /* synthetic */ boolean f16995d;

        /* renamed from: e */
        final /* synthetic */ TypedArray f16996e;

        RunnableC3650b(String str, SVGAParser hVar, SVGAImageView sVGAImageView, boolean z, TypedArray typedArray) {
            this.f16992a = str;
            this.f16993b = hVar;
            this.f16994c = sVGAImageView;
            this.f16995d = z;
            this.f16996e = typedArray;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C0823h.m21594a(this.f16992a, JPushConstants.HTTP_PRE, false, 2, (Object) null) || C0823h.m21594a(this.f16992a, JPushConstants.HTTPS_PRE, false, 2, (Object) null)) {
                this.f16993b.m6861a(new URL(this.f16992a), new SVGAParser.AbstractC3699b() { // from class: com.opensource.svgaplayer.SVGAImageView.b.1
                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4581a() {
                    }

                    @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                    /* renamed from: a */
                    public void mo4580a(final SVGAVideoEntity nVar) {
                        Handler handler = RunnableC3650b.this.f16994c.getHandler();
                        if (handler != null) {
                            handler.post(new Runnable() { // from class: com.opensource.svgaplayer.SVGAImageView.b.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nVar.m6840a(RunnableC3650b.this.f16995d);
                                    RunnableC3650b.this.f16994c.setVideoItem(nVar);
                                    if (RunnableC3650b.this.f16996e.getBoolean(C3657a.C3658a.SVGAImageView_autoPlay, true)) {
                                        RunnableC3650b.this.f16994c.m7011a();
                                    }
                                }
                            });
                        }
                    }
                });
                return;
            }
            this.f16993b.m6863a(this.f16992a, new SVGAParser.AbstractC3699b() { // from class: com.opensource.svgaplayer.SVGAImageView.b.2
                @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                /* renamed from: a */
                public void mo4581a() {
                }

                @Override // com.opensource.svgaplayer.SVGAParser.AbstractC3699b
                /* renamed from: a */
                public void mo4580a(final SVGAVideoEntity nVar) {
                    Handler handler = RunnableC3650b.this.f16994c.getHandler();
                    if (handler != null) {
                        handler.post(new Runnable() { // from class: com.opensource.svgaplayer.SVGAImageView.b.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                nVar.m6840a(RunnableC3650b.this.f16995d);
                                RunnableC3650b.this.f16994c.setVideoItem(nVar);
                                if (RunnableC3650b.this.f16996e.getBoolean(C3657a.C3658a.SVGAImageView_autoPlay, true)) {
                                    RunnableC3650b.this.f16994c.m7011a();
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public final void m7011a() {
        SVGAVideoEntity nVar;
        Field field;
        Drawable drawable = getDrawable();
        Unit cVar = null;
        if (!(drawable instanceof C3696f)) {
            drawable = null;
        }
        C3696f fVar = (C3696f) drawable;
        if (fVar != null) {
            fVar.m6875a(false);
            ImageView.ScaleType scaleType = getScaleType();
            Intrinsics.m21621a((Object) scaleType, "scaleType");
            fVar.m6876a(scaleType);
            SVGAVideoEntity b = fVar.m6874b();
            if (b != null) {
                Ref.C0811b bVar = new Ref.C0811b();
                bVar.f4367a = 1.0d;
                ValueAnimator ofInt = ValueAnimator.ofInt(0, b.m6835d() - 1);
                try {
                    Class<?> cls = Class.forName("android.animation.ValueAnimator");
                    if (cls != null) {
                        Field declaredField = cls.getDeclaredField("sDurationScale");
                        if (declaredField != null) {
                            declaredField.setAccessible(true);
                            bVar.f4367a = field.getFloat(Class.forName("android.animation.ValueAnimator"));
                            Unit cVar2 = Unit.f4363a;
                            cVar = Unit.f4363a;
                        }
                        Unit cVar3 = cVar;
                    }
                } catch (Exception unused) {
                }
                ofInt.setInterpolator(new LinearInterpolator());
                ofInt.setDuration((long) ((nVar.m6835d() * (AidConstants.EVENT_REQUEST_STARTED / nVar.m6836c())) / bVar.f4367a));
                int i = this.f16984a;
                ofInt.setRepeatCount(i <= 0 ? 99999 : i - 1);
                ofInt.addUpdateListener(new C3655c(ofInt, this, fVar));
                ofInt.addListener(new C3656d(fVar));
                ofInt.start();
                this.f16988e = ofInt;
                Unit cVar4 = Unit.f4363a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$c */
    /* loaded from: classes.dex */
    public static final class C3655c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ ValueAnimator f17003a;

        /* renamed from: b */
        final /* synthetic */ SVGAImageView f17004b;

        /* renamed from: c */
        final /* synthetic */ C3696f f17005c;

        C3655c(ValueAnimator valueAnimator, SVGAImageView sVGAImageView, C3696f fVar) {
            this.f17003a = valueAnimator;
            this.f17004b = sVGAImageView;
            this.f17005c = fVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            C3696f fVar = this.f17005c;
            Object animatedValue = this.f17003a.getAnimatedValue();
            if (animatedValue != null) {
                fVar.m6877a(((Integer) animatedValue).intValue());
                SVGACallback callback = this.f17004b.getCallback();
                if (callback != null) {
                    callback.m6890a(this.f17005c.m6878a(), (this.f17005c.m6878a() + 1) / this.f17005c.m6874b().m6835d());
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$d */
    /* loaded from: classes.dex */
    public static final class C3656d implements Animator.AnimatorListener {

        /* renamed from: b */
        final /* synthetic */ C3696f f17007b;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C3656d(C3696f fVar) {
            this.f17007b = fVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            SVGACallback callback = SVGAImageView.this.getCallback();
            if (callback != null) {
                callback.m6888c();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SVGAImageView.this.m7006c();
            if (!SVGAImageView.this.getClearsAfterStop() && Intrinsics.m21622a(SVGAImageView.this.getFillMode(), EnumC3649a.Backward)) {
                this.f17007b.m6877a(0);
            }
            SVGACallback callback = SVGAImageView.this.getCallback();
            if (callback != null) {
                callback.m6889b();
            }
        }
    }

    /* renamed from: b */
    public final void m7007b() {
        m7008a(false);
        SVGACallback cVar = this.f16987d;
        if (cVar != null) {
            cVar.m6891a();
        }
    }

    /* renamed from: c */
    public final void m7006c() {
        m7008a(this.f16985b);
    }

    /* renamed from: a */
    public final void m7008a(boolean z) {
        ValueAnimator valueAnimator = this.f16988e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f16988e;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        Drawable drawable = getDrawable();
        if (!(drawable instanceof C3696f)) {
            drawable = null;
        }
        C3696f fVar = (C3696f) drawable;
        if (fVar != null) {
            fVar.m6875a(z);
            Unit cVar = Unit.f4363a;
        }
    }

    public final void setVideoItem(SVGAVideoEntity nVar) {
        Intrinsics.m21617b(nVar, "videoItem");
        m7009a(nVar, new SVGADynamicEntity());
    }

    /* renamed from: a */
    public final void m7009a(SVGAVideoEntity nVar, SVGADynamicEntity gVar) {
        Intrinsics.m21617b(nVar, "videoItem");
        Intrinsics.m21617b(gVar, "dynamicItem");
        C3696f fVar = new C3696f(nVar, gVar);
        fVar.m6875a(this.f16985b);
        setImageDrawable(fVar);
    }
}
