package com.niming.weipa.ui.profile.profile_home;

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
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.PersonInfo;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.edit_info.EditPersonalActivity2;
import com.niming.weipa.ui.feedback.ChatMessageActivity;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.activity.FocusOnActivity;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.v;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 =2\u00020\u0001:\u0001=B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\nH\u0002J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u001eH\u0002J\b\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020\u001eH\u0002J\u0006\u0010)\u001a\u00020\u001eJ\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020,H\u0016J\u0010\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u000201H\u0007J\u0010\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u0012H\u0002J\b\u00104\u001a\u00020\u001eH\u0002J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0004H\u0002J\u000e\u00107\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u0004J\b\u0010:\u001a\u00020\u001eH\u0002J\u0010\u0010;\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0004H\u0002J\u000e\u0010<\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\r¨\u0006>"}, d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adjustTitle", "", "getAdjustTitle", "()Z", "setAdjustTitle", "(Z)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "order_key", "getOrder_key", "setOrder_key", "personInfo", "Lcom/niming/weipa/model/PersonInfo;", "getPersonInfo", "()Lcom/niming/weipa/model/PersonInfo;", "setPersonInfo", "(Lcom/niming/weipa/model/PersonInfo;)V", "type_id", "getType_id", "setType_id", "userCode", "getUserCode", "setUserCode", "copyUserCode", "", "getUserFollow", FocusOnActivity.z0, "getUserInfoById", "uid", "getViewRes", "", "init", "initMean", "initRefreshLayout", "initTitle", "initUI", "initView", "view", "Landroid/view/View;", "onClick", "v", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "renderUI", com.liulishuo.filedownloader.services.f.f7999b, "searchLabelList", "sendAttentionStatusBus", "follow", "setCurrentVideoInfo", "showErrorUI", "isShowError", "switchFollow", "updateFlowUI", "updateUI", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d extends com.niming.weipa.base.a {
    public static final a I0 = new a(null);
    @Nullable
    private String B0;
    @Nullable
    private PersonInfo C0;
    private boolean D0;
    @NotNull
    private String E0 = "";
    @NotNull
    private String F0 = "";
    @NotNull
    private String G0 = "";
    private HashMap H0;

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ d a(a aVar, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return aVar.a(str, z);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(@Nullable String str, boolean z) {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString("userCode", str);
            }
            bundle.putBoolean("adjustTitle", z);
            d dVar = new d();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
            d.this = r1;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            d.this.o();
            if (result.isOk()) {
                PersonInfo w = d.this.w();
                boolean z = true;
                int i = (w == null || w.getIs_attention() != 1) ? 0 : 1;
                PersonInfo w2 = d.this.w();
                if (w2 != null) {
                    w2.setIs_attention(i ^ 1);
                }
                d dVar = d.this;
                PersonInfo w3 = dVar.w();
                if (w3 == null || w3.getIs_attention() != 1) {
                    z = false;
                }
                dVar.e(z);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3$getUserInfoById$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {

        /* compiled from: PersonalHomePageFragment3.kt */
        /* loaded from: classes2.dex */
        static final class a extends Lambda implements Function1<TextView, Unit> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a() {
                super(1);
                c.this = r1;
            }

            public final void a(@NotNull TextView it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                ((com.niming.framework.base.a) d.this).q0.finish();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
                a(textView);
                return Unit.INSTANCE;
            }
        }

        c() {
            d.this = r1;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            d.this.o();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                d.this.a((PersonInfo) com.niming.framework.b.g.b(result.getData(), PersonInfo.class));
                d.this.C();
                d dVar = d.this;
                PersonInfo w = dVar.w();
                if (w == null) {
                    Intrinsics.throwNpe();
                }
                dVar.b(w);
                d.this.F();
                return;
            }
            d.this.d(true);
            TextView textView = (TextView) d.this.a(R.id.tvDateError);
            if (textView != null) {
                textView.setText(result.getMessage());
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
            TextView textView2 = (TextView) d.this.a(R.id.tvBack);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = (TextView) d.this.a(R.id.tvBack);
            if (textView3 != null) {
                com.niming.weipa.utils.i.a(textView3, 0L, new a(), 1, null);
            }
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* renamed from: com.niming.weipa.ui.profile.profile_home.d$d */
    /* loaded from: classes2.dex */
    public static final class C0329d extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0329d(Ref.ObjectRef objectRef) {
            super(1);
            d.this = r1;
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d.this).w0 = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                d.this.f("");
                d.this.F();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                d.this.f("1");
                d.this.F();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                d.this.f("0");
                d.this.F();
            }
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.d {
        e() {
            d.this = r1;
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d.this).w0 = 1;
            d.this.F();
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.b {
        f() {
            d.this = r1;
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d.this).w0++;
            d.this.F();
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class g implements VideoRecyclerView.a {
        g() {
            d.this = r1;
        }

        @Override // com.niming.weipa.ui.profile.widget.VideoRecyclerView.a
        public void a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Activity activity = ((com.niming.framework.base.a) d.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.a) d.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            com.niming.weipa.utils.b.a(bVar, (Context) activity2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h() {
            super(1);
            d.this = r1;
        }

        public final void a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            d.this.B();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class i extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i() {
            super(1);
            d.this = r1;
        }

        public final void a(@NotNull ImageView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            d.this.B();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PersonalHomePageFragment3.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
            d.this = r1;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            d.this.o();
            d.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) d.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) d.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.g();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> parseArray = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (((com.niming.weipa.base.a) d.this).w0 == 1) {
                    if (parseArray.size() == 0) {
                        VideoRecyclerView videoRecyclerView = (VideoRecyclerView) d.this.a(R.id.videoRecyclerView);
                        if (videoRecyclerView != null) {
                            videoRecyclerView.b();
                            return;
                        }
                        return;
                    }
                    VideoRecyclerView videoRecyclerView2 = (VideoRecyclerView) d.this.a(R.id.videoRecyclerView);
                    if (videoRecyclerView2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        videoRecyclerView2.b(parseArray, false);
                    }
                } else if (parseArray.size() == 0) {
                    d dVar = d.this;
                    ((com.niming.weipa.base.a) dVar).w0--;
                } else {
                    VideoRecyclerView videoRecyclerView3 = (VideoRecyclerView) d.this.a(R.id.videoRecyclerView);
                    if (videoRecyclerView3 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        videoRecyclerView3.a(parseArray, false);
                    }
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    public final void B() {
        String str = this.B0;
        if (str != null) {
            v vVar = v.f9338a;
            Activity activity = this.q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            vVar.a(activity, str);
            ToastUtils.c("已复制", new Object[0]);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    public final void C() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        CheckVideoTypeMenu checkVideoTypeMenu = (CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu);
        if (checkVideoTypeMenu != null) {
            checkVideoTypeMenu.a("", (ArrayList) objectRef.element, new C0329d(objectRef));
        }
    }

    private final void D() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new e());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new f());
    }

    private final void E() {
        ((TitleView) a(R.id.titleView)).setTitle("用户主页");
        if (this.D0) {
            TitleView titleView = (TitleView) a(R.id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
            if (layoutParams != null) {
                Toolbar.LayoutParams layoutParams2 = (Toolbar.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                TitleView titleView2 = (TitleView) a(R.id.titleView);
                Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
                titleView2.setLayoutParams(layoutParams2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.appcompat.widget.Toolbar.LayoutParams");
        }
    }

    public final void F() {
        com.niming.weipa.e.c.b().b(this.B0, this.E0, this.w0, new j());
    }

    private final void G() {
        h(this.B0);
    }

    private final void h(String str) {
        s();
        com.niming.weipa.e.c.b().k(str, new b());
    }

    private final void i(String str) {
        if (TextUtils.isEmpty(str)) {
            d(true);
        } else {
            d(false);
        }
        s();
        com.niming.weipa.e.c.b().p(str, new c());
    }

    @NotNull
    public final String A() {
        return this.E0;
    }

    public View a(int i2) {
        if (this.H0 == null) {
            this.H0 = new HashMap();
        }
        View view = (View) this.H0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.H0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void f(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.E0 = str;
    }

    public final void g(@NotNull String userCode) {
        Intrinsics.checkParameterIsNotNull(userCode, "userCode");
        if (!TextUtils.isEmpty(userCode)) {
            i(userCode);
        }
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_personal_home_page4;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        Bundle arguments = getArguments();
        this.D0 = arguments != null ? arguments.getBoolean("adjustTitle") : false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
        Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
        if (!b2.a()) {
            switch (v.getId()) {
                case com.wechat.zeroone_twenty_five_0125.R.id.back_button_img /* 2131296380 */:
                case com.wechat.zeroone_twenty_five_0125.R.id.ivBack /* 2131296704 */:
                case com.wechat.zeroone_twenty_five_0125.R.id.ivBackLeft /* 2131296705 */:
                    this.q0.onBackPressed();
                    return;
                case com.wechat.zeroone_twenty_five_0125.R.id.tvPersonalFlow /* 2131297343 */:
                    UserInfo2 userInfo2 = n();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                    if (Intrinsics.areEqual(userInfo2.getCode(), this.B0)) {
                        EditPersonalActivity2.a aVar = EditPersonalActivity2.p0;
                        Activity activity = this.q0;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        aVar.a(activity);
                        return;
                    }
                    G();
                    return;
                case com.wechat.zeroone_twenty_five_0125.R.id.tvSendMessage /* 2131297366 */:
                    UserInfo2 userInfo22 = n();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                    if (Intrinsics.areEqual(userInfo22.getCode(), this.B0)) {
                        ToastUtils.c("不能私信自己呢", new Object[0]);
                        return;
                    }
                    UserInfo2 userInfo23 = n();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                    if (Intrinsics.areEqual(userInfo23.getIs_vip(), "y")) {
                        ChatMessageActivity.a aVar2 = ChatMessageActivity.x0;
                        Activity activity2 = this.q0;
                        Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                        PersonInfo personInfo = this.C0;
                        String str = null;
                        String code = personInfo != null ? personInfo.getCode() : null;
                        PersonInfo personInfo2 = this.C0;
                        String nick = personInfo2 != null ? personInfo2.getNick() : null;
                        PersonInfo personInfo3 = this.C0;
                        if (personInfo3 != null) {
                            str = personInfo3.getAvatar();
                        }
                        aVar2.a(activity2, code, nick, str);
                        return;
                    }
                    v vVar = v.f9338a;
                    Activity activity3 = this.q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                    Context context = getContext();
                    if (context != null) {
                        androidx.fragment.app.g supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "(context as FragmentActi…y).supportFragmentManager");
                        vVar.a("会员用户才能发私信呢", activity3, supportFragmentManager);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                default:
                    return;
            }
        }
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.H0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final boolean u() {
        return this.D0;
    }

    @NotNull
    public final String v() {
        return this.F0;
    }

    @Nullable
    public final PersonInfo w() {
        return this.C0;
    }

    @NotNull
    public final String x() {
        return this.G0;
    }

    @Nullable
    public final String y() {
        return this.B0;
    }

    public final void z() {
    }

    private final void f(boolean z) {
        if (z) {
            TextView textView = (TextView) a(R.id.tvPersonalFlow);
            if (textView != null) {
                textView.setText("取消关注");
            }
            TextView textView2 = (TextView) a(R.id.tvPersonalFlow);
            if (textView2 != null) {
                textView2.setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_30_31_49_r17);
            }
        } else {
            TextView textView3 = (TextView) a(R.id.tvPersonalFlow);
            if (textView3 != null) {
                textView3.setText("关注");
            }
            TextView textView4 = (TextView) a(R.id.tvPersonalFlow);
            if (textView4 != null) {
                textView4.setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_blue_r17);
            }
        }
        UserInfo2 userInfo2 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (Intrinsics.areEqual(userInfo2.getCode(), this.B0)) {
            TextView textView5 = (TextView) a(R.id.tvPersonalFlow);
            if (textView5 != null) {
                textView5.setText("编辑资料");
            }
            TextView textView6 = (TextView) a(R.id.tvPersonalFlow);
            if (textView6 != null) {
                textView6.setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_30_31_49_r17);
            }
        }
        TextView textView7 = (TextView) a(R.id.tvPersonalFlow);
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
    }

    public final void b(@NotNull String userCode) {
        Intrinsics.checkParameterIsNotNull(userCode, "userCode");
        this.B0 = userCode;
        ((TextView) a(R.id.tvPersonalFlow)).setOnClickListener(this);
        ((TextView) a(R.id.tvSendMessage)).setOnClickListener(this);
        g(userCode);
        D();
    }

    public final void c(boolean z) {
        this.D0 = z;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.G0 = str;
    }

    public final void e(@Nullable String str) {
        this.B0 = str;
    }

    public final void e(boolean z) {
        String str = this.B0;
        PersonInfo personInfo = this.C0;
        boolean z2 = true;
        if (personInfo == null || personInfo.getIs_attention() != 1) {
            z2 = false;
        }
        com.niming.framework.b.d.b(new HomePageAttentionStatusBus(str, z2));
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.F0 = str;
    }

    public final void d(boolean z) {
        if (z) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) a(R.id.clRootContainer);
            if (coordinatorLayout != null) {
                coordinatorLayout.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) a(R.id.llDateError);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) a(R.id.clRootContainer);
        if (coordinatorLayout2 != null) {
            coordinatorLayout2.setVisibility(0);
        }
        LinearLayout linearLayout2 = (LinearLayout) a(R.id.llDateError);
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    public final void a(@Nullable PersonInfo personInfo) {
        this.C0 = personInfo;
    }

    public final void b(PersonInfo personInfo) {
        if (isAdded()) {
            boolean z = true;
            if (personInfo.getIs_attention() != 1) {
                z = false;
            }
            f(z);
            com.niming.weipa.c.a.a(getContext(), personInfo.getAvatar(), (ImageView) a(R.id.iv_user_avatar));
            TextView textView = (TextView) a(R.id.tv_user_title);
            if (textView != null) {
                textView.setText(personInfo.getNick());
            }
            TextView textView2 = (TextView) a(R.id.tvSign);
            if (textView2 != null) {
                textView2.setText(personInfo.getIntro());
            }
            TextView textView3 = (TextView) a(R.id.tvLikesNum);
            if (textView3 != null) {
                textView3.setText(NumericFormatUtils.a(String.valueOf(personInfo.getLike())));
            }
            TextView textView4 = (TextView) a(R.id.tvFansNum);
            if (textView4 != null) {
                textView4.setText(NumericFormatUtils.a(String.valueOf(personInfo.getFans())));
            }
            TextView textView5 = (TextView) a(R.id.tvVideoNum);
            if (textView5 != null) {
                textView5.setText(NumericFormatUtils.a(String.valueOf(personInfo.getVideo_count())));
            }
            if (TextUtils.isEmpty(personInfo.getUpload_auth())) {
                TextView textView6 = (TextView) a(R.id.tvUploadAuth);
                if (textView6 != null) {
                    textView6.setVisibility(4);
                }
            } else {
                TextView textView7 = (TextView) a(R.id.tvUploadAuth);
                if (textView7 != null) {
                    textView7.setText(personInfo.getUpload_auth());
                }
                TextView textView8 = (TextView) a(R.id.tvUploadAuth);
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
            }
            TextView textView9 = (TextView) a(R.id.tvDonYinID);
            if (textView9 != null) {
                textView9.setText("抖阴ID：" + this.B0);
            }
            TextView textView10 = (TextView) a(R.id.tvDonYinID);
            if (textView10 != null) {
                com.niming.weipa.utils.i.a(textView10, 0L, new h(), 1, null);
            }
            ImageView imageView = (ImageView) a(R.id.ivCopy);
            if (imageView != null) {
                com.niming.weipa.utils.i.a(imageView, 0L, new i(), 1, null);
            }
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        E();
        setStatusLoading((VideoRecyclerView) a(R.id.videoRecyclerView));
        if (TextUtils.isEmpty(this.B0)) {
            Bundle arguments = getArguments();
            this.B0 = arguments != null ? arguments.getString("userCode") : null;
            String str = this.B0;
            if (str != null) {
                b(str);
            }
        }
        ((VideoRecyclerView) a(R.id.videoRecyclerView)).setOnItemClickListener1(new g());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        if (Intrinsics.areEqual(item.getTargetId(), this.B0)) {
            f(item.getFollowed());
        }
    }
}
