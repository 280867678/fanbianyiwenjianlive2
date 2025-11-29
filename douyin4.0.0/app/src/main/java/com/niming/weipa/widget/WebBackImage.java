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
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 ;2\u00020\u0001:\u0003;<=B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u00101\u001a\u000202J\b\u00103\u001a\u000202H\u0004J\u0006\u00104\u001a\u00020\u0007J\b\u00105\u001a\u000202H\u0002J\u000e\u00106\u001a\u0002022\u0006\u0010 \u001a\u00020!J\u0006\u00107\u001a\u000202J\b\u00108\u001a\u000202H\u0002J\u000e\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0018\u000100R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, m3940d2 = {"Lcom/niming/weipa/widget/WebBackImage;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isDrag", "", "iv_finish", "Landroid/widget/ImageView;", "getIv_finish", "()Landroid/widget/ImageView;", "setIv_finish", "(Landroid/widget/ImageView;)V", "iv_wait", "getIv_wait", "setIv_wait", "lastX", "lastY", "mVideoPlayViewTimer", "Ljava/util/Timer;", "getMVideoPlayViewTimer", "()Ljava/util/Timer;", "setMVideoPlayViewTimer", "(Ljava/util/Timer;)V", "marginBottom", "marginLeft", "marginRight", "marginTop", "onFinishClick", "Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;", "getOnFinishClick", "()Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;", "setOnFinishClick", "(Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;)V", "parent", "Landroid/view/ViewGroup;", "parentHeight", "parentWidth", "status", "getStatus", "()I", "setStatus", "(I)V", "videoPlayViewTimerTask", "Lcom/niming/weipa/widget/WebBackImage$VideoPlayViewTimerTask;", "cancelAnim", "", "cancelVideoPlayingViewTimer", "getStatuss", "init", "setOnFinishClickListener", "startAnim", "startChangeViewTimer", "startImageAnim", "statuss", "Companion", "OnFinishClick", "VideoPlayViewTimerTask", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class WebBackImage extends FrameLayout {

    /* renamed from: c */
    public static final int f32981c = 1;

    /* renamed from: d */
    public static final int f32982d = 2;

    /* renamed from: e */
    public static final C6613a f32983e = new C6613a(null);
    @NotNull

    /* renamed from: a */
    public ImageView f32984a;
    @NotNull

    /* renamed from: b */
    public ImageView f32985b;

    /* renamed from: f */
    private int f32986f;

    /* renamed from: g */
    private int f32987g;

    /* renamed from: h */
    private boolean f32988h;

    /* renamed from: i */
    private ViewGroup f32989i;

    /* renamed from: j */
    private int f32990j;

    /* renamed from: k */
    private int f32991k;

    /* renamed from: l */
    private int f32992l;

    /* renamed from: m */
    private int f32993m;

    /* renamed from: n */
    private int f32994n;

    /* renamed from: o */
    private int f32995o;

    /* renamed from: p */
    private int f32996p;
    @Nullable

    /* renamed from: q */
    private AbstractC6614b f32997q;
    @Nullable

    /* renamed from: r */
    private Timer f32998r;

    /* renamed from: s */
    private C6615c f32999s;

    /* renamed from: t */
    private HashMap f33000t;

    /* compiled from: WebBackImage.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m3940d2 = {"Lcom/niming/weipa/widget/WebBackImage$OnFinishClick;", "", "onFinishClick", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6614b {
        /* renamed from: a */
        void m6151a();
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
    public View m6156b(int i) {
        if (this.f33000t == null) {
            this.f33000t = new HashMap();
        }
        View view = (View) this.f33000t.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f33000t.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m6154d() {
        HashMap hashMap = this.f33000t;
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
        this.f32996p = 2;
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_web_back_image, (ViewGroup) this, true);
        View findViewById = inflate.findViewById(R.id.iv_wait);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.iv_wait)");
        this.f32984a = (ImageView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.iv_finish);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.iv_finish)");
        this.f32985b = (ImageView) findViewById2;
        ImageView imageView = this.f32984a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_wait");
        }
        imageView.setImageResource(R.drawable.icon_finish_pre);
        ImageView imageView2 = this.f32985b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView2.setImageResource(R.drawable.icon_finish);
        this.f32996p = 2;
        ImageView imageView3 = this.f32985b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView3.setVisibility(4);
        ImageView imageView4 = this.f32984a;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_wait");
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.WebBackImage.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (WebBackImage.this.getStatus()) {
                    case 1:
                        WebBackImage.this.m6158a(2);
                        return;
                    case 2:
                        WebBackImage.this.m6158a(1);
                        return;
                    default:
                        return;
                }
            }
        });
        ImageView imageView5 = this.f32985b;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.WebBackImage.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC6614b onFinishClick = WebBackImage.this.getOnFinishClick();
                if (onFinishClick != null) {
                    onFinishClick.m6151a();
                }
            }
        });
        m6153e();
    }

    @NotNull
    public final ImageView getIv_wait() {
        ImageView imageView = this.f32984a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_wait");
        }
        return imageView;
    }

    public final void setIv_wait(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f32984a = imageView;
    }

    @NotNull
    public final ImageView getIv_finish() {
        ImageView imageView = this.f32985b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        return imageView;
    }

    public final void setIv_finish(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f32985b = imageView;
    }

    /* compiled from: WebBackImage.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/widget/WebBackImage$Companion;", "", "()V", "status_closed", "", "status_open", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$a */
    /* loaded from: classes2.dex */
    public static final class C6613a {
        private C6613a() {
        }

        public /* synthetic */ C6613a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getStatus() {
        return this.f32996p;
    }

    public final void setStatus(int i) {
        this.f32996p = i;
    }

    @Nullable
    public final AbstractC6614b getOnFinishClick() {
        return this.f32997q;
    }

    public final void setOnFinishClick(@Nullable AbstractC6614b bVar) {
        this.f32997q = bVar;
    }

    public final void setOnFinishClickListener(@NotNull AbstractC6614b onFinishClick) {
        Intrinsics.checkParameterIsNotNull(onFinishClick, "onFinishClick");
        this.f32997q = onFinishClick;
    }

    /* renamed from: e */
    private final void m6153e() {
        this.f32990j = ConvertUtils.m29091a(0.0f);
        this.f32991k = ConvertUtils.m29091a(20.0f);
        this.f32992l = ConvertUtils.m29091a(0.0f);
        this.f32993m = ConvertUtils.m29091a(15.0f);
    }

    public final int getStatuss() {
        return this.f32996p;
    }

    /* renamed from: a */
    public final void m6158a(int i) {
        m6155c();
        if (i == 1) {
            m6152f();
            m6159a();
            this.f32996p = 1;
            return;
        }
        m6157b();
        this.f32996p = 2;
    }

    /* renamed from: a */
    public final void m6159a() {
        AnimatorSet animatorSet = new AnimatorSet();
        ImageView imageView = this.f32985b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, 170.0f);
        ImageView imageView2 = this.f32985b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "rotation", 0.0f, 360.0f);
        ImageView imageView3 = this.f32985b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(imageView3, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(200L);
        ImageView imageView4 = this.f32985b;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        imageView4.setVisibility(0);
        animatorSet.addListener(new C6618e());
        animatorSet.start();
    }

    /* compiled from: WebBackImage.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/widget/WebBackImage$startAnim$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$e */
    /* loaded from: classes2.dex */
    public static final class C6618e implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@Nullable Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        C6618e() {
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
    public final void m6157b() {
        AnimatorSet animatorSet = new AnimatorSet();
        ImageView imageView = this.f32985b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationX", 170.0f, 0.0f);
        ImageView imageView2 = this.f32985b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "rotation", 360.0f, 0.0f);
        ImageView imageView3 = this.f32985b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_finish");
        }
        animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(imageView3, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new C6617d());
        animatorSet.start();
    }

    /* compiled from: WebBackImage.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/widget/WebBackImage$cancelAnim$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$d */
    /* loaded from: classes2.dex */
    public static final class C6617d implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@Nullable Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@Nullable Animator animator) {
        }

        C6617d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@Nullable Animator animator) {
            WebBackImage.this.getIv_finish().setVisibility(4);
        }
    }

    @Nullable
    protected final Timer getMVideoPlayViewTimer() {
        return this.f32998r;
    }

    protected final void setMVideoPlayViewTimer(@Nullable Timer timer) {
        this.f32998r = timer;
    }

    /* renamed from: f */
    private final void m6152f() {
        this.f32998r = new Timer();
        this.f32999s = new C6615c();
        Timer timer = this.f32998r;
        if (timer == null) {
            Intrinsics.throwNpe();
        }
        timer.schedule(this.f32999s, 3000L);
    }

    /* renamed from: c */
    protected final void m6155c() {
        Timer timer = this.f32998r;
        if (timer != null) {
            if (timer == null) {
                Intrinsics.throwNpe();
            }
            timer.cancel();
            this.f32998r = null;
        }
        C6615c cVar = this.f32999s;
        if (cVar != null) {
            if (cVar == null) {
                Intrinsics.throwNpe();
            }
            cVar.cancel();
            this.f32999s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebBackImage.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/widget/WebBackImage$VideoPlayViewTimerTask;", "Ljava/util/TimerTask;", "(Lcom/niming/weipa/widget/WebBackImage;)V", "run", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.WebBackImage$c */
    /* loaded from: classes2.dex */
    public final class C6615c extends TimerTask {
        public C6615c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            WebBackImage.this.setStatus(2);
            WebBackImage.this.getHandler().post(new RunnableC6616a());
        }

        /* compiled from: WebBackImage.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.widget.WebBackImage$c$a */
        /* loaded from: classes2.dex */
        static final class RunnableC6616a implements Runnable {
            RunnableC6616a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WebBackImage.this.m6157b();
            }
        }
    }
}
