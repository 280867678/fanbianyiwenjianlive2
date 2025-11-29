package com.niming.weipa.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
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
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import androidx.transition.s;
import androidx.transition.t;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.m0;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.ImageLoadingView;
import com.lxj.xpopup.d.k;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.IndicatorCirclePointsLayout;
import com.lxj.xpopup.widget.PhotoViewContainer;
import com.lzy.okgo.model.Progress;
import com.niming.weipa.ui.focus_on.adapter.LouFengVideoView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.internal.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMViewerPopupView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002¢\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010{\u001a\u00020|H\u0002J\u0010\u0010}\u001a\u00020|2\u0006\u0010~\u001a\u00020\u000eH\u0002J\b\u0010\u007f\u001a\u00020|H\u0016J\t\u0010\u0080\u0001\u001a\u00020|H\u0014J\t\u0010\u0081\u0001\u001a\u00020|H\u0016J\t\u0010\u0082\u0001\u001a\u00020|H\u0016J\t\u0010\u0083\u0001\u001a\u00020\u000eH\u0016J\t\u0010\u0084\u0001\u001a\u00020\u000eH\u0014J\t\u0010\u0085\u0001\u001a\u00020|H\u0014J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)J\u000f\u0010-\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020)J\u000f\u0010/\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020)J\u000f\u0010\u0087\u0001\u001a\u00020\u00002\u0006\u00101\u001a\u00020)J\u0012\u0010\u0088\u0001\u001a\u00020|2\u0007\u0010\u0089\u0001\u001a\u00020\u001dH\u0016J\t\u0010\u008a\u0001\u001a\u00020|H\u0014J&\u0010\u008b\u0001\u001a\u00020|2\u0007\u0010\u008c\u0001\u001a\u00020\u000e2\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016J\u0012\u0010\u0090\u0001\u001a\u00020|2\u0007\u0010\u0091\u0001\u001a\u00020)H\u0016J\t\u0010\u0092\u0001\u001a\u00020|H\u0016J\t\u0010\u0093\u0001\u001a\u00020|H\u0004J\u0015\u0010\u0094\u0001\u001a\u00020\u00002\f\u0010t\u001a\b\u0012\u0004\u0012\u00020v0uJ\u0010\u0010\u0095\u0001\u001a\u00020|2\u0007\u0010\u0096\u0001\u001a\u00020\u000eJ\u000f\u0010F\u001a\u00020\u00002\u0007\u0010\u0097\u0001\u001a\u00020\u000eJ\u000f\u0010I\u001a\u00020\u00002\u0007\u0010\u0098\u0001\u001a\u00020\u000eJ\u000f\u0010L\u001a\u00020\u00002\u0007\u0010\u0099\u0001\u001a\u00020\u000eJ\u001a\u0010\u009a\u0001\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010`2\u0007\u0010\u009b\u0001\u001a\u00020vJ\u0019\u0010c\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010`2\u0007\u0010\u009c\u0001\u001a\u00020\u000eJ\u0010\u0010i\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010fJ\u0011\u0010\u009d\u0001\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010#J\t\u0010\u009e\u0001\u001a\u00020|H\u0002J\u0010\u0010\u009f\u0001\u001a\u00020|2\u0007\u0010\u0086\u0001\u001a\u00020)J\t\u0010 \u0001\u001a\u00020|H\u0002J\u0011\u0010¡\u0001\u001a\u00020|2\b\u0010_\u001a\u0004\u0018\u00010`R\u001a\u0010\u0007\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001a\u0010/\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001a\u00101\u001a\u00020)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u0011\u00103\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b3\u0010\u0010R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u000109X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0010\"\u0004\bF\u0010\u0012R\u001a\u0010G\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0010\"\u0004\bI\u0010\u0012R\u001a\u0010J\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0010\"\u0004\bL\u0010\u0012R\u001c\u0010M\u001a\u0004\u0018\u00010NX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001c\u0010Y\u001a\u0004\u0018\u00010ZX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001c\u0010_\u001a\u0004\u0018\u00010`X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001c\u0010e\u001a\u0004\u0018\u00010fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001c\u0010k\u001a\u0004\u0018\u00010lX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001c\u0010q\u001a\u0004\u0018\u00010lX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR \u0010t\u001a\b\u0012\u0004\u0012\u00020v0uX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006£\u0001"}, d2 = {"Lcom/niming/weipa/widget/MMViewerPopupView;", "Lcom/lxj/xpopup/core/BasePopupView;", "Lcom/lxj/xpopup/interfaces/OnDragChangeListener;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "argbEvaluator", "Landroid/animation/ArgbEvaluator;", "getArgbEvaluator", "()Landroid/animation/ArgbEvaluator;", "setArgbEvaluator", "(Landroid/animation/ArgbEvaluator;)V", "bgColor", "", "getBgColor", "()I", "setBgColor", "(I)V", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "curentPosition", "getCurentPosition", "setCurentPosition", "customView", "Landroid/view/View;", "getCustomView", "()Landroid/view/View;", "setCustomView", "(Landroid/view/View;)V", "imageLoader", "Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "getImageLoader", "()Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "setImageLoader", "(Lcom/lxj/xpopup/interfaces/XPopupImageLoader;)V", "isInfinite", "", "()Z", "setInfinite", "(Z)V", "isShowIndicator", "setShowIndicator", "isShowPlaceholder", "setShowPlaceholder", "isShowSaveBtn", "setShowSaveBtn", "isVisible", "mIndicator", "Lcom/lxj/xpopup/widget/IndicatorCirclePointsLayout;", "mLoadingView", "Lcom/lxj/xpopup/core/ImageLoadingView;", "pager", "Lcom/lxj/xpopup/widget/HackyViewPager;", "getPager", "()Lcom/lxj/xpopup/widget/HackyViewPager;", "setPager", "(Lcom/lxj/xpopup/widget/HackyViewPager;)V", "photoViewContainer", "Lcom/lxj/xpopup/widget/PhotoViewContainer;", "getPhotoViewContainer", "()Lcom/lxj/xpopup/widget/PhotoViewContainer;", "setPhotoViewContainer", "(Lcom/lxj/xpopup/widget/PhotoViewContainer;)V", "placeholderColor", "getPlaceholderColor", "setPlaceholderColor", "placeholderRadius", "getPlaceholderRadius", "setPlaceholderRadius", "placeholderStrokeColor", "getPlaceholderStrokeColor", "setPlaceholderStrokeColor", "placeholderView", "Lcom/lxj/xpopup/widget/BlankView;", "getPlaceholderView", "()Lcom/lxj/xpopup/widget/BlankView;", "setPlaceholderView", "(Lcom/lxj/xpopup/widget/BlankView;)V", "rect", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "snapshotView", "Lcom/lxj/xpopup/photoview/PhotoView;", "getSnapshotView", "()Lcom/lxj/xpopup/photoview/PhotoView;", "setSnapshotView", "(Lcom/lxj/xpopup/photoview/PhotoView;)V", "srcView", "Landroid/widget/ImageView;", "getSrcView", "()Landroid/widget/ImageView;", "setSrcView", "(Landroid/widget/ImageView;)V", "srcViewUpdateListener", "Lcom/lxj/xpopup/interfaces/OnSrcViewUpdateListener;", "getSrcViewUpdateListener", "()Lcom/lxj/xpopup/interfaces/OnSrcViewUpdateListener;", "setSrcViewUpdateListener", "(Lcom/lxj/xpopup/interfaces/OnSrcViewUpdateListener;)V", "tv_pager_indicator", "Landroid/widget/TextView;", "getTv_pager_indicator", "()Landroid/widget/TextView;", "setTv_pager_indicator", "(Landroid/widget/TextView;)V", "tv_save", "getTv_save", "setTv_save", "urls", "", "", "getUrls", "()Ljava/util/List;", "setUrls", "(Ljava/util/List;)V", "addOrUpdateSnapshot", "", "animateShadowBg", "endColor", "dismiss", "doAfterShow", "doDismissAnimation", "doShowAnimation", "getAnimationDuration", "getPopupLayoutId", "initPopupContent", "isShow", "isShowSaveButton", "onClick", "v", "onDismiss", "onDragChange", "dy", "scale", "", Progress.FRACTION, "onHorizontalChange", "isLeft", "onRelease", "save", "setImageUrls", "setLoadingProgress", NotificationCompat.l0, com.google.android.exoplayer2.text.ttml.b.K, "radius", "strokeColor", "setSingleSrcView", "url", "position", "setXPopupImageLoader", "setupPlaceholder", "showLoadingProgress", "showPagerIndicator", "updateSrcView", "PhotoViewAdapter", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class MMViewerPopupView extends BasePopupView implements com.lxj.xpopup.d.d, View.OnClickListener {
    @NotNull
    private FrameLayout C0;
    @Nullable
    private PhotoViewContainer D0;
    @Nullable
    private BlankView E0;
    @Nullable
    private TextView F0;
    @Nullable
    private TextView G0;
    @Nullable
    private HackyViewPager H0;
    @Nullable
    private k K0;
    @Nullable
    private com.lxj.xpopup.d.h L0;
    private int M0;
    @Nullable
    private Rect N0;
    @Nullable
    private ImageView O0;
    @Nullable
    private PhotoView P0;
    private boolean Q0;
    private boolean W0;
    @Nullable
    private View X0;
    private IndicatorCirclePointsLayout Z0;
    private ImageLoadingView a1;
    private HashMap b1;
    @NotNull
    private ArgbEvaluator I0 = new ArgbEvaluator();
    @NotNull
    private List<String> J0 = new ArrayList();
    private int R0 = -1;
    private int S0 = -1;
    private int T0 = -1;
    private boolean U0 = true;
    private boolean V0 = true;
    private int Y0 = Color.rgb(32, 36, 46);

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016¨\u0006\u0012"}, d2 = {"Lcom/niming/weipa/widget/MMViewerPopupView$PhotoViewAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "(Lcom/niming/weipa/widget/MMViewerPopupView;)V", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "getCount", "instantiateItem", "isViewFromObject", "", "view", "Landroid/view/View;", "o", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public final class a extends androidx.viewpager.widget.a {

        /* compiled from: MMViewerPopupView.kt */
        /* renamed from: com.niming.weipa.widget.MMViewerPopupView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        static final class View$OnClickListenerC0351a implements View.OnClickListener {
            View$OnClickListenerC0351a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MMViewerPopupView.this.c();
            }
        }

        public a() {
        }

        @Override // androidx.viewpager.widget.a
        public int a() {
            if (MMViewerPopupView.this.v()) {
                return m.i;
            }
            List<String> urls = MMViewerPopupView.this.getUrls();
            if (urls == null) {
                Intrinsics.throwNpe();
            }
            return urls.size();
        }

        @Override // androidx.viewpager.widget.a
        public boolean a(@NotNull View view, @NotNull Object o) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(o, "o");
            return o == view;
        }

        @Override // androidx.viewpager.widget.a
        @NotNull
        public Object a(@NotNull ViewGroup container, int i) {
            boolean endsWith$default;
            boolean endsWith$default2;
            boolean endsWith$default3;
            Intrinsics.checkParameterIsNotNull(container, "container");
            String str = MMViewerPopupView.this.getUrls().get(i);
            endsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, ".m3u8", false, 2, null);
            if (!endsWith$default) {
                endsWith$default2 = StringsKt__StringsJVMKt.endsWith$default(str, ".mp4", false, 2, null);
                if (!endsWith$default2) {
                    endsWith$default3 = StringsKt__StringsJVMKt.endsWith$default(str, ".ceb", false, 2, null);
                    if (endsWith$default3) {
                        PhotoView photoView = new PhotoView(container.getContext());
                        if (MMViewerPopupView.this.getImageLoader() != null) {
                            k imageLoader = MMViewerPopupView.this.getImageLoader();
                            if (imageLoader == null) {
                                Intrinsics.throwNpe();
                            }
                            imageLoader.a(i, i, MMViewerPopupView.this.getUrls().get(MMViewerPopupView.this.v() ? i % MMViewerPopupView.this.getUrls().size() : i), photoView);
                        }
                        container.addView(photoView);
                        photoView.setOnClickListener(new View$OnClickListenerC0351a());
                        return photoView;
                    }
                }
            }
            Context context = container.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
            LouFengVideoView louFengVideoView = new LouFengVideoView(context, null, 0, 6, null);
            louFengVideoView.a(str, MMViewerPopupView.this.getUrls().size() > 1 ? MMViewerPopupView.this.getUrls().get(1) : "");
            return louFengVideoView;
        }

        @Override // androidx.viewpager.widget.a
        public void a(@NotNull ViewGroup container, int i, @NotNull Object object) {
            Intrinsics.checkParameterIsNotNull(container, "container");
            Intrinsics.checkParameterIsNotNull(object, "object");
            container.removeView((View) object);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MMViewerPopupView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int p0;
        final /* synthetic */ int q0;

        b(int i, int i2) {
            this.p0 = i;
            this.q0 = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            PhotoViewContainer photoViewContainer = MMViewerPopupView.this.getPhotoViewContainer();
            if (photoViewContainer == null) {
                Intrinsics.throwNpe();
            }
            ArgbEvaluator argbEvaluator = MMViewerPopupView.this.getArgbEvaluator();
            Intrinsics.checkExpressionValueIsNotNull(animation, "animation");
            Object evaluate = argbEvaluator.evaluate(animation.getAnimatedFraction(), Integer.valueOf(this.p0), Integer.valueOf(this.q0));
            if (evaluate != null) {
                photoViewContainer.setBackgroundColor(((Integer) evaluate).intValue());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    /* loaded from: classes2.dex */
    public static final class c extends s {
        c() {
        }

        @Override // androidx.transition.s, androidx.transition.Transition.g
        public void c(@NotNull Transition transition) {
            Intrinsics.checkParameterIsNotNull(transition, "transition");
            MMViewerPopupView.this.e();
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
    /* loaded from: classes2.dex */
    public static final class d extends AnimatorListenerAdapter {
        d() {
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

    /* compiled from: MMViewerPopupView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    static final class e implements Runnable {

        /* compiled from: MMViewerPopupView.kt */
        /* loaded from: classes2.dex */
        public static final class a extends s {
            a() {
            }

            @Override // androidx.transition.s, androidx.transition.Transition.g
            public void c(@NotNull Transition transition) {
                Intrinsics.checkParameterIsNotNull(transition, "transition");
                HackyViewPager pager = MMViewerPopupView.this.getPager();
                if (pager == null) {
                    Intrinsics.throwNpe();
                }
                pager.setVisibility(0);
                PhotoView snapshotView = MMViewerPopupView.this.getSnapshotView();
                if (snapshotView == null) {
                    Intrinsics.throwNpe();
                }
                snapshotView.setVisibility(4);
                PhotoViewContainer photoViewContainer = MMViewerPopupView.this.getPhotoViewContainer();
                if (photoViewContainer == null) {
                    Intrinsics.throwNpe();
                }
                photoViewContainer.t0 = false;
                e.super.f();
            }
        }

        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhotoView snapshotView = MMViewerPopupView.this.getSnapshotView();
            if (snapshotView == null) {
                Intrinsics.throwNpe();
            }
            ViewParent parent = snapshotView.getParent();
            if (parent != null) {
                t.a((ViewGroup) parent, new TransitionSet().a(com.lxj.xpopup.b.a()).a(new ChangeBounds()).a(new ChangeTransform()).a(new ChangeImageTransform()).a((TimeInterpolator) new b.g.b.a.b()).a((Transition.g) new a()));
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
                com.lxj.xpopup.e.c.a(snapshotView5, width, photoViewContainer2.getHeight());
                MMViewerPopupView mMViewerPopupView = MMViewerPopupView.this;
                mMViewerPopupView.b(mMViewerPopupView.getBgColor());
                if (MMViewerPopupView.this.getCustomView() != null) {
                    View customView = MMViewerPopupView.this.getCustomView();
                    if (customView == null) {
                        Intrinsics.throwNpe();
                    }
                    customView.animate().alpha(1.0f).setDuration(com.lxj.xpopup.b.a()).start();
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ViewPager.k {
        f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            IndicatorCirclePointsLayout indicatorCirclePointsLayout = MMViewerPopupView.this.Z0;
            if (indicatorCirclePointsLayout != null) {
                indicatorCirclePointsLayout.a(i, f);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            MMViewerPopupView.this.setCurentPosition(i);
            if (MMViewerPopupView.this.getSrcViewUpdateListener() != null) {
                com.lxj.xpopup.d.h srcViewUpdateListener = MMViewerPopupView.this.getSrcViewUpdateListener();
                if (srcViewUpdateListener == null) {
                    Intrinsics.throwNpe();
                }
                srcViewUpdateListener.a(MMViewerPopupView.this, i);
            }
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    /* loaded from: classes2.dex */
    static final class g implements m0.d {

        /* renamed from: a  reason: collision with root package name */
        public static final g f9363a = new g();

        g() {
        }

        @Override // com.blankj.utilcode.util.m0.d
        public final void rationale(@NotNull UtilsTransActivity activity, @NotNull m0.d.a shouldRequest) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(shouldRequest, "shouldRequest");
            shouldRequest.a(true);
        }
    }

    /* compiled from: MMViewerPopupView.kt */
    /* loaded from: classes2.dex */
    public static final class h implements m0.b {
        h() {
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
            ToastUtils.c("没有保存权限，保存功能无法使用！", new Object[0]);
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onGranted(@NotNull List<String> permissionsGranted) {
            int i;
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            Context context = MMViewerPopupView.this.getContext();
            k imageLoader = MMViewerPopupView.this.getImageLoader();
            List<String> urls = MMViewerPopupView.this.getUrls();
            if (urls == null) {
                Intrinsics.throwNpe();
            }
            if (MMViewerPopupView.this.v()) {
                int curentPosition = MMViewerPopupView.this.getCurentPosition();
                List<String> urls2 = MMViewerPopupView.this.getUrls();
                if (urls2 == null) {
                    Intrinsics.throwNpe();
                }
                i = curentPosition % urls2.size();
            } else {
                i = MMViewerPopupView.this.getCurentPosition();
            }
            com.lxj.xpopup.e.c.a(context, imageLoader, urls.get(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMViewerPopupView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        View findViewById = findViewById(R.id.container);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.container)");
        this.C0 = (FrameLayout) findViewById;
        if (getImplLayoutId() > 0) {
            this.X0 = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.C0, false);
            View view = this.X0;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = this.X0;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
            this.C0.addView(this.X0);
        }
    }

    private final void B() {
        if (this.O0 != null) {
            if (this.P0 == null) {
                this.P0 = new PhotoView(getContext());
                PhotoViewContainer photoViewContainer = this.D0;
                if (photoViewContainer == null) {
                    Intrinsics.throwNpe();
                }
                photoViewContainer.addView(this.P0);
                PhotoView photoView = this.P0;
                if (photoView == null) {
                    Intrinsics.throwNpe();
                }
                ImageView imageView = this.O0;
                if (imageView == null) {
                    Intrinsics.throwNpe();
                }
                photoView.setScaleType(imageView.getScaleType());
                PhotoView photoView2 = this.P0;
                if (photoView2 == null) {
                    Intrinsics.throwNpe();
                }
                Rect rect = this.N0;
                if (rect == null) {
                    Intrinsics.throwNpe();
                }
                photoView2.setTranslationX(rect.left);
                PhotoView photoView3 = this.P0;
                if (photoView3 == null) {
                    Intrinsics.throwNpe();
                }
                Rect rect2 = this.N0;
                if (rect2 == null) {
                    Intrinsics.throwNpe();
                }
                photoView3.setTranslationY(rect2.top);
                PhotoView photoView4 = this.P0;
                Rect rect3 = this.N0;
                if (rect3 == null) {
                    Intrinsics.throwNpe();
                }
                int width = rect3.width();
                Rect rect4 = this.N0;
                if (rect4 == null) {
                    Intrinsics.throwNpe();
                }
                com.lxj.xpopup.e.c.a(photoView4, width, rect4.height());
            }
            C();
            PhotoView photoView5 = this.P0;
            if (photoView5 == null) {
                Intrinsics.throwNpe();
            }
            ImageView imageView2 = this.O0;
            if (imageView2 == null) {
                Intrinsics.throwNpe();
            }
            photoView5.setImageDrawable(imageView2.getDrawable());
        }
    }

    private final void C() {
        BlankView blankView = this.E0;
        if (blankView == null) {
            Intrinsics.throwNpe();
        }
        blankView.setVisibility(this.Q0 ? 0 : 4);
        if (this.Q0) {
            if (this.R0 != -1) {
                BlankView blankView2 = this.E0;
                if (blankView2 == null) {
                    Intrinsics.throwNpe();
                }
                blankView2.r0 = this.R0;
            }
            if (this.T0 != -1) {
                BlankView blankView3 = this.E0;
                if (blankView3 == null) {
                    Intrinsics.throwNpe();
                }
                blankView3.q0 = this.T0;
            }
            if (this.S0 != -1) {
                BlankView blankView4 = this.E0;
                if (blankView4 == null) {
                    Intrinsics.throwNpe();
                }
                blankView4.s0 = this.S0;
            }
            BlankView blankView5 = this.E0;
            Rect rect = this.N0;
            if (rect == null) {
                Intrinsics.throwNpe();
            }
            int width = rect.width();
            Rect rect2 = this.N0;
            if (rect2 == null) {
                Intrinsics.throwNpe();
            }
            com.lxj.xpopup.e.c.a(blankView5, width, rect2.height());
            BlankView blankView6 = this.E0;
            if (blankView6 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect3 = this.N0;
            if (rect3 == null) {
                Intrinsics.throwNpe();
            }
            blankView6.setTranslationX(rect3.left);
            BlankView blankView7 = this.E0;
            if (blankView7 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect4 = this.N0;
            if (rect4 == null) {
                Intrinsics.throwNpe();
            }
            blankView7.setTranslationY(rect4.top);
            BlankView blankView8 = this.E0;
            if (blankView8 == null) {
                Intrinsics.throwNpe();
            }
            blankView8.invalidate();
        }
    }

    private final void D() {
        int i;
        List<String> list = this.J0;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        if (list.size() > 1) {
            if (this.W0) {
                int i2 = this.M0;
                List<String> list2 = this.J0;
                if (list2 == null) {
                    Intrinsics.throwNpe();
                }
                i = i2 % list2.size();
            } else {
                i = this.M0;
            }
            TextView textView = this.F0;
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(String.valueOf(i + 1));
            sb.append("/");
            List<String> list3 = this.J0;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            sb.append(list3.size());
            textView.setText(sb.toString());
        }
        if (this.U0) {
            TextView textView2 = this.G0;
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setVisibility(0);
        }
    }

    protected final void A() {
        m0.c(PermissionConstants.i).a(g.f9363a).a(new h()).a();
    }

    public View a(int i) {
        if (this.b1 == null) {
            this.b1 = new HashMap();
        }
        View view = (View) this.b1.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.b1.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.lxj.xpopup.d.d
    public void a(boolean z) {
    }

    @NotNull
    public final MMViewerPopupView d(boolean z) {
        this.W0 = z;
        return this;
    }

    @NotNull
    public final MMViewerPopupView e(boolean z) {
        this.V0 = z;
        return this;
    }

    @NotNull
    public final MMViewerPopupView f(boolean z) {
        this.Q0 = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void f() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void g() {
        if (this.O0 == null) {
            PhotoViewContainer photoViewContainer = this.D0;
            if (photoViewContainer == null) {
                Intrinsics.throwNpe();
            }
            photoViewContainer.setBackgroundColor(0);
            e();
            HackyViewPager hackyViewPager = this.H0;
            if (hackyViewPager == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager.setVisibility(4);
            BlankView blankView = this.E0;
            if (blankView == null) {
                Intrinsics.throwNpe();
            }
            blankView.setVisibility(4);
            return;
        }
        TextView textView = this.F0;
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        textView.setVisibility(4);
        TextView textView2 = this.G0;
        if (textView2 == null) {
            Intrinsics.throwNpe();
        }
        textView2.setVisibility(4);
        HackyViewPager hackyViewPager2 = this.H0;
        if (hackyViewPager2 == null) {
            Intrinsics.throwNpe();
        }
        hackyViewPager2.setVisibility(4);
        PhotoView photoView = this.P0;
        if (photoView == null) {
            Intrinsics.throwNpe();
        }
        photoView.setVisibility(0);
        PhotoViewContainer photoViewContainer2 = this.D0;
        if (photoViewContainer2 == null) {
            Intrinsics.throwNpe();
        }
        photoViewContainer2.t0 = true;
        PhotoView photoView2 = this.P0;
        if (photoView2 == null) {
            Intrinsics.throwNpe();
        }
        ViewParent parent = photoView2.getParent();
        if (parent != null) {
            t.a((ViewGroup) parent, new TransitionSet().a(1000L).a(new ChangeBounds()).a(new ChangeTransform()).a(new ChangeImageTransform()).a((TimeInterpolator) new b.g.b.a.b()).a((Transition.g) new c()));
            PhotoView photoView3 = this.P0;
            if (photoView3 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect = this.N0;
            if (rect == null) {
                Intrinsics.throwNpe();
            }
            photoView3.setTranslationY(rect.top);
            PhotoView photoView4 = this.P0;
            if (photoView4 == null) {
                Intrinsics.throwNpe();
            }
            Rect rect2 = this.N0;
            if (rect2 == null) {
                Intrinsics.throwNpe();
            }
            photoView4.setTranslationX(rect2.left);
            PhotoView photoView5 = this.P0;
            if (photoView5 == null) {
                Intrinsics.throwNpe();
            }
            photoView5.setScaleX(1.0f);
            PhotoView photoView6 = this.P0;
            if (photoView6 == null) {
                Intrinsics.throwNpe();
            }
            photoView6.setScaleY(1.0f);
            PhotoView photoView7 = this.P0;
            if (photoView7 == null) {
                Intrinsics.throwNpe();
            }
            ImageView imageView = this.O0;
            if (imageView == null) {
                Intrinsics.throwNpe();
            }
            photoView7.setScaleType(imageView.getScaleType());
            PhotoView photoView8 = this.P0;
            Rect rect3 = this.N0;
            if (rect3 == null) {
                Intrinsics.throwNpe();
            }
            int width = rect3.width();
            Rect rect4 = this.N0;
            if (rect4 == null) {
                Intrinsics.throwNpe();
            }
            com.lxj.xpopup.e.c.a(photoView8, width, rect4.height());
            b(0);
            View view = this.X0;
            if (view != null) {
                if (view == null) {
                    Intrinsics.throwNpe();
                }
                view.animate().alpha(0.0f).setDuration(com.lxj.xpopup.b.a()).setListener(new d()).start();
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @NotNull
    protected final ArgbEvaluator getArgbEvaluator() {
        return this.I0;
    }

    protected final int getBgColor() {
        return this.Y0;
    }

    @NotNull
    protected final FrameLayout getContainer() {
        return this.C0;
    }

    protected final int getCurentPosition() {
        return this.M0;
    }

    @Nullable
    protected final View getCustomView() {
        return this.X0;
    }

    @Nullable
    protected final k getImageLoader() {
        return this.K0;
    }

    @Nullable
    protected final HackyViewPager getPager() {
        return this.H0;
    }

    @Nullable
    protected final PhotoViewContainer getPhotoViewContainer() {
        return this.D0;
    }

    protected final int getPlaceholderColor() {
        return this.R0;
    }

    protected final int getPlaceholderRadius() {
        return this.T0;
    }

    protected final int getPlaceholderStrokeColor() {
        return this.S0;
    }

    @Nullable
    protected final BlankView getPlaceholderView() {
        return this.E0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return R.layout._xpopup_mm_viewer_popup_view;
    }

    @Nullable
    protected final Rect getRect() {
        return this.N0;
    }

    @Nullable
    protected final PhotoView getSnapshotView() {
        return this.P0;
    }

    @Nullable
    protected final ImageView getSrcView() {
        return this.O0;
    }

    @Nullable
    protected final com.lxj.xpopup.d.h getSrcViewUpdateListener() {
        return this.L0;
    }

    @Nullable
    protected final TextView getTv_pager_indicator() {
        return this.F0;
    }

    @Nullable
    protected final TextView getTv_save() {
        return this.G0;
    }

    @NotNull
    protected final List<String> getUrls() {
        return this.J0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void h() {
        if (this.O0 == null) {
            PhotoViewContainer photoViewContainer = this.D0;
            if (photoViewContainer == null) {
                Intrinsics.throwNpe();
            }
            photoViewContainer.setBackgroundColor(this.Y0);
            HackyViewPager hackyViewPager = this.H0;
            if (hackyViewPager == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager.setVisibility(0);
            PhotoViewContainer photoViewContainer2 = this.D0;
            if (photoViewContainer2 == null) {
                Intrinsics.throwNpe();
            }
            photoViewContainer2.t0 = false;
            super.f();
            return;
        }
        PhotoViewContainer photoViewContainer3 = this.D0;
        if (photoViewContainer3 == null) {
            Intrinsics.throwNpe();
        }
        photoViewContainer3.t0 = true;
        PhotoView photoView = this.P0;
        if (photoView == null) {
            Intrinsics.throwNpe();
        }
        photoView.setVisibility(0);
        View view = this.X0;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwNpe();
            }
            view.setVisibility(0);
        }
        PhotoView photoView2 = this.P0;
        if (photoView2 == null) {
            Intrinsics.throwNpe();
        }
        photoView2.post(new e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void l() {
        TextView textView;
        HackyViewPager hackyViewPager;
        super.l();
        this.F0 = (TextView) findViewById(R.id.tv_pager_indicator);
        this.a1 = (ImageLoadingView) findViewById(R.id.loading_view);
        ImageLoadingView imageLoadingView = this.a1;
        if (imageLoadingView != null) {
            imageLoadingView.b();
        }
        this.Z0 = (IndicatorCirclePointsLayout) findViewById(R.id.indicator);
        this.G0 = (TextView) findViewById(R.id.tv_save);
        this.E0 = (BlankView) findViewById(R.id.placeholderView);
        this.D0 = (PhotoViewContainer) findViewById(R.id.photoViewContainer);
        PhotoViewContainer photoViewContainer = this.D0;
        if (photoViewContainer != null) {
            photoViewContainer.setOnDragChangeListener(this);
        }
        this.H0 = (HackyViewPager) findViewById(R.id.pager);
        HackyViewPager hackyViewPager2 = this.H0;
        if (hackyViewPager2 != null) {
            hackyViewPager2.setAdapter(new a());
        }
        HackyViewPager hackyViewPager3 = this.H0;
        if (hackyViewPager3 != null) {
            List<String> list = this.J0;
            if (list == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager3.setOffscreenPageLimit(list.size());
        }
        HackyViewPager hackyViewPager4 = this.H0;
        if (hackyViewPager4 != null) {
            hackyViewPager4.setCurrentItem(this.M0);
        }
        HackyViewPager hackyViewPager5 = this.H0;
        if (hackyViewPager5 != null) {
            hackyViewPager5.setVisibility(4);
        }
        IndicatorCirclePointsLayout indicatorCirclePointsLayout = this.Z0;
        if (indicatorCirclePointsLayout != null) {
            List<String> list2 = this.J0;
            if (list2 == null) {
                Intrinsics.throwNpe();
            }
            indicatorCirclePointsLayout.setIndicatorsCount(list2.size());
        }
        B();
        if (this.W0 && (hackyViewPager = this.H0) != null) {
            List<String> list3 = this.J0;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            hackyViewPager.setOffscreenPageLimit(list3.size() / 2);
        }
        HackyViewPager hackyViewPager6 = this.H0;
        if (hackyViewPager6 != null) {
            hackyViewPager6.a(new f());
        }
        if (!this.V0 && (textView = this.F0) != null) {
            textView.setVisibility(8);
        }
        if (!this.U0) {
            TextView textView2 = this.G0;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.G0;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void p() {
        super.p();
        this.O0 = null;
    }

    protected final void setArgbEvaluator(@NotNull ArgbEvaluator argbEvaluator) {
        Intrinsics.checkParameterIsNotNull(argbEvaluator, "<set-?>");
        this.I0 = argbEvaluator;
    }

    protected final void setBgColor(int i) {
        this.Y0 = i;
    }

    protected final void setContainer(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkParameterIsNotNull(frameLayout, "<set-?>");
        this.C0 = frameLayout;
    }

    protected final void setCurentPosition(int i) {
        this.M0 = i;
    }

    protected final void setCustomView(@Nullable View view) {
        this.X0 = view;
    }

    protected final void setImageLoader(@Nullable k kVar) {
        this.K0 = kVar;
    }

    protected final void setInfinite(boolean z) {
        this.W0 = z;
    }

    public final void setLoadingProgress(int i) {
        ImageLoadingView imageLoadingView = this.a1;
        if (imageLoadingView != null) {
            if (imageLoadingView == null) {
                Intrinsics.throwNpe();
            }
            if (imageLoadingView.getVisibility() == 0) {
                ImageLoadingView imageLoadingView2 = this.a1;
                if (imageLoadingView2 == null) {
                    Intrinsics.throwNpe();
                }
                imageLoadingView2.setProgress(i);
            }
        }
    }

    protected final void setPager(@Nullable HackyViewPager hackyViewPager) {
        this.H0 = hackyViewPager;
    }

    protected final void setPhotoViewContainer(@Nullable PhotoViewContainer photoViewContainer) {
        this.D0 = photoViewContainer;
    }

    /* renamed from: setPlaceholderColor  reason: collision with other method in class */
    protected final void m9setPlaceholderColor(int i) {
        this.R0 = i;
    }

    /* renamed from: setPlaceholderRadius  reason: collision with other method in class */
    protected final void m10setPlaceholderRadius(int i) {
        this.T0 = i;
    }

    /* renamed from: setPlaceholderStrokeColor  reason: collision with other method in class */
    protected final void m11setPlaceholderStrokeColor(int i) {
        this.S0 = i;
    }

    protected final void setPlaceholderView(@Nullable BlankView blankView) {
        this.E0 = blankView;
    }

    protected final void setRect(@Nullable Rect rect) {
        this.N0 = rect;
    }

    protected final void setShowIndicator(boolean z) {
        this.V0 = z;
    }

    protected final void setShowPlaceholder(boolean z) {
        this.Q0 = z;
    }

    protected final void setShowSaveBtn(boolean z) {
        this.U0 = z;
    }

    protected final void setSnapshotView(@Nullable PhotoView photoView) {
        this.P0 = photoView;
    }

    protected final void setSrcView(@Nullable ImageView imageView) {
        this.O0 = imageView;
    }

    /* renamed from: setSrcViewUpdateListener  reason: collision with other method in class */
    protected final void m12setSrcViewUpdateListener(@Nullable com.lxj.xpopup.d.h hVar) {
        this.L0 = hVar;
    }

    protected final void setTv_pager_indicator(@Nullable TextView textView) {
        this.F0 = textView;
    }

    protected final void setTv_save(@Nullable TextView textView) {
        this.G0 = textView;
    }

    protected final void setUrls(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.J0 = list;
    }

    public void u() {
        HashMap hashMap = this.b1;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    protected final boolean v() {
        return this.W0;
    }

    protected final boolean w() {
        return this.V0;
    }

    protected final boolean x() {
        return this.Q0;
    }

    protected final boolean y() {
        return this.U0;
    }

    public final int z() {
        ImageLoadingView imageLoadingView = this.a1;
        if (imageLoadingView == null) {
            Intrinsics.throwNpe();
        }
        return imageLoadingView.getVisibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        PhotoViewContainer photoViewContainer = this.D0;
        if (photoViewContainer == null) {
            Intrinsics.throwNpe();
        }
        Drawable background = photoViewContainer.getBackground();
        if (background != null) {
            int color = ((ColorDrawable) background).getColor();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new b(color, i));
            ValueAnimator duration = ofFloat.setDuration(com.lxj.xpopup.b.a());
            Intrinsics.checkExpressionValueIsNotNull(duration, "animator.setDuration(XPo…ationDuration().toLong())");
            duration.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void c() {
        if (this.s0 == PopupStatus.Show) {
            this.s0 = PopupStatus.Dismissing;
            if (this.O0 != null) {
                HackyViewPager hackyViewPager = this.H0;
                if (hackyViewPager == null) {
                    Intrinsics.throwNpe();
                }
                HackyViewPager hackyViewPager2 = this.H0;
                if (hackyViewPager2 == null) {
                    Intrinsics.throwNpe();
                }
                View childAt = hackyViewPager.getChildAt(hackyViewPager2.getCurrentItem());
                if (childAt != null) {
                    PhotoView photoView = (PhotoView) childAt;
                    if (photoView != null) {
                        Matrix matrix = new Matrix();
                        photoView.b(matrix);
                        PhotoView photoView2 = this.P0;
                        if (photoView2 == null) {
                            Intrinsics.throwNpe();
                        }
                        photoView2.d(matrix);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.lxj.xpopup.photoview.PhotoView");
                }
            }
            g();
        }
    }

    @NotNull
    public final MMViewerPopupView setPlaceholderColor(int i) {
        this.R0 = i;
        return this;
    }

    @NotNull
    public final MMViewerPopupView setPlaceholderRadius(int i) {
        this.T0 = i;
        return this;
    }

    @NotNull
    public final MMViewerPopupView setPlaceholderStrokeColor(int i) {
        this.S0 = i;
        return this;
    }

    @NotNull
    public final MMViewerPopupView setSrcViewUpdateListener(@Nullable com.lxj.xpopup.d.h hVar) {
        this.L0 = hVar;
        return this;
    }

    @NotNull
    public final MMViewerPopupView a(@NotNull List<String> urls) {
        Intrinsics.checkParameterIsNotNull(urls, "urls");
        this.J0 = urls;
        return this;
    }

    @NotNull
    public final MMViewerPopupView a(@Nullable k kVar) {
        this.K0 = kVar;
        return this;
    }

    @NotNull
    public final MMViewerPopupView a(@Nullable ImageView imageView, @NotNull String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (this.J0 == null) {
            this.J0 = new ArrayList();
        }
        List<String> list = this.J0;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        list.clear();
        List<String> list2 = this.J0;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        list2.add(url);
        a(imageView, 0);
        return this;
    }

    public final void h(boolean z) {
        ImageLoadingView imageLoadingView = this.a1;
        if (imageLoadingView == null) {
            Intrinsics.throwNpe();
        }
        if (imageLoadingView.getVisibility() != 0 || !z) {
            ImageLoadingView imageLoadingView2 = this.a1;
            if (imageLoadingView2 == null) {
                Intrinsics.throwNpe();
            }
            if (imageLoadingView2.getVisibility() == 0 || z) {
                ImageLoadingView imageLoadingView3 = this.a1;
                if (imageLoadingView3 == null) {
                    Intrinsics.throwNpe();
                }
                imageLoadingView3.setVisibility(z ? 0 : 4);
            }
        }
    }

    @NotNull
    public final MMViewerPopupView a(@Nullable ImageView imageView, int i) {
        this.O0 = imageView;
        this.M0 = i;
        if (imageView != null) {
            int[] iArr = new int[2];
            ImageView imageView2 = this.O0;
            if (imageView2 == null) {
                Intrinsics.throwNpe();
            }
            imageView2.getLocationInWindow(iArr);
            this.N0 = new Rect(iArr[0], iArr[1], iArr[0] + imageView.getWidth(), iArr[1] + imageView.getHeight());
        }
        return this;
    }

    public final void a(@Nullable ImageView imageView) {
        a(imageView, this.M0);
        B();
    }

    @Override // com.lxj.xpopup.d.d
    public void a() {
        c();
    }

    @Override // com.lxj.xpopup.d.d
    public void a(int i, float f2, float f3) {
        TextView textView = this.F0;
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        float f4 = 1 - f3;
        textView.setAlpha(f4);
        View view = this.X0;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwNpe();
            }
            view.setAlpha(f4);
        }
        if (this.U0) {
            TextView textView2 = this.G0;
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setAlpha(f4);
        }
        PhotoViewContainer photoViewContainer = this.D0;
        if (photoViewContainer == null) {
            Intrinsics.throwNpe();
        }
        Object evaluate = this.I0.evaluate(f3 * 0.8f, Integer.valueOf(this.Y0), 0);
        if (evaluate != null) {
            photoViewContainer.setBackgroundColor(((Integer) evaluate).intValue());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    @NotNull
    public final MMViewerPopupView g(boolean z) {
        this.U0 = z;
        return this;
    }
}
