package com.niming.weipa.ui.profile.profile_home;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.ui.profile.adapter.i;
import com.niming.weipa.utils.z;
import com.scwang.smartrefresh.layout.b.j;
import com.wechat.zeroone_twenty_five_0125.R;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH$J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020\u001cH\u0014J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*H\u0007J\b\u0010+\u001a\u00020\u001cH\u0016J \u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH$J\u001e\u00100\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001eJ\u0016\u00106\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00107\u001a\u000204J\u0006\u00108\u001a\u00020\u001cJ\u000e\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006<"}, d2 = {"Lcom/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/PrivatePhotoAdapter;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "getVideoInfo", "", "getViewRes", "", "init", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/RefreshEvent;", "onPhotoDialogDisMiss", "onVideoItemClick", "position", Progress.TAG, "id", "photosBuy", "dialog", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment;", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "photosInfo", "photosLike", "popView", "recycledViewPool", "showPhotoDialog", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public abstract class a extends com.niming.weipa.base.a {
    @Nullable
    private RecyclerView B0;
    @Nullable
    private XRefreshLayout C0;
    @Nullable
    private i D0;
    @Nullable
    private String E0;
    private HashMap F0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    /* renamed from: com.niming.weipa.ui.profile.profile_home.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0327a implements a.b {
        C0327a() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (b2.a()) {
                a.this.a(i, i2, i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.scwang.smartrefresh.layout.c.d {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.this.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a.this).w0++;
            a.this.y();
        }
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoPopupView f9004b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoDialogFragment f9005c;

        d(PrivatePhotoPopupView privatePhotoPopupView, PrivatePhotoDialogFragment privatePhotoDialogFragment) {
            this.f9004b = privatePhotoPopupView;
            this.f9005c = privatePhotoDialogFragment;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            a.this.o();
            if (result.isOk()) {
                this.f9004b.d(true);
                this.f9005c.dismissAllowingStateLoss();
                PhotosInfoModel photosInfoModel = this.f9004b.getPhotosInfoModel();
                Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
                photosInfoModel.setIs_free_all(1);
                this.f9004b.getPhotoViewAdapter().b();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PhotosInfoModel parseObject = (PhotosInfoModel) com.niming.framework.b.g.b(result.getData(), PhotosInfoModel.class);
                a aVar = a.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                aVar.a(parseObject);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoPopupView f9008b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9009c;

        f(PrivatePhotoPopupView privatePhotoPopupView, int i) {
            this.f9008b = privatePhotoPopupView;
            this.f9009c = i;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PrivatePhotoPopupView privatePhotoPopupView = this.f9008b;
                String dataStr = result.getDataStr("is_like");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"is_like\")");
                privatePhotoPopupView.a(Integer.parseInt(dataStr));
                i u = a.this.u();
                if (u != null) {
                    List<PhotosListModel> data = u != null ? u.getData() : null;
                    if (data == null) {
                        Intrinsics.throwNpe();
                    }
                    for (PhotosListModel item : data) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        if (item.getId() == this.f9009c) {
                            String dataStr2 = result.getDataStr("is_like");
                            Intrinsics.checkExpressionValueIsNotNull(dataStr2, "result.getDataStr(\"is_like\")");
                            if (Integer.parseInt(dataStr2) == 0) {
                                item.setLike_count(item.getLike_count() - 1);
                                UserInfo2 userInfo2 = a.this.n();
                                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                                userInfo2.setLike_image_count(userInfo2.getLike_image_count() - 1);
                            }
                        }
                        if (item.getId() == this.f9009c) {
                            String dataStr3 = result.getDataStr("is_like");
                            Intrinsics.checkExpressionValueIsNotNull(dataStr3, "result.getDataStr(\"is_like\")");
                            if (Integer.parseInt(dataStr3) == 1) {
                                item.setLike_count(item.getLike_count() + 1);
                                UserInfo2 userInfo22 = a.this.n();
                                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                                userInfo22.setLike_image_count(userInfo22.getLike_image_count() + 1);
                            }
                        }
                    }
                    com.niming.framework.b.d.b(new RefreshEvent(27));
                    i u2 = a.this.u();
                    if (u2 != null) {
                        u2.notifyDataSetHasChanged();
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.adapter.PrivatePhotoAdapter");
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: BasePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.niming.weipa.ui.focus_on.g0.a {
        g() {
        }

        @Override // com.niming.weipa.ui.focus_on.g0.a
        public void onDisMiss() {
            a.this.z();
        }

        @Override // com.niming.weipa.ui.focus_on.g0.a
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            a aVar = a.this;
            PhotosInfoModel photosInfoModel = popView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "popView.photosInfoModel");
            aVar.a(photosInfoModel.getId(), popView);
        }

        @Override // com.niming.weipa.ui.focus_on.g0.a
        public void onPhotosBuy(@NotNull PrivatePhotoPopupView privateView, @NotNull PrivatePhotoDialogFragment dialogFragment) {
            Intrinsics.checkParameterIsNotNull(privateView, "privateView");
            Intrinsics.checkParameterIsNotNull(dialogFragment, "dialogFragment");
            a aVar = a.this;
            PhotosInfoModel photosInfoModel = privateView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            aVar.a(photosInfoModel.getId(), dialogFragment, privateView);
        }
    }

    private final void B() {
        this.D0 = new i(this.q0);
        i iVar = this.D0;
        if (iVar == null) {
            Intrinsics.throwNpe();
        }
        iVar.setOnItemClickListener(new C0327a());
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(9.0f));
        fVar.b(true);
        fVar.d(true);
        RecyclerView recyclerView = this.B0;
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView2 = this.B0;
        if (recyclerView2 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView2.setLayoutManager(new GridLayoutManager(this.q0, 2));
        RecyclerView recyclerView3 = this.B0;
        if (recyclerView3 == null) {
            Intrinsics.throwNpe();
        }
        recyclerView3.setAdapter(this.D0);
    }

    private final void C() {
        XRefreshLayout xRefreshLayout = this.C0;
        if (xRefreshLayout == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout.a((com.scwang.smartrefresh.layout.c.d) new b());
        XRefreshLayout xRefreshLayout2 = this.C0;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwNpe();
        }
        xRefreshLayout2.a((com.scwang.smartrefresh.layout.c.b) new c());
    }

    public final void A() {
        RecyclerView recyclerView = this.B0;
        if (recyclerView != null) {
            if (recyclerView == null) {
                Intrinsics.throwNpe();
            }
            recyclerView.getRecycledViewPool().b();
        }
    }

    public View a(int i) {
        if (this.F0 == null) {
            this.F0 = new HashMap();
        }
        View view = (View) this.F0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.F0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    protected abstract void a(int i, int i2, int i3);

    protected final void b(@Nullable String str) {
        this.E0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.E0 = arguments.getString("targetId");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.a
    public void j() {
        super.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final i u() {
        return this.D0;
    }

    @Nullable
    public final RecyclerView v() {
        return this.B0;
    }

    @Nullable
    public final XRefreshLayout w() {
        return this.C0;
    }

    @Nullable
    protected final String x() {
        return this.E0;
    }

    protected abstract void y();

    public void z() {
    }

    public final void b(int i) {
        com.niming.weipa.e.c.b().r(i, new e());
    }

    public final void a(@Nullable RecyclerView recyclerView) {
        this.B0 = recyclerView;
    }

    public final void a(@Nullable XRefreshLayout xRefreshLayout) {
        this.C0 = xRefreshLayout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(@Nullable i iVar) {
        this.D0 = iVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        this.B0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.C0 = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.C0);
        C();
        B();
        y();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(11)) {
            this.w0 = 1;
            y();
        }
    }

    public final void a(@NotNull PhotosInfoModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        z zVar = new z(new g());
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        zVar.a(itemData, activity);
    }

    public final void a(int i, @NotNull PrivatePhotoPopupView popView) {
        Intrinsics.checkParameterIsNotNull(popView, "popView");
        com.niming.weipa.e.c.b().s(i, new f(popView, i));
    }

    public final void a(int i, @NotNull PrivatePhotoDialogFragment dialog, @NotNull PrivatePhotoPopupView privateView) {
        Intrinsics.checkParameterIsNotNull(dialog, "dialog");
        Intrinsics.checkParameterIsNotNull(privateView, "privateView");
        s();
        com.niming.weipa.e.c.b().q(i, new d(privateView, dialog));
    }
}
