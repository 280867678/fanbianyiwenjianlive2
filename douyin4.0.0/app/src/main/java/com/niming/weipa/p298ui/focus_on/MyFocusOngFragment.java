package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.AnchorActivity;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.adapter.FocusPlayerAdapter;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.p298ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyFocusOngFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\u0012\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016J\u0018\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020\u0015H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006+"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MyFocusOngFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "httpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "getUserFollow", "", "relationListBean", "Lcom/niming/weipa/model/RelationListBean;", "getVideoInfo", "getViewRes", "", "init", "initMean", "initRecyclerView", "initRefreshLayout", "initTopAnchorRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "relationAnchor", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.y  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MyFocusOngFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5783a f30550j = new C5783a(null);
    @Nullable

    /* renamed from: k */
    private FocusPlayerAdapter f30551k;
    @NotNull

    /* renamed from: l */
    private String f30552l = "";
    @NotNull

    /* renamed from: m */
    private AbsHttpCallback f30553m = new C5785c();

    /* renamed from: n */
    private HashMap f30554n;

    /* renamed from: a */
    public View m9277a(int i) {
        if (this.f30554n == null) {
            this.f30554n = new HashMap();
        }
        View view = (View) this.f30554n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30554n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_my_focus;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9263v();
    }

    /* renamed from: v */
    public void m9263v() {
        HashMap hashMap = this.f30554n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$d */
    /* loaded from: classes2.dex */
    public static final class C5786d extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5786d(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m9257a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9257a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyFocusOngFragment.this.f29122h = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                MyFocusOngFragment.this.m9268b("");
                MyFocusOngFragment.this.m9265t();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                MyFocusOngFragment.this.m9268b("1");
                MyFocusOngFragment.this.m9265t();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                MyFocusOngFragment.this.m9268b("0");
                MyFocusOngFragment.this.m9265t();
            }
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MyFocusOngFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MyFocusOngFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$a */
    /* loaded from: classes2.dex */
    public static final class C5783a {
        private C5783a() {
        }

        public /* synthetic */ C5783a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MyFocusOngFragment m9258a() {
            Bundle bundle = new Bundle();
            MyFocusOngFragment yVar = new MyFocusOngFragment();
            yVar.setArguments(bundle);
            return yVar;
        }
    }

    /* renamed from: a */
    public final void m9274a(@Nullable FocusPlayerAdapter lVar) {
        this.f30551k = lVar;
    }

    @Nullable
    /* renamed from: r */
    public final FocusPlayerAdapter m9267r() {
        return this.f30551k;
    }

    /* renamed from: b */
    public final void m9268b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30552l = str;
    }

    @NotNull
    /* renamed from: s */
    public final String m9266s() {
        return this.f30552l;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m9259z();
        m9262w();
        m9260y();
        m9261x();
        m9278A();
        setStatusLoading((XRefreshLayout) m9277a(C5205R.C5207id.refreshLayout));
        m9265t();
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        super.mo8941a(z, z2);
        if (!z) {
            OkGo a = OkGo.m12789a();
            Intrinsics.checkExpressionValueIsNotNull(a, "OkGo.getInstance()");
            OkGo.m12779a(a.m12773d(), "relationAnchor");
            OkGo a2 = OkGo.m12789a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "OkGo.getInstance()");
            OkGo.m12779a(a2.m12773d(), "videoAttention");
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOngFragment$initRecyclerView$1", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$e */
    /* loaded from: classes2.dex */
    public static final class C5787e implements VideoRecyclerView.AbstractC6149a {
        C5787e() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = MyFocusOngFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = MyFocusOngFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            ActivityJumpUtil.m6605a(bVar, activity2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* renamed from: w */
    private final void m9262w() {
        ((VideoRecyclerView) m9277a(C5205R.C5207id.videoRecyclerView)).setOnItemClickListener1(new C5787e());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: x */
    private final void m9261x() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) m9277a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("", (ArrayList) objectRef.element, new C5786d(objectRef));
    }

    /* renamed from: y */
    private final void m9260y() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(17.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30551k = new FocusPlayerAdapter(activity);
        RecyclerView rvFocusOn = (RecyclerView) m9277a(C5205R.C5207id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn, "rvFocusOn");
        rvFocusOn.setAdapter(this.f30551k);
        RecyclerView rvFocusOn2 = (RecyclerView) m9277a(C5205R.C5207id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn2, "rvFocusOn");
        rvFocusOn2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) m9277a(C5205R.C5207id.rvFocusOn)).addItemDecoration(fVar);
        FocusPlayerAdapter lVar = this.f30551k;
        if (lVar != null) {
            lVar.setOnItemClickListener(new C5790h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$h */
    /* loaded from: classes2.dex */
    public static final class C5790h implements BaseAdapter.AbstractC5107a {
        C5790h() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            List<RelationListBean> data2;
            RelationListBean relationListBean2;
            List<RelationListBean> data3;
            RelationListBean relationListBean3;
            List<RelationListBean> data4;
            List<RelationListBean> data5;
            RelationListBean relationListBean4;
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                FocusPlayerAdapter r = MyFocusOngFragment.this.m9267r();
                String str = null;
                r0 = null;
                RelationListBean relationListBean5 = null;
                str = null;
                str = null;
                Boolean valueOf = (r == null || (data5 = r.getData()) == null || (relationListBean4 = data5.get(i)) == null) ? null : Boolean.valueOf(relationListBean4.isMore());
                if (valueOf == null) {
                    Intrinsics.throwNpe();
                }
                if (valueOf.booleanValue()) {
                    AnchorActivity.C5496a aVar = AnchorActivity.f29918a;
                    Activity activity = MyFocusOngFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m10443a(activity);
                } else if (i3 == R.id.ivAvatar) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    FocusPlayerAdapter r2 = MyFocusOngFragment.this.m9267r();
                    userBean.setAvatar((r2 == null || (data3 = r2.getData()) == null || (relationListBean3 = data3.get(i)) == null) ? null : relationListBean3.getAvatar());
                    FocusPlayerAdapter r3 = MyFocusOngFragment.this.m9267r();
                    userBean.setCode((r3 == null || (data2 = r3.getData()) == null || (relationListBean2 = data2.get(i)) == null) ? null : relationListBean2.getCode());
                    FocusPlayerAdapter r4 = MyFocusOngFragment.this.m9267r();
                    if (!(r4 == null || (data = r4.getData()) == null || (relationListBean = data.get(i)) == null)) {
                        str = relationListBean.getNick();
                    }
                    userBean.setNick(str);
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.C6097a aVar2 = PersonalHomePageActivity.f31430a;
                    Activity activity2 = MyFocusOngFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    aVar2.m8153a(activity2, videoInfo2);
                } else if (i3 == R.id.ivBlueAdd) {
                    MyFocusOngFragment yVar = MyFocusOngFragment.this;
                    FocusPlayerAdapter r5 = yVar.m9267r();
                    if (!(r5 == null || (data4 = r5.getData()) == null)) {
                        relationListBean5 = data4.get(i);
                    }
                    yVar.m9275a(relationListBean5);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$f */
    /* loaded from: classes2.dex */
    public static final class C5788f implements OnRefreshListener {
        C5788f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyFocusOngFragment.this.f29122h = 1;
            MyFocusOngFragment.this.m9265t();
        }
    }

    /* renamed from: z */
    private final void m9259z() {
        ((XRefreshLayout) m9277a(C5205R.C5207id.refreshLayout)).mo5849b(new C5788f());
        ((XRefreshLayout) m9277a(C5205R.C5207id.refreshLayout)).mo5851b(new C5789g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$g */
    /* loaded from: classes2.dex */
    public static final class C5789g implements AbstractC6691b {
        C5789g() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyFocusOngFragment.this.f29122h++;
            MyFocusOngFragment.this.m9265t();
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOngFragment$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$b */
    /* loaded from: classes2.dex */
    public static final class C5784b extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ RelationListBean f30556b;

        C5784b(RelationListBean relationListBean) {
            this.f30556b = relationListBean;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List<RelationListBean> data;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FocusPlayerAdapter r = MyFocusOngFragment.this.m9267r();
                if (!(r == null || (data = r.getData()) == null)) {
                    data.remove(this.f30556b);
                }
                FocusPlayerAdapter r2 = MyFocusOngFragment.this.m9267r();
                if (r2 != null) {
                    r2.notifyDataSetHasChanged();
                }
                ToastUtils.m30052a("添加关注成功", new Object[0]);
                MyFocusOngFragment.this.m9265t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9275a(RelationListBean relationListBean) {
        HttpHelper2.m11293a().m11179m(relationListBean != null ? relationListBean.getCode() : null, new C5784b(relationListBean));
    }

    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOngFragment$relationAnchor$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$i */
    /* loaded from: classes2.dex */
    public static final class C5791i extends AbsHttpCallback {
        C5791i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RelationListBean.class);
                if (b != null) {
                    RelationListBean relationListBean = new RelationListBean();
                    relationListBean.setMore(true);
                    relationListBean.setNick("更多");
                    b.add(0, relationListBean);
                    FocusPlayerAdapter r = MyFocusOngFragment.this.m9267r();
                    if (r != null) {
                        r.replaceAll(b);
                        return;
                    }
                    return;
                }
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: A */
    private final void m9278A() {
        HttpHelper2.m11293a().m11150w(new C5791i());
    }

    /* renamed from: t */
    public final void m9265t() {
        HttpHelper2.m11293a().m11211f(this.f30552l, this.f29122h, this.f30553m);
    }

    /* compiled from: MyFocusOngFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOngFragment$httpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.y$c */
    /* loaded from: classes2.dex */
    public static final class C5785c extends AbsHttpCallback {
        C5785c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> videoInfos = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (MyFocusOngFragment.this.f29122h == 1) {
                    if (videoInfos.size() == 0) {
                        VideoRecyclerView videoRecyclerView = (VideoRecyclerView) MyFocusOngFragment.this.m9277a(C5205R.C5207id.videoRecyclerView);
                        if (videoRecyclerView != null) {
                            videoRecyclerView.m7922a();
                            return;
                        }
                        return;
                    }
                    VideoRecyclerView videoRecyclerView2 = (VideoRecyclerView) MyFocusOngFragment.this.m9277a(C5205R.C5207id.videoRecyclerView);
                    if (videoRecyclerView2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(videoInfos, "videoInfos");
                        videoRecyclerView2.m7916b(videoInfos);
                    }
                } else if (videoInfos.size() == 0) {
                    MyFocusOngFragment yVar = MyFocusOngFragment.this;
                    yVar.f29122h--;
                } else {
                    VideoRecyclerView videoRecyclerView3 = (VideoRecyclerView) MyFocusOngFragment.this.m9277a(C5205R.C5207id.videoRecyclerView);
                    if (videoRecyclerView3 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(videoInfos, "videoInfos");
                        videoRecyclerView3.m7918a(videoInfos);
                    }
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MyFocusOngFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) MyFocusOngFragment.this.m9277a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) MyFocusOngFragment.this.m9277a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    /* renamed from: a */
    public final void m9276a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30553m = aVar;
    }

    @NotNull
    /* renamed from: u */
    public final AbsHttpCallback m9264u() {
        return this.f30553m;
    }
}
