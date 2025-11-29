package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.FloorFeelModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.YuePaoTiYanAdapter;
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

/* compiled from: YuePaoTiYanFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/YuePaoTiYanFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;)V", "floorFeelList", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.af  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class YuePaoTiYanFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5590a f30153j = new C5590a(null);
    @Nullable

    /* renamed from: k */
    private YuePaoTiYanAdapter f30154k;

    /* renamed from: l */
    private HashMap f30155l;

    /* renamed from: a */
    public View m10022a(int i) {
        if (this.f30155l == null) {
            this.f30155l = new HashMap();
        }
        View view = (View) this.f30155l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30155l.put(Integer.valueOf(i), findViewById);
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
        m10015u();
    }

    /* renamed from: u */
    public void m10015u() {
        HashMap hashMap = this.f30155l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m10021a(@Nullable YuePaoTiYanAdapter afVar) {
        this.f30154k = afVar;
    }

    @Nullable
    /* renamed from: r */
    public final YuePaoTiYanAdapter m10018r() {
        return this.f30154k;
    }

    /* compiled from: YuePaoTiYanFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/YuePaoTiYanFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/YuePaoTiYanFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.af$a */
    /* loaded from: classes2.dex */
    public static final class C5590a {
        private C5590a() {
        }

        public /* synthetic */ C5590a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YuePaoTiYanFragment m10013a() {
            Bundle bundle = new Bundle();
            YuePaoTiYanFragment afVar = new YuePaoTiYanFragment();
            afVar.setArguments(bundle);
            return afVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((XRefreshLayout) m10022a(C5205R.C5207id.refresh_layout));
        m10014v();
        m10017s();
        m10016t();
    }

    /* renamed from: s */
    public void m10017s() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30154k = new YuePaoTiYanAdapter(activity, false, 2, null);
        RecyclerView recycler_view = (RecyclerView) m10022a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.f30154k);
        RecyclerView recycler_view2 = (RecyclerView) m10022a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.f28719c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.af$c */
    /* loaded from: classes2.dex */
    public static final class C5592c implements AbstractC6691b {
        C5592c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            YuePaoTiYanFragment.this.f29122h++;
            YuePaoTiYanFragment.this.m10016t();
        }
    }

    /* renamed from: v */
    private final void m10014v() {
        ((XRefreshLayout) m10022a(C5205R.C5207id.refresh_layout)).mo5851b(new C5592c());
        ((XRefreshLayout) m10022a(C5205R.C5207id.refresh_layout)).mo5849b(new C5593d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.af$d */
    /* loaded from: classes2.dex */
    public static final class C5593d implements OnRefreshListener {
        C5593d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            YuePaoTiYanFragment.this.f29122h = 1;
            YuePaoTiYanFragment.this.m10016t();
        }
    }

    /* compiled from: YuePaoTiYanFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/YuePaoTiYanFragment$floorFeelList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.af$b */
    /* loaded from: classes2.dex */
    public static final class C5591b extends AbsHttpCallback {
        C5591b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            YuePaoTiYanAdapter r;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), FloorFeelModel.class);
                if (b.size() != 0) {
                    if (YuePaoTiYanFragment.this.f29122h == 1 && (r = YuePaoTiYanFragment.this.m10018r()) != null) {
                        r.clear();
                    }
                    YuePaoTiYanAdapter r2 = YuePaoTiYanFragment.this.m10018r();
                    if (r2 != null) {
                        r2.addAll(b);
                    }
                    YuePaoTiYanFragment.this.setStatusComplete();
                } else if (YuePaoTiYanFragment.this.f29122h == 1) {
                    YuePaoTiYanAdapter r3 = YuePaoTiYanFragment.this.m10018r();
                    if (r3 != null) {
                        r3.clear();
                    }
                    YuePaoTiYanFragment.this.setStatusEmpty();
                } else {
                    YuePaoTiYanFragment afVar = YuePaoTiYanFragment.this;
                    afVar.f29122h--;
                    YuePaoTiYanFragment.this.setStatusComplete();
                }
            } else {
                YuePaoTiYanFragment.this.setStatusComplete();
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            XRefreshLayout xRefreshLayout = (XRefreshLayout) YuePaoTiYanFragment.this.m10022a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) YuePaoTiYanFragment.this.m10022a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    /* renamed from: t */
    public final void m10016t() {
        HttpHelper2.m11293a().m11190j(this.f29122h, "", new C5591b());
    }
}
