package com.niming.weipa.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WebBackImage.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 ;2\u00020\u0001:\u0003;<=B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u00101\u001a\u000202J\b\u00103\u001a\u000202H\u0004J\u0006\u00104\u001a\u00020\u0007J\b\u00105\u001a\u000202H\u0002J\u000e\u00106\u001a\u0002022\u0006\u0010 \u001a\u00020!J\u0006\u00107\u001a\u000202J\b\u00108\u001a\u000202H\u0002J\u000e\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0018\u000100R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, m3936d2 = {"Lcom/niming/weipa/widget/WebBackImage;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isDrag", "", "iv_finish", "Landroid/widget/ImageView;", "getIv_finish", "()Landroid/widget/ImageView;", "setIv_finish", "(Landroid/widget/ImageView;)V", "iv_wait", "getIv_wait", "setIv_wait", "lastX", "lastY", "mVideoPlayViewTimer", "Ljava/util/Timer;", "getMVideoPlayViewTimer", "()Ljava/util/Timer;", "setMVideoPlayViewTimer", "(Ljava/util/Timer;)V", "marginBottom", "marginLeft", "marginRight", "marginTop", "onFinishClick", "Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;", "getOnFinishClick", "()Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;", "setOnFinishClick", "(Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;)V", "parent", "Landroid/view/ViewGroup;", "parentHeight", "parentWidth", "status", "getStatus", "()I", "setStatus", "(I)V", "videoPlayViewTimerTask", "Lcom/niming/weipa/widget/WebBackImage$VideoPlayViewTimerTask;", "cancelAnim", "", "cancelVideoPlayingViewTimer", "getStatuss", "init", "setOnFinishClickListener", "startAnim", "startChangeViewTimer", "startImageAnim", "statuss", "Companion", "OnFinishClick", "VideoPlayViewTimerTask", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class WebBackImage extends FrameLayout {

    /* renamed from: c */
    public static final int f29385c = 1;

    /* renamed from: d */
    public static final int f29386d = 2;

    /* renamed from: e */
    public static final C5554a f29387e = new C5554a(null);
    @NotNull

    /* renamed from: a */
    public ImageView f29388a;
    @NotNull

    /* renamed from: b */
    public ImageView f29389b;

    /* renamed from: f */
    private int f29390f;

    /* renamed from: g */
    private int f29391g;

    /* renamed from: h */
    private boolean f29392h;

    /* renamed from: i */
    private ViewGroup f29393i;

    /* renamed from: j */
    private int f29394j;

    /* renamed from: k */
    private int f29395k;

    /* renamed from: l */
    private int f29396l;

    /* renamed from: m */
    private int f29397m;

    /* renamed from: n */
    private int f29398n;

    /* renamed from: o */
    private int f29399o;

    /* renamed from: p */
    private int f29400p;
    @Nullable

    /* renamed from: q */
    private AbstractC5555b f29401q;
    @Nullable

    /* renamed from: r */
    private Timer f29402r;

    /* renamed from: s */
    private C5556c f29403s;

    /* renamed from: t */
    private HashMap f29404t;

    /* compiled from: WebBackImage.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m3936d2 = {"Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;", "", "onFinishClick", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5555b {
        /* renamed from: a */
        void mo6198a();
    }

    @JvmOverloads
    public WebBackImage(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public WebBackImage(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: b */
    public View m6203b(int i) {
        if (this.f29404t == null) {
            this.f29404t = new HashMap();
        }
        View view = (View) this.f29404t.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29404t.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m6201d() {
        HashMap hashMap = this.f29404t;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ WebBackImage(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WebBackImage(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f29400p = 2;
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_web_back_image, (ViewGroup) this, true);
        View findViewById = inflate.findViewById(R.id.iv_wait);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.iv_wait)");
        this.f29388a = (ImageView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.iv_finish);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.iv_finish)");
        this.f29389b = (ImageView) findViewById2;
        ImageView imageView = this.f29388a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_wait");
        }
        imageView.setImageResource(R.drawable.icon_finish_pre);
        ImageView imageView2 = this.f29389b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView2.setImageResource(R.drawable.icon_finish);
        this.f29400p = 2;
        ImageView imageView3 = this.f29389b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView3.setVisibility(4);
        ImageView imageView4 = this.f29388a;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_wait");
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.WebBackImage.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (WebBackImage.this.getStatus()) {
                    case 1:
                        WebBackImage.this.m6205a(2);
                        return;
                    case 2:
                        WebBackImage.this.m6205a(1);
                        return;
                    default:
                        return;
                }
            }
        });
        ImageView imageView5 = this.f29389b;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.WebBackImage.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5555b onFinishClick = WebBackImage.this.getOnFinishClick();
                if (onFinishClick != null) {
                    onFinishClick.mo6198a();
                }
            }
        });
        m6200e();
    }

    @NotNull
    public final ImageView getIv_wait() {
        ImageView imageView = this.f29388a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_wait");
        }
        return imageView;
    }

    public final void setIv_wait(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f29388a = imageView;
    }

    @NotNull
    public final ImageView getIv_finish() {
        ImageView imageView = this.f29389b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        return imageView;
    }

    public final void setIv_finish(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f29389b = imageView;
    }

    /* compiled from: WebBackImage.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3936d2 = {"Lcom/niming/weipa/widget/WebBackImage$Companion;", "", "()V", "status_closed", "", "status_open", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$a */
    /* loaded from: classes2.dex */
    public static final class C5554a {
        private C5554a() {
        }

        public /* synthetic */ C5554a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getStatus() {
        return this.f29400p;
    }

    public final void setStatus(int i) {
        this.f29400p = i;
    }

    @Nullable
    public final AbstractC5555b getOnFinishClick() {
        return this.f29401q;
    }

    public final void setOnFinishClick(@Nullable AbstractC5555b bVar) {
        this.f29401q = bVar;
    }

    public final void setOnFinishClickListener(@NotNull AbstractC5555b onFinishClick) {
        Intrinsics.checkParameterIsNotNull(onFinishClick, "onFinishClick");
        this.f29401q = onFinishClick;
    }

    /* renamed from: e */
    private final void m6200e() {
        this.f29394j = ConvertUtils.m26054a(0.0f);
        this.f29395k = ConvertUtils.m26054a(20.0f);
        this.f29396l = ConvertUtils.m26054a(0.0f);
        this.f29397m = ConvertUtils.m26054a(15.0f);
    }

    public final int getStatuss() {
        return this.f29400p;
    }

    /* renamed from: a */
    public final void m6205a(int i) {
        m6202c();
        if (i == 1) {
            m6199f();
            m6206a();
            this.f29400p = 1;
            return;
        }
        m6204b();
        this.f29400p = 2;
    }

    /* renamed from: a */
    public final void m6206a() {
        AnimatorSet animatorSet = new AnimatorSet();
        ImageView imageView = this.f29389b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, 170.0f);
        ImageView imageView2 = this.f29389b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "rotation", 0.0f, 360.0f);
        ImageView imageView3 = this.f29389b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(imageView3, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(200L);
        ImageView imageView4 = this.f29389b;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView4.setVisibility(0);
        animatorSet.addListener(new C5559e());
        animatorSet.start();
    }

    /* compiled from: WebBackImage.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, m3936d2 = {"com/niming/weipa/widget/WebBackImage$startAnim$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$e */
    /* loaded from: classes2.dex */
    public static final class C5559e implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@Nullable Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        C5559e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@Nullable Animator animator) {
            WebBackImage.this.getIv_wait().setEnabled(false);
            WebBackImage.this.getIv_finish().setEnabled(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@Nullable Animator animator) {
            WebBackImage.this.getIv_wait().setEnabled(true);
            WebBackImage.this.getIv_finish().setEnabled(true);
        }
    }

    /* renamed from: b */
    public final void m6204b() {
        AnimatorSet animatorSet = new AnimatorSet();
        ImageView imageView = this.f29389b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationX", 170.0f, 0.0f);
        ImageView imageView2 = this.f29389b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "rotation", 360.0f, 0.0f);
        ImageView imageView3 = this.f29389b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(imageView3, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new C5558d());
        animatorSet.start();
    }

    /* compiled from: WebBackImage.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, m3936d2 = {"com/niming/weipa/widget/WebBackImage$cancelAnim$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$d */
    /* loaded from: classes2.dex */
    public static final class C5558d implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@Nullable Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@Nullable Animator animator) {
        }

        C5558d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@Nullable Animator animator) {
            WebBackImage.this.getIv_finish().setVisibility(4);
        }
    }

    @Nullable
    protected final Timer getMVideoPlayViewTimer() {
        return this.f29402r;
    }

    protected final void setMVideoPlayViewTimer(@Nullable Timer timer) {
        this.f29402r = timer;
    }

    /* renamed from: f */
    private final void m6199f() {
        this.f29402r = new Timer();
        this.f29403s = new C5556c();
        Timer timer = this.f29402r;
        if (timer == null) {
            Intrinsics.throwNpe();
        }
        timer.schedule(this.f29403s, 3000L);
    }

    /* renamed from: c */
    protected final void m6202c() {
        Timer timer = this.f29402r;
        if (timer != null) {
            if (timer == null) {
                Intrinsics.throwNpe();
            }
            timer.cancel();
            this.f29402r = null;
        }
        C5556c cVar = this.f29403s;
        if (cVar != null) {
            if (cVar == null) {
                Intrinsics.throwNpe();
            }
            cVar.cancel();
            this.f29403s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebBackImage.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/widget/WebBackImage$VideoPlayViewTimerTask;", "Ljava/util/TimerTask;", "(Lcom/niming/weipa/widget/WebBackImage;)V", "run", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$c */
    /* loaded from: classes2.dex */
    public final class C5556c extends TimerTask {
        public C5556c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            WebBackImage.this.setStatus(2);
            WebBackImage.this.getHandler().post(new RunnableC5557a());
        }

        /* compiled from: WebBackImage.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "", "run"}, m3935k = 3, m3934mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.widget.WebBackImage$c$a */
        /* loaded from: classes2.dex */
        static final class RunnableC5557a implements Runnable {
            RunnableC5557a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WebBackImage.this.m6204b();
            }
        }
    }
}
