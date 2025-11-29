package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.p298ui.focus_on.adapter.LoufengAdapter;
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

/* compiled from: WannaLadyFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/WannaLadyFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshView", "initView", "view", "Landroid/view/View;", "onClick", "v", "yuepaListLike", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.ad  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class WannaLadyFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C5553a f30025k = new C5553a(null);
    @NotNull

    /* renamed from: j */
    public LoufengAdapter f30026j;

    /* renamed from: l */
    private HashMap f30027l;

    /* renamed from: a */
    public View m10226a(int i) {
        if (this.f30027l == null) {
            this.f30027l = new HashMap();
        }
        View view = (View) this.f30027l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30027l.put(Integer.valueOf(i), findViewById);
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
        m10218s();
    }

    /* renamed from: s */
    public void m10218s() {
        HashMap hashMap = this.f30027l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m10222a(@NotNull LoufengAdapter wVar) {
        Intrinsics.checkParameterIsNotNull(wVar, "<set-?>");
        this.f30026j = wVar;
    }

    @NotNull
    /* renamed from: r */
    public final LoufengAdapter m10219r() {
        LoufengAdapter wVar = this.f30026j;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return wVar;
    }

    /* compiled from: WannaLadyFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/WannaLadyFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/WannaLadyFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ad$a */
    /* loaded from: classes2.dex */
    public static final class C5553a {
        private C5553a() {
        }

        public /* synthetic */ C5553a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WannaLadyFragment m10214a() {
            Bundle bundle = new Bundle();
            WannaLadyFragment adVar = new WannaLadyFragment();
            adVar.setArguments(bundle);
            return adVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m10216u();
        m10217t();
        setStatusLoading((XRefreshLayout) m10226a(C5205R.C5207id.refresh_layout));
        m10215v();
    }

    /* renamed from: t */
    private final void m10217t() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30026j = new LoufengAdapter(activity);
        RecyclerView recycler_view = (RecyclerView) m10226a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        LoufengAdapter wVar = this.f30026j;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(wVar);
        RecyclerView recycler_view2 = (RecyclerView) m10226a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(17.0f));
        fVar.m6065b(true);
        fVar.m6066a(true);
        ((RecyclerView) m10226a(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
        LoufengAdapter wVar2 = this.f30026j;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        wVar2.setOnItemClickListener(new C5554b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WannaLadyFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ad$b */
    /* loaded from: classes2.dex */
    public static final class C5554b implements BaseAdapter.AbstractC5107a {
        C5554b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                LouFengDetailActivity2.C5527a aVar = LouFengDetailActivity2.f29968a;
                Activity activity = WannaLadyFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                LoufenModel loufenModel = WannaLadyFragment.this.m10219r().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(loufenModel, "adapter.data[position]");
                String code = loufenModel.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "adapter.data[position].code");
                aVar.m10290a(activity, code);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WannaLadyFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ad$c */
    /* loaded from: classes2.dex */
    public static final class C5555c implements AbstractC6691b {
        C5555c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WannaLadyFragment.this.f29122h++;
            WannaLadyFragment.this.m10215v();
        }
    }

    /* renamed from: u */
    private final void m10216u() {
        ((XRefreshLayout) m10226a(C5205R.C5207id.refresh_layout)).mo5851b(new C5555c());
        ((XRefreshLayout) m10226a(C5205R.C5207id.refresh_layout)).mo5849b(new C5556d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WannaLadyFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ad$d */
    /* loaded from: classes2.dex */
    public static final class C5556d implements OnRefreshListener {
        C5556d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WannaLadyFragment.this.f29122h = 1;
            WannaLadyFragment.this.m10215v();
        }
    }

    /* compiled from: WannaLadyFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/WannaLadyFragment$yuepaListLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.ad$e */
    /* loaded from: classes2.dex */
    public static final class C5557e extends AbsHttpCallback {
        C5557e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            WannaLadyFragment.this.setStatusComplete();
            ((XRefreshLayout) WannaLadyFragment.this.m10226a(C5205R.C5207id.refresh_layout)).mo5826q();
            ((XRefreshLayout) WannaLadyFragment.this.m10226a(C5205R.C5207id.refresh_layout)).mo5828p();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LoufenModel.class);
                if (WannaLadyFragment.this.f29122h == 1) {
                    if (b.size() > 0) {
                        WannaLadyFragment.this.m10219r().replaceAll(b);
                    } else {
                        WannaLadyFragment.this.m10219r().clear();
                    }
                } else if (b.size() > 0) {
                    WannaLadyFragment.this.m10219r().addAll(b);
                } else {
                    WannaLadyFragment adVar = WannaLadyFragment.this;
                    adVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m10215v() {
        HttpHelper2.m11293a().m11149x(this.f29122h, new C5557e());
    }
}
