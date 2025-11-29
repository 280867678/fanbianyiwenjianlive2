package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.App;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.adapter.PrivatePhotosListAdapter;
import com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.utils.PrivatePhotoDialogUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosListFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\u0006\u0010%\u001a\u00020 J\u0012\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010$H\u0016J\u001e\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001eJ\u0016\u0010/\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001e2\u0006\u00100\u001a\u00020-J\u000e\u00101\u001a\u00020 2\u0006\u00102\u001a\u000203R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00065"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;)V", "images_type", "", "getImages_type", "()Ljava/lang/String;", "setImages_type", "(Ljava/lang/String;)V", "mTempImageView", "Landroid/widget/ImageView;", "recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycler_view", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecycler_view", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refresh_layout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefresh_layout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefresh_layout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getViewRes", "", "initRecycleView", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onClick", "v", "photosBuy", "id", "dialog", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "photosInfo", "photosLike", "popView", "showPhotoDialog", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.m  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotosListFragment extends AbstractC4808a {

    /* renamed from: j */
    public static final C5048a f27607j = new C5048a(null);
    @Nullable

    /* renamed from: l */
    private XRefreshLayout f27609l;
    @Nullable

    /* renamed from: m */
    private RecyclerView f27610m;
    @Nullable

    /* renamed from: n */
    private PrivatePhotosListAdapter f27611n;

    /* renamed from: p */
    private HashMap f27613p;
    @Nullable

    /* renamed from: k */
    private String f27608k = "";

    /* renamed from: o */
    private ImageView f27612o = new ImageView(App.f26814a);

    /* renamed from: b */
    public View m8165b(int i) {
        if (this.f27613p == null) {
            this.f27613p = new HashMap();
        }
        View view = (View) this.f27613p.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27613p.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8158x();
    }

    /* renamed from: x */
    public void m8158x() {
        HashMap hashMap = this.f27613p;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public final void m8164b(@Nullable String str) {
        this.f27608k = str;
    }

    @Nullable
    /* renamed from: s */
    public final String m8163s() {
        return this.f27608k;
    }

    /* renamed from: a */
    public final void m8169a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f27609l = xRefreshLayout;
    }

    @Nullable
    /* renamed from: t */
    public final XRefreshLayout m8162t() {
        return this.f27609l;
    }

    /* renamed from: a */
    public final void m8171a(@Nullable RecyclerView recyclerView) {
        this.f27610m = recyclerView;
    }

    @Nullable
    /* renamed from: u */
    public final RecyclerView m8161u() {
        return this.f27610m;
    }

    /* renamed from: a */
    public final void m8168a(@Nullable PrivatePhotosListAdapter mVar) {
        this.f27611n = mVar;
    }

    @Nullable
    /* renamed from: v */
    public final PrivatePhotosListAdapter m8160v() {
        return this.f27611n;
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment;", "images_type", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$a */
    /* loaded from: classes2.dex */
    public static final class C5048a {
        private C5048a() {
        }

        public /* synthetic */ C5048a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PrivatePhotosListFragment m8155a(@NotNull String images_type) {
            Intrinsics.checkParameterIsNotNull(images_type, "images_type");
            PrivatePhotosListFragment mVar = new PrivatePhotosListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("images_type", images_type);
            mVar.setArguments(bundle);
            return mVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        Bundle arguments = getArguments();
        this.f27608k = arguments != null ? arguments.getString("images_type") : null;
        this.f27609l = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        this.f27610m = (RecyclerView) view.findViewById(R.id.recycler_view);
        setStatusLoading(this.f27609l);
        m8156z();
        m8157y();
        m8159w();
    }

    /* renamed from: y */
    private final void m8157y() {
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f27611n = new PrivatePhotosListAdapter(activity);
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.0f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        RecyclerView recyclerView = this.f27610m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.f27610m;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f27611n);
        }
        RecyclerView recyclerView3 = this.f27610m;
        if (recyclerView3 != null) {
            recyclerView3.m32970a(cVar);
        }
        PrivatePhotosListAdapter mVar = this.f27611n;
        if (mVar != null) {
            mVar.setOnItemClickListener(new C5049b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$b */
    /* loaded from: classes2.dex */
    public static final class C5049b implements BaseAdapter.AbstractC4722a {
        C5049b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            List<PhotosListModel> data;
            PhotosListModel photosListModel;
            PrivatePhotosListAdapter v = PrivatePhotosListFragment.this.m8160v();
            if (v != null && (data = v.getData()) != null && (photosListModel = data.get(i)) != null) {
                PrivatePhotosListFragment.this.m8174a(photosListModel.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$c */
    /* loaded from: classes2.dex */
    public static final class C5050c implements OnRefreshListener {
        C5050c() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PrivatePhotosListFragment.this.f26886h = 1;
            PrivatePhotosListFragment.this.m8159w();
        }
    }

    /* renamed from: z */
    private final void m8156z() {
        XRefreshLayout xRefreshLayout = this.f27609l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5928b(new C5050c());
        }
        XRefreshLayout xRefreshLayout2 = this.f27609l;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5930b(new C5051d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$d */
    /* loaded from: classes2.dex */
    public static final class C5051d implements OnLoadMoreListener {
        C5051d() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PrivatePhotosListFragment.this.f26886h++;
            PrivatePhotosListFragment.this.m8159w();
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$loadData$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$e */
    /* loaded from: classes2.dex */
    public static final class C5052e extends AbsHttpCallback {
        C5052e() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("data"), PhotosListModel.class);
                if (PrivatePhotosListFragment.this.f26886h == 1) {
                    PrivatePhotosListAdapter v = PrivatePhotosListFragment.this.m8160v();
                    if (v != null) {
                        v.replaceAll(b);
                    }
                } else if (b.size() > 0) {
                    PrivatePhotosListAdapter v2 = PrivatePhotosListFragment.this.m8160v();
                    if (v2 != null) {
                        v2.addAll(b);
                    }
                } else {
                    PrivatePhotosListFragment mVar = PrivatePhotosListFragment.this;
                    mVar.f26886h--;
                }
                PrivatePhotosListFragment.this.setStatusComplete();
                XRefreshLayout t = PrivatePhotosListFragment.this.m8162t();
                if (t != null) {
                    t.mo5905q();
                }
                XRefreshLayout t2 = PrivatePhotosListFragment.this.m8162t();
                if (t2 != null) {
                    t2.mo5907p();
                    return;
                }
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: w */
    public final void m8159w() {
        HttpHelper2.m8877a().m8846c(this.f27608k, this.f26886h, new C5052e());
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$photosInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$g */
    /* loaded from: classes2.dex */
    public static final class C5054g extends AbsHttpCallback {
        C5054g() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PhotosInfoModel parseObject = (PhotosInfoModel) JSONUtil.m9779a(result.getData(), PhotosInfoModel.class);
                PrivatePhotosListFragment mVar = PrivatePhotosListFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                mVar.m8170a(parseObject);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m8174a(int i) {
        HttpHelper2.m8877a().m8811m(i, new C5054g());
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3936d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$showPhotoDialog$1", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "onDisMiss", "", "onLikeClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onPhotosBuy", "privateView", "dialogFragment", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$i */
    /* loaded from: classes2.dex */
    public static final class C5056i implements PrivatePhotoDialogOption {
        @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onDisMiss() {
        }

        C5056i() {
        }

        @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            PrivatePhotosListFragment mVar = PrivatePhotosListFragment.this;
            PhotosInfoModel photosInfoModel = popView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "popView.photosInfoModel");
            mVar.m8173a(photosInfoModel.getId(), popView);
        }

        @Override // com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption
        public void onPhotosBuy(@NotNull PrivatePhotoPopupView privateView, @NotNull PrivatePhotoDialogFragment dialogFragment) {
            Intrinsics.checkParameterIsNotNull(privateView, "privateView");
            Intrinsics.checkParameterIsNotNull(dialogFragment, "dialogFragment");
            PrivatePhotosListFragment mVar = PrivatePhotosListFragment.this;
            PhotosInfoModel photosInfoModel = privateView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            mVar.m8172a(photosInfoModel.getId(), dialogFragment, privateView);
        }
    }

    /* renamed from: a */
    public final void m8170a(@NotNull PhotosInfoModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        PrivatePhotoDialogUtil vVar = new PrivatePhotoDialogUtil(new C5056i());
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        vVar.m6363a(itemData, activity);
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$photosLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$h */
    /* loaded from: classes2.dex */
    public static final class C5055h extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f27623b;

        /* renamed from: c */
        final /* synthetic */ int f27624c;

        C5055h(PrivatePhotoPopupView privatePhotoPopupView, int i) {
            this.f27623b = privatePhotoPopupView;
            this.f27624c = i;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PrivatePhotoPopupView privatePhotoPopupView = this.f27623b;
                String dataStr = result.getDataStr("is_like");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"is_like\")");
                privatePhotoPopupView.m10617a(Integer.parseInt(dataStr));
                PrivatePhotosListAdapter v = PrivatePhotosListFragment.this.m8160v();
                List<PhotosListModel> data = v != null ? v.getData() : null;
                if (data == null) {
                    Intrinsics.throwNpe();
                }
                for (PhotosListModel item : data) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    if (item.getId() == this.f27624c) {
                        String dataStr2 = result.getDataStr("is_like");
                        Intrinsics.checkExpressionValueIsNotNull(dataStr2, "result.getDataStr(\"is_like\")");
                        if (Integer.parseInt(dataStr2) == 0) {
                            item.setLike_count(item.getLike_count() - 1);
                        }
                    }
                    if (item.getId() == this.f27624c) {
                        String dataStr3 = result.getDataStr("is_like");
                        Intrinsics.checkExpressionValueIsNotNull(dataStr3, "result.getDataStr(\"is_like\")");
                        if (Integer.parseInt(dataStr3) == 1) {
                            item.setLike_count(item.getLike_count() + 1);
                        }
                    }
                }
                PrivatePhotosListAdapter v2 = PrivatePhotosListFragment.this.m8160v();
                if (v2 != null) {
                    v2.notifyDataSetHasChanged();
                    return;
                }
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m8173a(int i, @NotNull PrivatePhotoPopupView popView) {
        Intrinsics.checkParameterIsNotNull(popView, "popView");
        HttpHelper2.m8877a().m8808n(i, new C5055h(popView, i));
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/PrivatePhotosListFragment$photosBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$f */
    /* loaded from: classes2.dex */
    public static final class C5053f extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f27619b;

        /* renamed from: c */
        final /* synthetic */ PrivatePhotoDialogFragment f27620c;

        C5053f(PrivatePhotoPopupView privatePhotoPopupView, PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.f27619b = privatePhotoPopupView;
            this.f27620c = privatePhotoDialogFragment;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            PrivatePhotosListFragment.this.m9131r();
            if (result.isOk()) {
                this.f27619b.m10592h(true);
                this.f27620c.dismissAllowingStateLoss();
                PhotosInfoModel photosInfoModel = this.f27619b.getPhotosInfoModel();
                Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
                photosInfoModel.setIs_free_all(1);
                this.f27619b.getPhotoViewAdapter().m31094c();
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m8172a(int i, @NotNull PrivatePhotoDialogFragment dialog, @NotNull PrivatePhotoPopupView privateView) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(privateView, "privateView");
        m9132q();
        HttpHelper2.m8877a().m8806o(i, new C5053f(privateView, dialog));
    }
}
