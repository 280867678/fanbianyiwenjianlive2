package com.niming.weipa.p298ui.profile.profile_home;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.p298ui.profile.adapter.PrivatePhotoAdapter;
import com.niming.weipa.utils.PrivatePhotoDialogUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BasePrivatePhotoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH$J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020\u001cH\u0014J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*H\u0007J\b\u0010+\u001a\u00020\u001cH\u0016J \u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH$J\u001e\u00100\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001eJ\u0016\u00106\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00107\u001a\u000204J\u0006\u00108\u001a\u00020\u001cJ\u000e\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006<"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "getVideoInfo", "", "getViewRes", "", "init", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "onPhotoDialogDisMiss", "onVideoItemClick", "position", Progress.TAG, "id", "photosBuy", "dialog", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "photosInfo", "photosLike", "popView", "recycledViewPool", "showPhotoDialog", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BasePrivatePhotoFragment extends AbstractC5212a {
    @Nullable

    /* renamed from: j */
    private RecyclerView f31442j;
    @Nullable

    /* renamed from: k */
    private XRefreshLayout f31443k;
    @Nullable

    /* renamed from: l */
    private PrivatePhotoAdapter f31444l;
    @Nullable

    /* renamed from: m */
    private String f31445m;

    /* renamed from: n */
    private HashMap f31446n;

    /* renamed from: a */
    public View mo8136a(int i) {
        if (this.f31446n == null) {
            this.f31446n = new HashMap();
        }
        View view = (View) this.f31446n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31446n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    protected abstract void mo8135a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8122s();
    }

    /* renamed from: r */
    protected abstract void mo8123r();

    /* renamed from: s */
    public void mo8122s() {
        HashMap hashMap = this.f31446n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: t */
    public void mo8121t() {
    }

    /* renamed from: a */
    public final void m8132a(@Nullable RecyclerView recyclerView) {
        this.f31442j = recyclerView;
    }

    @Nullable
    /* renamed from: u */
    public final RecyclerView m8120u() {
        return this.f31442j;
    }

    /* renamed from: a */
    public final void m8130a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f31443k = xRefreshLayout;
    }

    @Nullable
    /* renamed from: v */
    public final XRefreshLayout m8119v() {
        return this.f31443k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m8128a(@Nullable PrivatePhotoAdapter iVar) {
        this.f31444l = iVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: w */
    public final PrivatePhotoAdapter m8118w() {
        return this.f31444l;
    }

    /* renamed from: b */
    protected final void m8124b(@Nullable String str) {
        this.f31445m = str;
    }

    @Nullable
    /* renamed from: x */
    protected final String m8117x() {
        return this.f31445m;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31445m = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        this.f31442j = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f31443k = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.f31443k);
        m8137A();
        m8115z();
        mo8123r();
    }

    /* renamed from: z */
    private final void m8115z() {
        this.f31444l = new PrivatePhotoAdapter(this.f28719c);
        PrivatePhotoAdapter iVar = this.f31444l;
        if (iVar == null) {
            Intrinsics.throwNpe();
        }
        iVar.setOnItemClickListener(new C6102a());
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(9.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        RecyclerView recyclerView = this.f31442j;
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView2 = this.f31442j;
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        RecyclerView recyclerView3 = this.f31442j;
        if (recyclerView3 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView3.setAdapter(this.f31444l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$a */
    /* loaded from: classes2.dex */
    public static final class C6102a implements BaseAdapter.AbstractC5107a {
        C6102a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (b.m12190c()) {
                BasePrivatePhotoFragment.this.mo8135a(i, i2, i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$b */
    /* loaded from: classes2.dex */
    public static final class C6103b implements OnRefreshListener {
        C6103b() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            BasePrivatePhotoFragment.this.f29122h = 1;
            BasePrivatePhotoFragment.this.mo8123r();
        }
    }

    /* renamed from: A */
    private final void m8137A() {
        XRefreshLayout xRefreshLayout = this.f31443k;
        if (xRefreshLayout == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout.mo5849b(new C6103b());
        XRefreshLayout xRefreshLayout2 = this.f31443k;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout2.mo5851b(new C6104c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$c */
    /* loaded from: classes2.dex */
    public static final class C6104c implements AbstractC6691b {
        C6104c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            BasePrivatePhotoFragment.this.f29122h++;
            BasePrivatePhotoFragment.this.mo8123r();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8129a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(11)) {
            this.f29122h = 1;
            mo8123r();
        }
    }

    /* renamed from: y */
    public final void m8116y() {
        RecyclerView recyclerView = this.f31442j;
        if (recyclerView != null) {
            if (recyclerView == null) {
                Intrinsics.throwNpe();
            }
            recyclerView.getRecycledViewPool().m36711a();
        }
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$photosInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$e */
    /* loaded from: classes2.dex */
    public static final class C6106e extends AbsHttpCallback {
        C6106e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PhotosInfoModel parseObject = (PhotosInfoModel) JSONUtil.m12169a(result.getData(), PhotosInfoModel.class);
                BasePrivatePhotoFragment aVar = BasePrivatePhotoFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                aVar.m8131a(parseObject);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: b */
    public final void m8125b(int i) {
        HttpHelper2.m11293a().m11157u(i, new C6106e());
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$showPhotoDialog$1", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "onDisMiss", "", "onLikeClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onPhotosBuy", "privateView", "dialogFragment", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$g */
    /* loaded from: classes2.dex */
    public static final class C6108g implements PrivatePhotoDialogOption {
        C6108g() {
        }

        @Override // com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            BasePrivatePhotoFragment aVar = BasePrivatePhotoFragment.this;
            PhotosInfoModel photosInfoModel = popView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "popView.photosInfoModel");
            aVar.m8134a(photosInfoModel.getId(), popView);
        }

        @Override // com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onPhotosBuy(@NotNull PrivatePhotoPopupView privateView, @NotNull PrivatePhotoDialogFragment dialogFragment) {
            Intrinsics.checkParameterIsNotNull(privateView, "privateView");
            Intrinsics.checkParameterIsNotNull(dialogFragment, "dialogFragment");
            BasePrivatePhotoFragment aVar = BasePrivatePhotoFragment.this;
            PhotosInfoModel photosInfoModel = privateView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            aVar.m8133a(photosInfoModel.getId(), dialogFragment, privateView);
        }

        @Override // com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onDisMiss() {
            BasePrivatePhotoFragment.this.mo8121t();
        }
    }

    /* renamed from: a */
    public final void m8131a(@NotNull PhotosInfoModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        PrivatePhotoDialogUtil zVar = new PrivatePhotoDialogUtil(new C6108g());
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        zVar.m6396a(itemData, activity);
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$photosLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$f */
    /* loaded from: classes2.dex */
    public static final class C6107f extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f31455b;

        /* renamed from: c */
        final /* synthetic */ int f31456c;

        C6107f(PrivatePhotoPopupView privatePhotoPopupView, int i) {
            this.f31455b = privatePhotoPopupView;
            this.f31456c = i;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PrivatePhotoPopupView privatePhotoPopupView = this.f31455b;
                String dataStr = result.getDataStr("is_like");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"is_like\")");
                privatePhotoPopupView.m13020a(Integer.parseInt(dataStr));
                PrivatePhotoAdapter w = BasePrivatePhotoFragment.this.m8118w();
                if (w != null) {
                    List<PhotosListModel> data = w != null ? w.getData() : null;
                    if (data == null) {
                        Intrinsics.throwNpe();
                    }
                    for (PhotosListModel item : data) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        if (item.getId() == this.f31456c) {
                            String dataStr2 = result.getDataStr("is_like");
                            Intrinsics.checkExpressionValueIsNotNull(dataStr2, "result.getDataStr(\"is_like\")");
                            if (Integer.parseInt(dataStr2) == 0) {
                                item.setLike_count(item.getLike_count() - 1);
                                UserInfo2 userInfo2 = BasePrivatePhotoFragment.this.m11487m();
                                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                                userInfo2.setLike_image_count(userInfo2.getLike_image_count() - 1);
                            }
                        }
                        if (item.getId() == this.f31456c) {
                            String dataStr3 = result.getDataStr("is_like");
                            Intrinsics.checkExpressionValueIsNotNull(dataStr3, "result.getDataStr(\"is_like\")");
                            if (Integer.parseInt(dataStr3) == 1) {
                                item.setLike_count(item.getLike_count() + 1);
                                UserInfo2 userInfo22 = BasePrivatePhotoFragment.this.m11487m();
                                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                                userInfo22.setLike_image_count(userInfo22.getLike_image_count() + 1);
                            }
                        }
                    }
                    EventUtils.m12180c(new RefreshEvent(27));
                    PrivatePhotoAdapter w2 = BasePrivatePhotoFragment.this.m8118w();
                    if (w2 != null) {
                        w2.notifyDataSetHasChanged();
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.adapter.PrivatePhotoAdapter");
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m8134a(int i, @NotNull PrivatePhotoPopupView popView) {
        Intrinsics.checkParameterIsNotNull(popView, "popView");
        HttpHelper2.m11293a().m11154v(i, new C6107f(popView, i));
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$photosBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$d */
    /* loaded from: classes2.dex */
    public static final class C6105d extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f31451b;

        /* renamed from: c */
        final /* synthetic */ PrivatePhotoDialogFragment f31452c;

        C6105d(PrivatePhotoPopupView privatePhotoPopupView, PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.f31451b = privatePhotoPopupView;
            this.f31452c = privatePhotoDialogFragment;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            BasePrivatePhotoFragment.this.m11483q();
            if (result.isOk()) {
                this.f31451b.m12999h(true);
                this.f31452c.dismissAllowingStateLoss();
                PhotosInfoModel photosInfoModel = this.f31451b.getPhotosInfoModel();
                Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
                photosInfoModel.setIs_free_all(1);
                this.f31451b.getPhotoViewAdapter().m35079c();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m8133a(int i, @NotNull PrivatePhotoDialogFragment dialog, @NotNull PrivatePhotoPopupView privateView) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(privateView, "privateView");
        m11484p();
        HttpHelper2.m11293a().m11151w(i, new C6105d(privateView, dialog));
    }
}
