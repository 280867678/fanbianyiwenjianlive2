package com.opensource.svgaplayer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.os.Build;
import android.support.p019v4.app.NotificationCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.opensource.svgaplayer.C11180g;
import com.opensource.svgaplayer.entities.C11168a;
import com.opensource.svgaplayer.p307b.C11160b;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001HB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB+\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\b\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u00100\u001a\u00020.H\u0014J\u0012\u00101\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u000103H\u0017J\u0006\u00104\u001a\u00020.J\u000e\u00105\u001a\u00020.2\u0006\u00106\u001a\u00020*J\b\u00107\u001a\u00020.H\u0002J\u0010\u00108\u001a\u00020.2\b\u00109\u001a\u0004\u0018\u00010,J\u001a\u00108\u001a\u00020.2\b\u00109\u001a\u0004\u0018\u00010,2\b\u0010:\u001a\u0004\u0018\u00010;J\u0006\u0010<\u001a\u00020.J\u001a\u0010<\u001a\u00020.2\b\u0010=\u001a\u0004\u0018\u00010>2\b\b\u0002\u0010?\u001a\u00020\u0016J\u0016\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0016J\u0016\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020E2\u0006\u0010B\u001a\u00020\u0016J\u0006\u0010F\u001a\u00020.J\u000e\u0010F\u001a\u00020.2\u0006\u0010G\u001a\u00020\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u001a\u0010$\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAImageView;", "Landroid/widget/ImageView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "animator", "Landroid/animation/ValueAnimator;", "callback", "Lcom/opensource/svgaplayer/SVGACallback;", "getCallback", "()Lcom/opensource/svgaplayer/SVGACallback;", "setCallback", "(Lcom/opensource/svgaplayer/SVGACallback;)V", "clearsAfterStop", "", "getClearsAfterStop", "()Z", "setClearsAfterStop", "(Z)V", "fillMode", "Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "getFillMode", "()Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "setFillMode", "(Lcom/opensource/svgaplayer/SVGAImageView$FillMode;)V", "<set-?>", "isAnimating", "setAnimating", "loops", "getLoops", "()I", "setLoops", "(I)V", "mItemClickAreaListener", "Lcom/opensource/svgaplayer/SVGAClickAreaListener;", "mVideoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "clearAudio", "", "loadAttrs", "onDetachedFromWindow", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "pauseAnimation", "setOnAnimKeyClickListener", "clickListener", "setSoftwareLayerType", "setVideoItem", "videoItem", "dynamicItem", "Lcom/opensource/svgaplayer/SVGADynamicEntity;", "startAnimation", "range", "Lcom/opensource/svgaplayer/utils/SVGARange;", "reverse", "stepToFrame", "frame", "andPlay", "stepToPercentage", "percentage", "", "stopAnimation", "clear", "FillMode", "library_release"})
/* loaded from: classes3.dex */
public class SVGAImageView extends ImageView {

    /* renamed from: a */
    private boolean f38088a;

    /* renamed from: b */
    private int f38089b;

    /* renamed from: c */
    private boolean f38090c = true;
    @AbstractC21186d

    /* renamed from: d */
    private FillMode f38091d = FillMode.Forward;
    @AbstractC21187e

    /* renamed from: e */
    private AbstractC11164c f38092e;

    /* renamed from: f */
    private C11190i f38093f;

    /* renamed from: g */
    private ValueAnimator f38094g;

    /* renamed from: h */
    private AbstractC11165d f38095h;

