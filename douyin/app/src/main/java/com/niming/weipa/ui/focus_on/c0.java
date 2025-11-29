package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.browser.BaseWebView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.adapter.b0;
import com.niming.weipa.ui.focus_on.h0.a;
import com.niming.weipa.ui.focus_on.widget.u;
import com.niming.weipa.utils.j;
import com.niming.weipa.utils.v;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendedFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 l2\u00020\u0001:\u0001lB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010A\u001a\u00020BH\u0002J8\u0010C\u001a\u00020B2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020<0\u001aj\b\u0012\u0004\u0012\u00020<`\u001c2\u0016\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0002J\b\u0010E\u001a\u00020\fH\u0016J\b\u0010F\u001a\u00020BH\u0002J\b\u0010G\u001a\u00020BH\u0002J\u0010\u0010H\u001a\u00020B2\u0006\u00105\u001a\u000206H\u0002J\u0010\u0010I\u001a\u00020B2\u0006\u0010J\u001a\u00020KH\u0016J\u000e\u0010L\u001a\u00020B2\u0006\u0010M\u001a\u00020\"J\u0010\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020PH\u0002J\"\u0010Q\u001a\u00020B2\u0006\u0010R\u001a\u00020\f2\u0006\u0010S\u001a\u00020\f2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0012\u0010V\u001a\u00020B2\b\u0010W\u001a\u0004\u0018\u00010KH\u0016J\b\u0010X\u001a\u00020BH\u0016J\b\u0010Y\u001a\u00020BH\u0016J\u0010\u0010Z\u001a\u00020B2\u0006\u0010[\u001a\u00020\\H\u0007J8\u0010]\u001a\u00020B2\u0016\u0010^\u001a\u0012\u0012\u0004\u0012\u00020_0\u001aj\b\u0012\u0004\u0012\u00020_`\u001c2\u0016\u0010`\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0002J\u0015\u0010a\u001a\u00020B2\u0006\u0010/\u001a\u000200H\u0007¢\u0006\u0002\bbJ0\u0010c\u001a\u00020B2\u0006\u0010d\u001a\u00020P2\u0006\u0010e\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f2\u0006\u0010g\u001a\u00020\f2\u0006\u0010*\u001a\u00020\"H\u0002J\u0006\u0010h\u001a\u00020BJ\u0006\u0010i\u001a\u00020BJ\u0006\u0010j\u001a\u00020BJ\u0006\u0010k\u001a\u00020BR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010(\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001a\u0010*\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001a\u0010,\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000206X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006m"}, d2 = {"Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "absHttpCallbackWaterFall", "getAbsHttpCallbackWaterFall", "adNum", "", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;)V", "commonWebViewControl", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "getCommonWebViewControl", "()Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "setCommonWebViewControl", "(Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;)V", "datas", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RecommendBinderModel;", "Lkotlin/collections/ArrayList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "isIndexTab", "", "()Z", "setIndexTab", "(Z)V", "isInitRecyclerView", "setInitRecyclerView", "isNeedInitWaterFullPageIndex", "setNeedInitWaterFullPageIndex", "isVipTab", "setVipTab", "loadWaterFullData", "getLoadWaterFullData", "setLoadWaterFullData", "onViewDetachedFromWindow", "Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;", "getOnViewDetachedFromWindow", "()Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;", "setOnViewDetachedFromWindow", "(Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;)V", "tabListModel", "Lcom/niming/weipa/model/TabListModel;", "getTabListModel", "()Lcom/niming/weipa/model/TabListModel;", "setTabListModel", "(Lcom/niming/weipa/model/TabListModel;)V", "waterFallRecommendModel", "Lcom/niming/weipa/model/RecommendModel;", "getWaterFallRecommendModel", "()Lcom/niming/weipa/model/RecommendModel;", "setWaterFallRecommendModel", "(Lcom/niming/weipa/model/RecommendModel;)V", "diversion", "", "filterData", "tabModelDatas", "getViewRes", "initRecyclerView", "initRefresh", "initUI", "initView", "view", "Landroid/view/View;", "loadData", "loadNet", "loadWebView", "url", "", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onClick", "v", "onDestroy", "onDestroyView", "onLoadMoreEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/NoticeEvent;", "optionData", "dataList", "Lcom/niming/weipa/model/VideoInfo2;", "recommendBinderModel", "setOnViewStateFromWindow", "setOnViewDetachedFromWindow1", "tabChange", "protocol", "module_id", "page", "page_size", "tabModule", "tabVipModule", "videoModule", "videoModuleWaterFullMore", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c0 extends com.niming.weipa.base.a {
    public static final a Q0 = new a(null);
    @Nullable
    private b0 B0;
    @NotNull
    public TabListModel D0;
    private boolean E0;
    private boolean F0;
    @Nullable
    private com.niming.weipa.ui.focus_on.h0.a G0;
    private boolean H0;
    private boolean I0;
    @Nullable
    private RecommendModel J0;
    @Nullable
    private com.niming.weipa.ui.focus_on.h0.b K0;
    private boolean L0;
    private int O0;
    private HashMap P0;
    @NotNull
    private ArrayList<RecommendBinderModel> C0 = j.a(new RecommendBinderModel[0]);
    @NotNull
    private com.niming.weipa.e.a M0 = new b();
    @NotNull
    private final com.niming.weipa.e.a N0 = new c();

    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final c0 a(@NotNull TabListModel tabListModel, boolean z, boolean z2) {
            Intrinsics.checkParameterIsNotNull(tabListModel, "tabListModel");
            Bundle bundle = new Bundle();
            c0 c0Var = new c0();
            bundle.putSerializable("tabListModel", tabListModel);
            bundle.putBoolean("isVipTab", z);
            bundle.putBoolean("isIndexTab", z2);
            c0Var.setArguments(bundle);
            return c0Var;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            c0.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) c0.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) c0.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), RecommendModel.class);
                ArrayList<RecommendBinderModel> a3 = j.a(new RecommendBinderModel[0]);
                c0 c0Var = c0.this;
                if (a2 != null) {
                    ArrayList arrayList = (ArrayList) a2;
                    c0Var.a(arrayList, a3);
                    if (((com.niming.weipa.base.a) c0.this).w0 == 1) {
                        if (!c0.this.E()) {
                            c0.this.e(true);
                            if (a2.size() > 0) {
                                Object obj = arrayList.get(0);
                                Intrinsics.checkExpressionValueIsNotNull(obj, "parseArray[0]");
                                RecommendModel recommendModel = (RecommendModel) obj;
                                if (Intrinsics.areEqual(recommendModel.getModule(), RecommendModel.MODULE_AD1_BANNER) || Intrinsics.areEqual(recommendModel.getModule(), RecommendModel.MODULE_AD4_BANNER)) {
                                    ((RecyclerView) c0.this.a(R.id.recycler_view)).addItemDecoration(new u(z0.a(10.0f), false, z0.a(7.0f)));
                                } else {
                                    ((RecyclerView) c0.this.a(R.id.recycler_view)).addItemDecoration(new u(z0.a(10.0f), true, z0.a(7.0f)));
                                }
                            }
                        }
                        b0 w = c0.this.w();
                        if (w != null) {
                            w.a(a3);
                        }
                    } else if (a2.size() != 0) {
                        b0 w2 = c0.this.w();
                        if (w2 != null) {
                            w2.addAll(a3);
                        }
                    } else if (c0.this.y().size() > 0 && ((RecommendBinderModel) CollectionsKt.last((List<? extends Object>) c0.this.y())).getRecommendModel() == null) {
                        c0.this.f(true);
                        ((com.niming.weipa.base.a) c0.this).w0 = 2;
                        c0.this.K();
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RecommendModel> /* = java.util.ArrayList<com.niming.weipa.model.RecommendModel> */");
                }
            }
        }
    }

    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) c0.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) c0.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                ArrayList a3 = j.a(new RecommendBinderModel[0]);
                if (a2 != null) {
                    c0.this.b((ArrayList) a2, a3);
                    if (a2.size() > 0) {
                        b0 w = c0.this.w();
                        if (w != null) {
                            w.addAll(a3);
                            return;
                        }
                        return;
                    }
                    c0 c0Var = c0.this;
                    ((com.niming.weipa.base.a) c0Var).w0--;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements b0.a {
        d() {
        }

        @Override // com.niming.weipa.ui.focus_on.adapter.b0.a
        public void a(@NotNull com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            com.niming.weipa.ui.focus_on.h0.b A = c0.this.A();
            if (A != null) {
                A.b(holder, c0.this.B());
            }
        }

        @Override // com.niming.weipa.ui.focus_on.adapter.b0.a
        public void b(@NotNull com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            com.niming.weipa.ui.focus_on.h0.b A = c0.this.A();
            if (A != null) {
                A.a(holder, c0.this.B());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.d {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            c0.this.f(false);
            c0.this.g(true);
            ((com.niming.weipa.base.a) c0.this).w0 = 1;
            c0.this.O0 = 0;
            c0.this.J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.b {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) c0.this).w0++;
            if (c0.this.z()) {
                c0.this.g(false);
                c0.this.K();
                return;
            }
            c0.this.J();
        }
    }

    /* compiled from: RecommendedFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g implements a.b {
        g() {
        }

        @Override // com.niming.weipa.ui.focus_on.h0.a.b
        public void a(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
        }

        @Override // com.niming.weipa.ui.focus_on.h0.a.b
        public void a(@NotNull WebView view, @NotNull String url, @NotNull Bitmap favicon) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(favicon, "favicon");
        }
    }

    private final void L() {
        TabListModel tabListModel = this.D0;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        b(tabListModel);
        if (this.F0) {
            TabListModel tabListModel2 = this.D0;
            if (tabListModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
            }
            int type = tabListModel2.getType();
            if (type == 1) {
                BaseWebView baseWebView = (BaseWebView) a(R.id.baseWebView);
                Intrinsics.checkExpressionValueIsNotNull(baseWebView, "baseWebView");
                baseWebView.setVisibility(8);
                XRefreshLayout refresh_layout = (XRefreshLayout) a(R.id.refresh_layout);
                Intrinsics.checkExpressionValueIsNotNull(refresh_layout, "refresh_layout");
                refresh_layout.setVisibility(0);
                setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
                M();
                N();
                c(false);
            } else if (type == 2) {
                BaseWebView baseWebView2 = (BaseWebView) a(R.id.baseWebView);
                Intrinsics.checkExpressionValueIsNotNull(baseWebView2, "baseWebView");
                baseWebView2.setVisibility(0);
                XRefreshLayout refresh_layout2 = (XRefreshLayout) a(R.id.refresh_layout);
                Intrinsics.checkExpressionValueIsNotNull(refresh_layout2, "refresh_layout");
                refresh_layout2.setVisibility(8);
                TabListModel tabListModel3 = this.D0;
                if (tabListModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                }
                String url = tabListModel3.getUrl();
                Intrinsics.checkExpressionValueIsNotNull(url, "tabListModel.url");
                b(url);
            } else if (type == 3) {
                BaseWebView baseWebView3 = (BaseWebView) a(R.id.baseWebView);
                Intrinsics.checkExpressionValueIsNotNull(baseWebView3, "baseWebView");
                baseWebView3.setVisibility(0);
                XRefreshLayout refresh_layout3 = (XRefreshLayout) a(R.id.refresh_layout);
                Intrinsics.checkExpressionValueIsNotNull(refresh_layout3, "refresh_layout");
                refresh_layout3.setVisibility(8);
            }
        } else {
            TabListModel tabListModel4 = this.D0;
            if (tabListModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
            }
            int type2 = tabListModel4.getType();
            if (type2 == 1) {
                BaseWebView baseWebView4 = (BaseWebView) a(R.id.baseWebView);
                Intrinsics.checkExpressionValueIsNotNull(baseWebView4, "baseWebView");
                baseWebView4.setVisibility(0);
                XRefreshLayout refresh_layout4 = (XRefreshLayout) a(R.id.refresh_layout);
                Intrinsics.checkExpressionValueIsNotNull(refresh_layout4, "refresh_layout");
                refresh_layout4.setVisibility(8);
                TabListModel tabListModel5 = this.D0;
                if (tabListModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                }
                String url2 = tabListModel5.getUrl();
                Intrinsics.checkExpressionValueIsNotNull(url2, "tabListModel.url");
                b(url2);
            } else if (type2 == 2) {
                BaseWebView baseWebView5 = (BaseWebView) a(R.id.baseWebView);
                Intrinsics.checkExpressionValueIsNotNull(baseWebView5, "baseWebView");
                baseWebView5.setVisibility(0);
                XRefreshLayout refresh_layout5 = (XRefreshLayout) a(R.id.refresh_layout);
                Intrinsics.checkExpressionValueIsNotNull(refresh_layout5, "refresh_layout");
                refresh_layout5.setVisibility(8);
            } else if (type2 == 3) {
                BaseWebView baseWebView6 = (BaseWebView) a(R.id.baseWebView);
                Intrinsics.checkExpressionValueIsNotNull(baseWebView6, "baseWebView");
                baseWebView6.setVisibility(8);
                XRefreshLayout refresh_layout6 = (XRefreshLayout) a(R.id.refresh_layout);
                Intrinsics.checkExpressionValueIsNotNull(refresh_layout6, "refresh_layout");
                refresh_layout6.setVisibility(0);
                setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
                M();
                N();
                c(false);
            }
        }
    }

    private final void M() {
        this.B0 = new b0(this.C0, this.E0);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(staggeredGridLayoutManager);
        }
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.B0);
        }
        RecyclerView recyclerView3 = (RecyclerView) a(R.id.recycler_view);
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        b0 b0Var = this.B0;
        if (b0Var != null) {
            b0Var.b(new d());
        }
    }

    private final void N() {
        XRefreshLayout xRefreshLayout = (XRefreshLayout) a(R.id.refresh_layout);
        if (xRefreshLayout != null) {
            xRefreshLayout.a((com.scwang.smartrefresh.layout.c.d) new e());
        }
        XRefreshLayout xRefreshLayout2 = (XRefreshLayout) a(R.id.refresh_layout);
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.a((com.scwang.smartrefresh.layout.c.b) new f());
        }
    }

    private final void b(TabListModel tabListModel) {
    }

    @Nullable
    public final com.niming.weipa.ui.focus_on.h0.b A() {
        return this.K0;
    }

    @NotNull
    public final TabListModel B() {
        TabListModel tabListModel = this.D0;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        return tabListModel;
    }

    @Nullable
    public final RecommendModel C() {
        return this.J0;
    }

    public final boolean D() {
        return this.F0;
    }

    public final boolean E() {
        return this.L0;
    }

    public final boolean F() {
        return this.I0;
    }

    public final boolean G() {
        return this.E0;
    }

    public final void H() {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        UserInfo2 userInfo2 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        String is_vip = userInfo22.getIs_vip();
        TabListModel tabListModel = this.D0;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        b2.a(channel, is_vip, tabListModel.getId(), this.w0, this.M0);
    }

    public final void I() {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        UserInfo2 userInfo2 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        String is_vip = userInfo22.getIs_vip();
        TabListModel tabListModel = this.D0;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        b2.b(channel, is_vip, tabListModel.getId(), this.w0, this.M0);
    }

    public final void J() {
        if (this.E0) {
            I();
        } else {
            H();
        }
    }

    public final void K() {
        RecommendModel recommendModel = this.J0;
        if (recommendModel != null) {
            String protocol = recommendModel.getProtocol();
            int id = recommendModel.getId();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "protocol");
            a(protocol, id, this.w0, recommendModel.getLimit(), this.E0);
        }
    }

    public View a(int i) {
        if (this.P0 == null) {
            this.P0 = new HashMap();
        }
        View view = (View) this.P0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.P0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void c(boolean z) {
        LogUtils.b("loadNet = " + z);
        J();
    }

    public final void d(boolean z) {
        this.F0 = z;
    }

    public final void e(boolean z) {
        this.L0 = z;
    }

    public final void f(boolean z) {
        this.H0 = z;
    }

    public final void g(boolean z) {
        this.I0 = z;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_recommended;
    }

    public final void h(boolean z) {
        this.E0 = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        com.niming.weipa.ui.focus_on.h0.a aVar = this.G0;
        if (aVar != null) {
            aVar.a(i, i2, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.G0 = null;
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.B0 = null;
        LogUtils.b("onDestroyView RecommendedFragment");
        t();
    }

    public void t() {
        HashMap hashMap = this.P0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.e.a u() {
        return this.M0;
    }

    @NotNull
    public final com.niming.weipa.e.a v() {
        return this.N0;
    }

    @Nullable
    public final b0 w() {
        return this.B0;
    }

    @Nullable
    public final com.niming.weipa.ui.focus_on.h0.a x() {
        return this.G0;
    }

    @NotNull
    public final ArrayList<RecommendBinderModel> y() {
        return this.C0;
    }

    public final boolean z() {
        return this.H0;
    }

    private final void b(String str) {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BaseWebView baseWebView = (BaseWebView) a(R.id.baseWebView);
        Intrinsics.checkExpressionValueIsNotNull(baseWebView, "baseWebView");
        this.G0 = new com.niming.weipa.ui.focus_on.h0.a(activity, str, baseWebView);
        com.niming.weipa.ui.focus_on.h0.a aVar = this.G0;
        if (aVar != null) {
            aVar.b(new g());
        }
    }

    public final void a(@Nullable b0 b0Var) {
        this.B0 = b0Var;
    }

    public final void a(@NotNull ArrayList<RecommendBinderModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.C0 = arrayList;
    }

    public final void a(@NotNull TabListModel tabListModel) {
        Intrinsics.checkParameterIsNotNull(tabListModel, "<set-?>");
        this.D0 = tabListModel;
    }

    @JvmName(name = "setOnViewDetachedFromWindow1")
    public final void b(@NotNull com.niming.weipa.ui.focus_on.h0.b onViewDetachedFromWindow) {
        Intrinsics.checkParameterIsNotNull(onViewDetachedFromWindow, "onViewDetachedFromWindow");
        this.K0 = onViewDetachedFromWindow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ArrayList<VideoInfo2> arrayList, ArrayList<RecommendBinderModel> arrayList2) {
        List<Ad2> e2 = v.f9338a.e();
        int i = 0;
        if (e2 == null || e2.isEmpty()) {
            int size = arrayList.size();
            while (i < size) {
                RecommendBinderModel recommendBinderModel = new RecommendBinderModel();
                recommendBinderModel.setVideoInfo2(arrayList.get(i));
                arrayList2.add(recommendBinderModel);
                i++;
            }
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            RecommendBinderModel recommendBinderModel2 = new RecommendBinderModel();
            if (this.O0 % v.f9338a.f() == 0 && this.O0 != 0) {
                RecommendBinderModel recommendBinderModel3 = new RecommendBinderModel();
                VideoInfo2 videoInfo2 = new VideoInfo2();
                videoInfo2.setAd(true);
                if (v.f9338a.f() == e2.size()) {
                    videoInfo2.setAd2(e2.get((this.O0 / e2.size()) % e2.size()));
                } else {
                    videoInfo2.setAd2(e2.get(this.O0 % e2.size()));
                }
                videoInfo2.setType(VideoInfo2.AD_MODEL);
                recommendBinderModel3.setVideoInfo2(videoInfo2);
                arrayList2.add(recommendBinderModel3);
            }
            recommendBinderModel2.setVideoInfo2(arrayList.get(i));
            arrayList2.add(recommendBinderModel2);
            this.O0++;
            i++;
        }
    }

    public final void a(@Nullable com.niming.weipa.ui.focus_on.h0.a aVar) {
        this.G0 = aVar;
    }

    public final void a(@Nullable RecommendModel recommendModel) {
        this.J0 = recommendModel;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("isVipTab", false)) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        this.E0 = valueOf.booleanValue();
        Bundle arguments2 = getArguments();
        Boolean valueOf2 = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("isIndexTab", false)) : null;
        if (valueOf2 == null) {
            Intrinsics.throwNpe();
        }
        this.F0 = valueOf2.booleanValue();
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("tabListModel");
        }
        if (serializable != null) {
            this.D0 = (TabListModel) serializable;
        }
        L();
    }

    public final void a(@Nullable com.niming.weipa.ui.focus_on.h0.b bVar) {
        this.K0 = bVar;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getCode() == 6) {
            XRefreshLayout xRefreshLayout = (XRefreshLayout) a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.M0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ArrayList<RecommendModel> arrayList, ArrayList<RecommendBinderModel> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (this.E0) {
                RecommendModel recommendModel = new RecommendModel();
                recommendModel.setModule(RecommendModel.MODULE_USER_INFO);
                TabListModel tabListModel = this.D0;
                if (tabListModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                }
                recommendModel.setTabListModel(tabListModel);
                RecommendModel recommendModel2 = arrayList.get(0);
                Intrinsics.checkExpressionValueIsNotNull(recommendModel2, "datas[0]");
                if (Intrinsics.areEqual(recommendModel2.getModule(), RecommendModel.MODULE_AD4_BANNER)) {
                    arrayList.add(1, recommendModel);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                RecommendModel recommendModel3 = arrayList.get(i);
                Intrinsics.checkExpressionValueIsNotNull(recommendModel3, "datas[index]");
                RecommendModel recommendModel4 = recommendModel3;
                TabListModel tabListModel2 = this.D0;
                if (tabListModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                }
                recommendModel4.setTabListModel(tabListModel2);
                RecommendModel recommendModel5 = arrayList.get(i);
                Intrinsics.checkExpressionValueIsNotNull(recommendModel5, "datas[index]");
                if (Intrinsics.areEqual(recommendModel5.getModule(), RecommendModel.MODULE_VIDEO_6_WATER_FALL)) {
                    this.J0 = arrayList.get(i);
                    RecommendModel recommendModel6 = arrayList.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(recommendModel6, "datas[index]");
                    List<VideoInfo2> video_6_data = recommendModel6.getVideo_6_data();
                    RecommendBinderModel recommendBinderModel = new RecommendBinderModel();
                    recommendBinderModel.setRecommendModel(arrayList.get(i));
                    arrayList2.add(recommendBinderModel);
                    if (video_6_data != null) {
                        b((ArrayList) video_6_data, arrayList2);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
                    }
                } else {
                    RecommendBinderModel recommendBinderModel2 = new RecommendBinderModel();
                    recommendBinderModel2.setRecommendModel(arrayList.get(i));
                    arrayList2.add(recommendBinderModel2);
                }
            }
        }
    }

    private final void a(String str, int i, int i2, int i3, boolean z) {
        if (z) {
            com.niming.weipa.e.c.b().b(str, i, i2, i3, this.N0);
        } else {
            com.niming.weipa.e.c.b().a(str, i, i2, i3, this.N0);
        }
    }
}
