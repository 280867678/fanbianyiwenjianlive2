package com.niming.weipa.p298ui.profile.profile_home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.jaeger.library.StatusBarUtil;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.image.GlideApp;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.PersonInfo;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.edit_info.EditPersonalActivity2;
import com.niming.weipa.p298ui.feedback.ChatMessageActivity;
import com.niming.weipa.p298ui.profile.activity.FocusOnActivity;
import com.niming.weipa.p298ui.profile.adapter.PersonalHomePageFragmentAdapter;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.CircleImageView;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.ArrayList;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 :2\u00020\u0001:\u0001:B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0004H\u0002J\b\u0010#\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020\u001fH\u0016J\b\u0010%\u001a\u00020\u001fH\u0003J\b\u0010&\u001a\u00020\u001fH\u0002J\u0006\u0010'\u001a\u00020\u001fJ\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*H\u0016J\u0016\u0010+\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020*H\u0016J\b\u0010.\u001a\u00020\u001fH\u0016J\u0010\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u000201H\u0007J\b\u00102\u001a\u00020\u001fH\u0016J\u0010\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\bH\u0002J\b\u00105\u001a\u00020\u001fH\u0002J\u0010\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u000208H\u0002J\u0010\u00109\u001a\u00020\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000ej\b\u0012\u0004\u0012\u00020\u0004`\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006;"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "TAB_LONG_VIDEO", "", "TAB_SHORT_VIDEO", "TAB_YUE_PA", "personInfo", "Lcom/niming/weipa/model/PersonInfo;", "getPersonInfo", "()Lcom/niming/weipa/model/PersonInfo;", "setPersonInfo", "(Lcom/niming/weipa/model/PersonInfo;)V", "tabCount", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getTabCount", "()Ljava/util/ArrayList;", "setTabCount", "(Ljava/util/ArrayList;)V", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "()Lcom/niming/weipa/model/VideoInfo2;", "setVideoInfo", "(Lcom/niming/weipa/model/VideoInfo2;)V", "getStatusBarHeight", "", "context", "Landroid/content/Context;", "getUserFollow", "", FocusOnActivity.f31220e, "getUserInfoById", "uid", "getViewRes", "init", "initStatus", "initTab", "initUI", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "onDetach", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "onResume", "renderUI", FileDownloadBroadcastHandler.f27633b, "switchFollow", "updateFlowUI", "follow", "", "updateUI", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PersonalHomePageFragment2 extends AbstractC5212a {

    /* renamed from: j */
    public static final C6114a f31468j = new C6114a(null);
    @Nullable

    /* renamed from: k */
    private VideoInfo2 f31469k;
    @Nullable

    /* renamed from: l */
    private PersonInfo f31470l;
    @NotNull

    /* renamed from: m */
    private ArrayList<String> f31471m = CommonExt.m6539a(new String[0]);

    /* renamed from: n */
    private final String f31472n = "小视频";

    /* renamed from: o */
    private final String f31473o = "影片";

    /* renamed from: p */
    private final String f31474p = "约啪";

    /* renamed from: q */
    private HashMap f31475q;

    /* renamed from: a */
    public View m8091a(int i) {
        if (this.f31475q == null) {
            this.f31475q = new HashMap();
        }
        View view = (View) this.f31475q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31475q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_personal_home_page3;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8072v();
    }

    /* renamed from: u */
    public final void m8073u() {
    }

    /* renamed from: v */
    public void m8072v() {
        HashMap hashMap = this.f31475q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m8087a(@Nullable VideoInfo2 videoInfo2) {
        this.f31469k = videoInfo2;
    }

    @Nullable
    /* renamed from: r */
    public final VideoInfo2 m8076r() {
        return this.f31469k;
    }

    /* renamed from: a */
    public final void m8089a(@Nullable PersonInfo personInfo) {
        this.f31470l = personInfo;
    }

    @Nullable
    /* renamed from: s */
    public final PersonInfo m8075s() {
        return this.f31470l;
    }

    /* renamed from: a */
    public final void m8082a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f31471m = arrayList;
    }

    @NotNull
    /* renamed from: t */
    public final ArrayList<String> m8074t() {
        return this.f31471m;
    }

    /* compiled from: PersonalHomePageFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2;", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.d$a */
    /* loaded from: classes2.dex */
    public static final class C6114a {
        private C6114a() {
        }

        public /* synthetic */ C6114a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PersonalHomePageFragment2 m8067a(@NotNull VideoInfo2 videoInfo) {
            Intrinsics.checkParameterIsNotNull(videoInfo, "videoInfo");
            Bundle bundle = new Bundle();
            bundle.putSerializable("videoInfo", videoInfo);
            PersonalHomePageFragment2 dVar = new PersonalHomePageFragment2();
            dVar.setArguments(bundle);
            return dVar;
        }

        @NotNull
        /* renamed from: a */
        public final PersonalHomePageFragment2 m8068a() {
            Bundle bundle = new Bundle();
            PersonalHomePageFragment2 dVar = new PersonalHomePageFragment2();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("videoInfo") : null;
        if (serializable == null) {
            return;
        }
        if (serializable != null) {
            this.f31469k = (VideoInfo2) serializable;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        VideoInfo2.UserBean user;
        VideoInfo2.UserBean user2;
        VideoInfo2.UserBean user3;
        VideoInfo2.UserBean user4;
        VideoInfo2.UserBean user5;
        Intrinsics.checkParameterIsNotNull(v, "v");
        String str = null;
        switch (v.getId()) {
            case R.id.back_button_img /* 2131296380 */:
            case R.id.ivBack /* 2131296702 */:
            case R.id.ivBackLeft /* 2131296703 */:
                this.f28719c.onBackPressed();
                return;
            case R.id.tvPersonalFlow /* 2131297336 */:
                UserInfo2 userInfo2 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                String code = userInfo2.getCode();
                VideoInfo2 videoInfo2 = this.f31469k;
                if (!(videoInfo2 == null || (user = videoInfo2.getUser()) == null)) {
                    str = user.getCode();
                }
                if (Intrinsics.areEqual(code, str)) {
                    EditPersonalActivity2.C5373a aVar = EditPersonalActivity2.f29609a;
                    Activity activity = this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m10791a(activity);
                    return;
                }
                m8069y();
                return;
            case R.id.tvSendMessage /* 2131297357 */:
                UserInfo2 userInfo22 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                String code2 = userInfo22.getCode();
                VideoInfo2 videoInfo22 = this.f31469k;
                if (Intrinsics.areEqual(code2, (videoInfo22 == null || (user5 = videoInfo22.getUser()) == null) ? null : user5.getCode())) {
                    ToastUtils.m30052a("不能私信自己呢", new Object[0]);
                    return;
                }
                UserInfo2 userInfo23 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                if (Intrinsics.areEqual(userInfo23.getIs_vip(), "y")) {
                    ChatMessageActivity.C5392a aVar2 = ChatMessageActivity.f29636a;
                    Activity activity2 = this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    Activity activity3 = activity2;
                    VideoInfo2 videoInfo23 = this.f31469k;
                    String code3 = (videoInfo23 == null || (user4 = videoInfo23.getUser()) == null) ? null : user4.getCode();
                    VideoInfo2 videoInfo24 = this.f31469k;
                    String nick = (videoInfo24 == null || (user3 = videoInfo24.getUser()) == null) ? null : user3.getNick();
                    VideoInfo2 videoInfo25 = this.f31469k;
                    if (!(videoInfo25 == null || (user2 = videoInfo25.getUser()) == null)) {
                        str = user2.getAvatar();
                    }
                    aVar2.m10757a(activity3, code3, nick, str);
                    return;
                }
                MyAppUtil vVar = MyAppUtil.f32702a;
                Activity activity4 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                Activity activity5 = activity4;
                Context context = getContext();
                if (context != null) {
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "(context as FragmentActi…y).supportFragmentManager");
                    vVar.m6434a("会员用户才能发私信呢", activity5, supportFragmentManager);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            default:
                return;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        PersonalHomePageFragment2 dVar = this;
        ((TextView) m8091a(C5205R.C5207id.tvPersonalFlow)).setOnClickListener(dVar);
        ((ImageView) m8091a(C5205R.C5207id.ivBackLeft)).setOnClickListener(dVar);
        ((ImageView) m8091a(C5205R.C5207id.back_button_img)).setOnClickListener(dVar);
        ((TextView) m8091a(C5205R.C5207id.tvSendMessage)).setOnClickListener(dVar);
        m8071w();
        m8080b(this.f31469k);
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @SuppressLint({"ObsoleteSdkInt"})
    /* renamed from: w */
    private final void m8071w() {
        if (Build.VERSION.SDK_INT >= 19) {
            StatusBarUtil.m14653a(getActivity(), (View) null);
            Context context = getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
            int a = m8090a(context);
            ViewGroup.LayoutParams layoutParams = ((RelativeLayout) m8091a(C5205R.C5207id.title_layout)).getLayoutParams();
            if (layoutParams != null) {
                CollapsingToolbarLayout.LayoutParams layoutParams2 = (CollapsingToolbarLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = a;
                ((RelativeLayout) m8091a(C5205R.C5207id.title_layout)).setLayoutParams(layoutParams2);
                ViewGroup.LayoutParams layoutParams3 = ((Toolbar) m8091a(C5205R.C5207id.toolbar)).getLayoutParams();
                if (layoutParams3 != null) {
                    CollapsingToolbarLayout.LayoutParams layoutParams4 = (CollapsingToolbarLayout.LayoutParams) layoutParams3;
                    layoutParams4.topMargin = a;
                    ((Toolbar) m8091a(C5205R.C5207id.toolbar)).setLayoutParams(layoutParams4);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            }
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
        }
    }

    /* renamed from: a */
    private final int m8090a(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public final void m8070x() {
        ((SmartTabLayout) m8091a(C5205R.C5207id.tabLayout)).setViewPager((ViewPager) m8091a(C5205R.C5207id.personalHomePageViewpager));
    }

    /* renamed from: a */
    public final void m8086a(@NotNull VideoInfo2 videoInfo, @NotNull PersonInfo personInfo) {
        Intrinsics.checkParameterIsNotNull(videoInfo, "videoInfo");
        Intrinsics.checkParameterIsNotNull(personInfo, "personInfo");
        this.f31471m.clear();
        ArrayList a = CommonExt.m6539a(new AbstractC5212a[0]);
        if (personInfo.getVideo_short_count() > 0) {
            this.f31471m.add(this.f31472n);
            a.add(PersonalHomePageShortFragment.m8015b(videoInfo.getUser().getCode()));
        }
        if (personInfo.getVideo_long_count() > 0) {
            this.f31471m.add(this.f31473o);
            a.add(PersonalHomePageLongFragment.m8019b(videoInfo.getUser().getCode()));
        }
        if (personInfo.getFloor_post_count() > 0) {
            this.f31471m.add(this.f31474p);
            a.add(PersonalHomePageDateInfoFragment.f31465j.m8092a(videoInfo.getUser().getCode()));
        }
        ViewPager personalHomePageViewpager = (ViewPager) m8091a(C5205R.C5207id.personalHomePageViewpager);
        Intrinsics.checkExpressionValueIsNotNull(personalHomePageViewpager, "personalHomePageViewpager");
        personalHomePageViewpager.setOffscreenPageLimit(a.size());
        ViewPager personalHomePageViewpager2 = (ViewPager) m8091a(C5205R.C5207id.personalHomePageViewpager);
        Intrinsics.checkExpressionValueIsNotNull(personalHomePageViewpager2, "personalHomePageViewpager");
        personalHomePageViewpager2.setAdapter(new PersonalHomePageFragmentAdapter(getChildFragmentManager(), a));
    }

    /* renamed from: b */
    public final void m8080b(@Nullable VideoInfo2 videoInfo2) {
        if (videoInfo2 != null) {
            this.f31469k = videoInfo2;
            VideoInfo2.UserBean user = videoInfo2.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoInfo.user");
            if (user.getCode() != null) {
                VideoInfo2.UserBean user2 = videoInfo2.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user2, "videoInfo.user");
                String code = user2.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "videoInfo.user.code");
                m8079b(code);
            }
        }
    }

    /* renamed from: y */
    private final void m8069y() {
        VideoInfo2.UserBean user;
        m11484p();
        VideoInfo2 videoInfo2 = this.f31469k;
        m8078c((videoInfo2 == null || (user = videoInfo2.getUser()) == null) ? null : user.getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8081b(PersonInfo personInfo) {
        if (isAdded()) {
            int i = 0;
            boolean z = true;
            m8077c(personInfo.getIs_attention() == 1);
            ImageLoaderUtils.m11498f(getContext(), personInfo.getAvatar(), (CircleImageView) m8091a(C5205R.C5207id.iv_user_avatar));
            ImageLoaderUtils.m11498f(getContext(), personInfo.getAvatar(), (CircleImageView) m8091a(C5205R.C5207id.title_avater));
            GlideApp.m12034a(this.f28719c).mo11805b(personInfo.getCover()).mo11836k().mo11943a((int) R.drawable.shape_gray_bg_r5).m28499a((ImageView) m8091a(C5205R.C5207id.ivTopBg));
            TextView tv_user_title = (TextView) m8091a(C5205R.C5207id.tv_user_title);
            Intrinsics.checkExpressionValueIsNotNull(tv_user_title, "tv_user_title");
            tv_user_title.setText(personInfo.getNick());
            TextView title_title = (TextView) m8091a(C5205R.C5207id.title_title);
            Intrinsics.checkExpressionValueIsNotNull(title_title, "title_title");
            title_title.setText(personInfo.getNick());
            TextView tvSign = (TextView) m8091a(C5205R.C5207id.tvSign);
            Intrinsics.checkExpressionValueIsNotNull(tvSign, "tvSign");
            tvSign.setText(personInfo.getIntro());
            String intro = personInfo.getIntro();
            Intrinsics.checkExpressionValueIsNotNull(intro, "model.intro");
            if (intro.length() != 0) {
                z = false;
            }
            if (z) {
                View viewZanWei = m8091a(C5205R.C5207id.viewZanWei);
                Intrinsics.checkExpressionValueIsNotNull(viewZanWei, "viewZanWei");
                viewZanWei.setVisibility(8);
            } else {
                View viewZanWei2 = m8091a(C5205R.C5207id.viewZanWei);
                Intrinsics.checkExpressionValueIsNotNull(viewZanWei2, "viewZanWei");
                viewZanWei2.setVisibility(0);
            }
            TextView tvLikesNum = (TextView) m8091a(C5205R.C5207id.tvLikesNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikesNum, "tvLikesNum");
            tvLikesNum.setText(NumericFormatUtils.m6673a(String.valueOf(personInfo.getLike())));
            TextView tvFansNum = (TextView) m8091a(C5205R.C5207id.tvFansNum);
            Intrinsics.checkExpressionValueIsNotNull(tvFansNum, "tvFansNum");
            tvFansNum.setText(NumericFormatUtils.m6673a(String.valueOf(personInfo.getFans())));
            for (String str : this.f31471m) {
                if (Intrinsics.areEqual(str, this.f31472n)) {
                    TextView tvTitleShortVideo = (TextView) ((SmartTabLayout) m8091a(C5205R.C5207id.tabLayout)).m6039a(i).findViewById(R.id.custom_text);
                    String a = NumericFormatUtils.m6673a(String.valueOf(personInfo.getVideo_short_count()));
                    Intrinsics.checkExpressionValueIsNotNull(tvTitleShortVideo, "tvTitleShortVideo");
                    tvTitleShortVideo.setText(this.f31472n + '(' + a + ')');
                } else if (Intrinsics.areEqual(str, this.f31473o)) {
                    TextView tvTitleLongVideo = (TextView) ((SmartTabLayout) m8091a(C5205R.C5207id.tabLayout)).m6039a(i).findViewById(R.id.custom_text);
                    String a2 = NumericFormatUtils.m6673a(String.valueOf(personInfo.getVideo_long_count()));
                    Intrinsics.checkExpressionValueIsNotNull(tvTitleLongVideo, "tvTitleLongVideo");
                    tvTitleLongVideo.setText(this.f31473o + '(' + a2 + ')');
                } else if (Intrinsics.areEqual(str, this.f31474p)) {
                    TextView tvTitleLoufen = (TextView) ((SmartTabLayout) m8091a(C5205R.C5207id.tabLayout)).m6039a(i).findViewById(R.id.custom_text);
                    String a3 = NumericFormatUtils.m6673a(String.valueOf(personInfo.getFloor_post_count()));
                    Intrinsics.checkExpressionValueIsNotNull(tvTitleLoufen, "tvTitleLoufen");
                    tvTitleLoufen.setText(this.f31474p + '(' + a3 + ')');
                }
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m8077c(boolean z) {
        VideoInfo2.UserBean user;
        if (z) {
            TextView tvPersonalFlow = (TextView) m8091a(C5205R.C5207id.tvPersonalFlow);
            Intrinsics.checkExpressionValueIsNotNull(tvPersonalFlow, "tvPersonalFlow");
            tvPersonalFlow.setText("取消關注");
            ((TextView) m8091a(C5205R.C5207id.tvPersonalFlow)).setBackgroundResource(R.drawable.shape_gray_bg_r5);
        } else {
            TextView tvPersonalFlow2 = (TextView) m8091a(C5205R.C5207id.tvPersonalFlow);
            Intrinsics.checkExpressionValueIsNotNull(tvPersonalFlow2, "tvPersonalFlow");
            tvPersonalFlow2.setText("關注");
            ((TextView) m8091a(C5205R.C5207id.tvPersonalFlow)).setBackgroundResource(R.drawable.shape_color_blue2_r5);
        }
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String code = userInfo2.getCode();
        VideoInfo2 videoInfo2 = this.f31469k;
        if (Intrinsics.areEqual(code, (videoInfo2 == null || (user = videoInfo2.getUser()) == null) ? null : user.getCode())) {
            TextView tvPersonalFlow3 = (TextView) m8091a(C5205R.C5207id.tvPersonalFlow);
            Intrinsics.checkExpressionValueIsNotNull(tvPersonalFlow3, "tvPersonalFlow");
            tvPersonalFlow3.setText("編輯資料");
            ((TextView) m8091a(C5205R.C5207id.tvPersonalFlow)).setBackgroundResource(R.drawable.shape_gray_bg_r5);
        }
        PersonInfo personInfo = this.f31470l;
        boolean z2 = true;
        if (personInfo == null || personInfo.getIs_attention() != 1) {
            z2 = false;
        }
        EventUtils.m12180c(new HomePageAttentionStatusBus(z2));
        TextView tvPersonalFlow4 = (TextView) m8091a(C5205R.C5207id.tvPersonalFlow);
        Intrinsics.checkExpressionValueIsNotNull(tvPersonalFlow4, "tvPersonalFlow");
        tvPersonalFlow4.setVisibility(0);
    }

    /* compiled from: PersonalHomePageFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2$getUserInfoById$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.d$c */
    /* loaded from: classes2.dex */
    public static final class C6116c extends AbsHttpCallback {
        C6116c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PersonalHomePageFragment2.this.m8089a((PersonInfo) JSONUtil.m12169a(result.getData(), PersonInfo.class));
                VideoInfo2 r = PersonalHomePageFragment2.this.m8076r();
                if (r != null) {
                    PersonalHomePageFragment2 dVar = PersonalHomePageFragment2.this;
                    PersonInfo s = dVar.m8075s();
                    if (s == null) {
                        Intrinsics.throwNpe();
                    }
                    dVar.m8086a(r, s);
                    PersonalHomePageFragment2.this.m8070x();
                }
                PersonalHomePageFragment2 dVar2 = PersonalHomePageFragment2.this;
                PersonInfo s2 = dVar2.m8075s();
                if (s2 == null) {
                    Intrinsics.throwNpe();
                }
                dVar2.m8081b(s2);
            }
        }
    }

    /* renamed from: b */
    private final void m8079b(String str) {
        HttpHelper2.m11293a().m11176n(str, new C6116c());
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        m11483q();
    }

    /* compiled from: PersonalHomePageFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment2$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.d$b */
    /* loaded from: classes2.dex */
    public static final class C6115b extends AbsHttpCallback {
        C6115b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            PersonalHomePageFragment2.this.m11483q();
            if (result.isOk()) {
                PersonInfo s = PersonalHomePageFragment2.this.m8075s();
                boolean z = false;
                int i = (s == null || s.getIs_attention() != 1) ? 0 : 1;
                PersonInfo s2 = PersonalHomePageFragment2.this.m8075s();
                if (s2 != null) {
                    s2.setIs_attention(i ^ 1);
                }
                PersonalHomePageFragment2 dVar = PersonalHomePageFragment2.this;
                PersonInfo s3 = dVar.m8075s();
                if (s3 != null && s3.getIs_attention() == 1) {
                    z = true;
                }
                dVar.m8077c(z);
            }
        }
    }

    /* renamed from: c */
    private final void m8078c(String str) {
        HttpHelper2.m11293a().m11179m(str, new C6115b());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8088a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        event.getCode();
    }
}
