package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.browser.BaseWebView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.RecommendedAdapter2;
import com.niming.weipa.p298ui.focus_on.manager.CommonWebViewControl;
import com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow;
import com.niming.weipa.p298ui.focus_on.widget.BaseViewHolderViewHolder;
import com.niming.weipa.p298ui.focus_on.widget.WaterfallDecoration;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 l2\u00020\u0001:\u0001lB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010A\u001a\u00020BH\u0002J8\u0010C\u001a\u00020B2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020<0\u001aj\b\u0012\u0004\u0012\u00020<`\u001c2\u0016\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0002J\b\u0010E\u001a\u00020\fH\u0016J\b\u0010F\u001a\u00020BH\u0002J\b\u0010G\u001a\u00020BH\u0002J\u0010\u0010H\u001a\u00020B2\u0006\u00105\u001a\u000206H\u0002J\u0010\u0010I\u001a\u00020B2\u0006\u0010J\u001a\u00020KH\u0016J\u000e\u0010L\u001a\u00020B2\u0006\u0010M\u001a\u00020\"J\u0010\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020PH\u0002J\"\u0010Q\u001a\u00020B2\u0006\u0010R\u001a\u00020\f2\u0006\u0010S\u001a\u00020\f2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0012\u0010V\u001a\u00020B2\b\u0010W\u001a\u0004\u0018\u00010KH\u0016J\b\u0010X\u001a\u00020BH\u0016J\b\u0010Y\u001a\u00020BH\u0016J\u0010\u0010Z\u001a\u00020B2\u0006\u0010[\u001a\u00020\\H\u0007J8\u0010]\u001a\u00020B2\u0016\u0010^\u001a\u0012\u0012\u0004\u0012\u00020_0\u001aj\b\u0012\u0004\u0012\u00020_`\u001c2\u0016\u0010`\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0002J\u0015\u0010a\u001a\u00020B2\u0006\u0010/\u001a\u000200H\u0007¢\u0006\u0002\bbJ0\u0010c\u001a\u00020B2\u0006\u0010d\u001a\u00020P2\u0006\u0010e\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f2\u0006\u0010g\u001a\u00020\f2\u0006\u0010*\u001a\u00020\"H\u0002J\u0006\u0010h\u001a\u00020BJ\u0006\u0010i\u001a\u00020BJ\u0006\u0010j\u001a\u00020BJ\u0006\u0010k\u001a\u00020BR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010(\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001a\u0010*\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001a\u0010,\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000206X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006m"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "absHttpCallbackWaterFall", "getAbsHttpCallbackWaterFall", "adNum", "", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2;)V", "commonWebViewControl", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "getCommonWebViewControl", "()Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;", "setCommonWebViewControl", "(Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl;)V", "datas", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RecommendBinderModel;", "Lkotlin/collections/ArrayList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "isIndexTab", "", "()Z", "setIndexTab", "(Z)V", "isInitRecyclerView", "setInitRecyclerView", "isNeedInitWaterFullPageIndex", "setNeedInitWaterFullPageIndex", "isVipTab", "setVipTab", "loadWaterFullData", "getLoadWaterFullData", "setLoadWaterFullData", "onViewDetachedFromWindow", "Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;", "getOnViewDetachedFromWindow", "()Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;", "setOnViewDetachedFromWindow", "(Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;)V", "tabListModel", "Lcom/niming/weipa/model/TabListModel;", "getTabListModel", "()Lcom/niming/weipa/model/TabListModel;", "setTabListModel", "(Lcom/niming/weipa/model/TabListModel;)V", "waterFallRecommendModel", "Lcom/niming/weipa/model/RecommendModel;", "getWaterFallRecommendModel", "()Lcom/niming/weipa/model/RecommendModel;", "setWaterFallRecommendModel", "(Lcom/niming/weipa/model/RecommendModel;)V", "diversion", "", "filterData", "tabModelDatas", "getViewRes", "initRecyclerView", "initRefresh", "initUI", "initView", "view", "Landroid/view/View;", "loadData", "loadNet", "loadWebView", "url", "", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onClick", "v", "onDestroy", "onDestroyView", "onLoadMoreEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/NoticeEvent;", "optionData", "dataList", "Lcom/niming/weipa/model/VideoInfo2;", "recommendBinderModel", "setOnViewStateFromWindow", "setOnViewDetachedFromWindow1", "tabChange", "protocol", "module_id", "page", "page_size", "tabModule", "tabVipModule", "videoModule", "videoModuleWaterFullMore", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.ac  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendedFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C5488a f29895k = new C5488a(null);
    @NotNull

    /* renamed from: j */
    public TabListModel f29896j;
    @Nullable

    /* renamed from: l */
    private RecommendedAdapter2 f29897l;

    /* renamed from: n */
    private boolean f29899n;

    /* renamed from: o */
    private boolean f29900o;
    @Nullable

    /* renamed from: p */
    private CommonWebViewControl f29901p;

    /* renamed from: q */
    private boolean f29902q;

    /* renamed from: r */
    private boolean f29903r;
    @Nullable

    /* renamed from: s */
    private RecommendModel f29904s;
    @Nullable

    /* renamed from: t */
    private OnViewStateFromWindow f29905t;

    /* renamed from: u */
    private boolean f29906u;

    /* renamed from: x */
    private int f29909x;

    /* renamed from: y */
    private HashMap f29910y;
    @NotNull

    /* renamed from: m */
    private ArrayList<RecommendBinderModel> f29898m = CommonExt.m6539a(new RecommendBinderModel[0]);
    @NotNull

    /* renamed from: v */
    private AbsHttpCallback f29907v = new C5489b();
    @NotNull

    /* renamed from: w */
    private final AbsHttpCallback f29908w = new C5490c();

    /* renamed from: b */
    private final void m10474b(TabListModel tabListModel) {
    }

    /* renamed from: I */
    public void m10492I() {
        HashMap hashMap = this.f29910y;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View m10488a(int i) {
        if (this.f29910y == null) {
            this.f29910y = new HashMap();
        }
        View view = (View) this.f29910y.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29910y.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_recommended;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    /* renamed from: a */
    public final void m10480a(@Nullable RecommendedAdapter2 abVar) {
        this.f29897l = abVar;
    }

    @Nullable
    /* renamed from: r */
    public final RecommendedAdapter2 m10461r() {
        return this.f29897l;
    }

    /* renamed from: a */
    public final void m10476a(@NotNull ArrayList<RecommendBinderModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f29898m = arrayList;
    }

    @NotNull
    /* renamed from: s */
    public final ArrayList<RecommendBinderModel> m10460s() {
        return this.f29898m;
    }

    /* renamed from: a */
    public final void m10484a(@NotNull TabListModel tabListModel) {
        Intrinsics.checkParameterIsNotNull(tabListModel, "<set-?>");
        this.f29896j = tabListModel;
    }

    @NotNull
    /* renamed from: t */
    public final TabListModel m10459t() {
        TabListModel tabListModel = this.f29896j;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        return tabListModel;
    }

    /* renamed from: c */
    public final void m10467c(boolean z) {
        this.f29899n = z;
    }

    /* renamed from: u */
    public final boolean m10458u() {
        return this.f29899n;
    }

    /* renamed from: d */
    public final void m10466d(boolean z) {
        this.f29900o = z;
    }

    /* renamed from: v */
    public final boolean m10457v() {
        return this.f29900o;
    }

    /* renamed from: a */
    public final void m10479a(@Nullable CommonWebViewControl aVar) {
        this.f29901p = aVar;
    }

    @Nullable
    /* renamed from: w */
    public final CommonWebViewControl m10456w() {
        return this.f29901p;
    }

    /* renamed from: e */
    public final void m10465e(boolean z) {
        this.f29902q = z;
    }

    /* renamed from: x */
    public final boolean m10455x() {
        return this.f29902q;
    }

    /* renamed from: f */
    public final void m10464f(boolean z) {
        this.f29903r = z;
    }

    /* renamed from: y */
    public final boolean m10454y() {
        return this.f29903r;
    }

    /* renamed from: a */
    public final void m10485a(@Nullable RecommendModel recommendModel) {
        this.f29904s = recommendModel;
    }

    @Nullable
    /* renamed from: z */
    public final RecommendModel m10453z() {
        return this.f29904s;
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/RecommendedFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "tabListModel", "Lcom/niming/weipa/model/TabListModel;", "isVipTab", "", "isIndexTab", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$a */
    /* loaded from: classes2.dex */
    public static final class C5488a {
        private C5488a() {
        }

        public /* synthetic */ C5488a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RecommendedFragment m10452a(@NotNull TabListModel tabListModel, boolean z, boolean z2) {
            Intrinsics.checkParameterIsNotNull(tabListModel, "tabListModel");
            Bundle bundle = new Bundle();
            RecommendedFragment acVar = new RecommendedFragment();
            bundle.putSerializable("tabListModel", tabListModel);
            bundle.putBoolean("isVipTab", z);
            bundle.putBoolean("isIndexTab", z2);
            acVar.setArguments(bundle);
            return acVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("isVipTab", false)) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        this.f29899n = valueOf.booleanValue();
        Bundle arguments2 = getArguments();
        Boolean valueOf2 = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("isIndexTab", false)) : null;
        if (valueOf2 == null) {
            Intrinsics.throwNpe();
        }
        this.f29900o = valueOf2.booleanValue();
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("tabListModel");
        }
        if (serializable != null) {
            this.f29896j = (TabListModel) serializable;
        }
        m10491J();
    }

    /* renamed from: J */
    private final void m10491J() {
        TabListModel tabListModel = this.f29896j;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        m10474b(tabListModel);
        if (this.f29900o) {
            TabListModel tabListModel2 = this.f29896j;
            if (tabListModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
            }
            switch (tabListModel2.getType()) {
                case 1:
                    BaseWebView baseWebView = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
                    Intrinsics.checkExpressionValueIsNotNull(baseWebView, "baseWebView");
                    baseWebView.setVisibility(8);
                    XRefreshLayout refresh_layout = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
                    Intrinsics.checkExpressionValueIsNotNull(refresh_layout, "refresh_layout");
                    refresh_layout.setVisibility(0);
                    setStatusLoading((XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout));
                    m10489L();
                    m10490K();
                    m10463g(false);
                    return;
                case 2:
                    BaseWebView baseWebView2 = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
                    Intrinsics.checkExpressionValueIsNotNull(baseWebView2, "baseWebView");
                    baseWebView2.setVisibility(0);
                    XRefreshLayout refresh_layout2 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
                    Intrinsics.checkExpressionValueIsNotNull(refresh_layout2, "refresh_layout");
                    refresh_layout2.setVisibility(8);
                    TabListModel tabListModel3 = this.f29896j;
                    if (tabListModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                    }
                    String url = tabListModel3.getUrl();
                    Intrinsics.checkExpressionValueIsNotNull(url, "tabListModel.url");
                    m10469b(url);
                    return;
                case 3:
                    BaseWebView baseWebView3 = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
                    Intrinsics.checkExpressionValueIsNotNull(baseWebView3, "baseWebView");
                    baseWebView3.setVisibility(0);
                    XRefreshLayout refresh_layout3 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
                    Intrinsics.checkExpressionValueIsNotNull(refresh_layout3, "refresh_layout");
                    refresh_layout3.setVisibility(8);
                    return;
                default:
                    return;
            }
        } else {
            TabListModel tabListModel4 = this.f29896j;
            if (tabListModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
            }
            switch (tabListModel4.getType()) {
                case 1:
                    BaseWebView baseWebView4 = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
                    Intrinsics.checkExpressionValueIsNotNull(baseWebView4, "baseWebView");
                    baseWebView4.setVisibility(0);
                    XRefreshLayout refresh_layout4 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
                    Intrinsics.checkExpressionValueIsNotNull(refresh_layout4, "refresh_layout");
                    refresh_layout4.setVisibility(8);
                    TabListModel tabListModel5 = this.f29896j;
                    if (tabListModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                    }
                    String url2 = tabListModel5.getUrl();
                    Intrinsics.checkExpressionValueIsNotNull(url2, "tabListModel.url");
                    m10469b(url2);
                    return;
                case 2:
                    BaseWebView baseWebView5 = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
                    Intrinsics.checkExpressionValueIsNotNull(baseWebView5, "baseWebView");
                    baseWebView5.setVisibility(0);
                    XRefreshLayout refresh_layout5 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
                    Intrinsics.checkExpressionValueIsNotNull(refresh_layout5, "refresh_layout");
                    refresh_layout5.setVisibility(8);
                    return;
                case 3:
                    BaseWebView baseWebView6 = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
                    Intrinsics.checkExpressionValueIsNotNull(baseWebView6, "baseWebView");
                    baseWebView6.setVisibility(8);
                    XRefreshLayout refresh_layout6 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
                    Intrinsics.checkExpressionValueIsNotNull(refresh_layout6, "refresh_layout");
                    refresh_layout6.setVisibility(0);
                    setStatusLoading((XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout));
                    m10489L();
                    m10490K();
                    m10463g(false);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/RecommendedFragment$loadWebView$1", "Lcom/niming/weipa/ui/focus_on/manager/CommonWebViewControl$WebViewClientListener;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$g */
    /* loaded from: classes2.dex */
    public static final class C5494g implements CommonWebViewControl.AbstractC5600b {
        @Override // com.niming.weipa.p298ui.focus_on.manager.CommonWebViewControl.AbstractC5600b
        /* renamed from: a */
        public void mo9977a(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
        }

        @Override // com.niming.weipa.p298ui.focus_on.manager.CommonWebViewControl.AbstractC5600b
        /* renamed from: a */
        public void mo9976a(@NotNull WebView view, @NotNull String url, @NotNull Bitmap favicon) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(favicon, "favicon");
        }

        C5494g() {
        }
    }

    /* renamed from: b */
    private final void m10469b(String str) {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BaseWebView baseWebView = (BaseWebView) m10488a(C5205R.C5207id.baseWebView);
        Intrinsics.checkExpressionValueIsNotNull(baseWebView, "baseWebView");
        this.f29901p = new CommonWebViewControl(activity, str, baseWebView);
        CommonWebViewControl aVar = this.f29901p;
        if (aVar != null) {
            aVar.m9988b(new C5494g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$e */
    /* loaded from: classes2.dex */
    public static final class C5492e implements OnRefreshListener {
        C5492e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RecommendedFragment.this.m10465e(false);
            RecommendedFragment.this.m10464f(true);
            RecommendedFragment.this.f29122h = 1;
            RecommendedFragment.this.f29909x = 0;
            RecommendedFragment.this.m10497D();
        }
    }

    /* renamed from: K */
    private final void m10490K() {
        XRefreshLayout xRefreshLayout = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5849b(new C5492e());
        }
        XRefreshLayout xRefreshLayout2 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5851b(new C5493f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$f */
    /* loaded from: classes2.dex */
    public static final class C5493f implements AbstractC6691b {
        C5493f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RecommendedFragment.this.f29122h++;
            if (RecommendedFragment.this.m10455x()) {
                RecommendedFragment.this.m10464f(false);
                RecommendedFragment.this.m10496E();
                return;
            }
            RecommendedFragment.this.m10497D();
        }
    }

    /* renamed from: L */
    private final void m10489L() {
        this.f29897l = new RecommendedAdapter2(this.f29898m, this.f29899n);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        RecyclerView recyclerView = (RecyclerView) m10488a(C5205R.C5207id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(staggeredGridLayoutManager);
        }
        RecyclerView recyclerView2 = (RecyclerView) m10488a(C5205R.C5207id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f29897l);
        }
        RecyclerView recyclerView3 = (RecyclerView) m10488a(C5205R.C5207id.recycler_view);
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        RecommendedAdapter2 abVar = this.f29897l;
        if (abVar != null) {
            abVar.m10153b(new C5491d());
        }
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/RecommendedFragment$initRecyclerView$1", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedAdapter2$OnViewStateFromWindow;", "onViewAttachedToWindow", "", "holder", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "onViewDetachedFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$d */
    /* loaded from: classes2.dex */
    public static final class C5491d implements RecommendedAdapter2.AbstractC5565a {
        C5491d() {
        }

        @Override // com.niming.weipa.p298ui.focus_on.adapter.RecommendedAdapter2.AbstractC5565a
        /* renamed from: a */
        public void mo10132a(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            OnViewStateFromWindow A = RecommendedFragment.this.m10500A();
            if (A != null) {
                A.mo6913a(holder, RecommendedFragment.this.m10459t());
            }
        }

        @Override // com.niming.weipa.p298ui.focus_on.adapter.RecommendedAdapter2.AbstractC5565a
        /* renamed from: b */
        public void mo10131b(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            OnViewStateFromWindow A = RecommendedFragment.this.m10500A();
            if (A != null) {
                A.mo6912b(holder, RecommendedFragment.this.m10459t());
            }
        }
    }

    @Nullable
    /* renamed from: A */
    public final OnViewStateFromWindow m10500A() {
        return this.f29905t;
    }

    /* renamed from: a */
    public final void m10478a(@Nullable OnViewStateFromWindow bVar) {
        this.f29905t = bVar;
    }

    @JvmName(name = "setOnViewDetachedFromWindow1")
    /* renamed from: b */
    public final void m10470b(@NotNull OnViewStateFromWindow onViewDetachedFromWindow) {
        Intrinsics.checkParameterIsNotNull(onViewDetachedFromWindow, "onViewDetachedFromWindow");
        this.f29905t = onViewDetachedFromWindow;
    }

    /* renamed from: g */
    public final void m10463g(boolean z) {
        LogUtils.m31413b("loadNet = " + z);
        m10497D();
    }

    /* renamed from: B */
    public final void m10499B() {
        HttpHelper2 a = HttpHelper2.m11293a();
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        String is_vip = userInfo22.getIs_vip();
        TabListModel tabListModel = this.f29896j;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        a.m11247b(channel, is_vip, tabListModel.getId(), this.f29122h, this.f29907v);
    }

    /* renamed from: C */
    public final void m10498C() {
        HttpHelper2 a = HttpHelper2.m11293a();
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        String is_vip = userInfo22.getIs_vip();
        TabListModel tabListModel = this.f29896j;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
        }
        a.m11267a(channel, is_vip, tabListModel.getId(), this.f29122h, this.f29907v);
    }

    /* renamed from: D */
    public final void m10497D() {
        if (this.f29899n) {
            m10499B();
        } else {
            m10498C();
        }
    }

    /* renamed from: E */
    public final void m10496E() {
        RecommendModel recommendModel = this.f29904s;
        if (recommendModel != null) {
            String protocol = recommendModel.getProtocol();
            int id = recommendModel.getId();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "protocol");
            m10477a(protocol, id, this.f29122h, 20, this.f29899n);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m10486a(@NotNull NoticeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getCode() == 6) {
            XRefreshLayout xRefreshLayout = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) m10488a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    /* renamed from: F */
    public final boolean m10495F() {
        return this.f29906u;
    }

    /* renamed from: h */
    public final void m10462h(boolean z) {
        this.f29906u = z;
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/RecommendedFragment$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$b */
    /* loaded from: classes2.dex */
    public static final class C5489b extends AbsHttpCallback {
        C5489b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RecommendModel.class);
                ArrayList<RecommendBinderModel> a = CommonExt.m6539a(new RecommendBinderModel[0]);
                RecommendedFragment acVar = RecommendedFragment.this;
                if (b != null) {
                    ArrayList arrayList = (ArrayList) b;
                    acVar.m10475a(arrayList, a);
                    if (RecommendedFragment.this.f29122h == 1) {
                        if (!RecommendedFragment.this.m10495F()) {
                            RecommendedFragment.this.m10462h(true);
                            if (b.size() > 0) {
                                Object obj = arrayList.get(0);
                                Intrinsics.checkExpressionValueIsNotNull(obj, "parseArray[0]");
                                RecommendModel recommendModel = (RecommendModel) obj;
                                if (Intrinsics.areEqual(recommendModel.getModule(), RecommendModel.MODULE_AD1_BANNER) || Intrinsics.areEqual(recommendModel.getModule(), RecommendModel.MODULE_AD4_BANNER)) {
                                    ((RecyclerView) RecommendedFragment.this.m10488a(C5205R.C5207id.recycler_view)).addItemDecoration(new WaterfallDecoration(SizeUtils.m30309a(10.0f), false, SizeUtils.m30309a(7.0f)));
                                } else {
                                    ((RecyclerView) RecommendedFragment.this.m10488a(C5205R.C5207id.recycler_view)).addItemDecoration(new WaterfallDecoration(SizeUtils.m30309a(10.0f), true, SizeUtils.m30309a(7.0f)));
                                }
                            }
                        }
                        RecommendedAdapter2 r = RecommendedFragment.this.m10461r();
                        if (r != null) {
                            r.m10157a(a);
                        }
                    } else if (b.size() != 0) {
                        RecommendedAdapter2 r2 = RecommendedFragment.this.m10461r();
                        if (r2 != null) {
                            r2.m10156a((List<? extends RecommendBinderModel>) a);
                        }
                    } else if (RecommendedFragment.this.m10460s().size() > 0 && ((RecommendBinderModel) CollectionsKt.last((List<? extends Object>) RecommendedFragment.this.m10460s())).getRecommendModel() == null) {
                        RecommendedFragment.this.m10465e(true);
                        RecommendedFragment.this.f29122h = 2;
                        RecommendedFragment.this.m10496E();
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RecommendModel> /* = java.util.ArrayList<com.niming.weipa.model.RecommendModel> */");
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            RecommendedFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) RecommendedFragment.this.m10488a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) RecommendedFragment.this.m10488a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    @NotNull
    /* renamed from: G */
    public final AbsHttpCallback m10494G() {
        return this.f29907v;
    }

    /* renamed from: a */
    public final void m10487a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29907v = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10475a(ArrayList<RecommendModel> arrayList, ArrayList<RecommendBinderModel> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (this.f29899n) {
                RecommendModel recommendModel = new RecommendModel();
                recommendModel.setModule(RecommendModel.MODULE_USER_INFO);
                TabListModel tabListModel = this.f29896j;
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
                TabListModel tabListModel2 = this.f29896j;
                if (tabListModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabListModel");
                }
                recommendModel4.setTabListModel(tabListModel2);
                RecommendModel recommendModel5 = arrayList.get(i);
                Intrinsics.checkExpressionValueIsNotNull(recommendModel5, "datas[index]");
                if (Intrinsics.areEqual(recommendModel5.getModule(), RecommendModel.MODULE_VIDEO_6_WATER_FALL)) {
                    this.f29904s = arrayList.get(i);
                    RecommendModel recommendModel6 = arrayList.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(recommendModel6, "datas[index]");
                    List<VideoInfo2> video_6_data = recommendModel6.getVideo_6_data();
                    RecommendBinderModel recommendBinderModel = new RecommendBinderModel();
                    recommendBinderModel.setRecommendModel(arrayList.get(i));
                    arrayList2.add(recommendBinderModel);
                    if (video_6_data != null) {
                        m10468b((ArrayList) video_6_data, arrayList2);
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

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f29901p = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        CommonWebViewControl aVar = this.f29901p;
        if (aVar != null) {
            aVar.m10000a(i, i2, intent);
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f29897l = null;
        LogUtils.m31413b("onDestroyView RecommendedFragment");
        m10492I();
    }

    /* renamed from: a */
    private final void m10477a(String str, int i, int i2, int i3, boolean z) {
        if (z) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f29908w);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f29908w);
        }
    }

    /* compiled from: RecommendedFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/RecommendedFragment$absHttpCallbackWaterFall$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ac$c */
    /* loaded from: classes2.dex */
    public static final class C5490c extends AbsHttpCallback {
        C5490c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                ArrayList a = CommonExt.m6539a(new RecommendBinderModel[0]);
                if (b != null) {
                    RecommendedFragment.this.m10468b((ArrayList) b, a);
                    if (b.size() > 0) {
                        RecommendedAdapter2 r = RecommendedFragment.this.m10461r();
                        if (r != null) {
                            r.m10156a((List<? extends RecommendBinderModel>) a);
                            return;
                        }
                        return;
                    }
                    RecommendedFragment acVar = RecommendedFragment.this;
                    acVar.f29122h--;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) RecommendedFragment.this.m10488a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) RecommendedFragment.this.m10488a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    @NotNull
    /* renamed from: H */
    public final AbsHttpCallback m10493H() {
        return this.f29908w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10468b(ArrayList<VideoInfo2> arrayList, ArrayList<RecommendBinderModel> arrayList2) {
        List<Ad2> d = MyAppUtil.f32702a.m6429d();
        int i = 0;
        if (d == null || d.isEmpty()) {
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
            if (i == 0 || this.f29909x % MyAppUtil.f32702a.m6433b() != 0 || this.f29909x == 0) {
                recommendBinderModel2.setVideoInfo2(arrayList.get(i));
            } else {
                VideoInfo2 videoInfo2 = new VideoInfo2();
                videoInfo2.setAd(true);
                videoInfo2.setAd2(d.get(this.f29909x % d.size()));
                videoInfo2.setType(VideoInfo2.AD_MODEL);
                recommendBinderModel2.setVideoInfo2(videoInfo2);
            }
            arrayList2.add(recommendBinderModel2);
            this.f29909x++;
            i++;
        }
    }
}
