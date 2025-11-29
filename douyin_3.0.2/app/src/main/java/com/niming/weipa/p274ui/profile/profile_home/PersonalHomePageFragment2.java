package com.niming.weipa.p274ui.profile.profile_home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NotificationCompat;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1496j;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.jaeger.library.StatusBarUtil;
import com.lili.dwalulu.R;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.PersonInfo;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.edit_info.EditPersonalActivity;
import com.niming.weipa.p274ui.profile.FocusOnActivity;
import com.niming.weipa.p274ui.profile.p281a.PersonalHomePageFragmentAdapter;
import com.niming.weipa.utils.NumericFormatUtils;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PersonalHomePageFragment2.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 t2\u00020\u0001:\u0001tB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0002J\u0012\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0002J\u0010\u0010\\\u001a\u00020Y2\u0006\u0010]\u001a\u00020[H\u0002J\b\u0010^\u001a\u00020UH\u0016J\b\u0010_\u001a\u00020YH\u0016J\b\u0010`\u001a\u00020YH\u0003J\b\u0010a\u001a\u00020YH\u0002J\u0006\u0010b\u001a\u00020YJ\u0010\u0010c\u001a\u00020Y2\u0006\u0010d\u001a\u00020IH\u0016J\u000e\u0010e\u001a\u00020Y2\u0006\u0010B\u001a\u00020CJ\u0010\u0010f\u001a\u00020Y2\u0006\u0010g\u001a\u00020IH\u0016J\b\u0010h\u001a\u00020YH\u0016J\u0010\u0010i\u001a\u00020Y2\u0006\u0010j\u001a\u00020kH\u0007J\b\u0010l\u001a\u00020YH\u0016J\u0010\u0010m\u001a\u00020Y2\u0006\u0010n\u001a\u00020\u0019H\u0002J\b\u0010o\u001a\u00020YH\u0002J\u0010\u0010p\u001a\u00020Y2\u0006\u0010q\u001a\u00020rH\u0002J\u0010\u0010s\u001a\u00020Y2\b\u0010B\u001a\u0004\u0018\u00010CR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001a\u0010-\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\u001a\u00106\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\u001a\u00109\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00100\"\u0004\b;\u00102R\u001a\u0010<\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00100\"\u0004\b>\u00102R\u001a\u0010?\u001a\u00020.X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00100\"\u0004\bA\u00102R\u001c\u0010B\u001a\u0004\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010H\u001a\u00020IX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020OX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006u"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "back_button_img", "Landroid/widget/ImageView;", "getBack_button_img", "()Landroid/widget/ImageView;", "setBack_button_img", "(Landroid/widget/ImageView;)V", "ivBackLeft", "getIvBackLeft", "setIvBackLeft", "ivTopBg", "getIvTopBg", "setIvTopBg", "iv_user_avatar", "getIv_user_avatar", "setIv_user_avatar", "mToolBar", "Landroidx/appcompat/widget/Toolbar;", "getMToolBar", "()Landroidx/appcompat/widget/Toolbar;", "setMToolBar", "(Landroidx/appcompat/widget/Toolbar;)V", "personInfo", "Lcom/niming/weipa/model/PersonInfo;", "getPersonInfo", "()Lcom/niming/weipa/model/PersonInfo;", "setPersonInfo", "(Lcom/niming/weipa/model/PersonInfo;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "titleContainer", "Landroid/view/ViewGroup;", "getTitleContainer", "()Landroid/view/ViewGroup;", "setTitleContainer", "(Landroid/view/ViewGroup;)V", "title_avater", "getTitle_avater", "setTitle_avater", "title_title", "Landroid/widget/TextView;", "getTitle_title", "()Landroid/widget/TextView;", "setTitle_title", "(Landroid/widget/TextView;)V", "tvFansNum", "getTvFansNum", "setTvFansNum", "tvPersonalFlow", "getTvPersonalFlow", "setTvPersonalFlow", "tvPlayNum", "getTvPlayNum", "setTvPlayNum", "tvSign", "getTvSign", "setTvSign", "tv_user_title", "getTv_user_title", "setTv_user_title", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "()Lcom/niming/weipa/model/VideoInfo2;", "setVideoInfo", "(Lcom/niming/weipa/model/VideoInfo2;)V", "viewZanWei", "Landroid/view/View;", "getViewZanWei", "()Landroid/view/View;", "setViewZanWei", "(Landroid/view/View;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getStatusBarHeight", "", "context", "Landroid/content/Context;", "getUserFollow", "", FocusOnActivity.f28185e, "", "getUserInfoById", "uid", "getViewRes", "init", "initStatus", "initTab", "initUI", "initView", "view", "initViewPager", "onClick", "v", "onDetach", "onMessageEvent", NotificationCompat.f2834ag, "Lcom/niming/weipa/model/RefreshEvent;", "onResume", "renderUI", FileDownloadBroadcastHandler.f25449b, "switchFollow", "updateFlowUI", "follow", "", "updateUI", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PersonalHomePageFragment2 extends AbstractC4808a {

    /* renamed from: z */
    public static final C5262a f28349z = new C5262a(null);
    @Nullable

    /* renamed from: A */
    private VideoInfo2 f28350A;
    @Nullable

    /* renamed from: B */
    private PersonInfo f28351B;

    /* renamed from: C */
    private HashMap f28352C;
    @NotNull

    /* renamed from: j */
    public ViewPager f28353j;
    @NotNull

    /* renamed from: k */
    public ImageView f28354k;
    @NotNull

    /* renamed from: l */
    public TextView f28355l;
    @NotNull

    /* renamed from: m */
    public TextView f28356m;
    @NotNull

    /* renamed from: n */
    public TextView f28357n;
    @NotNull

    /* renamed from: o */
    public TextView f28358o;
    @NotNull

    /* renamed from: p */
    public TextView f28359p;
    @NotNull

    /* renamed from: q */
    public TextView f28360q;
    @NotNull

    /* renamed from: r */
    public Toolbar f28361r;
    @NotNull

    /* renamed from: s */
    public ViewGroup f28362s;
    @NotNull

    /* renamed from: t */
    public ImageView f28363t;
    @NotNull

    /* renamed from: u */
    public ImageView f28364u;
    @NotNull

    /* renamed from: v */
    public ImageView f28365v;
    @NotNull

    /* renamed from: w */
    public ImageView f28366w;
    @NotNull

    /* renamed from: x */
    public SmartTabLayout f28367x;
    @NotNull

    /* renamed from: y */
    public View f28368y;

    /* renamed from: K */
    public final void m7266K() {
    }

    /* renamed from: L */
    public void m7265L() {
        HashMap hashMap = this.f28352C;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View m7261a(int i) {
        if (this.f28352C == null) {
            this.f28352C = new HashMap();
        }
        View view = (View) this.f28352C.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28352C.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_personal_home_page3;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7265L();
    }

    /* renamed from: a */
    public final void m7255a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f28353j = viewPager;
    }

    @NotNull
    /* renamed from: s */
    public final ViewPager m7232s() {
        ViewPager viewPager = this.f28353j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m7258a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28354k = imageView;
    }

    @NotNull
    /* renamed from: t */
    public final ImageView m7231t() {
        ImageView imageView = this.f28354k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_user_avatar");
        }
        return imageView;
    }

    /* renamed from: a */
    public final void m7257a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28355l = textView;
    }

    @NotNull
    /* renamed from: u */
    public final TextView m7230u() {
        TextView textView = this.f28355l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_user_title");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m7246b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28356m = textView;
    }

    @NotNull
    /* renamed from: v */
    public final TextView m7229v() {
        TextView textView = this.f28356m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m7241c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28357n = textView;
    }

    @NotNull
    /* renamed from: w */
    public final TextView m7228w() {
        TextView textView = this.f28357n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title_title");
        }
        return textView;
    }

    /* renamed from: d */
    public final void m7236d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28358o = textView;
    }

    @NotNull
    /* renamed from: x */
    public final TextView m7227x() {
        TextView textView = this.f28358o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
        }
        return textView;
    }

    /* renamed from: e */
    public final void m7234e(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28359p = textView;
    }

    @NotNull
    /* renamed from: y */
    public final TextView m7226y() {
        TextView textView = this.f28359p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
        }
        return textView;
    }

    /* renamed from: f */
    public final void m7233f(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28360q = textView;
    }

    @NotNull
    /* renamed from: z */
    public final TextView m7225z() {
        TextView textView = this.f28360q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSign");
        }
        return textView;
    }

    @NotNull
    /* renamed from: A */
    public final Toolbar m7276A() {
        Toolbar toolbar = this.f28361r;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolBar");
        }
        return toolbar;
    }

    /* renamed from: a */
    public final void m7256a(@NotNull Toolbar toolbar) {
        Intrinsics.checkParameterIsNotNull(toolbar, "<set-?>");
        this.f28361r = toolbar;
    }

    @NotNull
    /* renamed from: B */
    public final ViewGroup m7275B() {
        ViewGroup viewGroup = this.f28362s;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
        }
        return viewGroup;
    }

    /* renamed from: a */
    public final void m7259a(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(viewGroup, "<set-?>");
        this.f28362s = viewGroup;
    }

    @NotNull
    /* renamed from: C */
    public final ImageView m7274C() {
        ImageView imageView = this.f28363t;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBackLeft");
        }
        return imageView;
    }

    /* renamed from: b */
    public final void m7247b(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28363t = imageView;
    }

    @NotNull
    /* renamed from: D */
    public final ImageView m7273D() {
        ImageView imageView = this.f28364u;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back_button_img");
        }
        return imageView;
    }

    /* renamed from: c */
    public final void m7242c(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28364u = imageView;
    }

    @NotNull
    /* renamed from: E */
    public final ImageView m7272E() {
        ImageView imageView = this.f28365v;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title_avater");
        }
        return imageView;
    }

    /* renamed from: d */
    public final void m7237d(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28365v = imageView;
    }

    @NotNull
    /* renamed from: F */
    public final ImageView m7271F() {
        ImageView imageView = this.f28366w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTopBg");
        }
        return imageView;
    }

    /* renamed from: e */
    public final void m7235e(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28366w = imageView;
    }

    @NotNull
    /* renamed from: G */
    public final SmartTabLayout m7270G() {
        SmartTabLayout smartTabLayout = this.f28367x;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m7249a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f28367x = smartTabLayout;
    }

    @NotNull
    /* renamed from: H */
    public final View m7269H() {
        View view = this.f28368y;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewZanWei");
        }
        return view;
    }

    /* renamed from: b */
    public final void m7248b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f28368y = view;
    }

    @Nullable
    /* renamed from: I */
    public final VideoInfo2 m7268I() {
        return this.f28350A;
    }

    /* renamed from: a */
    public final void m7252a(@Nullable VideoInfo2 videoInfo2) {
        this.f28350A = videoInfo2;
    }

    @Nullable
    /* renamed from: J */
    public final PersonInfo m7267J() {
        return this.f28351B;
    }

    /* renamed from: a */
    public final void m7254a(@Nullable PersonInfo personInfo) {
        this.f28351B = personInfo;
    }

    /* compiled from: PersonalHomePageFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2;", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$a */
    /* loaded from: classes2.dex */
    public static final class C5262a {
        private C5262a() {
        }

        public /* synthetic */ C5262a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PersonalHomePageFragment2 m7223a(@NotNull VideoInfo2 videoInfo) {
            Intrinsics.checkParameterIsNotNull(videoInfo, "videoInfo");
            Bundle bundle = new Bundle();
            bundle.putSerializable("videoInfo", videoInfo);
            PersonalHomePageFragment2 bVar = new PersonalHomePageFragment2();
            bVar.setArguments(bundle);
            return bVar;
        }

        @NotNull
        /* renamed from: a */
        public final PersonalHomePageFragment2 m7224a() {
            Bundle bundle = new Bundle();
            PersonalHomePageFragment2 bVar = new PersonalHomePageFragment2();
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("videoInfo") : null;
        if (serializable != null) {
            this.f28350A = (VideoInfo2) serializable;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        VideoInfo2.UserBean user;
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.back_button_img /* 2131296362 */:
            case R.id.ivBack /* 2131296617 */:
            case R.id.ivBackLeft /* 2131296618 */:
                this.f26512c.onBackPressed();
                return;
            case R.id.tvPersonalFlow /* 2131297094 */:
                UserInfo2 userInfo2 = m9134n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                String code = userInfo2.getCode();
                VideoInfo2 videoInfo2 = this.f28350A;
                if (Intrinsics.areEqual(code, (videoInfo2 == null || (user = videoInfo2.getUser()) == null) ? null : user.getCode())) {
                    EditPersonalActivity.C4914a aVar = EditPersonalActivity.f27258a;
                    Activity activity = this.f26512c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    UserInfo2 userInfo22 = m9134n();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                    aVar.m8596a(activity, userInfo22);
                    return;
                }
                m7262O();
                return;
            default:
                return;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        View findViewById = view.findViewById(R.id.personalHomePageViewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.personalHomePageViewpager)");
        this.f28353j = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.iv_user_avatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.iv_user_avatar)");
        this.f28354k = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tv_user_title);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tv_user_title)");
        this.f28355l = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tabLayout)");
        this.f28367x = (SmartTabLayout) findViewById4;
        View findViewById5 = view.findViewById(R.id.toolbar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.toolbar)");
        this.f28361r = (Toolbar) findViewById5;
        View findViewById6 = view.findViewById(R.id.title_layout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.title_layout)");
        this.f28362s = (ViewGroup) findViewById6;
        View findViewById7 = view.findViewById(R.id.tvPersonalFlow);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.tvPersonalFlow)");
        this.f28356m = (TextView) findViewById7;
        View findViewById8 = view.findViewById(R.id.ivBackLeft);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "view.findViewById(R.id.ivBackLeft)");
        this.f28363t = (ImageView) findViewById8;
        View findViewById9 = view.findViewById(R.id.back_button_img);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "view.findViewById(R.id.back_button_img)");
        this.f28364u = (ImageView) findViewById9;
        View findViewById10 = view.findViewById(R.id.title_avater);
        Intrinsics.checkExpressionValueIsNotNull(findViewById10, "view.findViewById(R.id.title_avater)");
        this.f28365v = (ImageView) findViewById10;
        View findViewById11 = view.findViewById(R.id.title_title);
        Intrinsics.checkExpressionValueIsNotNull(findViewById11, "view.findViewById(R.id.title_title)");
        this.f28357n = (TextView) findViewById11;
        View findViewById12 = view.findViewById(R.id.tvPlayNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById12, "view.findViewById(R.id.tvPlayNum)");
        this.f28358o = (TextView) findViewById12;
        View findViewById13 = view.findViewById(R.id.tvFansNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById13, "view.findViewById(R.id.tvFansNum)");
        this.f28359p = (TextView) findViewById13;
        View findViewById14 = view.findViewById(R.id.ivTopBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById14, "view.findViewById(R.id.ivTopBg)");
        this.f28366w = (ImageView) findViewById14;
        View findViewById15 = view.findViewById(R.id.tvSign);
        Intrinsics.checkExpressionValueIsNotNull(findViewById15, "view.findViewById(R.id.tvSign)");
        this.f28360q = (TextView) findViewById15;
        View findViewById16 = view.findViewById(R.id.viewZanWei);
        Intrinsics.checkExpressionValueIsNotNull(findViewById16, "view.findViewById(R.id.viewZanWei)");
        this.f28368y = findViewById16;
        TextView textView = this.f28356m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
        }
        PersonalHomePageFragment2 bVar = this;
        textView.setOnClickListener(bVar);
        ImageView imageView = this.f28363t;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBackLeft");
        }
        imageView.setOnClickListener(bVar);
        ImageView imageView2 = this.f28364u;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back_button_img");
        }
        imageView2.setOnClickListener(bVar);
        m7264M();
        m7240c(this.f28350A);
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        VideoInfo2 videoInfo2 = this.f28350A;
        if (videoInfo2 != null) {
            if (videoInfo2 == null) {
                Intrinsics.throwNpe();
            }
            VideoInfo2.UserBean user = videoInfo2.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoInfo!!.user");
            String code = user.getCode();
            Intrinsics.checkExpressionValueIsNotNull(code, "videoInfo!!.user.code");
            m7243b(code);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    /* renamed from: M */
    private final void m7264M() {
        if (Build.VERSION.SDK_INT >= 19) {
            StatusBarUtil.m12277a(getActivity(), (View) null);
            Context context = getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
            int a = m7260a(context);
            ViewGroup viewGroup = this.f28362s;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                CollapsingToolbarLayout.LayoutParams layoutParams2 = (CollapsingToolbarLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = a;
                ViewGroup viewGroup2 = this.f28362s;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                }
                viewGroup2.setLayoutParams(layoutParams2);
                Toolbar toolbar = this.f28361r;
                if (toolbar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToolBar");
                }
                ViewGroup.LayoutParams layoutParams3 = toolbar.getLayoutParams();
                if (layoutParams3 != null) {
                    CollapsingToolbarLayout.LayoutParams layoutParams4 = (CollapsingToolbarLayout.LayoutParams) layoutParams3;
                    layoutParams4.topMargin = a;
                    Toolbar toolbar2 = this.f28361r;
                    if (toolbar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mToolBar");
                    }
                    toolbar2.setLayoutParams(layoutParams4);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            }
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
        }
    }

    /* renamed from: a */
    private final int m7260a(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: N */
    private final void m7263N() {
        SmartTabLayout smartTabLayout = this.f28367x;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.f28353j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    /* renamed from: b */
    public final void m7244b(@NotNull VideoInfo2 videoInfo) {
        Intrinsics.checkParameterIsNotNull(videoInfo, "videoInfo");
        ViewPager viewPager = this.f28353j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager.setAdapter(new PersonalHomePageFragmentAdapter(getChildFragmentManager(), videoInfo));
    }

    /* renamed from: c */
    public final void m7240c(@Nullable VideoInfo2 videoInfo2) {
        if (videoInfo2 != null) {
            this.f28350A = videoInfo2;
            m7244b(videoInfo2);
            m7263N();
            VideoInfo2.UserBean user = videoInfo2.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoInfo.user");
            String code = user.getCode();
            Intrinsics.checkExpressionValueIsNotNull(code, "videoInfo.user.code");
            m7243b(code);
        }
    }

    /* renamed from: O */
    private final void m7262O() {
        VideoInfo2.UserBean user;
        m9132q();
        VideoInfo2 videoInfo2 = this.f28350A;
        m7239c((videoInfo2 == null || (user = videoInfo2.getUser()) == null) ? null : user.getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7245b(PersonInfo personInfo) {
        if (isAdded()) {
            m7238c(personInfo.getIs_attention() == 1);
            Context context = getContext();
            String avatar = personInfo.getAvatar();
            ImageView imageView = this.f28354k;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iv_user_avatar");
            }
            ImageLoaderUtils.m9144e(context, avatar, imageView);
            Context context2 = getContext();
            String avatar2 = personInfo.getAvatar();
            ImageView imageView2 = this.f28365v;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title_avater");
            }
            ImageLoaderUtils.m9144e(context2, avatar2, imageView2);
            GlideRequest<Drawable> g = GlideApp.m9654a(this.f26512c).mo9425b(personInfo.getCover()).mo9456k().mo9563a((int) R.drawable.shape_gray_bg_r5);
            ImageView imageView3 = this.f28366w;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTopBg");
            }
            g.m25366a(imageView3);
            TextView textView = this.f28355l;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_user_title");
            }
            textView.setText(personInfo.getNick());
            TextView textView2 = this.f28357n;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title_title");
            }
            textView2.setText(personInfo.getNick());
            TextView textView3 = this.f28360q;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSign");
            }
            textView3.setText(personInfo.getIntro());
            String intro = personInfo.getIntro();
            Intrinsics.checkExpressionValueIsNotNull(intro, "model.intro");
            if (intro.length() == 0) {
                View view = this.f28368y;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewZanWei");
                }
                view.setVisibility(8);
            } else {
                View view2 = this.f28368y;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewZanWei");
                }
                view2.setVisibility(0);
            }
            TextView textView4 = this.f28358o;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView4.setText(NumericFormatUtils.m6498a(String.valueOf(personInfo.getPlay())));
            TextView textView5 = this.f28359p;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
            }
            textView5.setText(NumericFormatUtils.m6498a(String.valueOf(personInfo.getFans())));
            SmartTabLayout smartTabLayout = this.f28367x;
            if (smartTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            }
            TextView tvTitleShortVideo = (TextView) smartTabLayout.m6115a(0).findViewById(R.id.custom_text);
            SmartTabLayout smartTabLayout2 = this.f28367x;
            if (smartTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            }
            TextView tvTitleLongVideo = (TextView) smartTabLayout2.m6115a(1).findViewById(R.id.custom_text);
            String a = NumericFormatUtils.m6498a(String.valueOf(personInfo.getVideo_short_count()));
            String a2 = NumericFormatUtils.m6498a(String.valueOf(personInfo.getVideo_long_count()));
            Intrinsics.checkExpressionValueIsNotNull(tvTitleShortVideo, "tvTitleShortVideo");
            tvTitleShortVideo.setText("短視頻(" + a + ')');
            Intrinsics.checkExpressionValueIsNotNull(tvTitleLongVideo, "tvTitleLongVideo");
            tvTitleLongVideo.setText("長視頻(" + a2 + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m7238c(boolean z) {
        VideoInfo2.UserBean user;
        if (z) {
            TextView textView = this.f28356m;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
            }
            textView.setText("取消關注");
            TextView textView2 = this.f28356m;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
            }
            textView2.setBackgroundResource(R.drawable.shape_gray_bg_r5);
        } else {
            TextView textView3 = this.f28356m;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
            }
            textView3.setText("關注");
            TextView textView4 = this.f28356m;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
            }
            textView4.setBackgroundResource(R.drawable.shape_color_blue2_r5);
        }
        UserInfo2 userInfo2 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String code = userInfo2.getCode();
        VideoInfo2 videoInfo2 = this.f28350A;
        if (Intrinsics.areEqual(code, (videoInfo2 == null || (user = videoInfo2.getUser()) == null) ? null : user.getCode())) {
            TextView textView5 = this.f28356m;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
            }
            textView5.setText("編輯資料");
            TextView textView6 = this.f28356m;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
            }
            textView6.setBackgroundResource(R.drawable.shape_gray_bg_r5);
        }
        PersonInfo personInfo = this.f28351B;
        boolean z2 = true;
        if (personInfo == null || personInfo.getIs_attention() != 1) {
            z2 = false;
        }
        EventUtils.m9790c(new HomePageAttentionStatusBus(z2));
        TextView textView7 = this.f28356m;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPersonalFlow");
        }
        textView7.setVisibility(0);
    }

    /* compiled from: PersonalHomePageFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2$getUserInfoById$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$c */
    /* loaded from: classes2.dex */
    public static final class C5264c extends AbsHttpCallback {
        C5264c() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PersonalHomePageFragment2.this.m7254a((PersonInfo) JSONUtil.m9779a(result.getData(), PersonInfo.class));
                PersonalHomePageFragment2 bVar = PersonalHomePageFragment2.this;
                PersonInfo J = bVar.m7267J();
                if (J == null) {
                    Intrinsics.throwNpe();
                }
                bVar.m7245b(J);
            }
        }
    }

    /* renamed from: b */
    private final void m7243b(String str) {
        HttpHelper2.m8877a().m8815k(str, new C5264c());
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        m9131r();
    }

    /* compiled from: PersonalHomePageFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$b */
    /* loaded from: classes2.dex */
    public static final class C5263b extends AbsHttpCallback {
        C5263b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            PersonalHomePageFragment2.this.m9131r();
            if (result.isOk()) {
                PersonInfo J = PersonalHomePageFragment2.this.m7267J();
                boolean z = false;
                int i = (J == null || J.getIs_attention() != 1) ? 0 : 1;
                PersonInfo J2 = PersonalHomePageFragment2.this.m7267J();
                if (J2 != null) {
                    J2.setIs_attention(i ^ 1);
                }
                PersonalHomePageFragment2 bVar = PersonalHomePageFragment2.this;
                PersonInfo J3 = bVar.m7267J();
                if (J3 != null && J3.getIs_attention() == 1) {
                    z = true;
                }
                bVar.m7238c(z);
            }
        }
    }

    /* renamed from: c */
    private final void m7239c(String str) {
        HttpHelper2.m8877a().m8818j(str, new C5263b());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7253a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        event.getCode();
    }
}
