package com.niming.weipa.p298ui.profile.profile_home;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.PersonInfo;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.edit_info.EditPersonalActivity2;
import com.niming.weipa.p298ui.feedback.ChatMessageActivity;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.activity.FocusOnActivity;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.p298ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PersonalHomePageFragment3.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 =2\u00020\u0001:\u0001=B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\nH\u0002J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u001eH\u0002J\b\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020\u001eH\u0002J\u0006\u0010)\u001a\u00020\u001eJ\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020,H\u0016J\u0010\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u000201H\u0007J\u0010\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u0012H\u0002J\b\u00104\u001a\u00020\u001eH\u0002J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0004H\u0002J\u000e\u00107\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u0004J\b\u0010:\u001a\u00020\u001eH\u0002J\u0010\u0010;\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0004H\u0002J\u000e\u0010<\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\r¨\u0006>"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adjustTitle", "", "getAdjustTitle", "()Z", "setAdjustTitle", "(Z)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "order_key", "getOrder_key", "setOrder_key", "personInfo", "Lcom/niming/weipa/model/PersonInfo;", "getPersonInfo", "()Lcom/niming/weipa/model/PersonInfo;", "setPersonInfo", "(Lcom/niming/weipa/model/PersonInfo;)V", "type_id", "getType_id", "setType_id", "userCode", "getUserCode", "setUserCode", "copyUserCode", "", "getUserFollow", FocusOnActivity.f31220e, "getUserInfoById", "uid", "getViewRes", "", "init", "initMean", "initRefreshLayout", "initTitle", "initUI", "initView", "view", "Landroid/view/View;", "onClick", "v", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "renderUI", FileDownloadBroadcastHandler.f27633b, "searchLabelList", "sendAttentionStatusBus", "follow", "setCurrentVideoInfo", "showErrorUI", "isShowError", "switchFollow", "updateFlowUI", "updateUI", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.e */
/* loaded from: classes2.dex */
public final class PersonalHomePageFragment3 extends AbstractC5212a {

    /* renamed from: j */
    public static final C6117a f31478j = new C6117a(null);
    @Nullable

    /* renamed from: k */
    private String f31479k;
    @Nullable

    /* renamed from: l */
    private PersonInfo f31480l;

    /* renamed from: m */
    private boolean f31481m;
    @NotNull

    /* renamed from: n */
    private String f31482n = "";
    @NotNull

    /* renamed from: o */
    private String f31483o = "";
    @NotNull

    /* renamed from: p */
    private String f31484p = "";

    /* renamed from: q */
    private HashMap f31485q;

    /* renamed from: a */
    public View m8061a(int i) {
        if (this.f31485q == null) {
            this.f31485q = new HashMap();
        }
        View view = (View) this.f31485q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31485q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_personal_home_page4;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8029y();
    }

    /* renamed from: x */
    public final void m8030x() {
    }

    /* renamed from: y */
    public void m8029y() {
        HashMap hashMap = this.f31485q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$d */
    /* loaded from: classes2.dex */
    public static final class C6121d extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6121d(Ref.ObjectRef objectRef) {
            super(1);
            PersonalHomePageFragment3.this = r1;
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m8024a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8024a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PersonalHomePageFragment3.this.f29122h = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                PersonalHomePageFragment3.this.m8049c("");
                PersonalHomePageFragment3.this.m8062E();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                PersonalHomePageFragment3.this.m8049c("1");
                PersonalHomePageFragment3.this.m8062E();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                PersonalHomePageFragment3.this.m8049c("0");
                PersonalHomePageFragment3.this.m8062E();
            }
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$h */
    /* loaded from: classes2.dex */
    public static final class C6125h extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6125h() {
            super(1);
            PersonalHomePageFragment3.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8023a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8023a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PersonalHomePageFragment3.this.m8063D();
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$i */
    /* loaded from: classes2.dex */
    public static final class C6126i extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6126i() {
            super(1);
            PersonalHomePageFragment3.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m8022a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8022a(@NotNull ImageView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PersonalHomePageFragment3.this.m8063D();
        }
    }

    /* renamed from: b */
    public final void m8051b(@Nullable String str) {
        this.f31479k = str;
    }

    @Nullable
    /* renamed from: r */
    public final String m8036r() {
        return this.f31479k;
    }

    /* renamed from: a */
    public final void m8059a(@Nullable PersonInfo personInfo) {
        this.f31480l = personInfo;
    }

    @Nullable
    /* renamed from: s */
    public final PersonInfo m8035s() {
        return this.f31480l;
    }

    /* renamed from: c */
    public final void m8048c(boolean z) {
        this.f31481m = z;
    }

    /* renamed from: t */
    public final boolean m8034t() {
        return this.f31481m;
    }

    /* renamed from: c */
    public final void m8049c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31482n = str;
    }

    @NotNull
    /* renamed from: u */
    public final String m8033u() {
        return this.f31482n;
    }

    /* renamed from: d */
    public final void m8046d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31483o = str;
    }

