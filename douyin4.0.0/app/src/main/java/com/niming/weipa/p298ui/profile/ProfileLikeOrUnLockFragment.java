package com.niming.weipa.p298ui.profile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.ProfileLikeLabelMoreActivity;
import com.niming.weipa.p298ui.profile.adapter.ProfileLikeLabelAdapter;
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
import java.util.Collection;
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

/* compiled from: ProfileLikeOrUnLockFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006 "}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "isLike", "", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "labelAdapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeLabelAdapter;", "getLabelAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeLabelAdapter;", "setLabelAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeLabelAdapter;)V", "getVideoInfo", "", "getViewRes", "", "initLabelRecyclerView", "initMean", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "videoBuyShortList", "videoLikeTypeList", "videoLikeVideoList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileLikeOrUnLockFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C6071a f31376k = new C6071a(null);
    @NotNull

    /* renamed from: j */
    public ProfileLikeLabelAdapter f31377j;

    /* renamed from: l */
    private boolean f31378l = true;
    @NotNull

    /* renamed from: m */
    private String f31379m = "";

    /* renamed from: n */
    private HashMap f31380n;

    /* renamed from: a */
    public View m8240a(int i) {
        if (this.f31380n == null) {
            this.f31380n = new HashMap();
        }
        View view = (View) this.f31380n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31380n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_profile_like_or_unlock;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8230t();
    }

    /* renamed from: t */
    public void m8230t() {
        HashMap hashMap = this.f31380n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$c */
    /* loaded from: classes2.dex */
    public static final class C6073c extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6073c(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m8222a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8222a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeOrUnLockFragment.this.f29122h = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                ProfileLikeOrUnLockFragment.this.m8234b("");
                ProfileLikeOrUnLockFragment.this.m8225y();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                ProfileLikeOrUnLockFragment.this.m8234b("1");
                ProfileLikeOrUnLockFragment.this.m8225y();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                ProfileLikeOrUnLockFragment.this.m8234b("0");
                ProfileLikeOrUnLockFragment.this.m8225y();
            }
        }
    }

    /* renamed from: b */
    public final void m8234b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31379m = str;
    }

    @NotNull
    /* renamed from: r */
    public final String m8232r() {
        return this.f31379m;
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment;", "isLike", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$a */
    /* loaded from: classes2.dex */
    public static final class C6071a {
        private C6071a() {
        }

        public /* synthetic */ C6071a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileLikeOrUnLockFragment m8223a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isLike", z);
            ProfileLikeOrUnLockFragment jVar = new ProfileLikeOrUnLockFragment();
            jVar.setArguments(bundle);
            return jVar;
        }
    }

    /* renamed from: a */
    public final void m8239a(@NotNull ProfileLikeLabelAdapter lVar) {
        Intrinsics.checkParameterIsNotNull(lVar, "<set-?>");
        this.f31377j = lVar;
    }

    @NotNull
    /* renamed from: s */
    public final ProfileLikeLabelAdapter m8231s() {
        ProfileLikeLabelAdapter lVar = this.f31377j;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelAdapter");
        }
        return lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((valueOf != null && valueOf.intValue() == R.id.ivRightArrow) || (valueOf != null && valueOf.intValue() == R.id.tvMore)) {
            ProfileLikeLabelMoreActivity.C5947a aVar = ProfileLikeLabelMoreActivity.f31167b;
            Activity activity = this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8610a(activity);
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        this.f31378l = arguments != null ? arguments.getBoolean("isLike") : true;
        m8227w();
        if (this.f31378l) {
            m8228v();
            m8226x();
            ConstraintLayout clLabelContainer = (ConstraintLayout) m8240a(C5205R.C5207id.clLabelContainer);
            Intrinsics.checkExpressionValueIsNotNull(clLabelContainer, "clLabelContainer");
            clLabelContainer.setVisibility(0);
        } else {
            ConstraintLayout clLabelContainer2 = (ConstraintLayout) m8240a(C5205R.C5207id.clLabelContainer);
            Intrinsics.checkExpressionValueIsNotNull(clLabelContainer2, "clLabelContainer");
            clLabelContainer2.setVisibility(8);
        }
        m8229u();
        setStatusLoading((XRefreshLayout) m8240a(C5205R.C5207id.refreshLayout));
        m8225y();
        ProfileLikeOrUnLockFragment jVar = this;
        ((TextView) m8240a(C5205R.C5207id.tvMore)).setOnClickListener(jVar);
        ((ImageView) m8240a(C5205R.C5207id.ivRightArrow)).setOnClickListener(jVar);
        ((VideoRecyclerView) m8240a(C5205R.C5207id.videoRecyclerView)).setOnItemClickListener1(new C6076f());
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment$initView$1", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$f */
    /* loaded from: classes2.dex */
    public static final class C6076f implements VideoRecyclerView.AbstractC6149a {
        C6076f() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = ProfileLikeOrUnLockFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = ProfileLikeOrUnLockFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            ActivityJumpUtil.m6605a(bVar, activity2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: u */
    private final void m8229u() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) m8240a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("", (ArrayList) objectRef.element, new C6073c(objectRef));
    }

    /* renamed from: v */
    private final void m8228v() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f31377j = new ProfileLikeLabelAdapter(activity);
        RecyclerView labelRecyclerView = (RecyclerView) m8240a(C5205R.C5207id.labelRecyclerView);
        Intrinsics.checkExpressionValueIsNotNull(labelRecyclerView, "labelRecyclerView");
        ProfileLikeLabelAdapter lVar = this.f31377j;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelAdapter");
        }
        labelRecyclerView.setAdapter(lVar);
        RecyclerView labelRecyclerView2 = (RecyclerView) m8240a(C5205R.C5207id.labelRecyclerView);
        Intrinsics.checkExpressionValueIsNotNull(labelRecyclerView2, "labelRecyclerView");
        labelRecyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c, 0, false));
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m8240a(C5205R.C5207id.labelRecyclerView)).addItemDecoration(fVar);
        ProfileLikeLabelAdapter lVar2 = this.f31377j;
        if (lVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelAdapter");
        }
        lVar2.setOnItemClickListener(new C6072b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$b */
    /* loaded from: classes2.dex */
    public static final class C6072b implements BaseAdapter.AbstractC5107a {
        C6072b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                LabelTagInfoModel labelTagInfoModel = ProfileLikeOrUnLockFragment.this.m8231s().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel, "labelAdapter.data[position]");
                dataBean.setKeys_title(labelTagInfoModel.getTitle());
                LabelTagInfoModel labelTagInfoModel2 = ProfileLikeOrUnLockFragment.this.m8231s().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel2, "labelAdapter.data[position]");
                dataBean.setKey_id(labelTagInfoModel2.getId());
                DiscoveredDetailActivity2.C5314a aVar = DiscoveredDetailActivity2.f29447c;
                Activity activity = ProfileLikeOrUnLockFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m10961a(activity, dataBean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$d */
    /* loaded from: classes2.dex */
    public static final class C6074d implements AbstractC6691b {
        C6074d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeOrUnLockFragment.this.f29122h++;
            ProfileLikeOrUnLockFragment.this.m8225y();
        }
    }

    /* renamed from: w */
    private final void m8227w() {
        ((XRefreshLayout) m8240a(C5205R.C5207id.refreshLayout)).mo5851b(new C6074d());
        ((XRefreshLayout) m8240a(C5205R.C5207id.refreshLayout)).mo5849b(new C6075e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$e */
    /* loaded from: classes2.dex */
    public static final class C6075e implements OnRefreshListener {
        C6075e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeOrUnLockFragment.this.f29122h = 1;
            ProfileLikeOrUnLockFragment.this.m8225y();
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment$videoLikeTypeList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$h */
    /* loaded from: classes2.dex */
    public static final class C6078h extends AbsHttpCallback {
        C6078h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), LabelTagInfoModel.class);
                if (b.size() == 0) {
                    ConstraintLayout clLabelContainer = (ConstraintLayout) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.clLabelContainer);
                    Intrinsics.checkExpressionValueIsNotNull(clLabelContainer, "clLabelContainer");
                    clLabelContainer.setVisibility(8);
                    return;
                }
                ConstraintLayout clLabelContainer2 = (ConstraintLayout) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.clLabelContainer);
                Intrinsics.checkExpressionValueIsNotNull(clLabelContainer2, "clLabelContainer");
                clLabelContainer2.setVisibility(0);
                ProfileLikeOrUnLockFragment.this.m8231s().replaceAll(b);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
        }
    }

    /* renamed from: x */
    private final void m8226x() {
        HttpHelper2.m11293a().m11300J(1, new C6078h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public final void m8225y() {
        if (this.f31378l) {
            m8241A();
        } else {
            m8224z();
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment$videoBuyShortList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$g */
    /* loaded from: classes2.dex */
    public static final class C6077g extends AbsHttpCallback {
        C6077g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List<? extends VideoInfo2> b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (b = JSONUtil.m12168b(result.getData(), VideoInfo2.class)) != null) {
                if (ProfileLikeOrUnLockFragment.this.f29122h != 1) {
                    ((VideoRecyclerView) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.videoRecyclerView)).m7918a(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        ProfileLikeOrUnLockFragment jVar = ProfileLikeOrUnLockFragment.this;
                        jVar.f29122h--;
                    }
                } else if (b.size() == 0) {
                    ((VideoRecyclerView) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.videoRecyclerView)).m7922a();
                } else {
                    ((VideoRecyclerView) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.videoRecyclerView)).m7916b(b);
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.refreshLayout)).mo5828p();
            ProfileLikeOrUnLockFragment.this.setStatusComplete();
        }
    }

    /* renamed from: z */
    private final void m8224z() {
        HttpHelper2.m11293a().m11227d(this.f31379m, this.f29122h, new C6077g());
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment$videoLikeVideoList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.j$i */
    /* loaded from: classes2.dex */
    public static final class C6079i extends AbsHttpCallback {
        C6079i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ProfileLikeOrUnLockFragment.this.setStatusComplete();
            ((XRefreshLayout) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.refreshLayout)).mo5828p();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (ProfileLikeOrUnLockFragment.this.f29122h == 1) {
                    if (b.size() == 0) {
                        ((VideoRecyclerView) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.videoRecyclerView)).m7922a();
                    } else {
                        ((VideoRecyclerView) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.videoRecyclerView)).m7916b(b);
                    }
                } else if (ObjectUtils.m30709a((Collection) b)) {
                    ProfileLikeOrUnLockFragment jVar = ProfileLikeOrUnLockFragment.this;
                    jVar.f29122h--;
                } else {
                    ((VideoRecyclerView) ProfileLikeOrUnLockFragment.this.m8240a(C5205R.C5207id.videoRecyclerView)).m7918a(b);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: A */
    private final void m8241A() {
        HttpHelper2.m11293a().m11272a(this.f31379m, this.f29122h, new C6079i());
    }
}