    /* renamed from: i */
    private HashMap f38096i;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "", "(Ljava/lang/String;I)V", "Backward", "Forward", "library_release"})
    /* loaded from: classes4.dex */
    public enum FillMode {
        Backward,
        Forward
    }

    /* renamed from: a */
    public View mo34528a(int i) {
        if (this.f38096i == null) {
            this.f38096i = new HashMap();
        }
        View view = (View) this.f38096i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f38096i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void mo34527e() {
        HashMap hashMap = this.f38096i;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    private final void setAnimating(boolean z) {
        this.f38088a = z;
    }

    /* renamed from: a */
    public final boolean m34542a() {
        return this.f38088a;
    }

    public final int getLoops() {
        return this.f38089b;
    }

    public final void setLoops(int i) {
        this.f38089b = i;
    }

    public final boolean getClearsAfterStop() {
        return this.f38090c;
    }

    public final void setClearsAfterStop(boolean z) {
        this.f38090c = z;
    }

    @AbstractC21186d
    public final FillMode getFillMode() {
        return this.f38091d;
    }

    public final void setFillMode(@AbstractC21186d FillMode fillMode) {
        C19563ae.m10736f(fillMode, "<set-?>");
        this.f38091d = fillMode;
    }

    @AbstractC21187e
    public final AbstractC11164c getCallback() {
        return this.f38092e;
    }

    public final void setCallback(@AbstractC21187e AbstractC11164c cVar) {
        this.f38092e = cVar;
    }

    public SVGAImageView(@AbstractC21187e Context context) {
        super(context);
        m34530f();
    }

    public SVGAImageView(@AbstractC21187e Context context, @AbstractC21187e AttributeSet attributeSet) {
        super(context, attributeSet);
        m34530f();
        if (attributeSet != null) {
            m34539a(attributeSet);
        }
    }

    public SVGAImageView(@AbstractC21187e Context context, @AbstractC21187e AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34530f();
        if (attributeSet != null) {
            m34539a(attributeSet);
        }
    }

    public SVGAImageView(@AbstractC21187e Context context, @AbstractC21187e AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m34530f();
        if (attributeSet != null) {
            m34539a(attributeSet);
        }
    }

    /* renamed from: f */
    private final void m34530f() {
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m34529g();
        ValueAnimator valueAnimator = this.f38094g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f38094g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f38094g;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
    }

    /* renamed from: g */
    private final void m34529g() {
        List<C11168a> f;
        SoundPool g;
        C11190i iVar = this.f38093f;
        if (!(iVar == null || (f = iVar.m34310f()) == null)) {
            for (C11168a aVar : f) {
                Integer g2 = aVar.m34424g();
                if (g2 != null) {
                    int intValue = g2.intValue();
                    C11190i iVar2 = this.f38093f;
                    if (!(iVar2 == null || (g = iVar2.m34309g()) == null)) {
                        g.stop(intValue);
                    }
                }
                aVar.m34429b(null);
            }
        }
    }

    /* renamed from: a */
    private final void m34539a(AttributeSet attributeSet) {
        Context context = getContext();
        C19563ae.m10749b(context, "context");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C11144R.styleable.SVGAImageView, 0, 0);
        this.f38089b = obtainStyledAttributes.getInt(C11144R.styleable.SVGAImageView_loopCount, 0);
        this.f38090c = obtainStyledAttributes.getBoolean(C11144R.styleable.SVGAImageView_clearsAfterStop, true);
        boolean z = obtainStyledAttributes.getBoolean(C11144R.styleable.SVGAImageView_antiAlias, true);
        boolean z2 = obtainStyledAttributes.getBoolean(C11144R.styleable.SVGAImageView_autoPlay, true);
        String string = obtainStyledAttributes.getString(C11144R.styleable.SVGAImageView_fillMode);
        if (string != null) {
            if (C19563ae.m10758a((Object) string, (Object) "0")) {
                this.f38091d = FillMode.Backward;
            } else if (C19563ae.m10758a((Object) string, (Object) "1")) {
                this.f38091d = FillMode.Forward;
            }
        }
        String string2 = obtainStyledAttributes.getString(C11144R.styleable.SVGAImageView_source);
        if (string2 != null) {
            new Thread(new RunnableC11146a(string2, new C11180g(getContext()), this, z, z2)).start();
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, m10020e = {"<anonymous>", "", "run", "com/opensource/svgaplayer/SVGAImageView$loadAttrs$2$1"})
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$a */
    /* loaded from: classes4.dex */
    public static final class RunnableC11146a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f38098a;

        /* renamed from: b */
        final /* synthetic */ C11180g f38099b;

        /* renamed from: c */
        final /* synthetic */ SVGAImageView f38100c;

        /* renamed from: d */
        final /* synthetic */ boolean f38101d;

        /* renamed from: e */
        final /* synthetic */ boolean f38102e;

        RunnableC11146a(String str, C11180g gVar, SVGAImageView sVGAImageView, boolean z, boolean z2) {
            this.f38098a = str;
            this.f38099b = gVar;
            this.f38100c = sVGAImageView;
            this.f38101d = z;
            this.f38102e = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C11180g.AbstractC11184c cVar = new C11180g.AbstractC11184c() { // from class: com.opensource.svgaplayer.SVGAImageView.a.1
                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onError() {
                }

                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onComplete(@AbstractC21186d final C11190i videoItem) {
                    C19563ae.m10736f(videoItem, "videoItem");
                    RunnableC11146a.this.f38100c.post(new Runnable() { // from class: com.opensource.svgaplayer.SVGAImageView.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            videoItem.m34320a(RunnableC11146a.this.f38101d);
                            RunnableC11146a.this.f38100c.setVideoItem(videoItem);
                            Drawable drawable = RunnableC11146a.this.f38100c.getDrawable();
                            if (!(drawable instanceof C11166e)) {
                                drawable = null;
                            }
                            C11166e eVar = (C11166e) drawable;
                            if (eVar != null) {
                                ImageView.ScaleType scaleType = RunnableC11146a.this.f38100c.getScaleType();
                                C19563ae.m10749b(scaleType, "scaleType");
                                eVar.m34472a(scaleType);
                            }
                            if (RunnableC11146a.this.f38102e) {
                                RunnableC11146a.this.f38100c.m34533b();
                            }
                        }
                    });
                }
            };
            if (C19769o.m9761b(this.f38098a, "http://", false, 2, (Object) null) || C19769o.m9761b(this.f38098a, "https://", false, 2, (Object) null)) {
                this.f38099b.m34343b(new URL(this.f38098a), cVar);
            } else {
                this.f38099b.m34344b(this.f38098a, cVar);
            }
        }
    }

    /* renamed from: b */
    public final void m34533b() {
        m34535a((C11160b) null, false);
    }

    /* renamed from: a */
    public static /* synthetic */ void m34537a(SVGAImageView sVGAImageView, C11160b bVar, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            sVGAImageView.m34535a(bVar, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAnimation");
    }

    /* renamed from: a */
    public final void m34535a(@AbstractC21187e C11160b bVar, boolean z) {
        Field declaredField;
        m34534a(false);
        Drawable drawable = getDrawable();
        if (!(drawable instanceof C11166e)) {
            drawable = null;
        }
        C11166e eVar = (C11166e) drawable;
        if (eVar != null) {
            eVar.m34471a(false);
            ImageView.ScaleType scaleType = getScaleType();
            C19563ae.m10749b(scaleType, "scaleType");
            eVar.m34472a(scaleType);
            C11190i d = eVar.m34468d();
            int max = Math.max(0, bVar != null ? bVar.m34495a() : 0);
            int min = Math.min(d.m34312d() - 1, ((bVar != null ? bVar.m34495a() : 0) + (bVar != null ? bVar.m34494b() : Integer.MAX_VALUE)) - 1);
            ValueAnimator animator = ValueAnimator.ofInt(max, min);
            double d2 = 1.0d;
            try {
                Class<?> cls = Class.forName("android.animation.ValueAnimator");
                if (!(cls == null || (declaredField = cls.getDeclaredField("sDurationScale")) == null)) {
                    declaredField.setAccessible(true);
                    double d3 = declaredField.getFloat(cls);
                    if (d3 == 0.0d) {
                        try {
                            declaredField.setFloat(cls, 1.0f);
                            Log.e("SVGAPlayer", "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
                        } catch (Exception unused) {
                        }
                    }
                    d2 = d3;
                }
            } catch (Exception unused2) {
            }
            C19563ae.m10749b(animator, "animator");
            animator.setInterpolator(new LinearInterpolator());
            double c = ((min - max) + 1) * (1000 / d.m34314c());
            Double.isNaN(c);
            animator.setDuration((long) (c / d2));
            int i = this.f38089b;
            animator.setRepeatCount(i <= 0 ? 99999 : i - 1);
            animator.addUpdateListener(new C11149b(animator, this, bVar, eVar, z));
            animator.addListener(new C11150c(max, min, this, bVar, eVar, z));
            if (z) {
                animator.reverse();
            } else {
                animator.start();
            }
            this.f38094g = animator;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, m10020e = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/opensource/svgaplayer/SVGAImageView$startAnimation$1$2"})
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$b */
    /* loaded from: classes4.dex */
    public static final class C11149b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ ValueAnimator f38106a;

        /* renamed from: b */
        final /* synthetic */ SVGAImageView f38107b;

        /* renamed from: c */
        final /* synthetic */ C11160b f38108c;

        /* renamed from: d */
        final /* synthetic */ C11166e f38109d;

        /* renamed from: e */
        final /* synthetic */ boolean f38110e;

        C11149b(ValueAnimator valueAnimator, SVGAImageView sVGAImageView, C11160b bVar, C11166e eVar, boolean z) {
            this.f38106a = valueAnimator;
            this.f38107b = sVGAImageView;
            this.f38108c = bVar;
            this.f38109d = eVar;
            this.f38110e = z;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            C11166e eVar = this.f38109d;
            ValueAnimator animator = this.f38106a;
            C19563ae.m10749b(animator, "animator");
            Object animatedValue = animator.getAnimatedValue();
            if (animatedValue != null) {
                eVar.m34473a(((Integer) animatedValue).intValue());
                AbstractC11164c callback = this.f38107b.getCallback();
                if (callback != null) {
                    int b = this.f38109d.m34470b();
                    double b2 = this.f38109d.m34470b() + 1;
                    double d = this.f38109d.m34468d().m34312d();
                    Double.isNaN(b2);
                    Double.isNaN(d);
                    callback.onStep(b, b2 / d);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t¸\u0006\u0000"}, m10020e = {"com/opensource/svgaplayer/SVGAImageView$startAnimation$1$3", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "library_release"})
    /* renamed from: com.opensource.svgaplayer.SVGAImageView$c */
    /* loaded from: classes4.dex */
    public static final class C11150c implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ int f38111a;

        /* renamed from: b */
        final /* synthetic */ int f38112b;

        /* renamed from: c */
        final /* synthetic */ SVGAImageView f38113c;

        /* renamed from: d */
        final /* synthetic */ C11160b f38114d;

        /* renamed from: e */
        final /* synthetic */ C11166e f38115e;

        /* renamed from: f */
        final /* synthetic */ boolean f38116f;

        C11150c(int i, int i2, SVGAImageView sVGAImageView, C11160b bVar, C11166e eVar, boolean z) {
            this.f38111a = i;
            this.f38112b = i2;
            this.f38113c = sVGAImageView;
            this.f38114d = bVar;
            this.f38115e = eVar;
            this.f38116f = z;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@AbstractC21187e Animator animator) {
            AbstractC11164c callback = this.f38113c.getCallback();
            if (callback != null) {
                callback.onRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@AbstractC21187e Animator animator) {
            this.f38113c.f38088a = false;
            this.f38113c.m34531d();
            if (!this.f38113c.getClearsAfterStop()) {
                if (this.f38113c.getFillMode() == FillMode.Backward) {
                    this.f38115e.m34473a(this.f38111a);
                } else if (this.f38113c.getFillMode() == FillMode.Forward) {
                    this.f38115e.m34473a(this.f38112b);
                }
            }
            AbstractC11164c callback = this.f38113c.getCallback();
            if (callback != null) {
                callback.onFinished();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@AbstractC21187e Animator animator) {
            this.f38113c.f38088a = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@AbstractC21187e Animator animator) {
            this.f38113c.f38088a = true;
        }
    }

    /* renamed from: c */
    public final void m34532c() {
        m34534a(false);
        AbstractC11164c cVar = this.f38092e;
        if (cVar != null) {
            cVar.onPause();
        }
    }

    /* renamed from: d */
    public final void m34531d() {
        m34534a(this.f38090c);
    }

    /* renamed from: a */
    public final void m34534a(boolean z) {
        ValueAnimator valueAnimator = this.f38094g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f38094g;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f38094g;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        Drawable drawable = getDrawable();
        if (!(drawable instanceof C11166e)) {
            drawable = null;
        }
        C11166e eVar = (C11166e) drawable;
        if (eVar != null) {
            eVar.m34471a(z);
        }
    }

    public final void setVideoItem(@AbstractC21187e C11190i iVar) {
        setVideoItem(iVar, new C11175f());
    }

    public final void setVideoItem(@AbstractC21187e C11190i iVar, @AbstractC21187e C11175f fVar) {
        if (iVar == null) {
            setImageDrawable(null);
            return;
        }
        if (fVar == null) {
            fVar = new C11175f();
        }
        C11166e eVar = new C11166e(iVar, fVar);
        eVar.m34471a(this.f38090c);
        setImageDrawable(eVar);
        this.f38093f = iVar;
    }

    /* renamed from: a */
    public final void m34540a(int i, boolean z) {
        m34532c();
        Drawable drawable = getDrawable();
        if (!(drawable instanceof C11166e)) {
            drawable = null;
        }
        C11166e eVar = (C11166e) drawable;
        if (eVar != null) {
            eVar.m34473a(i);
            if (z) {
                m34533b();
                ValueAnimator valueAnimator = this.f38094g;
                if (valueAnimator != null) {
                    valueAnimator.setCurrentPlayTime(Math.max(0.0f, Math.min(1.0f, i / eVar.m34468d().m34312d())) * ((float) valueAnimator.getDuration()));
                }
            }
        }
    }

    /* renamed from: a */
    public final void m34541a(double d, boolean z) {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof C11166e)) {
            drawable = null;
        }
        C11166e eVar = (C11166e) drawable;
        if (eVar != null) {
            double d2 = eVar.m34468d().m34312d();
            Double.isNaN(d2);
            int i = (int) (d2 * d);
            if (i >= eVar.m34468d().m34312d() && i > 0) {
                i = eVar.m34468d().m34312d() - 1;
            }
            m34540a(i, z);
        }
    }

    public final void setOnAnimKeyClickListener(@AbstractC21186d AbstractC11165d clickListener) {
        C19563ae.m10736f(clickListener, "clickListener");
        this.f38095h = clickListener;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@AbstractC21187e MotionEvent motionEvent) {
        AbstractC11165d dVar;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            Drawable drawable = getDrawable();
            if (!(drawable instanceof C11166e)) {
                drawable = null;
            }
            C11166e eVar = (C11166e) drawable;
            if (eVar == null) {
                return false;
            }
            for (Map.Entry<String, int[]> entry : eVar.m34467e().m34381h().entrySet()) {
                String key = entry.getKey();
                int[] value = entry.getValue();
                if (motionEvent.getX() >= value[0] && motionEvent.getX() <= value[2] && motionEvent.getY() >= value[1] && motionEvent.getY() <= value[3] && (dVar = this.f38095h) != null) {
                    dVar.m34475a(key);
                    return true;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
