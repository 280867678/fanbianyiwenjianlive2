package com.niming.weipa.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.ImageLoadingView;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p276b.OnDragChangeListener;
import com.lxj.xpopup.p276b.OnSrcViewUpdateListener;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import com.lxj.xpopup.p277c.XPopupUtils;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.IndicatorCirclePointsLayout;
import com.lxj.xpopup.widget.PhotoViewContainer;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengVideoView;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMViewerPopupView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¢\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010{\u001a\u00020|H\u0002J\u0010\u0010}\u001a\u00020|2\u0006\u0010~\u001a\u00020\u000eH\u0002J\b\u0010\u007f\u001a\u00020|H\u0016J\t\u0010\u0080\u0001\u001a\u00020|H\u0014J\t\u0010\u0081\u0001\u001a\u00020|H\u0016J\t\u0010\u0082\u0001\u001a\u00020|H\u0016J\t\u0010\u0083\u0001\u001a\u00020\u000eH\u0016J\t\u0010\u0084\u0001\u001a\u00020\u000eH\u0014J\t\u0010\u0085\u0001\u001a\u00020|H\u0014J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)J\u000f\u0010-\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020)J\u000f\u0010/\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020)J\u000f\u0010\u0087\u0001\u001a\u00020\u00002\u0006\u00101\u001a\u00020)J\u0012\u0010\u0088\u0001\u001a\u00020|2\u0007\u0010\u0089\u0001\u001a\u00020\u001dH\u0016J\t\u0010\u008a\u0001\u001a\u00020|H\u0014J&\u0010\u008b\u0001\u001a\u00020|2\u0007\u0010\u008c\u0001\u001a\u00020\u000e2\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016J\u0012\u0010\u0090\u0001\u001a\u00020|2\u0007\u0010\u0091\u0001\u001a\u00020)H\u0016J\t\u0010\u0092\u0001\u001a\u00020|H\u0016J\t\u0010\u0093\u0001\u001a\u00020|H\u0004J\u0015\u0010\u0094\u0001\u001a\u00020\u00002\f\u0010t\u001a\b\u0012\u0004\u0012\u00020v0uJ\u0010\u0010\u0095\u0001\u001a\u00020|2\u0007\u0010\u0096\u0001\u001a\u00020\u000eJ\u000f\u0010F\u001a\u00020\u00002\u0007\u0010\u0097\u0001\u001a\u00020\u000eJ\u000f\u0010I\u001a\u00020\u00002\u0007\u0010\u0098\u0001\u001a\u00020\u000eJ\u000f\u0010L\u001a\u00020\u00002\u0007\u0010\u0099\u0001\u001a\u00020\u000eJ\u001a\u0010\u009a\u0001\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010`2\u0007\u0010\u009b\u0001\u001a\u00020vJ\u0019\u0010c\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010`2\u0007\u0010\u009c\u0001\u001a\u00020\u000eJ\u0010\u0010i\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010fJ\u0011\u0010\u009d\u0001\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010#J\t\u0010\u009e\u0001\u001a\u00020|H\u0002J\u0010\u0010\u009f\u0001\u001a\u00020|2\u0007\u0010\u0086\u0001\u001a\u00020)J\t\u0010 \u0001\u001a\u00020|H\u0002J\u0011\u0010¡\u0001\u001a\u00020|2\b\u0010_\u001a\u0004\u0018\u00010`R\u001a\u0010\u0007\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001a\u0010/\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001a\u00101\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u0011\u00103\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b3\u0010\u0010R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u000109X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0010\"\u0004\bF\u0010\u0012R\u001a\u0010G\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0010\"\u0004\bI\u0010\u0012R\u001a\u0010J\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0010\"\u0004\bL\u0010\u0012R\u001c\u0010M\u001a\u0004\u0018\u00010NX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001c\u0010Y\u001a\u0004\u0018\u00010ZX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001c\u0010_\u001a\u0004\u0018\u00010`X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001c\u0010e\u001a\u0004\u0018\u00010fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001c\u0010k\u001a\u0004\u0018\u00010lX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001c\u0010q\u001a\u0004\u0018\u00010lX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR \u0010t\u001a\b\u0012\u0004\u0012\u00020v0uX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006£\u0001"}, m3940d2 = {"Lcom/niming/weipa/widget/MMViewerPopupView;", "Lcom/lxj/xpopup/core/BasePopupView;", "Lcom/lxj/xpopup/interfaces/OnDragChangeListener;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "argbEvaluator", "Landroid/animation/ArgbEvaluator;", "getArgbEvaluator", "()Landroid/animation/ArgbEvaluator;", "setArgbEvaluator", "(Landroid/animation/ArgbEvaluator;)V", "bgColor", "", "getBgColor", "()I", "setBgColor", "(I)V", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "curentPosition", "getCurentPosition", "setCurentPosition", "customView", "Landroid/view/View;", "getCustomView", "()Landroid/view/View;", "setCustomView", "(Landroid/view/View;)V", "imageLoader", "Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "getImageLoader", "()Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "setImageLoader", "(Lcom/lxj/xpopup/interfaces/XPopupImageLoader;)V", "isInfinite", "", "()Z", "setInfinite", "(Z)V", "isShowIndicator", "setShowIndicator", "isShowPlaceholder", "setShowPlaceholder", "isShowSaveBtn", "setShowSaveBtn", "isVisible", "mIndicator", "Lcom/lxj/xpopup/widget/IndicatorCirclePointsLayout;", "mLoadingView", "Lcom/lxj/xpopup/core/ImageLoadingView;", "pager", "Lcom/lxj/xpopup/widget/HackyViewPager;", "getPager", "()Lcom/lxj/xpopup/widget/HackyViewPager;", "setPager", "(Lcom/lxj/xpopup/widget/HackyViewPager;)V", "photoViewContainer", "Lcom/lxj/xpopup/widget/PhotoViewContainer;", "getPhotoViewContainer", "()Lcom/lxj/xpopup/widget/PhotoViewContainer;", "setPhotoViewContainer", "(Lcom/lxj/xpopup/widget/PhotoViewContainer;)V", "placeholderColor", "getPlaceholderColor", "setPlaceholderColor", "placeholderRadius", "getPlaceholderRadius", "setPlaceholderRadius", "placeholderStrokeColor", "getPlaceholderStrokeColor", "setPlaceholderStrokeColor", "placeholderView", "Lcom/lxj/xpopup/widget/BlankView;", "getPlaceholderView", "()Lcom/lxj/xpopup/widget/BlankView;", "setPlaceholderView", "(Lcom/lxj/xpopup/widget/BlankView;)V", "rect", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "snapshotView", "Lcom/lxj/xpopup/photoview/PhotoView;", "getSnapshotView", "()Lcom/lxj/xpopup/photoview/PhotoView;", "setSnapshotView", "(Lcom/lxj/xpopup/photoview/PhotoView;)V", "srcView", "Landroid/widget/ImageView;", "getSrcView", "()Landroid/widget/ImageView;", "setSrcView", "(Landroid/widget/ImageView;)V", "srcViewUpdateListener", "Lcom/lxj/xpopup/interfaces/OnSrcViewUpdateListener;", "getSrcViewUpdateListener", "()Lcom/lxj/xpopup/interfaces/OnSrcViewUpdateListener;", "setSrcViewUpdateListener", "(Lcom/lxj/xpopup/interfaces/OnSrcViewUpdateListener;)V", "tv_pager_indicator", "Landroid/widget/TextView;", "getTv_pager_indicator", "()Landroid/widget/TextView;", "setTv_pager_indicator", "(Landroid/widget/TextView;)V", "tv_save", "getTv_save", "setTv_save", "urls", "", "", "getUrls", "()Ljava/util/List;", "setUrls", "(Ljava/util/List;)V", "addOrUpdateSnapshot", "", "animateShadowBg", "endColor", "dismiss", "doAfterShow", "doDismissAnimation", "doShowAnimation", "getAnimationDuration", "getPopupLayoutId", "initPopupContent", "isShow", "isShowSaveButton", "onClick", "v", "onDismiss", "onDragChange", "dy", "scale", "", Progress.FRACTION, "onHorizontalChange", "isLeft", "onRelease", "save", "setImageUrls", "setLoadingProgress", NotificationCompat.f4168al, TtmlNode.f19485z, "radius", "strokeColor", "setSingleSrcView", "url", "position", "setXPopupImageLoader", "setupPlaceholder", "showLoadingProgress", "showPagerIndicator", "updateSrcView", "PhotoViewAdapter", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class MMViewerPopupView extends BasePopupView implements View.OnClickListener, OnDragChangeListener {
    @Nullable

    /* renamed from: A */
    private View f32833A;

    /* renamed from: C */
    private IndicatorCirclePointsLayout f32835C;

    /* renamed from: D */
    private ImageLoadingView f32836D;

    /* renamed from: E */
    private HashMap f32837E;
    @NotNull

    /* renamed from: a */
    private FrameLayout f32838a;
    @Nullable

    /* renamed from: b */
    private PhotoViewContainer f32839b;
    @Nullable

    /* renamed from: c */
    private BlankView f32840c;
    @Nullable

    /* renamed from: d */
    private TextView f32841d;
    @Nullable

    /* renamed from: e */
    private TextView f32842e;
    @Nullable

    /* renamed from: f */
    private HackyViewPager f32843f;
    @Nullable

    /* renamed from: i */
    private XPopupImageLoader f32846i;
    @Nullable

    /* renamed from: j */
    private OnSrcViewUpdateListener f32847j;

    /* renamed from: p */
    private int f32848p;
    @Nullable

    /* renamed from: q */
    private Rect f32849q;
    @Nullable

    /* renamed from: r */
    private ImageView f32850r;
    @Nullable

    /* renamed from: s */
    private PhotoView f32851s;

    /* renamed from: t */
    private boolean f32852t;

    /* renamed from: z */
    private boolean f32858z;
    @NotNull

    /* renamed from: g */
    private ArgbEvaluator f32844g = new ArgbEvaluator();
    @NotNull

    /* renamed from: h */
    private List<String> f32845h = new ArrayList();

    /* renamed from: u */
    private int f32853u = -1;

    /* renamed from: v */
    private int f32854v = -1;

    /* renamed from: w */
    private int f32855w = -1;

    /* renamed from: x */
    private boolean f32856x = true;

    /* renamed from: y */
    private boolean f32857y = true;

    /* renamed from: B */
    private int f32834B = Color.rgb(32, 36, 46);

    /* renamed from: A */
    public void m6318A() {
        HashMap hashMap = this.f32837E;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: d */
    public View m6295d(int i) {
        if (this.f32837E == null) {
            this.f32837E = new HashMap();
        }
        View view = (View) this.f32837E.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32837E.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo6290g() {
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: g */
    public void mo6289g(boolean z) {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return R.layout._xpopup_mm_viewer_popup_view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMViewerPopupView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        View findViewById = findViewById(R.id.container);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.container)");
        this.f32838a = (FrameLayout) findViewById;
        if (getImplLayoutId() > 0) {
            this.f32833A = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f32838a, false);
            View view = this.f32833A;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = this.f32833A;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
            this.f32838a.addView(this.f32833A);
        }
    }

    @NotNull
    protected final FrameLayout getContainer() {
        return this.f32838a;
    }

    protected final void setContainer(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkParameterIsNotNull(frameLayout, "<set-?>");
        this.f32838a = frameLayout;
    }

    @Nullable
    protected final PhotoViewContainer getPhotoViewContainer() {
        return this.f32839b;
    }

    protected final void setPhotoViewContainer(@Nullable PhotoViewContainer photoViewContainer) {
        this.f32839b = photoViewContainer;
    }

    @Nullable
    protected final BlankView getPlaceholderView() {
        return this.f32840c;
    }

    protected final void setPlaceholderView(@Nullable BlankView blankView) {
        this.f32840c = blankView;
    }

    @Nullable
    protected final TextView getTv_pager_indicator() {
        return this.f32841d;
    }

    protected final void setTv_pager_indicator(@Nullable TextView textView) {
        this.f32841d = textView;
    }

    @Nullable
    protected final TextView getTv_save() {
        return this.f32842e;
    }

    protected final void setTv_save(@Nullable TextView textView) {
        this.f32842e = textView;
    }

    @Nullable
    protected final HackyViewPager getPager() {
        return this.f32843f;
    }

    protected final void setPager(@Nullable HackyViewPager hackyViewPager) {
        this.f32843f = hackyViewPager;
    }

    @NotNull
    protected final ArgbEvaluator getArgbEvaluator() {
        return this.f32844g;
    }

    protected final void setArgbEvaluator(@NotNull ArgbEvaluator argbEvaluator) {
        Intrinsics.checkParameterIsNotNull(argbEvaluator, "<set-?>");
        this.f32844g = argbEvaluator;
    }

    @NotNull
    protected final List<String> getUrls() {
        return this.f32845h;
    }

    protected final void setUrls(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f32845h = list;
    }

    @Nullable
    protected final XPopupImageLoader getImageLoader() {
        return this.f32846i;
    }

    protected final void setImageLoader(@Nullable XPopupImageLoader kVar) {
        this.f32846i = kVar;
    }

    @Nullable
    protected final OnSrcViewUpdateListener getSrcViewUpdateListener() {
        return this.f32847j;
    }

    protected final void setSrcViewUpdateListener(@Nullable OnSrcViewUpdateListener hVar) {
        this.f32847j = hVar;
    }

    protected final int getCurentPosition() {
        return this.f32848p;
    }

    protected final void setCurentPosition(int i) {
        this.f32848p = i;
    }

    @Nullable
    protected final Rect getRect() {
        return this.f32849q;
    }

    protected final void setRect(@Nullable Rect rect) {
        this.f32849q = rect;
    }

    @Nullable
    protected final ImageView getSrcView() {
        return this.f32850r;
    }

    protected final void setSrcView(@Nullable ImageView imageView) {
        this.f32850r = imageView;
    }

    @Nullable
    protected final PhotoView getSnapshotView() {
        return this.f32851s;
    }

    protected final void setSnapshotView(@Nullable PhotoView photoView) {
        this.f32851s = photoView;
    }

    /* renamed from: c */
    protected final boolean m6299c() {
        return this.f32852t;
    }

    protected final void setShowPlaceholder(boolean z) {
        this.f32852t = z;
    }

    protected final int getPlaceholderColor() {
        return this.f32853u;
    }

    protected final void setPlaceholderColor(int i) {
        this.f32853u = i;
    }

    protected final int getPlaceholderStrokeColor() {
        return this.f32854v;
    }

    protected final void setPlaceholderStrokeColor(int i) {
        this.f32854v = i;
    }

    protected final int getPlaceholderRadius() {
        return this.f32855w;
    }

    protected final void setPlaceholderRadius(int i) {
        this.f32855w = i;
    }

    protected final void setShowSaveBtn(boolean z) {
        this.f32856x = z;
    }

    /* renamed from: v */
    protected final boolean m6283v() {
        return this.f32856x;
    }

    protected final void setShowIndicator(boolean z) {
        this.f32857y = z;
    }

    /* renamed from: w */
    protected final boolean m6282w() {
        return this.f32857y;
    }

    protected final void setInfinite(boolean z) {
        this.f32858z = z;
    }

    /* renamed from: x */
    protected final boolean m6281x() {
        return this.f32858z;
    }

    @Nullable
    protected final View getCustomView() {
        return this.f32833A;
    }

    protected final void setCustomView(@Nullable View view) {
        this.f32833A = view;
    }

    protected final int getBgColor() {
        return this.f32834B;
    }

    protected final void setBgColor(int i) {
        this.f32834B = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        TextView textView;
        HackyViewPager hackyViewPager;
        super.mo6314a();
        this.f32841d = (TextView) findViewById(R.id.tv_pager_indicator);
        this.f32836D = (ImageLoadingView) findViewById(R.id.loading_view);
        ImageLoadingView imageLoadingView = this.f32836D;
        if (imageLoadingView != null) {
            imageLoadingView.m13048a();
        }
        this.f32835C = (IndicatorCirclePointsLayout) findViewById(R.id.indicator);
        this.f32842e = (TextView) findViewById(R.id.tv_save);
        this.f32840c = (BlankView) findViewById(R.id.placeholderView);
        this.f32839b = (PhotoViewContainer) findViewById(R.id.photoViewContainer);
        PhotoViewContainer photoViewContainer = this.f32839b;
        if (photoViewContainer != null) {
            photoViewContainer.setOnDragChangeListener(this);
        }
        this.f32843f = (HackyViewPager) findViewById(R.id.pager);
        HackyViewPager hackyViewPager2 = this.f32843f;
        if (hackyViewPager2 != null) {
            hackyViewPager2.setAdapter(new C6584a());
        }
        HackyViewPager hackyViewPager3 = this.f32843f;
        if (hackyViewPager3 != null) {
            List<String> list = this.f32845h;
            if (list == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager3.setOffscreenPageLimit(list.size());
        }
        HackyViewPager hackyViewPager4 = this.f32843f;
        if (hackyViewPager4 != null) {
            hackyViewPager4.setCurrentItem(this.f32848p);
        }
        HackyViewPager hackyViewPager5 = this.f32843f;
        if (hackyViewPager5 != null) {
            hackyViewPager5.setVisibility(4);
        }
        IndicatorCirclePointsLayout indicatorCirclePointsLayout = this.f32835C;
        if (indicatorCirclePointsLayout != null) {
            List<String> list2 = this.f32845h;
            if (list2 == null) {
                Intrinsics.throwNpe();
            }
            indicatorCirclePointsLayout.setIndicatorsCount(list2.size());
        }
        m6315D();
        if (this.f32858z && (hackyViewPager = this.f32843f) != null) {
            List<String> list3 = this.f32845h;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager.setOffscreenPageLimit(list3.size() / 2);
        }
        HackyViewPager hackyViewPager6 = this.f32843f;
        if (hackyViewPager6 != null) {
            hackyViewPager6.m35130a(new C6591f());
        }
        if (!this.f32857y && (textView = this.f32841d) != null) {
            textView.setVisibility(8);
        }
        if (!this.f32856x) {
            TextView textView2 = this.f32842e;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.f32842e;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/widget/MMViewerPopupView$initPopupContent$1", "Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;", "onPageScrolled", "", "position", "", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "i", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$f */
    /* loaded from: classes2.dex */
    public static final class C6591f extends ViewPager.C1249g {
        C6591f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            MMViewerPopupView.this.setCurentPosition(i);
            if (MMViewerPopupView.this.getSrcViewUpdateListener() != null) {
                OnSrcViewUpdateListener srcViewUpdateListener = MMViewerPopupView.this.getSrcViewUpdateListener();
                if (srcViewUpdateListener == null) {
                    Intrinsics.throwNpe();
                }
                srcViewUpdateListener.m13129a(MMViewerPopupView.this, i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.C1249g, androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
            super.mo6018a(i, f, i2);
            IndicatorCirclePointsLayout indicatorCirclePointsLayout = MMViewerPopupView.this.f32835C;
            if (indicatorCirclePointsLayout != null) {
                indicatorCirclePointsLayout.m12836a(i, f);
            }
        }
    }

    /* renamed from: B */
    private final void m6317B() {
        BlankView blankView = this.f32840c;
        if (blankView == null) {
            Intrinsics.throwNpe();
        }
        blankView.setVisibility(this.f32852t ? 0 : 4);
        if (this.f32852t) {
            if (this.f32853u != -1) {
                BlankView blankView2 = this.f32840c;
                if (blankView2 == null) {
                    Intrinsics.throwNpe();
                }
                blankView2.f28136b = this.f32853u;
            }
            if (this.f32855w != -1) {
                BlankView blankView3 = this.f32840c;
                if (blankView3 == null) {
                    Intrinsics.throwNpe();
                }
                blankView3.f28135a = this.f32855w;
            }
            if (this.f32854v != -1) {
                BlankView blankView4 = this.f32840c;
                if (blankView4 == null) {
                    Intrinsics.throwNpe();
                }
                blankView4.f28137c = this.f32854v;
            }
            BlankView blankView5 = this.f32840c;
            Rect rect = this.f32849q;
            if (rect == null) {
                Intrinsics.throwNpe();
            }
            int width = rect.width();
            Rect rect2 = this.f32849q;
            if (rect2 == null) {
                Intrinsics.throwNpe();
            }
            XPopupUtils.m13088a(blankView5, width, rect2.height());
            BlankView blankView6 = this.f32840c;
            if (blankView6 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect3 = this.f32849q;
            if (rect3 == null) {
                Intrinsics.throwNpe();
            }
            blankView6.setTranslationX(rect3.left);
            BlankView blankView7 = this.f32840c;
            if (blankView7 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect4 = this.f32849q;
            if (rect4 == null) {
                Intrinsics.throwNpe();
            }
            blankView7.setTranslationY(rect4.top);
            BlankView blankView8 = this.f32840c;
            if (blankView8 == null) {
                Intrinsics.throwNpe();
            }
            blankView8.invalidate();
        }
    }

    /* renamed from: C */
    private final void m6316C() {
        int i;
        List<String> list = this.f32845h;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        if (list.size() > 1) {
            if (this.f32858z) {
                int i2 = this.f32848p;
                List<String> list2 = this.f32845h;
                if (list2 == null) {
                    Intrinsics.throwNpe();
                }
                i = i2 % list2.size();
            } else {
                i = this.f32848p;
            }
            TextView textView = this.f32841d;
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(String.valueOf(i + 1));
            sb.append("/");
            List<String> list3 = this.f32845h;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            sb.append(list3.size());
            textView.setText(sb.toString());
        }
        if (this.f32856x) {
            TextView textView2 = this.f32842e;
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setVisibility(0);
        }
    }

    /* renamed from: D */
    private final void m6315D() {
        if (this.f32850r != null) {
            if (this.f32851s == null) {
                this.f32851s = new PhotoView(getContext());
                PhotoViewContainer photoViewContainer = this.f32839b;
                if (photoViewContainer == null) {
                    Intrinsics.throwNpe();
                }
                photoViewContainer.addView(this.f32851s);
                PhotoView photoView = this.f32851s;
                if (photoView == null) {
                    Intrinsics.throwNpe();
                }
                ImageView imageView = this.f32850r;
                if (imageView == null) {
                    Intrinsics.throwNpe();
                }
                photoView.setScaleType(imageView.getScaleType());
                PhotoView photoView2 = this.f32851s;
                if (photoView2 == null) {
                    Intrinsics.throwNpe();
                }
                Rect rect = this.f32849q;
                if (rect == null) {
                    Intrinsics.throwNpe();
                }
                photoView2.setTranslationX(rect.left);
                PhotoView photoView3 = this.f32851s;
                if (photoView3 == null) {
                    Intrinsics.throwNpe();
                }
                Rect rect2 = this.f32849q;
                if (rect2 == null) {
                    Intrinsics.throwNpe();
                }
                photoView3.setTranslationY(rect2.top);
                PhotoView photoView4 = this.f32851s;
                Rect rect3 = this.f32849q;
                if (rect3 == null) {
                    Intrinsics.throwNpe();
                }
                int width = rect3.width();
                Rect rect4 = this.f32849q;
                if (rect4 == null) {
                    Intrinsics.throwNpe();
                }
                XPopupUtils.m13088a(photoView4, width, rect4.height());
            }
            m6317B();
            PhotoView photoView5 = this.f32851s;
            if (photoView5 == null) {
                Intrinsics.throwNpe();
            }
            ImageView imageView2 = this.f32850r;
            if (imageView2 == null) {
                Intrinsics.throwNpe();
            }
            photoView5.setImageDrawable(imageView2.getDrawable());
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo6287l() {
        if (this.f32850r == null) {
            PhotoViewContainer photoViewContainer = this.f32839b;
            if (photoViewContainer == null) {
                Intrinsics.throwNpe();
            }
            photoViewContainer.setBackgroundColor(this.f32834B);
            HackyViewPager hackyViewPager = this.f32843f;
            if (hackyViewPager == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager.setVisibility(0);
            PhotoViewContainer photoViewContainer2 = this.f32839b;
            if (photoViewContainer2 == null) {
                Intrinsics.throwNpe();
            }
            photoViewContainer2.f28178b = false;
            super.mo6290g();
            return;
        }
        PhotoViewContainer photoViewContainer3 = this.f32839b;
        if (photoViewContainer3 == null) {
            Intrinsics.throwNpe();
        }
        photoViewContainer3.f28178b = true;
        PhotoView photoView = this.f32851s;
        if (photoView == null) {
            Intrinsics.throwNpe();
        }
        photoView.setVisibility(0);
        View view = this.f32833A;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwNpe();
            }
            view.setVisibility(0);
        }
        PhotoView photoView2 = this.f32851s;
        if (photoView2 == null) {
            Intrinsics.throwNpe();
        }
        photoView2.post(new RunnableC6589e());
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$e */
    /* loaded from: classes2.dex */
    static final class RunnableC6589e implements Runnable {
        RunnableC6589e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhotoView snapshotView = MMViewerPopupView.this.getSnapshotView();
            if (snapshotView == null) {
                Intrinsics.throwNpe();
            }
            ViewParent parent = snapshotView.getParent();
            if (parent != null) {
                TransitionManager.m35394a((ViewGroup) parent, new TransitionSet().mo35590a(XPopup.m13184c()).m35582a(new ChangeBounds()).m35582a(new ChangeTransform()).m35582a(new ChangeImageTransform()).mo35589a(new FastOutSlowInInterpolator()).mo35583a(new TransitionListenerAdapter() { // from class: com.niming.weipa.widget.MMViewerPopupView.e.1
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                    /* renamed from: b */
                    public void mo6274b(@NotNull Transition transition) {
                        Intrinsics.checkParameterIsNotNull(transition, "transition");
                        HackyViewPager pager = MMViewerPopupView.this.getPager();
                        if (pager == null) {
                            Intrinsics.throwNpe();
                        }
                        pager.setVisibility(0);
                        PhotoView snapshotView2 = MMViewerPopupView.this.getSnapshotView();
                        if (snapshotView2 == null) {
                            Intrinsics.throwNpe();
                        }
                        snapshotView2.setVisibility(4);
                        PhotoViewContainer photoViewContainer = MMViewerPopupView.this.getPhotoViewContainer();
                        if (photoViewContainer == null) {
                            Intrinsics.throwNpe();
                        }
                        photoViewContainer.f28178b = false;
                        RunnableC6589e.super.mo6290g();
                    }
                }));
                PhotoView snapshotView2 = MMViewerPopupView.this.getSnapshotView();
                if (snapshotView2 == null) {
                    Intrinsics.throwNpe();
                }
                snapshotView2.setTranslationY(0.0f);
                PhotoView snapshotView3 = MMViewerPopupView.this.getSnapshotView();
                if (snapshotView3 == null) {
                    Intrinsics.throwNpe();
                }
                snapshotView3.setTranslationX(0.0f);
                PhotoView snapshotView4 = MMViewerPopupView.this.getSnapshotView();
                if (snapshotView4 == null) {
                    Intrinsics.throwNpe();
                }
                snapshotView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                PhotoView snapshotView5 = MMViewerPopupView.this.getSnapshotView();
                PhotoViewContainer photoViewContainer = MMViewerPopupView.this.getPhotoViewContainer();
                if (photoViewContainer == null) {
                    Intrinsics.throwNpe();
                }
                int width = photoViewContainer.getWidth();
                PhotoViewContainer photoViewContainer2 = MMViewerPopupView.this.getPhotoViewContainer();
                if (photoViewContainer2 == null) {
                    Intrinsics.throwNpe();
                }
                XPopupUtils.m13088a(snapshotView5, width, photoViewContainer2.getHeight());
                MMViewerPopupView mMViewerPopupView = MMViewerPopupView.this;
                mMViewerPopupView.m6293e(mMViewerPopupView.getBgColor());
                if (MMViewerPopupView.this.getCustomView() != null) {
                    View customView = MMViewerPopupView.this.getCustomView();
                    if (customView == null) {
                        Intrinsics.throwNpe();
                    }
                    customView.animate().alpha(1.0f).setDuration(XPopup.m13184c()).start();
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m6293e(int i) {
        PhotoViewContainer photoViewContainer = this.f32839b;
        if (photoViewContainer == null) {
            Intrinsics.throwNpe();
        }
        Drawable background = photoViewContainer.getBackground();
        if (background != null) {
            int color = ((ColorDrawable) background).getColor();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new C6586b(color, i));
            ValueAnimator duration = ofFloat.setDuration(XPopup.m13184c());
            Intrinsics.checkExpressionValueIsNotNull(duration, "animator.setDuration(XPo…ationDuration().toLong())");
            duration.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$b */
    /* loaded from: classes2.dex */
    public static final class C6586b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        final /* synthetic */ int f32862b;

        /* renamed from: c */
        final /* synthetic */ int f32863c;

        C6586b(int i, int i2) {
            this.f32862b = i;
            this.f32863c = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            PhotoViewContainer photoViewContainer = MMViewerPopupView.this.getPhotoViewContainer();
            if (photoViewContainer == null) {
                Intrinsics.throwNpe();
            }
            ArgbEvaluator argbEvaluator = MMViewerPopupView.this.getArgbEvaluator();
            Intrinsics.checkExpressionValueIsNotNull(animation, "animation");
            Object evaluate = argbEvaluator.evaluate(animation.getAnimatedFraction(), Integer.valueOf(this.f32862b), Integer.valueOf(this.f32863c));
            if (evaluate != null) {
                photoViewContainer.setBackgroundColor(((Integer) evaluate).intValue());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo6286m() {
        if (this.f32850r == null) {
            PhotoViewContainer photoViewContainer = this.f32839b;
            if (photoViewContainer == null) {
                Intrinsics.throwNpe();
            }
            photoViewContainer.setBackgroundColor(0);
            m13059o();
            HackyViewPager hackyViewPager = this.f32843f;
            if (hackyViewPager == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager.setVisibility(4);
            BlankView blankView = this.f32840c;
            if (blankView == null) {
                Intrinsics.throwNpe();
            }
            blankView.setVisibility(4);
            return;
        }
        TextView textView = this.f32841d;
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        textView.setVisibility(4);
        TextView textView2 = this.f32842e;
        if (textView2 == null) {
            Intrinsics.throwNpe();
        }
        textView2.setVisibility(4);
        HackyViewPager hackyViewPager2 = this.f32843f;
        if (hackyViewPager2 == null) {
            Intrinsics.throwNpe();
        }
        hackyViewPager2.setVisibility(4);
        PhotoView photoView = this.f32851s;
        if (photoView == null) {
            Intrinsics.throwNpe();
        }
        photoView.setVisibility(0);
        PhotoViewContainer photoViewContainer2 = this.f32839b;
        if (photoViewContainer2 == null) {
            Intrinsics.throwNpe();
        }
        photoViewContainer2.f28178b = true;
        PhotoView photoView2 = this.f32851s;
        if (photoView2 == null) {
            Intrinsics.throwNpe();
        }
        ViewParent parent = photoView2.getParent();
        if (parent != null) {
            TransitionManager.m35394a((ViewGroup) parent, new TransitionSet().mo35590a(1000L).m35582a(new ChangeBounds()).m35582a(new ChangeTransform()).m35582a(new ChangeImageTransform()).mo35589a(new FastOutSlowInInterpolator()).mo35583a(new C6587c()));
            PhotoView photoView3 = this.f32851s;
            if (photoView3 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect = this.f32849q;
            if (rect == null) {
                Intrinsics.throwNpe();
            }
            photoView3.setTranslationY(rect.top);
            PhotoView photoView4 = this.f32851s;
            if (photoView4 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect2 = this.f32849q;
            if (rect2 == null) {
                Intrinsics.throwNpe();
            }
            photoView4.setTranslationX(rect2.left);
            PhotoView photoView5 = this.f32851s;
            if (photoView5 == null) {
                Intrinsics.throwNpe();
            }
            photoView5.setScaleX(1.0f);
            PhotoView photoView6 = this.f32851s;
            if (photoView6 == null) {
                Intrinsics.throwNpe();
            }
            photoView6.setScaleY(1.0f);
            PhotoView photoView7 = this.f32851s;
            if (photoView7 == null) {
                Intrinsics.throwNpe();
            }
            ImageView imageView = this.f32850r;
            if (imageView == null) {
                Intrinsics.throwNpe();
            }
            photoView7.setScaleType(imageView.getScaleType());
            PhotoView photoView8 = this.f32851s;
            Rect rect3 = this.f32849q;
            if (rect3 == null) {
                Intrinsics.throwNpe();
            }
            int width = rect3.width();
            Rect rect4 = this.f32849q;
            if (rect4 == null) {
                Intrinsics.throwNpe();
            }
            XPopupUtils.m13088a(photoView8, width, rect4.height());
            m6293e(0);
            View view = this.f32833A;
            if (view != null) {
                if (view == null) {
                    Intrinsics.throwNpe();
                }
                view.animate().alpha(0.0f).setDuration(XPopup.m13184c()).setListener(new C6588d()).start();
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/widget/MMViewerPopupView$doDismissAnimation$1", "Landroidx/transition/TransitionListenerAdapter;", "onTransitionEnd", "", "transition", "Landroidx/transition/Transition;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$c */
    /* loaded from: classes2.dex */
    public static final class C6587c extends TransitionListenerAdapter {
        C6587c() {
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
        /* renamed from: b */
        public void mo6274b(@NotNull Transition transition) {
            Intrinsics.checkParameterIsNotNull(transition, "transition");
            MMViewerPopupView.this.m13059o();
            HackyViewPager pager = MMViewerPopupView.this.getPager();
            if (pager == null) {
                Intrinsics.throwNpe();
            }
            pager.setVisibility(4);
            PhotoView snapshotView = MMViewerPopupView.this.getSnapshotView();
            if (snapshotView == null) {
                Intrinsics.throwNpe();
            }
            snapshotView.setVisibility(0);
            HackyViewPager pager2 = MMViewerPopupView.this.getPager();
            if (pager2 == null) {
                Intrinsics.throwNpe();
            }
            pager2.setScaleX(1.0f);
            HackyViewPager pager3 = MMViewerPopupView.this.getPager();
            if (pager3 == null) {
                Intrinsics.throwNpe();
            }
            pager3.setScaleY(1.0f);
            PhotoView snapshotView2 = MMViewerPopupView.this.getSnapshotView();
            if (snapshotView2 == null) {
                Intrinsics.throwNpe();
            }
            snapshotView2.setScaleX(1.0f);
            PhotoView snapshotView3 = MMViewerPopupView.this.getSnapshotView();
            if (snapshotView3 == null) {
                Intrinsics.throwNpe();
            }
            snapshotView3.setScaleY(1.0f);
            BlankView placeholderView = MMViewerPopupView.this.getPlaceholderView();
            if (placeholderView == null) {
                Intrinsics.throwNpe();
            }
            placeholderView.setVisibility(4);
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/widget/MMViewerPopupView$doDismissAnimation$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$d */
    /* loaded from: classes2.dex */
    public static final class C6588d extends AnimatorListenerAdapter {
        C6588d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            super.onAnimationEnd(animation);
            if (MMViewerPopupView.this.getCustomView() != null) {
                View customView = MMViewerPopupView.this.getCustomView();
                if (customView == null) {
                    Intrinsics.throwNpe();
                }
                customView.setVisibility(4);
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo6285n() {
        if (this.f27854n == PopupStatus.Show) {
            this.f27854n = PopupStatus.Dismissing;
            if (this.f32850r != null) {
                HackyViewPager hackyViewPager = this.f32843f;
                if (hackyViewPager == null) {
                    Intrinsics.throwNpe();
                }
                HackyViewPager hackyViewPager2 = this.f32843f;
                if (hackyViewPager2 == null) {
                    Intrinsics.throwNpe();
                }
                View childAt = hackyViewPager.getChildAt(hackyViewPager2.getCurrentItem());
                if (childAt != null) {
                    PhotoView photoView = (PhotoView) childAt;
                    if (photoView != null) {
                        Matrix matrix = new Matrix();
                        photoView.m12942c(matrix);
                        PhotoView photoView2 = this.f32851s;
                        if (photoView2 == null) {
                            Intrinsics.throwNpe();
                        }
                        photoView2.m12941d(matrix);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.lxj.xpopup.photoview.PhotoView");
                }
            }
            mo6286m();
        }
    }

    @NotNull
    /* renamed from: a */
    public final MMViewerPopupView m6303a(@NotNull List<String> urls) {
        Intrinsics.checkParameterIsNotNull(urls, "urls");
        this.f32845h = urls;
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MMViewerPopupView m6308a(@Nullable OnSrcViewUpdateListener hVar) {
        this.f32847j = hVar;
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MMViewerPopupView m6307a(@Nullable XPopupImageLoader kVar) {
        this.f32846i = kVar;
        return this;
    }

    @NotNull
    /* renamed from: c */
    public final MMViewerPopupView m6296c(boolean z) {
        this.f32852t = z;
        return this;
    }

    @NotNull
    /* renamed from: d */
    public final MMViewerPopupView m6294d(boolean z) {
        this.f32857y = z;
        return this;
    }

    @NotNull
    /* renamed from: e */
    public final MMViewerPopupView m6292e(boolean z) {
        this.f32856x = z;
        return this;
    }

    @NotNull
    /* renamed from: f */
    public final MMViewerPopupView m6291f(boolean z) {
        this.f32858z = z;
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MMViewerPopupView m6313a(int i) {
        this.f32853u = i;
        return this;
    }

    @NotNull
    /* renamed from: b */
    public final MMViewerPopupView m6301b(int i) {
        this.f32855w = i;
        return this;
    }

    @NotNull
    /* renamed from: c */
    public final MMViewerPopupView m6298c(int i) {
        this.f32854v = i;
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MMViewerPopupView m6309a(@Nullable ImageView imageView, @NotNull String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (this.f32845h == null) {
            this.f32845h = new ArrayList();
        }
        List<String> list = this.f32845h;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        list.clear();
        List<String> list2 = this.f32845h;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        list2.add(url);
        m6310a(imageView, 0);
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MMViewerPopupView m6310a(@Nullable ImageView imageView, int i) {
        this.f32850r = imageView;
        this.f32848p = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            ImageView imageView2 = this.f32850r;
            if (imageView2 == null) {
                Intrinsics.throwNpe();
            }
            imageView2.getLocationInWindow(iArr);
            this.f32849q = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    /* renamed from: a */
    public final void m6311a(@Nullable ImageView imageView) {
        m6310a(imageView, this.f32848p);
        m6315D();
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: b */
    public void mo6302b() {
        mo6285n();
    }

    @Override // com.lxj.xpopup.p276b.OnDragChangeListener
    /* renamed from: a */
    public void mo6312a(int i, float f, float f2) {
        TextView textView = this.f32841d;
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        float f3 = 1 - f2;
        textView.setAlpha(f3);
        View view = this.f32833A;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwNpe();
            }
            view.setAlpha(f3);
        }
        if (this.f32856x) {
            TextView textView2 = this.f32842e;
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setAlpha(f3);
        }
        PhotoViewContainer photoViewContainer = this.f32839b;
        if (photoViewContainer == null) {
            Intrinsics.throwNpe();
        }
        Object evaluate = this.f32844g.evaluate(f2 * 0.8f, Integer.valueOf(this.f32834B), 0);
        if (evaluate != null) {
            photoViewContainer.setBackgroundColor(((Integer) evaluate).intValue());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: s */
    public void mo6284s() {
        super.mo6284s();
        this.f32850r = null;
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "activity", "Lcom/blankj/utilcode/util/UtilsTransActivity;", "kotlin.jvm.PlatformType", "shouldRequest", "Lcom/blankj/utilcode/util/PermissionUtils$OnRationaleListener$ShouldRequest;", "rationale"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$g */
    /* loaded from: classes2.dex */
    static final class C6592g implements PermissionUtils.AbstractC1921b {

        /* renamed from: a */
        public static final C6592g f32869a = new C6592g();

        C6592g() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
        public final void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
            aVar.mo30608a(true);
        }
    }

    /* renamed from: y */
    protected final void m6280y() {
        PermissionUtils.m30623b(PermissionConstants.f12241i).m30641a(C6592g.f32869a).m30642a(new C6593h()).m30615e();
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/widget/MMViewerPopupView$save$2", "Lcom/blankj/utilcode/util/PermissionUtils$FullCallback;", "onDenied", "", "permissionsDeniedForever", "", "", "permissionsDenied", "onGranted", "permissionsGranted", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$h */
    /* loaded from: classes2.dex */
    public static final class C6593h implements PermissionUtils.AbstractC1920a {
        C6593h() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onGranted(@NotNull List<String> permissionsGranted) {
            int i;
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            Context context = MMViewerPopupView.this.getContext();
            XPopupImageLoader imageLoader = MMViewerPopupView.this.getImageLoader();
            List<String> urls = MMViewerPopupView.this.getUrls();
            if (urls == null) {
                Intrinsics.throwNpe();
            }
            if (MMViewerPopupView.this.m6281x()) {
                int curentPosition = MMViewerPopupView.this.getCurentPosition();
                List<String> urls2 = MMViewerPopupView.this.getUrls();
                if (urls2 == null) {
                    Intrinsics.throwNpe();
                }
                i = curentPosition % urls2.size();
            } else {
                i = MMViewerPopupView.this.getCurentPosition();
            }
            XPopupUtils.m13091a(context, imageLoader, urls.get(i));
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
            ToastUtils.m30052a("没有保存权限，保存功能无法使用！", new Object[0]);
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/widget/MMViewerPopupView$PhotoViewAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "(Lcom/niming/weipa/widget/MMViewerPopupView;)V", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "getCount", "instantiateItem", "isViewFromObject", "", "view", "Landroid/view/View;", "o", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.MMViewerPopupView$a */
    /* loaded from: classes2.dex */
    public final class C6584a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public boolean mo6278a(@NotNull View view, @NotNull Object o) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(o, "o");
            return o == view;
        }

        public C6584a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo6275b() {
            if (MMViewerPopupView.this.m6281x()) {
                return LockFreeTaskQueueCore.f36097e;
            }
            List<String> urls = MMViewerPopupView.this.getUrls();
            if (urls == null) {
                Intrinsics.throwNpe();
            }
            return urls.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        /* renamed from: a */
        public Object mo6277a(@NotNull ViewGroup container, int i) {
            LouFengVideoView louFengVideoView;
            Intrinsics.checkParameterIsNotNull(container, "container");
            String str = MMViewerPopupView.this.getUrls().get(i);
            if (StringsKt.endsWith$default(str, ".m3u8", false, 2, (Object) null) || StringsKt.endsWith$default(str, ".mp4", false, 2, (Object) null) || !StringsKt.endsWith$default(str, ".ceb", false, 2, (Object) null)) {
                Context context = container.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
                louFengVideoView = new LouFengVideoView(context, null, 0, 6, null);
                LouFengVideoView louFengVideoView2 = louFengVideoView;
                String str2 = "";
                if (MMViewerPopupView.this.getUrls().size() > 1) {
                    str2 = MMViewerPopupView.this.getUrls().get(1);
                }
                louFengVideoView2.m10210a(str, str2);
            } else {
                louFengVideoView = new PhotoView(container.getContext());
                if (MMViewerPopupView.this.getImageLoader() != null) {
                    XPopupImageLoader imageLoader = MMViewerPopupView.this.getImageLoader();
                    if (imageLoader == null) {
                        Intrinsics.throwNpe();
                    }
                    imageLoader.mo6385a(i, i, MMViewerPopupView.this.getUrls().get(MMViewerPopupView.this.m6281x() ? i % MMViewerPopupView.this.getUrls().size() : i), louFengVideoView);
                }
                container.addView(louFengVideoView);
                louFengVideoView.setOnClickListener(new View$OnClickListenerC6585a());
            }
            return louFengVideoView;
        }

        /* compiled from: MMViewerPopupView.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.widget.MMViewerPopupView$a$a */
        /* loaded from: classes2.dex */
        static final class View$OnClickListenerC6585a implements View.OnClickListener {
            View$OnClickListenerC6585a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MMViewerPopupView.this.mo6285n();
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public void mo6276a(@NotNull ViewGroup container, int i, @NotNull Object object) {
            Intrinsics.checkParameterIsNotNull(container, "container");
            Intrinsics.checkParameterIsNotNull(object, "object");
            container.removeView((View) object);
        }
    }

    public final void setLoadingProgress(int i) {
        ImageLoadingView imageLoadingView = this.f32836D;
        if (imageLoadingView != null) {
            if (imageLoadingView == null) {
                Intrinsics.throwNpe();
            }
            if (imageLoadingView.getVisibility() == 0) {
                ImageLoadingView imageLoadingView2 = this.f32836D;
                if (imageLoadingView2 == null) {
                    Intrinsics.throwNpe();
                }
                imageLoadingView2.setProgress(i);
            }
        }
    }

    /* renamed from: h */
    public final void m6288h(boolean z) {
        ImageLoadingView imageLoadingView = this.f32836D;
        if (imageLoadingView == null) {
            Intrinsics.throwNpe();
        }
        if (imageLoadingView.getVisibility() != 0 || !z) {
            ImageLoadingView imageLoadingView2 = this.f32836D;
            if (imageLoadingView2 == null) {
                Intrinsics.throwNpe();
            }
            if (imageLoadingView2.getVisibility() == 0 || z) {
                ImageLoadingView imageLoadingView3 = this.f32836D;
                if (imageLoadingView3 == null) {
                    Intrinsics.throwNpe();
                }
                imageLoadingView3.setVisibility(z ? 0 : 4);
            }
        }
    }

    /* renamed from: z */
    public final int m6279z() {
        ImageLoadingView imageLoadingView = this.f32836D;
        if (imageLoadingView == null) {
            Intrinsics.throwNpe();
        }
        return imageLoadingView.getVisibility();
    }
}
