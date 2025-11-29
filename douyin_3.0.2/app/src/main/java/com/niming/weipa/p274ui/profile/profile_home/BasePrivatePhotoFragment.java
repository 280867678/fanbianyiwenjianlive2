package com.niming.weipa.p274ui.profile.profile_home;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.p274ui.profile.p281a.PrivatePhotoAdapter;
import com.niming.weipa.utils.PrivatePhotoDialogUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH$J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020\u001cH\u0014J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*H\u0007J\b\u0010+\u001a\u00020\u001cH\u0016J \u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH$J\u001e\u00100\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001eJ\u0016\u00106\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00107\u001a\u000204J\u0006\u00108\u001a\u00020\u001cJ\u000e\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006<"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "getVideoInfo", "", "getViewRes", "", "init", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "onMessageEvent", NotificationCompat.f2834ag, "Lcom/niming/weipa/model/RefreshEvent;", "onPhotoDialogDisMiss", "onVideoItemClick", "position", Progress.TAG, "id", "photosBuy", "dialog", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "photosInfo", "photosLike", "popView", "recycledViewPool", "showPhotoDialog", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class BasePrivatePhotoFragment extends AbstractC4808a {
    @Nullable

    /* renamed from: j */
    private RecyclerView f28333j;
    @Nullable

    /* renamed from: k */
    private XRefreshLayout f28334k;
    @Nullable

    /* renamed from: l */
    private PrivatePhotoAdapter f28335l;
    @Nullable

    /* renamed from: m */
    private String f28336m;

    /* renamed from: n */
    private HashMap f28337n;

    /* renamed from: a */
    public View mo7297a(int i) {
        if (this.f28337n == null) {
            this.f28337n = new HashMap();
        }
        View view = (View) this.f28337n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28337n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    protected abstract void mo7296a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7283t();
    }

    /* renamed from: s */
    protected abstract void mo7284s();

    /* renamed from: t */
    public void mo7283t() {
        HashMap hashMap = this.f28337n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: u */
    public void mo7282u() {
    }

    /* renamed from: a */
    public final void m7293a(@Nullable RecyclerView recyclerView) {
        this.f28333j = recyclerView;
    }

    @Nullable
    /* renamed from: v */
    public final RecyclerView m7281v() {
        return this.f28333j;
    }

    /* renamed from: a */
    public final void m7291a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f28334k = xRefreshLayout;
    }

    @Nullable
    /* renamed from: w */
    public final XRefreshLayout m7280w() {
        return this.f28334k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m7289a(@Nullable PrivatePhotoAdapter gVar) {
        this.f28335l = gVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: x */
    public final PrivatePhotoAdapter m7279x() {
        return this.f28335l;
    }

    /* renamed from: b */
    protected final void m7285b(@Nullable String str) {
        this.f28336m = str;
    }

    @Nullable
    /* renamed from: y */
    protected final String m7278y() {
        return this.f28336m;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28336m = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        this.f28333j = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f28334k = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.f28334k);
        m7298B();
        m7299A();
        mo7284s();
    }

    /* renamed from: A */
    private final void m7299A() {
        this.f28335l = new PrivatePhotoAdapter(this.f26512c);
        PrivatePhotoAdapter gVar = this.f28335l;
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        gVar.setOnItemClickListener(new C5255a());
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(9.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        RecyclerView recyclerView = this.f28333j;
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.m32970a(cVar);
        RecyclerView recyclerView2 = this.f28333j;
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setLayoutManager(new GridLayoutManager(this.f26512c, 2));
        RecyclerView recyclerView3 = this.f28333j;
        if (recyclerView3 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView3.setAdapter(this.f28335l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$a */
    /* loaded from: classes2.dex */
    public static final class C5255a implements BaseAdapter.AbstractC4722a {
        C5255a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            BasePrivatePhotoFragment.this.mo7296a(i, i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$b */
    /* loaded from: classes2.dex */
    public static final class C5256b implements OnRefreshListener {
        C5256b() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            BasePrivatePhotoFragment.this.f26886h = 1;
            BasePrivatePhotoFragment.this.mo7284s();
        }
    }

    /* renamed from: B */
    private final void m7298B() {
        XRefreshLayout xRefreshLayout = this.f28334k;
        if (xRefreshLayout == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout.mo5928b(new C5256b());
        XRefreshLayout xRefreshLayout2 = this.f28334k;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout2.mo5930b(new C5257c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$c */
    /* loaded from: classes2.dex */
    public static final class C5257c implements OnLoadMoreListener {
        C5257c() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            BasePrivatePhotoFragment.this.f26886h++;
            BasePrivatePhotoFragment.this.mo7284s();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7290a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(11)) {
            this.f26886h = 1;
            mo7284s();
        }
    }

    /* renamed from: z */
    public final void m7277z() {
        RecyclerView recyclerView = this.f28333j;
        if (recyclerView != null) {
            if (recyclerView == null) {
                Intrinsics.throwNpe();
            }
            recyclerView.getRecycledViewPool().m32715a();
        }
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$photosInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$e */
    /* loaded from: classes2.dex */
    public static final class C5259e extends AbsHttpCallback {
        C5259e() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PhotosInfoModel parseObject = (PhotosInfoModel) JSONUtil.m9779a(result.getData(), PhotosInfoModel.class);
                BasePrivatePhotoFragment aVar = BasePrivatePhotoFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                aVar.m7292a(parseObject);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: b */
    public final void m7286b(int i) {
        HttpHelper2.m8877a().m8811m(i, new C5259e());
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3936d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$showPhotoDialog$1", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "onDisMiss", "", "onLikeClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onPhotosBuy", "privateView", "dialogFragment", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$g */
    /* loaded from: classes2.dex */
    public static final class C5261g implements PrivatePhotoDialogOption {
        C5261g() {
        }

        @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            BasePrivatePhotoFragment aVar = BasePrivatePhotoFragment.this;
            PhotosInfoModel photosInfoModel = popView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "popView.photosInfoModel");
            aVar.m7295a(photosInfoModel.getId(), popView);
        }

        @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onPhotosBuy(@NotNull PrivatePhotoPopupView privateView, @NotNull PrivatePhotoDialogFragment dialogFragment) {
            Intrinsics.checkParameterIsNotNull(privateView, "privateView");
            Intrinsics.checkParameterIsNotNull(dialogFragment, "dialogFragment");
            BasePrivatePhotoFragment aVar = BasePrivatePhotoFragment.this;
            PhotosInfoModel photosInfoModel = privateView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            aVar.m7294a(photosInfoModel.getId(), dialogFragment, privateView);
        }

        @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onDisMiss() {
            BasePrivatePhotoFragment.this.mo7282u();
        }
    }

    /* renamed from: a */
    public final void m7292a(@NotNull PhotosInfoModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        PrivatePhotoDialogUtil vVar = new PrivatePhotoDialogUtil(new C5261g());
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        vVar.m6363a(itemData, activity);
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$photosLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$f */
    /* loaded from: classes2.dex */
    public static final class C5260f extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f28346b;

        /* renamed from: c */
        final /* synthetic */ int f28347c;

        C5260f(PrivatePhotoPopupView privatePhotoPopupView, int i) {
            this.f28346b = privatePhotoPopupView;
            this.f28347c = i;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PrivatePhotoPopupView privatePhotoPopupView = this.f28346b;
                String dataStr = result.getDataStr("is_like");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"is_like\")");
                privatePhotoPopupView.m10617a(Integer.parseInt(dataStr));
                PrivatePhotoAdapter x = BasePrivatePhotoFragment.this.m7279x();
                if (x != null) {
                    List<PhotosListModel> data = x != null ? x.getData() : null;
                    if (data == null) {
                        Intrinsics.throwNpe();
                    }
                    for (PhotosListModel item : data) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        if (item.getId() == this.f28347c) {
                            String dataStr2 = result.getDataStr("is_like");
                            Intrinsics.checkExpressionValueIsNotNull(dataStr2, "result.getDataStr(\"is_like\")");
                            if (Integer.parseInt(dataStr2) == 0) {
                                item.setLike_count(item.getLike_count() - 1);
                                UserInfo2 userInfo2 = BasePrivatePhotoFragment.this.m9134n();
                                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                                userInfo2.setLike_image_count(userInfo2.getLike_image_count() - 1);
                            }
                        }
                        if (item.getId() == this.f28347c) {
                            String dataStr3 = result.getDataStr("is_like");
                            Intrinsics.checkExpressionValueIsNotNull(dataStr3, "result.getDataStr(\"is_like\")");
                            if (Integer.parseInt(dataStr3) == 1) {
                                item.setLike_count(item.getLike_count() + 1);
                                UserInfo2 userInfo22 = BasePrivatePhotoFragment.this.m9134n();
                                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                                userInfo22.setLike_image_count(userInfo22.getLike_image_count() + 1);
                            }
                        }
                    }
                    EventUtils.m9790c(new RefreshEvent(27));
                    PrivatePhotoAdapter x2 = BasePrivatePhotoFragment.this.m7279x();
                    if (x2 != null) {
                        x2.notifyDataSetHasChanged();
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.adapter.PrivatePhotoAdapter");
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m7295a(int i, @NotNull PrivatePhotoPopupView popView) {
        Intrinsics.checkParameterIsNotNull(popView, "popView");
        HttpHelper2.m8877a().m8808n(i, new C5260f(popView, i));
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment$photosBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$d */
    /* loaded from: classes2.dex */
    public static final class C5258d extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f28342b;

        /* renamed from: c */
        final /* synthetic */ PrivatePhotoDialogFragment f28343c;

        C5258d(PrivatePhotoPopupView privatePhotoPopupView, PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.f28342b = privatePhotoPopupView;
            this.f28343c = privatePhotoDialogFragment;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            BasePrivatePhotoFragment.this.m9131r();
            if (result.isOk()) {
                this.f28342b.m10592h(true);
                this.f28343c.dismissAllowingStateLoss();
                PhotosInfoModel photosInfoModel = this.f28342b.getPhotosInfoModel();
                Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
                photosInfoModel.setIs_free_all(1);
                this.f28342b.getPhotoViewAdapter().m31094c();
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m7294a(int i, @NotNull PrivatePhotoDialogFragment dialog, @NotNull PrivatePhotoPopupView privateView) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(privateView, "privateView");
        m9132q();
        HttpHelper2.m8877a().m8806o(i, new C5258d(privateView, dialog));
    }
}
