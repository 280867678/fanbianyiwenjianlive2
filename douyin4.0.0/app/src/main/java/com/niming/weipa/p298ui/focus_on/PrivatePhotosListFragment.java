package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.App;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.PrivatePhotosListAdapter;
import com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.utils.PrivatePhotoDialogUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosListFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\u0006\u0010%\u001a\u00020 J\u0012\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010$H\u0016J\u001e\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001eJ\u0016\u0010/\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001e2\u0006\u00100\u001a\u00020-J\u000e\u00101\u001a\u00020 2\u0006\u00102\u001a\u000203R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00065"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;)V", "images_type", "", "getImages_type", "()Ljava/lang/String;", "setImages_type", "(Ljava/lang/String;)V", "mTempImageView", "Landroid/widget/ImageView;", "recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycler_view", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecycler_view", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refresh_layout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefresh_layout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefresh_layout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getViewRes", "", "initRecycleView", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onClick", "v", "photosBuy", "id", "dialog", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "photosInfo", "photosLike", "popView", "showPhotoDialog", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.aa  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotosListFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5476a f29872j = new C5476a(null);
    @Nullable

    /* renamed from: l */
    private XRefreshLayout f29874l;
    @Nullable

    /* renamed from: m */
    private RecyclerView f29875m;
    @Nullable

    /* renamed from: n */
    private PrivatePhotosListAdapter f29876n;

    /* renamed from: p */
    private HashMap f29878p;
    @Nullable

    /* renamed from: k */
    private String f29873k = "";

    /* renamed from: o */
    private ImageView f29877o = new ImageView(App.f29049a);

    /* renamed from: b */
    public View m10518b(int i) {
        if (this.f29878p == null) {
            this.f29878p = new HashMap();
        }
        View view = (View) this.f29878p.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29878p.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m10511w();
    }

    /* renamed from: w */
    public void m10511w() {
        HashMap hashMap = this.f29878p;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public final void m10517b(@Nullable String str) {
        this.f29873k = str;
    }

    @Nullable
    /* renamed from: r */
    public final String m10516r() {
        return this.f29873k;
    }

    /* renamed from: a */
    public final void m10522a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f29874l = xRefreshLayout;
    }

    @Nullable
    /* renamed from: s */
    public final XRefreshLayout m10515s() {
        return this.f29874l;
    }

    /* renamed from: a */
    public final void m10524a(@Nullable RecyclerView recyclerView) {
        this.f29875m = recyclerView;
    }

    @Nullable
    /* renamed from: t */
    public final RecyclerView m10514t() {
        return this.f29875m;
    }

    /* renamed from: a */
    public final void m10519a(@Nullable PrivatePhotosListAdapter zVar) {
        this.f29876n = zVar;
    }

    @Nullable
    /* renamed from: u */
    public final PrivatePhotosListAdapter m10513u() {
        return this.f29876n;
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment;", "images_type", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$a */
    /* loaded from: classes2.dex */
    public static final class C5476a {
        private C5476a() {
        }

        public /* synthetic */ C5476a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PrivatePhotosListFragment m10508a(@NotNull String images_type) {
            Intrinsics.checkParameterIsNotNull(images_type, "images_type");
            PrivatePhotosListFragment aaVar = new PrivatePhotosListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("images_type", images_type);
            aaVar.setArguments(bundle);
            return aaVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        Bundle arguments = getArguments();
        this.f29873k = arguments != null ? arguments.getString("images_type") : null;
        this.f29874l = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        this.f29875m = (RecyclerView) view.findViewById(R.id.recycler_view);
        setStatusLoading(this.f29874l);
        m10509y();
        m10510x();
        m10512v();
    }

    /* renamed from: x */
    private final void m10510x() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f29876n = new PrivatePhotosListAdapter(activity);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        RecyclerView recyclerView = this.f29875m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.f29875m;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f29876n);
        }
        RecyclerView recyclerView3 = this.f29875m;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(fVar);
        }
        PrivatePhotosListAdapter zVar = this.f29876n;
        if (zVar != null) {
            zVar.setOnItemClickListener(new C5477b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$b */
    /* loaded from: classes2.dex */
    public static final class C5477b implements BaseAdapter.AbstractC5107a {
        C5477b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            PrivatePhotosListAdapter u;
            List<PhotosListModel> data;
            PhotosListModel photosListModel;
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c() && (u = PrivatePhotosListFragment.this.m10513u()) != null && (data = u.getData()) != null && (photosListModel = data.get(i)) != null) {
                PrivatePhotosListFragment.this.m10527a(photosListModel.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$c */
    /* loaded from: classes2.dex */
    public static final class C5478c implements OnRefreshListener {
        C5478c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PrivatePhotosListFragment.this.f29122h = 1;
            PrivatePhotosListFragment.this.m10512v();
        }
    }

    /* renamed from: y */
    private final void m10509y() {
        XRefreshLayout xRefreshLayout = this.f29874l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5849b(new C5478c());
        }
        XRefreshLayout xRefreshLayout2 = this.f29874l;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5851b(new C5479d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$d */
    /* loaded from: classes2.dex */
    public static final class C5479d implements AbstractC6691b {
        C5479d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PrivatePhotosListFragment.this.f29122h++;
            PrivatePhotosListFragment.this.m10512v();
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$loadData$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$e */
    /* loaded from: classes2.dex */
    public static final class C5480e extends AbsHttpCallback {
        C5480e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), PhotosListModel.class);
                if (PrivatePhotosListFragment.this.f29122h == 1) {
                    PrivatePhotosListAdapter u = PrivatePhotosListFragment.this.m10513u();
                    if (u != null) {
                        u.replaceAll(b);
                    }
                } else if (b.size() > 0) {
                    PrivatePhotosListAdapter u2 = PrivatePhotosListFragment.this.m10513u();
                    if (u2 != null) {
                        u2.addAll(b);
                    }
                } else {
                    PrivatePhotosListFragment aaVar = PrivatePhotosListFragment.this;
                    aaVar.f29122h--;
                }
                PrivatePhotosListFragment.this.setStatusComplete();
                XRefreshLayout s = PrivatePhotosListFragment.this.m10515s();
                if (s != null) {
                    s.mo5826q();
                }
                XRefreshLayout s2 = PrivatePhotosListFragment.this.m10515s();
                if (s2 != null) {
                    s2.mo5828p();
                    return;
                }
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: v */
    public final void m10512v() {
        HttpHelper2.m11293a().m11204g(this.f29873k, this.f29122h, new C5480e());
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$photosInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$g */
    /* loaded from: classes2.dex */
    public static final class C5482g extends AbsHttpCallback {
        C5482g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PhotosInfoModel parseObject = (PhotosInfoModel) JSONUtil.m12169a(result.getData(), PhotosInfoModel.class);
                PrivatePhotosListFragment aaVar = PrivatePhotosListFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                aaVar.m10523a(parseObject);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m10527a(int i) {
        HttpHelper2.m11293a().m11157u(i, new C5482g());
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$showPhotoDialog$1", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "onDisMiss", "", "onLikeClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onPhotosBuy", "privateView", "dialogFragment", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$i */
    /* loaded from: classes2.dex */
    public static final class C5484i implements PrivatePhotoDialogOption {
        @Override // com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onDisMiss() {
        }

        C5484i() {
        }

        @Override // com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            PrivatePhotosListFragment aaVar = PrivatePhotosListFragment.this;
            PhotosInfoModel photosInfoModel = popView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "popView.photosInfoModel");
            aaVar.m10526a(photosInfoModel.getId(), popView);
        }

        @Override // com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onPhotosBuy(@NotNull PrivatePhotoPopupView privateView, @NotNull PrivatePhotoDialogFragment dialogFragment) {
            Intrinsics.checkParameterIsNotNull(privateView, "privateView");
            Intrinsics.checkParameterIsNotNull(dialogFragment, "dialogFragment");
            PrivatePhotosListFragment aaVar = PrivatePhotosListFragment.this;
            PhotosInfoModel photosInfoModel = privateView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            aaVar.m10525a(photosInfoModel.getId(), dialogFragment, privateView);
        }
    }

    /* renamed from: a */
    public final void m10523a(@NotNull PhotosInfoModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        PrivatePhotoDialogUtil zVar = new PrivatePhotoDialogUtil(new C5484i());
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        zVar.m6396a(itemData, activity);
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$photosLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$h */
    /* loaded from: classes2.dex */
    public static final class C5483h extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f29888b;

        /* renamed from: c */
        final /* synthetic */ int f29889c;

        C5483h(PrivatePhotoPopupView privatePhotoPopupView, int i) {
            this.f29888b = privatePhotoPopupView;
            this.f29889c = i;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PrivatePhotoPopupView privatePhotoPopupView = this.f29888b;
                String dataStr = result.getDataStr("is_like");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"is_like\")");
                privatePhotoPopupView.m13020a(Integer.parseInt(dataStr));
                PrivatePhotosListAdapter u = PrivatePhotosListFragment.this.m10513u();
                List<PhotosListModel> data = u != null ? u.getData() : null;
                if (data == null) {
                    Intrinsics.throwNpe();
                }
                for (PhotosListModel item : data) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    if (item.getId() == this.f29889c) {
                        String dataStr2 = result.getDataStr("is_like");
                        Intrinsics.checkExpressionValueIsNotNull(dataStr2, "result.getDataStr(\"is_like\")");
                        if (Integer.parseInt(dataStr2) == 0) {
                            item.setLike_count(item.getLike_count() - 1);
                        }
                    }
                    if (item.getId() == this.f29889c) {
                        String dataStr3 = result.getDataStr("is_like");
                        Intrinsics.checkExpressionValueIsNotNull(dataStr3, "result.getDataStr(\"is_like\")");
                        if (Integer.parseInt(dataStr3) == 1) {
                            item.setLike_count(item.getLike_count() + 1);
                        }
                    }
                }
                PrivatePhotosListAdapter u2 = PrivatePhotosListFragment.this.m10513u();
                if (u2 != null) {
                    u2.notifyDataSetHasChanged();
                    return;
                }
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m10526a(int i, @NotNull PrivatePhotoPopupView popView) {
        Intrinsics.checkParameterIsNotNull(popView, "popView");
        HttpHelper2.m11293a().m11154v(i, new C5483h(popView, i));
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$photosBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.aa$f */
    /* loaded from: classes2.dex */
    public static final class C5481f extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f29884b;

        /* renamed from: c */
        final /* synthetic */ PrivatePhotoDialogFragment f29885c;

        C5481f(PrivatePhotoPopupView privatePhotoPopupView, PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.f29884b = privatePhotoPopupView;
            this.f29885c = privatePhotoDialogFragment;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            PrivatePhotosListFragment.this.m11483q();
            if (result.isOk()) {
                this.f29884b.m12999h(true);
                this.f29885c.dismissAllowingStateLoss();
                PhotosInfoModel photosInfoModel = this.f29884b.getPhotosInfoModel();
                Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
                photosInfoModel.setIs_free_all(1);
                this.f29884b.getPhotoViewAdapter().m35079c();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m10525a(int i, @NotNull PrivatePhotoDialogFragment dialog, @NotNull PrivatePhotoPopupView privateView) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(privateView, "privateView");
        m11484p();
        HttpHelper2.m11293a().m11151w(i, new C5481f(privateView, dialog));
    }
}
