package com.slzhibo.library.ui.view.widget.svga;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGARange;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u0003]^_B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u0002062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000008H\u0002J\b\u00109\u001a\u00020:H\u0002J\n\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0010\u0010=\u001a\u0002042\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0012\u0010>\u001a\u0002042\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\u0012\u0010A\u001a\u0002042\b\u0010B\u001a\u0004\u0018\u00010(H\u0002J\b\u0010C\u001a\u000204H\u0014J\u0012\u0010D\u001a\u00020\u00122\b\u0010E\u001a\u0004\u0018\u00010FH\u0017J\u0010\u0010G\u001a\u0002042\u0006\u0010H\u001a\u00020\nH\u0002J\u0006\u0010I\u001a\u000204J\u001a\u0010J\u001a\u0002042\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\u0012H\u0002J\u000e\u0010N\u001a\u0002042\u0006\u0010O\u001a\u000201J\u0010\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010RJ\u001a\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010TJ\b\u0010U\u001a\u000204H\u0002J\u0006\u0010V\u001a\u000204J\u0010\u0010V\u001a\u0002042\u0006\u0010Q\u001a\u00020RH\u0002J\u001a\u0010V\u001a\u0002042\b\u0010K\u001a\u0004\u0018\u00010L2\b\b\u0002\u0010M\u001a\u00020\u0012J\u0016\u0010W\u001a\u0002042\u0006\u0010X\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u0012J\u0016\u0010Z\u001a\u0002042\u0006\u0010[\u001a\u00020:2\u0006\u0010Y\u001a\u00020\u0012J\u0006\u0010\\\u001a\u000204J\u000e\u0010\\\u001a\u0002042\u0006\u00103\u001a\u00020\u0012R\u000e\u0010\t\u001a\u00020\nXD¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001a\u0010\"\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;", "Landroid/widget/ImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "callback", "Lcom/slzhibo/library/ui/view/widget/svga/SVGACallback;", "getCallback", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGACallback;", "setCallback", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGACallback;)V", "clearsAfterDetached", "", "getClearsAfterDetached", "()Z", "setClearsAfterDetached", "(Z)V", "clearsAfterStop", "getClearsAfterStop", "setClearsAfterStop", "fillMode", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$FillMode;", "getFillMode", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$FillMode;", "setFillMode", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$FillMode;)V", "<set-?>", "isAnimating", "loops", "getLoops", "()I", "setLoops", "(I)V", "mAnimator", "Landroid/animation/ValueAnimator;", "mAnimatorListener", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$AnimatorListener;", "mAnimatorUpdateListener", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$AnimatorUpdateListener;", "mAntiAlias", "mAutoPlay", "mEndFrame", "mItemClickAreaListener", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAClickAreaListener;", "mStartFrame", "clear", "", "createParseCompletion", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$ParseCompletion;", "ref", "Ljava/lang/ref/WeakReference;", "generateScale", "", "getSVGADrawable", "Lcom/slzhibo/library/ui/view/widget/svga/SVGADrawable;", "loadAttrs", "onAnimationEnd", "animation", "Landroid/animation/Animator;", "onAnimatorUpdate", "animator", "onDetachedFromWindow", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "parserSource", "source", "pauseAnimation", "play", "range", "Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARange;", "reverse", "setOnAnimKeyClickListener", "clickListener", "setVideoItem", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "dynamicItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;", "setupDrawable", "startAnimation", "stepToFrame", "frame", "andPlay", "stepToPercentage", "percentage", "stopAnimation", "AnimatorListener", "AnimatorUpdateListener", "FillMode", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public class SVGAImageView extends ImageView {
    private final String TAG;
    @Nullable
    private SVGACallback callback;
    private boolean clearsAfterDetached;
    private boolean clearsAfterStop;
    @NotNull
    private SVGAImageView$FillMode fillMode;
    private boolean isAnimating;
    private int loops;
    private ValueAnimator mAnimator;
    private final SVGAImageView$AnimatorListener mAnimatorListener;
    private final SVGAImageView$AnimatorUpdateListener mAnimatorUpdateListener;
    private boolean mAntiAlias;
    private boolean mAutoPlay;
    private int mEndFrame;
    private SVGAClickAreaListener mItemClickAreaListener;
    private int mStartFrame;

    @JvmOverloads
    public SVGAImageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public SVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SVGAImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != null) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        this(context, attributeSet, i);
    }

    @JvmOverloads
    public SVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        this.TAG = "SVGAImageView";
        this.clearsAfterStop = true;
        this.clearsAfterDetached = true;
        this.fillMode = SVGAImageView$FillMode.Forward;
        this.mAntiAlias = true;
        this.mAutoPlay = true;
        this.mAnimatorListener = new SVGAImageView$AnimatorListener(this);
        this.mAnimatorUpdateListener = new SVGAImageView$AnimatorUpdateListener(this);
        if (VERSION.SDK_INT < 18) {
            setLayerType(1, 0);
        }
        if (attributeSet != null) {
            loadAttrs(attributeSet);
        }
    }

    public final boolean isAnimating() {
        return this.isAnimating;
    }

    public final int getLoops() {
        return this.loops;
    }

    public final void setLoops(int i) {
        this.loops = i;
    }

    public final boolean getClearsAfterStop() {
        return this.clearsAfterStop;
    }

    public final void setClearsAfterStop(boolean z) {
        this.clearsAfterStop = z;
    }

    public final boolean getClearsAfterDetached() {
        return this.clearsAfterDetached;
    }

    public final void setClearsAfterDetached(boolean z) {
        this.clearsAfterDetached = z;
    }

    @NotNull
    public final SVGAImageView$FillMode getFillMode() {
        return this.fillMode;
    }

    public final void setFillMode(@NotNull SVGAImageView$FillMode sVGAImageView$FillMode) {
        Intrinsics.checkNotNullParameter(sVGAImageView$FillMode, "<set-?>");
        this.fillMode = sVGAImageView$FillMode;
    }

    @Nullable
    public final SVGACallback getCallback() {
        return this.callback;
    }

    public final void setCallback(@Nullable SVGACallback sVGACallback) {
        this.callback = sVGACallback;
    }

    private final void loadAttrs(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        attributeSet = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.fq_base_SVGAImageView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(attributeSet, "context.theme.obtainStyl…base_SVGAImageView, 0, 0)");
        this.loops = attributeSet.getInt(R.styleable.fq_base_SVGAImageView_fq_base_loopCount, 0);
        this.clearsAfterStop = attributeSet.getBoolean(R.styleable.fq_base_SVGAImageView_fq_base_clearsAfterStop, true);
        this.mAntiAlias = attributeSet.getBoolean(R.styleable.fq_base_SVGAImageView_fq_base_antiAlias, true);
        this.mAutoPlay = attributeSet.getBoolean(R.styleable.fq_base_SVGAImageView_fq_base_autoPlay, true);
        String string = attributeSet.getString(R.styleable.fq_base_SVGAImageView_fq_base_fillMode);
        if (string != null) {
            if (Intrinsics.areEqual(string, "0")) {
                this.fillMode = SVGAImageView$FillMode.Backward;
            } else if (Intrinsics.areEqual(string, "1")) {
                this.fillMode = SVGAImageView$FillMode.Forward;
            }
        }
        string = attributeSet.getString(R.styleable.fq_base_SVGAImageView_fq_base_source);
        if (string != null) {
            Intrinsics.checkNotNullExpressionValue(string, "it");
            parserSource(string);
        }
        attributeSet.recycle();
    }

    private final void parserSource(String str) {
        WeakReference weakReference = new WeakReference(this);
        SVGAParser sVGAParser = new SVGAParser(getContext());
        if (!StringsKt.startsWith$default(str, "http://", false, 2, null)) {
            if (!StringsKt.startsWith$default(str, "https://", false, 2, null)) {
                sVGAParser.decodeFromAssets(str, createParseCompletion(weakReference));
                return;
            }
        }
        sVGAParser.decodeFromURL(new URL(str), createParseCompletion(weakReference));
    }

    private final SVGAParser$ParseCompletion createParseCompletion(WeakReference<SVGAImageView> weakReference) {
        return new SVGAImageView$createParseCompletion$1(weakReference);
    }

    private final void startAnimation(SVGAVideoEntity sVGAVideoEntity) {
        post(new SVGAImageView$startAnimation$1(this, sVGAVideoEntity));
    }

    public final void startAnimation() {
        startAnimation(null, false);
    }

    public static /* synthetic */ void startAnimation$default(SVGAImageView sVGAImageView, SVGARange sVGARange, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            sVGAImageView.startAnimation(sVGARange, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAnimation");
    }

    public final void startAnimation(@Nullable SVGARange sVGARange, boolean z) {
        stopAnimation(false);
        play(sVGARange, z);
    }

    private final void play(SVGARange sVGARange, boolean z) {
        LogUtils.INSTANCE.info(this.TAG, "================ start animation ================");
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            setupDrawable();
            this.mStartFrame = Math.max(0, sVGARange != null ? sVGARange.getLocation() : 0);
            SVGAVideoEntity videoItem = sVGADrawable.getVideoItem();
            this.mEndFrame = Math.min(videoItem.getFrames() - 1, ((sVGARange != null ? sVGARange.getLocation() : 0) + (sVGARange != null ? sVGARange.getLength() : Integer.MAX_VALUE)) - 1);
            sVGARange = ValueAnimator.ofInt(new int[]{this.mStartFrame, this.mEndFrame});
            Intrinsics.checkNotNullExpressionValue(sVGARange, "animator");
            sVGARange.setInterpolator(new LinearInterpolator());
            double fps = (double) (((this.mEndFrame - this.mStartFrame) + 1) * (1000 / videoItem.getFPS()));
            double generateScale = generateScale();
            Double.isNaN(fps);
            sVGARange.setDuration((long) (fps / generateScale));
            int i = this.loops;
            sVGARange.setRepeatCount(i <= 0 ? MultiTypeItemHelper.ITEM_TYPE_BASE_TITLE : i - 1);
            sVGARange.addUpdateListener(this.mAnimatorUpdateListener);
            sVGARange.addListener(this.mAnimatorListener);
            if (z) {
                sVGARange.reverse();
            } else {
                sVGARange.start();
            }
            this.mAnimator = sVGARange;
        }
    }

    private final void setupDrawable() {
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(false);
            ScaleType scaleType = getScaleType();
            Intrinsics.checkNotNullExpressionValue(scaleType, "scaleType");
            sVGADrawable.setScaleType(scaleType);
        }
    }

    private final SVGADrawable getSVGADrawable() {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof SVGADrawable)) {
            drawable = null;
        }
        return (SVGADrawable) drawable;
    }

    private final double generateScale() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = 4607182418800017408; // 0x3ff0000000000000 float:0.0 double:1.0;
        r2 = "android.animation.ValueAnimator";	 Catch:{ Exception -> 0x0032 }
        r2 = java.lang.Class.forName(r2);	 Catch:{ Exception -> 0x0032 }
        if (r2 == 0) goto L_0x0032;	 Catch:{ Exception -> 0x0032 }
    L_0x000a:
        r3 = "sDurationScale";	 Catch:{ Exception -> 0x0032 }
        r3 = r2.getDeclaredField(r3);	 Catch:{ Exception -> 0x0032 }
        if (r3 == 0) goto L_0x0032;	 Catch:{ Exception -> 0x0032 }
    L_0x0012:
        r4 = 1;	 Catch:{ Exception -> 0x0032 }
        r3.setAccessible(r4);	 Catch:{ Exception -> 0x0032 }
        r4 = r3.getFloat(r2);	 Catch:{ Exception -> 0x0032 }
        r4 = (double) r4;
        r6 = 0;
        r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
        if (r8 != 0) goto L_0x0030;
    L_0x0021:
        r6 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r3.setFloat(r2, r6);	 Catch:{ Exception -> 0x0030 }
        r2 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0032 }
        r3 = r9.TAG;	 Catch:{ Exception -> 0x0032 }
        r4 = "The animation duration scale has been reset to 1.0x, because you closed it on developer options.";	 Catch:{ Exception -> 0x0032 }
        r2.info(r3, r4);	 Catch:{ Exception -> 0x0032 }
        goto L_0x0032;
    L_0x0030:
        r0 = r4;
    L_0x0032:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAImageView.generateScale():double");
    }

    private final void onAnimatorUpdate(ValueAnimator valueAnimator) {
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            valueAnimator = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            if (valueAnimator != null) {
                sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(((Integer) valueAnimator).intValue());
                double currentFrame = (double) (sVGADrawable.getCurrentFrame() + 1);
                double frames = (double) sVGADrawable.getVideoItem().getFrames();
                Double.isNaN(currentFrame);
                Double.isNaN(frames);
                currentFrame /= frames;
                valueAnimator = this.callback;
                if (valueAnimator != null) {
                    valueAnimator.onStep(sVGADrawable.getCurrentFrame(), currentFrame);
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    private final void onAnimationEnd(Animator animator) {
        this.isAnimating = false;
        stopAnimation();
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (!(this.clearsAfterStop || sVGADrawable == null)) {
            SVGAImageView$FillMode sVGAImageView$FillMode = this.fillMode;
            if (sVGAImageView$FillMode == SVGAImageView$FillMode.Backward) {
                sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(this.mStartFrame);
            } else if (sVGAImageView$FillMode == SVGAImageView$FillMode.Forward) {
                sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(this.mEndFrame);
            }
        }
        if (this.clearsAfterStop) {
            if (animator == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.animation.ValueAnimator");
            } else if (((ValueAnimator) animator).getRepeatCount() <= null) {
                clear();
            }
        }
        animator = this.callback;
        if (animator != null) {
            animator.onFinished();
        }
    }

    public final void clear() {
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(true);
        }
        sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.clear();
        }
        setImageDrawable(null);
    }

    public final void pauseAnimation() {
        stopAnimation(false);
        SVGACallback sVGACallback = this.callback;
        if (sVGACallback != null) {
            sVGACallback.onPause();
        }
    }

    public final void stopAnimation() {
        stopAnimation(this.clearsAfterStop);
    }

    public final void stopAnimation(boolean z) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(z);
        }
    }

    public final void setVideoItem(@Nullable SVGAVideoEntity sVGAVideoEntity) {
        setVideoItem(sVGAVideoEntity, new SVGADynamicEntity());
    }

    public final void setVideoItem(@Nullable SVGAVideoEntity sVGAVideoEntity, @Nullable SVGADynamicEntity sVGADynamicEntity) {
        if (sVGAVideoEntity == null) {
            setImageDrawable(null);
            return;
        }
        if (sVGADynamicEntity == null) {
            sVGADynamicEntity = new SVGADynamicEntity();
        }
        Drawable sVGADrawable = new SVGADrawable(sVGAVideoEntity, sVGADynamicEntity);
        sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(this.clearsAfterStop);
        setImageDrawable(sVGADrawable);
    }

    public final void stepToFrame(int i, boolean z) {
        pauseAnimation();
        SVGADrawable sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(i);
            if (z) {
                startAnimation();
                z = this.mAnimator;
                if (z) {
                    z.setCurrentPlayTime((long) (Math.max(0.0f, Math.min(1.0f, ((float) i) / ((float) sVGADrawable.getVideoItem().getFrames()))) * ((float) z.getDuration())));
                }
            }
        }
    }

    public final void stepToPercentage(double d, boolean z) {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof SVGADrawable)) {
            drawable = null;
        }
        SVGADrawable sVGADrawable = (SVGADrawable) drawable;
        if (sVGADrawable != null) {
            double frames = (double) sVGADrawable.getVideoItem().getFrames();
            Double.isNaN(frames);
            d = (int) (frames * d);
            if (d >= sVGADrawable.getVideoItem().getFrames() && d > null) {
                d = sVGADrawable.getVideoItem().getFrames() - 1;
            }
            stepToFrame(d, z);
        }
    }

    public final void setOnAnimKeyClickListener(@NotNull SVGAClickAreaListener sVGAClickAreaListener) {
        Intrinsics.checkNotNullParameter(sVGAClickAreaListener, "clickListener");
        this.mItemClickAreaListener = sVGAClickAreaListener;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                SVGADrawable sVGADrawable = getSVGADrawable();
                if (sVGADrawable == null) {
                    return false;
                }
                for (Entry entry : sVGADrawable.getDynamicItem().getMClickMap$TomatoLiveLibrary_zmRelease().entrySet()) {
                    String str = (String) entry.getKey();
                    int[] iArr = (int[]) entry.getValue();
                    if (motionEvent.getX() >= ((float) iArr[0]) && motionEvent.getX() <= ((float) iArr[2]) && motionEvent.getY() >= ((float) iArr[1]) && motionEvent.getY() <= ((float) iArr[3])) {
                        SVGAClickAreaListener sVGAClickAreaListener = this.mItemClickAreaListener;
                        if (sVGAClickAreaListener != null) {
                            sVGAClickAreaListener.onClick(str);
                            return true;
                        }
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation(true);
        if (this.clearsAfterDetached) {
            clear();
        }
    }
}
