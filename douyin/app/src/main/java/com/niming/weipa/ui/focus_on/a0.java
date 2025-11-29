package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.App;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.ui.focus_on.adapter.z;
import com.scwang.smartrefresh.layout.b.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotosListFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\u0006\u0010%\u001a\u00020 J\u0012\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010$H\u0016J\u001e\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001eJ\u0016\u0010/\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001e2\u0006\u00100\u001a\u00020-J\u000e\u00101\u001a\u00020 2\u0006\u00102\u001a\u000203R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00065"}, d2 = {"Lcom/niming/weipa/ui/focus_on/PrivatePhotosListFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/PrivatePhotosListAdapter;)V", "images_type", "", "getImages_type", "()Ljava/lang/String;", "setImages_type", "(Ljava/lang/String;)V", "mTempImageView", "Landroid/widget/ImageView;", "recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycler_view", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecycler_view", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refresh_layout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefresh_layout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefresh_layout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getViewRes", "", "initRecycleView", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onClick", "v", "photosBuy", "id", "dialog", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "photosInfo", "photosLike", "popView", "showPhotoDialog", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a0 extends com.niming.weipa.base.a {
    public static final a H0 = new a(null);
    @Nullable
    private XRefreshLayout C0;
    @Nullable
    private RecyclerView D0;
    @Nullable
    private z E0;
    private HashMap G0;
    @Nullable
    private String B0 = "";
    private ImageView F0 = new ImageView(App.u0);

    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final a0 a(@NotNull String images_type) {
            Intrinsics.checkParameterIsNotNull(images_type, "images_type");
            a0 a0Var = new a0();
            Bundle bundle = new Bundle();
            bundle.putString("images_type", images_type);
            a0Var.setArguments(bundle);
            return a0Var;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            z u;
            List<PhotosListModel> data;
            PhotosListModel photosListModel;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a() && (u = a0.this.u()) != null && (data = u.getData()) != null && (photosListModel = data.get(i)) != null) {
                a0.this.b(photosListModel.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a0.this).w0 = 1;
            a0.this.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.b {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a0.this).w0++;
            a0.this.y();
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getDataStr("data"), PhotosListModel.class);
                if (((com.niming.weipa.base.a) a0.this).w0 == 1) {
                    z u = a0.this.u();
                    if (u != null) {
                        u.replaceAll(a2);
                    }
                } else if (a2.size() > 0) {
                    z u2 = a0.this.u();
                    if (u2 != null) {
                        u2.addAll(a2);
                    }
                } else {
                    a0 a0Var = a0.this;
                    ((com.niming.weipa.base.a) a0Var).w0--;
                }
                a0.this.setStatusComplete();
                XRefreshLayout x = a0.this.x();
                if (x != null) {
                    x.g();
                }
                XRefreshLayout x2 = a0.this.x();
                if (x2 != null) {
                    x2.b();
                    return;
                }
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoPopupView f8571b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoDialogFragment f8572c;

        f(PrivatePhotoPopupView privatePhotoPopupView, PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.f8571b = privatePhotoPopupView;
            this.f8572c = privatePhotoDialogFragment;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            a0.this.o();
            if (result.isOk()) {
                this.f8571b.d(true);
                this.f8572c.dismissAllowingStateLoss();
                PhotosInfoModel photosInfoModel = this.f8571b.getPhotosInfoModel();
                Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
                photosInfoModel.setIs_free_all(1);
                this.f8571b.getPhotoViewAdapter().b();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PhotosInfoModel parseObject = (PhotosInfoModel) com.niming.framework.b.g.b(result.getData(), PhotosInfoModel.class);
                a0 a0Var = a0.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                a0Var.a(parseObject);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoPopupView f8575b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8576c;

        h(PrivatePhotoPopupView privatePhotoPopupView, int i) {
            this.f8575b = privatePhotoPopupView;
            this.f8576c = i;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PrivatePhotoPopupView privatePhotoPopupView = this.f8575b;
                String dataStr = result.getDataStr("is_like");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"is_like\")");
                privatePhotoPopupView.a(Integer.parseInt(dataStr));
                z u = a0.this.u();
                List<PhotosListModel> data = u != null ? u.getData() : null;
                if (data == null) {
                    Intrinsics.throwNpe();
                }
                for (PhotosListModel item : data) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    if (item.getId() == this.f8576c) {
                        String dataStr2 = result.getDataStr("is_like");
                        Intrinsics.checkExpressionValueIsNotNull(dataStr2, "result.getDataStr(\"is_like\")");
                        if (Integer.parseInt(dataStr2) == 0) {
                            item.setLike_count(item.getLike_count() - 1);
                        }
                    }
                    if (item.getId() == this.f8576c) {
                        String dataStr3 = result.getDataStr("is_like");
                        Intrinsics.checkExpressionValueIsNotNull(dataStr3, "result.getDataStr(\"is_like\")");
                        if (Integer.parseInt(dataStr3) == 1) {
                            item.setLike_count(item.getLike_count() + 1);
                        }
                    }
                }
                z u2 = a0.this.u();
                if (u2 != null) {
                    u2.notifyDataSetHasChanged();
                    return;
                }
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PrivatePhotosListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i implements com.niming.weipa.ui.focus_on.g0.a {
        i() {
        }

        @Override // com.niming.weipa.ui.focus_on.g0.a
        public void onDisMiss() {
        }

        @Override // com.niming.weipa.ui.focus_on.g0.a
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            a0 a0Var = a0.this;
            PhotosInfoModel photosInfoModel = popView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "popView.photosInfoModel");
            a0Var.a(photosInfoModel.getId(), popView);
        }

        @Override // com.niming.weipa.ui.focus_on.g0.a
        public void onPhotosBuy(@NotNull PrivatePhotoPopupView privateView, @NotNull PrivatePhotoDialogFragment dialogFragment) {
            Intrinsics.checkParameterIsNotNull(privateView, "privateView");
            Intrinsics.checkParameterIsNotNull(dialogFragment, "dialogFragment");
            a0 a0Var = a0.this;
            PhotosInfoModel photosInfoModel = privateView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            a0Var.a(photosInfoModel.getId(), dialogFragment, privateView);
        }
    }

    private final void A() {
        XRefreshLayout xRefreshLayout = this.C0;
        if (xRefreshLayout != null) {
            xRefreshLayout.a((com.scwang.smartrefresh.layout.c.d) new c());
        }
        XRefreshLayout xRefreshLayout2 = this.C0;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.a((com.scwang.smartrefresh.layout.c.b) new d());
        }
    }

    private final void z() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.E0 = new z(activity);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        RecyclerView recyclerView = this.D0;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.D0;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.E0);
        }
        RecyclerView recyclerView3 = this.D0;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(fVar);
        }
        z zVar = this.E0;
        if (zVar != null) {
            zVar.setOnItemClickListener(new b());
        }
    }

    public View a(int i2) {
        if (this.G0 == null) {
            this.G0 = new HashMap();
        }
        View view = (View) this.G0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.G0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void b(@Nullable String str) {
        this.B0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.G0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final z u() {
        return this.E0;
    }

    @Nullable
    public final String v() {
        return this.B0;
    }

    @Nullable
    public final RecyclerView w() {
        return this.D0;
    }

    @Nullable
    public final XRefreshLayout x() {
        return this.C0;
    }

    public final void y() {
        com.niming.weipa.e.c.b().b(this.B0, this.w0, new e());
    }

    public final void b(int i2) {
        com.niming.weipa.e.c.b().r(i2, new g());
    }

    public final void a(@Nullable XRefreshLayout xRefreshLayout) {
        this.C0 = xRefreshLayout;
    }

    public final void a(@Nullable RecyclerView recyclerView) {
        this.D0 = recyclerView;
    }

    public final void a(@Nullable z zVar) {
        this.E0 = zVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        Bundle arguments = getArguments();
        this.B0 = arguments != null ? arguments.getString("images_type") : null;
        this.C0 = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        this.D0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        setStatusLoading(this.C0);
        A();
        z();
        y();
    }

    public final void a(@NotNull PhotosInfoModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        com.niming.weipa.utils.z zVar = new com.niming.weipa.utils.z(new i());
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        zVar.a(itemData, activity);
    }

    public final void a(int i2, @NotNull PrivatePhotoPopupView popView) {
        Intrinsics.checkParameterIsNotNull(popView, "popView");
        com.niming.weipa.e.c.b().s(i2, new h(popView, i2));
    }

    public final void a(int i2, @NotNull PrivatePhotoDialogFragment dialog, @NotNull PrivatePhotoPopupView privateView) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(privateView, "privateView");
        s();
        com.niming.weipa.e.c.b().q(i2, new f(privateView, dialog));
    }
}