    @NotNull
    /* renamed from: v */
    public final String m8032v() {
        return this.f31483o;
    }

    /* renamed from: e */
    public final void m8043e(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31484p = str;
    }

    @NotNull
    /* renamed from: w */
    public final String m8031w() {
        return this.f31484p;
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3;", "userCode", "", "adjustTitle", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$a */
    /* loaded from: classes2.dex */
    public static final class C6117a {
        private C6117a() {
        }

        public /* synthetic */ C6117a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ PersonalHomePageFragment3 m8027a(C6117a aVar, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return aVar.m8026a(str, z);
        }

        @NotNull
        /* renamed from: a */
        public final PersonalHomePageFragment3 m8026a(@Nullable String str, boolean z) {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString("userCode", str);
            }
            bundle.putBoolean("adjustTitle", z);
            PersonalHomePageFragment3 eVar = new PersonalHomePageFragment3();
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        C5132b b = C5132b.m12191b();
        Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
        if (!b.m12190c()) {
            switch (v.getId()) {
                case R.id.back_button_img /* 2131296380 */:
                case R.id.ivBack /* 2131296702 */:
                case R.id.ivBackLeft /* 2131296703 */:
                    this.f28719c.onBackPressed();
                    return;
                case R.id.tvPersonalFlow /* 2131297336 */:
                    UserInfo2 userInfo2 = m11487m();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                    if (Intrinsics.areEqual(userInfo2.getCode(), this.f31479k)) {
                        EditPersonalActivity2.C5373a aVar = EditPersonalActivity2.f29609a;
                        Activity activity = this.f28719c;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        aVar.m10791a(activity);
                        return;
                    }
                    m8064C();
                    return;
                case R.id.tvSendMessage /* 2131297357 */:
                    UserInfo2 userInfo22 = m11487m();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                    if (Intrinsics.areEqual(userInfo22.getCode(), this.f31479k)) {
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
                        PersonInfo personInfo = this.f31480l;
                        String str = null;
                        String code = personInfo != null ? personInfo.getCode() : null;
                        PersonInfo personInfo2 = this.f31480l;
                        String nick = personInfo2 != null ? personInfo2.getNick() : null;
                        PersonInfo personInfo3 = this.f31480l;
                        if (personInfo3 != null) {
                            str = personInfo3.getAvatar();
                        }
                        aVar2.m10757a(activity3, code, nick, str);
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
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        this.f31481m = arguments != null ? arguments.getBoolean("adjustTitle") : false;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        m8065B();
        setStatusLoading((VideoRecyclerView) m8061a(C5205R.C5207id.videoRecyclerView));
        if (TextUtils.isEmpty(this.f31479k)) {
            Bundle arguments = getArguments();
            this.f31479k = arguments != null ? arguments.getString("userCode") : null;
            String str = this.f31479k;
            if (str != null) {
                m8041f(str);
            }
        }
        ((VideoRecyclerView) m8061a(C5205R.C5207id.videoRecyclerView)).setOnItemClickListener1(new C6124g());
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3$initView$2", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$g */
    /* loaded from: classes2.dex */
    public static final class C6124g implements VideoRecyclerView.AbstractC6149a {
        C6124g() {
            PersonalHomePageFragment3.this = r1;
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = PersonalHomePageFragment3.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = PersonalHomePageFragment3.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            ActivityJumpUtil.m6605a(bVar, activity2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* renamed from: d */
    public final void m8045d(boolean z) {
        if (z) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) m8061a(C5205R.C5207id.clRootContainer);
            if (coordinatorLayout != null) {
                coordinatorLayout.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) m8061a(C5205R.C5207id.llDateError);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) m8061a(C5205R.C5207id.clRootContainer);
        if (coordinatorLayout2 != null) {
            coordinatorLayout2.setVisibility(0);
        }
        LinearLayout linearLayout2 = (LinearLayout) m8061a(C5205R.C5207id.llDateError);
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    /* renamed from: f */
    public final void m8041f(@NotNull String userCode) {
        Intrinsics.checkParameterIsNotNull(userCode, "userCode");
        this.f31479k = userCode;
        PersonalHomePageFragment3 eVar = this;
        ((TextView) m8061a(C5205R.C5207id.tvPersonalFlow)).setOnClickListener(eVar);
        ((TextView) m8061a(C5205R.C5207id.tvSendMessage)).setOnClickListener(eVar);
        m8039g(userCode);
        m8028z();
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$e */
    /* loaded from: classes2.dex */
    public static final class C6122e implements OnRefreshListener {
        C6122e() {
            PersonalHomePageFragment3.this = r1;
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PersonalHomePageFragment3.this.f29122h = 1;
            PersonalHomePageFragment3.this.m8062E();
        }
    }

    /* renamed from: z */
    private final void m8028z() {
        ((XRefreshLayout) m8061a(C5205R.C5207id.refreshLayout)).mo5849b(new C6122e());
        ((XRefreshLayout) m8061a(C5205R.C5207id.refreshLayout)).mo5851b(new C6123f());
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$f */
    /* loaded from: classes2.dex */
    public static final class C6123f implements AbstractC6691b {
        C6123f() {
            PersonalHomePageFragment3.this = r1;
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PersonalHomePageFragment3.this.f29122h++;
            PersonalHomePageFragment3.this.m8062E();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: A */
    public final void m8066A() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        CheckVideoTypeMenu checkVideoTypeMenu = (CheckVideoTypeMenu) m8061a(C5205R.C5207id.checkVideoTypeMenu);
        if (checkVideoTypeMenu != null) {
            checkVideoTypeMenu.m8008a("", (ArrayList) objectRef.element, new C6121d(objectRef));
        }
    }

    /* renamed from: g */
    public final void m8039g(@NotNull String userCode) {
        Intrinsics.checkParameterIsNotNull(userCode, "userCode");
        if (!TextUtils.isEmpty(userCode)) {
            m8038h(userCode);
        }
    }

    /* renamed from: B */
    private final void m8065B() {
        ((TitleView) m8061a(C5205R.C5207id.titleView)).setTitle("用户主页");
        if (this.f31481m) {
            TitleView titleView = (TitleView) m8061a(C5205R.C5207id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
            if (layoutParams != null) {
                Toolbar.LayoutParams layoutParams2 = (Toolbar.LayoutParams) layoutParams;
                layoutParams2.topMargin = 0;
                TitleView titleView2 = (TitleView) m8061a(C5205R.C5207id.titleView);
                Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
                titleView2.setLayoutParams(layoutParams2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.appcompat.widget.Toolbar.LayoutParams");
        }
    }

    /* renamed from: C */
    private final void m8064C() {
        m8037i(this.f31479k);
    }

    /* renamed from: b */
    public final void m8053b(PersonInfo personInfo) {
        if (isAdded()) {
            boolean z = true;
            if (personInfo.getIs_attention() != 1) {
                z = false;
            }
            m8042e(z);
            ImageLoaderUtils.m11498f(getContext(), personInfo.getAvatar(), (ImageView) m8061a(C5205R.C5207id.iv_user_avatar));
            TextView textView = (TextView) m8061a(C5205R.C5207id.tv_user_title);
            if (textView != null) {
                textView.setText(personInfo.getNick());
            }
            TextView textView2 = (TextView) m8061a(C5205R.C5207id.tvSign);
            if (textView2 != null) {
                textView2.setText(personInfo.getIntro());
            }
            TextView textView3 = (TextView) m8061a(C5205R.C5207id.tvLikesNum);
            if (textView3 != null) {
                textView3.setText(NumericFormatUtils.m6673a(String.valueOf(personInfo.getLike())));
            }
            TextView textView4 = (TextView) m8061a(C5205R.C5207id.tvFansNum);
            if (textView4 != null) {
                textView4.setText(NumericFormatUtils.m6673a(String.valueOf(personInfo.getFans())));
            }
            TextView textView5 = (TextView) m8061a(C5205R.C5207id.tvVideoNum);
            if (textView5 != null) {
                textView5.setText(NumericFormatUtils.m6673a(String.valueOf(personInfo.getVideo_count())));
            }
            if (TextUtils.isEmpty(personInfo.getUpload_auth())) {
                TextView textView6 = (TextView) m8061a(C5205R.C5207id.tvUploadAuth);
                if (textView6 != null) {
                    textView6.setVisibility(4);
                }
            } else {
                TextView textView7 = (TextView) m8061a(C5205R.C5207id.tvUploadAuth);
                if (textView7 != null) {
                    textView7.setText(personInfo.getUpload_auth());
                }
                TextView textView8 = (TextView) m8061a(C5205R.C5207id.tvUploadAuth);
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
            }
            TextView textView9 = (TextView) m8061a(C5205R.C5207id.tvDonYinID);
            if (textView9 != null) {
                textView9.setText("抖阴ID：" + this.f31479k);
            }
            TextView textView10 = (TextView) m8061a(C5205R.C5207id.tvDonYinID);
            if (textView10 != null) {
                C6545i.m6557a(textView10, 0L, new C6125h(), 1, null);
            }
            ImageView imageView = (ImageView) m8061a(C5205R.C5207id.ivCopy);
            if (imageView != null) {
                C6545i.m6557a(imageView, 0L, new C6126i(), 1, null);
            }
        }
    }

    /* renamed from: e */
    private final void m8042e(boolean z) {
        if (z) {
            TextView textView = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
            if (textView != null) {
                textView.setText("取消关注");
            }
            TextView textView2 = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.shape_30_31_49_r17);
            }
        } else {
            TextView textView3 = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
            if (textView3 != null) {
                textView3.setText("关注");
            }
            TextView textView4 = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.shape_blue_r17);
            }
        }
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (Intrinsics.areEqual(userInfo2.getCode(), this.f31479k)) {
            TextView textView5 = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
            if (textView5 != null) {
                textView5.setText("编辑资料");
            }
            TextView textView6 = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
            if (textView6 != null) {
                textView6.setBackgroundResource(R.drawable.shape_30_31_49_r17);
            }
        }
        TextView textView7 = (TextView) m8061a(C5205R.C5207id.tvPersonalFlow);
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
    }

    /* renamed from: f */
    public final void m8040f(boolean z) {
        String str = this.f31479k;
        PersonInfo personInfo = this.f31480l;
        boolean z2 = true;
        if (personInfo == null || personInfo.getIs_attention() != 1) {
            z2 = false;
        }
        EventUtils.m12180c(new HomePageAttentionStatusBus(str, z2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8060a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        if (Intrinsics.areEqual(item.getTargetId(), this.f31479k)) {
            m8042e(item.getFollowed());
        }
    }

    /* renamed from: D */
    public final void m8063D() {
        String str = this.f31479k;
        if (str != null) {
            MyAppUtil vVar = MyAppUtil.f32702a;
            Activity activity = this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            vVar.m6432b(activity, str);
            ToastUtils.m30052a("已复制", new Object[0]);
        }
    }

    /* renamed from: h */
    private final void m8038h(String str) {
        if (TextUtils.isEmpty(str)) {
            m8045d(true);
        } else {
            m8045d(false);
        }
        m11484p();
        HttpHelper2.m11293a().m11176n(str, new C6119c());
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3$getUserInfoById$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$c */
    /* loaded from: classes2.dex */
    public static final class C6119c extends AbsHttpCallback {

        /* compiled from: PersonalHomePageFragment3.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.profile.profile_home.e$c$a */
        /* loaded from: classes2.dex */
        static final class C6120a extends Lambda implements Function1<TextView, Unit> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6120a() {
                super(1);
                C6119c.this = r1;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Unit invoke(TextView textView) {
                m8025a(textView);
                return Unit.INSTANCE;
            }

            /* renamed from: a */
            public final void m8025a(@NotNull TextView it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                PersonalHomePageFragment3.this.f28719c.finish();
            }
        }

        C6119c() {
            PersonalHomePageFragment3.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PersonalHomePageFragment3.this.m8059a((PersonInfo) JSONUtil.m12169a(result.getData(), PersonInfo.class));
                PersonalHomePageFragment3.this.m8066A();
                PersonalHomePageFragment3 eVar = PersonalHomePageFragment3.this;
                PersonInfo s = eVar.m8035s();
                if (s == null) {
                    Intrinsics.throwNpe();
                }
                eVar.m8053b(s);
                PersonalHomePageFragment3.this.m8062E();
                return;
            }
            PersonalHomePageFragment3.this.m8045d(true);
            TextView textView = (TextView) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.tvDateError);
            if (textView != null) {
                textView.setText(result.getMessage());
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
            TextView textView2 = (TextView) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.tvBack);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = (TextView) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.tvBack);
            if (textView3 != null) {
                C6545i.m6557a(textView3, 0L, new C6120a(), 1, null);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            PersonalHomePageFragment3.this.m11483q();
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$b */
    /* loaded from: classes2.dex */
    public static final class C6118b extends AbsHttpCallback {
        C6118b() {
            PersonalHomePageFragment3.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            PersonalHomePageFragment3.this.m11483q();
            if (result.isOk()) {
                PersonInfo s = PersonalHomePageFragment3.this.m8035s();
                boolean z = true;
                int i = (s == null || s.getIs_attention() != 1) ? 0 : 1;
                PersonInfo s2 = PersonalHomePageFragment3.this.m8035s();
                if (s2 != null) {
                    s2.setIs_attention(i ^ 1);
                }
                PersonalHomePageFragment3 eVar = PersonalHomePageFragment3.this;
                PersonInfo s3 = eVar.m8035s();
                if (s3 == null || s3.getIs_attention() != 1) {
                    z = false;
                }
                eVar.m8040f(z);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: i */
    private final void m8037i(String str) {
        m11484p();
        HttpHelper2.m11293a().m11179m(str, new C6118b());
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3$searchLabelList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.e$j */
    /* loaded from: classes2.dex */
    public static final class C6127j extends AbsHttpCallback {
        C6127j() {
            PersonalHomePageFragment3.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            PersonalHomePageFragment3.this.m11483q();
            PersonalHomePageFragment3.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5828p();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5826q();
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> parseArray = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (PersonalHomePageFragment3.this.f29122h == 1) {
                    if (parseArray.size() == 0) {
                        VideoRecyclerView videoRecyclerView = (VideoRecyclerView) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.videoRecyclerView);
                        if (videoRecyclerView != null) {
                            videoRecyclerView.m7922a();
                            return;
                        }
                        return;
                    }
                    VideoRecyclerView videoRecyclerView2 = (VideoRecyclerView) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.videoRecyclerView);
                    if (videoRecyclerView2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        videoRecyclerView2.m7916b(parseArray);
                    }
                } else if (parseArray.size() == 0) {
                    PersonalHomePageFragment3 eVar = PersonalHomePageFragment3.this;
                    eVar.f29122h--;
                } else {
                    VideoRecyclerView videoRecyclerView3 = (VideoRecyclerView) PersonalHomePageFragment3.this.m8061a(C5205R.C5207id.videoRecyclerView);
                    if (videoRecyclerView3 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        videoRecyclerView3.m7918a(parseArray);
                    }
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: E */
    public final void m8062E() {
        HttpHelper2.m11293a().m11265a(this.f31479k, this.f31482n, this.f29122h, new C6127j());
    }
}
