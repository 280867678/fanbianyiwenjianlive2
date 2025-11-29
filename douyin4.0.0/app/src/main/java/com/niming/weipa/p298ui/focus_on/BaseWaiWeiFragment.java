package com.niming.weipa.p298ui.focus_on;

import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.widget.WaiweiBindView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseWaiWeiFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\u0012\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\"H\u0016J\u0012\u0010*\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u001cH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "code", "getCode", "setCode", "province", "getProvince", "setProvince", C1721d.f11590n, "", "getRefresh", "()Z", "setRefresh", "(Z)V", "type", "", "getType", "()I", "setType", "(I)V", "floorList", "", "getViewRes", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onClick", "v", "setCurrentPage", "page", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class BaseWaiWeiFragment extends AbstractC5212a {
    @NotNull

    /* renamed from: j */
    private BaseBinderAdapter f30177j = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: k */
    private String f30178k = "";
    @NotNull

    /* renamed from: l */
    private String f30179l = "";

    /* renamed from: m */
    private int f30180m = 1;
    @NotNull

    /* renamed from: n */
    private String f30181n = "";

    /* renamed from: o */
    private boolean f30182o;

    /* renamed from: p */
    private HashMap f30183p;

    /* renamed from: A */
    public void mo8099A() {
        HashMap hashMap = this.f30183p;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: c */
    public View mo8096c(int i) {
        if (this.f30183p == null) {
            this.f30183p = new HashMap();
        }
        View view = (View) this.f30183p.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30183p.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_gaoduanwaiwei;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8099A();
    }

    /* renamed from: a */
    public final void m9971a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30177j = aVar;
    }

    @NotNull
    /* renamed from: r */
    public final BaseBinderAdapter m9962r() {
        return this.f30177j;
    }

    /* renamed from: b */
    public final void m9966b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30178k = str;
    }

    @NotNull
    /* renamed from: s */
    public final String m9961s() {
        return this.f30178k;
    }

    /* renamed from: c */
    public final void m9965c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30179l = str;
    }

    @NotNull
    /* renamed from: t */
    public final String m9960t() {
        return this.f30179l;
    }

    /* renamed from: a */
    public final void m9972a(int i) {
        this.f30180m = i;
    }

    /* renamed from: u */
    public final int m9959u() {
        return this.f30180m;
    }

    /* renamed from: d */
    public final void m9963d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30181n = str;
    }

    @NotNull
    /* renamed from: v */
    public final String m9958v() {
        return this.f30181n;
    }

    /* renamed from: c */
    public final void m9964c(boolean z) {
        this.f30182o = z;
    }

    /* renamed from: w */
    public final boolean m9957w() {
        return this.f30182o;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((XRefreshLayout) mo8096c(C5205R.C5207id.refreshLayout));
        mo8243z();
        mo8093y();
        mo8094x();
    }

    /* renamed from: x */
    public void mo8094x() {
        m9968a(this, this.f30178k, this.f30179l, 0, null, false, 28, null);
    }

    /* renamed from: y */
    public void mo8093y() {
        RecyclerView recyclerView = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f30177j);
        RecyclerView recyclerView2 = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(9.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        ((RecyclerView) mo8096c(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        this.f30177j.m27167a(LoufenModel.class, new WaiweiBindView(), (DiffUtil.AbstractC1018e) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseWaiWeiFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.c$b */
    /* loaded from: classes2.dex */
    public static final class C5605b implements AbstractC6691b {
        C5605b() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            BaseWaiWeiFragment.this.f29122h++;
            BaseWaiWeiFragment cVar = BaseWaiWeiFragment.this;
            cVar.mo8097a(cVar.m9961s(), BaseWaiWeiFragment.this.m9960t(), BaseWaiWeiFragment.this.m9959u(), BaseWaiWeiFragment.this.m9958v(), BaseWaiWeiFragment.this.m9957w());
        }
    }

    /* renamed from: z */
    public void mo8243z() {
        ((XRefreshLayout) mo8096c(C5205R.C5207id.refreshLayout)).mo5851b(new C5605b());
        ((XRefreshLayout) mo8096c(C5205R.C5207id.refreshLayout)).mo5849b(new C5606c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseWaiWeiFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.c$c */
    /* loaded from: classes2.dex */
    public static final class C5606c implements OnRefreshListener {
        C5606c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            BaseWaiWeiFragment.this.f29122h = 1;
            BaseWaiWeiFragment cVar = BaseWaiWeiFragment.this;
            cVar.mo8097a(cVar.m9961s(), BaseWaiWeiFragment.this.m9960t(), BaseWaiWeiFragment.this.m9959u(), BaseWaiWeiFragment.this.m9958v(), BaseWaiWeiFragment.this.m9957w());
        }
    }

    /* renamed from: b */
    public void m9967b(int i) {
        this.f29122h = i;
    }

    /* renamed from: a */
    public static /* synthetic */ void m9968a(BaseWaiWeiFragment cVar, String str, String str2, int i, String str3, boolean z, int i2, Object obj) {
        if (obj == null) {
            int i3 = (i2 & 4) != 0 ? 1 : i;
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            cVar.mo8097a(str, str2, i3, str3, (i2 & 16) != 0 ? false : z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: floorList");
    }

    /* renamed from: a */
    public void mo8097a(@NotNull String province, @NotNull String city, int i, @NotNull String code, boolean z) {
        Intrinsics.checkParameterIsNotNull(province, "province");
        Intrinsics.checkParameterIsNotNull(city, "city");
        Intrinsics.checkParameterIsNotNull(code, "code");
        this.f30180m = i;
        this.f30181n = code;
        this.f30182o = z;
        this.f30178k = province;
        this.f30179l = city;
        if (z) {
            m11484p();
        }
        HttpHelper2.m11293a().m11266a(province, city, this.f29122h, i, code, new C5604a());
    }

    /* compiled from: BaseWaiWeiFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/BaseWaiWeiFragment$floorList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.c$a */
    /* loaded from: classes2.dex */
    public static final class C5604a extends AbsHttpCallback {
        C5604a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getDataStr("data"), LoufenModel.class);
                if (parseArray.size() != 0) {
                    if (BaseWaiWeiFragment.this.f29122h == 1) {
                        BaseWaiWeiFragment.this.m9962r().m27247b().clear();
                    }
                    BaseBinderAdapter r = BaseWaiWeiFragment.this.m9962r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r.mo27079b((Collection) parseArray);
                    BaseWaiWeiFragment.this.setStatusComplete();
                } else if (BaseWaiWeiFragment.this.f29122h == 1) {
                    BaseWaiWeiFragment.this.m9962r().m27247b().clear();
                    BaseWaiWeiFragment.this.setStatusEmpty();
                } else {
                    BaseWaiWeiFragment cVar = BaseWaiWeiFragment.this;
                    cVar.f29122h--;
                    BaseWaiWeiFragment.this.setStatusComplete();
                }
            } else {
                BaseWaiWeiFragment.this.setStatusComplete();
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            BaseWaiWeiFragment.this.m11483q();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) BaseWaiWeiFragment.this.mo8096c(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) BaseWaiWeiFragment.this.mo8096c(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }
}
