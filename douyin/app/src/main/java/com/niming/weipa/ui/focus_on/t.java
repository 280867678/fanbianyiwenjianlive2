package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.FloorSearchData;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.ui.focus_on.adapter.w;
import com.niming.weipa.widget.TipView;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengFragment2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020\u001eH\u0016J\u0016\u0010$\u001a\u00020%2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0002J\u0012\u0010+\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020%H\u0002J\"\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e2\b\u0010\u000f\u001a\u0004\u0018\u000102H\u0016J\u0012\u00103\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010-H\u0016J\b\u00105\u001a\u00020%H\u0002J\b\u00106\u001a\u00020%H\u0002J\u0010\u00107\u001a\u00020%2\u0006\u0010\t\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00069"}, d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "data", "Lcom/niming/weipa/model/FloorSearchData;", "getData", "()Lcom/niming/weipa/model/FloorSearchData;", "setData", "(Lcom/niming/weipa/model/FloorSearchData;)V", "isGodLady", "", "()Z", "setGodLady", "(Z)V", "searchTypeJson", "getSearchTypeJson", "setSearchTypeJson", "type", "", "getType", "()I", "setType", "(I)V", "getViewRes", "initBanner", "", "", "Lcom/niming/weipa/model/Ad2;", "initListener", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onClick", "v", "showCheckVipAlterDialog", "yuepaCity", "yuepaShopList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class t extends com.niming.weipa.base.a {
    public static final a I0 = new a(null);
    @Nullable
    private FloorSearchData B0;
    @NotNull
    public w D0;
    private boolean F0;
    private HashMap H0;
    @NotNull
    private String C0 = "";
    @NotNull
    private String E0 = "";
    private int G0 = 1;

    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ t a(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return aVar.a(z);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final t a(boolean z) {
            Bundle bundle = new Bundle();
            t tVar = new t();
            bundle.putBoolean("isGodLady", z);
            tVar.setArguments(bundle);
            return tVar;
        }
    }

    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class b implements OnPageChangeListener {
        final /* synthetic */ Ref.ObjectRef p0;
        final /* synthetic */ List q0;

        b(Ref.ObjectRef objectRef, List list) {
            this.p0 = objectRef;
            this.q0 = list;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvTitle = (TextView) t.this.a(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) this.q0.get(i)).getTitle());
        }
    }

    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class c implements OnBannerListener<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8655b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f8656c;

        c(Ref.ObjectRef objectRef, List list) {
            this.f8655b = objectRef;
            this.f8656c = list;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Context context = t.this.getContext();
            if (context != null) {
                String link = ((Ad2) this.f8656c.get(i)).getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data[position].link");
                com.niming.weipa.utils.b.a((Activity) context, link, false, false, ((Ad2) this.f8656c.get(i)).getPosition(), 8, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChooseLouFenAddressActivity.a aVar = ChooseLouFenAddressActivity.x0;
            Activity activity = ((com.niming.framework.base.a) t.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            ChooseLouFenAddressActivity.a.a(aVar, activity, t.this.x(), false, false, 12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class e implements a.b {
        e() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                LouFengDetailActivity2.a aVar = LouFengDetailActivity2.y0;
                Activity activity = ((com.niming.framework.base.a) t.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                LoufenModel loufenModel = t.this.u().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(loufenModel, "adapter.data[position]");
                String code = loufenModel.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "adapter.data[position].code");
                aVar.a(activity, code);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) t.this).w0 = 1;
            t tVar = t.this;
            tVar.d(tVar.v());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.scwang.smartrefresh.layout.c.b {
        g() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) t.this).w0++;
            t tVar = t.this;
            tVar.d(tVar.v());
        }
    }

    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class h implements AlterDialogFragment.b {
        h() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            FeedbackReplyActivity.a(((com.niming.framework.base.a) t.this).q0);
        }
    }

    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                t tVar = t.this;
                String data = result.getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "result.data");
                tVar.c(data);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            t.this.setStatusComplete();
            ((XRefreshLayout) t.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) t.this.a(R.id.refreshLayout)).g();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List<Ad2> ad;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FloorSearchData floorSearchData = (FloorSearchData) com.niming.framework.b.g.b(result.getData(), FloorSearchData.class);
                if (((com.niming.weipa.base.a) t.this).w0 == 1) {
                    t.this.a(floorSearchData);
                    if (!(floorSearchData == null || (ad = floorSearchData.getAd()) == null)) {
                        t.this.c(ad);
                    }
                    w u = t.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(floorSearchData, "floorSearchData");
                    u.replaceAll(floorSearchData.getShop());
                    floorSearchData.getShop().size();
                    return;
                }
                Intrinsics.checkExpressionValueIsNotNull(floorSearchData, "floorSearchData");
                if (floorSearchData.getShop().size() > 0) {
                    t.this.u().addAll(floorSearchData.getShop());
                    return;
                }
                t tVar = t.this;
                ((com.niming.weipa.base.a) tVar).w0--;
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    private final void A() {
        ((TipView) a(R.id.tvAddress)).setOnClickListener(new d());
    }

    private final void B() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.D0 = new w(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        w wVar = this.D0;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(wVar);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.q0));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(17.0f));
        fVar.d(true);
        fVar.b(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        w wVar2 = this.D0;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        wVar2.setOnItemClickListener(new e());
    }

    private final void C() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new f());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new g());
    }

    private final void D() {
        d("");
        F();
    }

    private final void E() {
        AlterDialogFragment.z0.a("通过官方认证后可发布约啪信息，快去联系客服认证吧", "立即认证", "取消").b(new h()).show(getChildFragmentManager(), "AlterDialogFragment");
    }

    private final void F() {
        com.niming.weipa.e.c.b().D(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        if (TextUtils.isEmpty(str)) {
            ((TipView) a(R.id.tvAddress)).setTip("全国");
        } else {
            ((TipView) a(R.id.tvAddress)).setTip(str);
        }
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        UserInfo2 userInfo2 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        b2.a(channel, userInfo22.getIs_vip(), this.G0, str, this.w0, new j());
    }

    public View a(int i2) {
        if (this.H0 == null) {
            this.H0 = new HashMap();
        }
        View view = (View) this.H0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.H0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.C0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_lou_feng_2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        String str;
        String str2;
        super.onActivityResult(i2, i3, intent);
        if (i2 == ChooseLouFenAddressActivity.x0.a() && i3 == ChooseLouFenAddressActivity.x0.b()) {
            if (intent == null || (str = intent.getStringExtra("province")) == null) {
                str = "";
            }
            if (intent == null || (str2 = intent.getStringExtra("city")) == null) {
                str2 = "";
            }
            this.E0 = str2;
            LogUtils.b("province = " + str + "  city = " + str2);
            if (Intrinsics.areEqual(str, "全部")) {
                this.E0 = "";
            }
            this.w0 = 1;
            d(this.E0);
        }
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
        HashMap hashMap = this.H0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final w u() {
        w wVar = this.D0;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return wVar;
    }

    @NotNull
    public final String v() {
        return this.E0;
    }

    @Nullable
    public final FloorSearchData w() {
        return this.B0;
    }

    @NotNull
    public final String x() {
        return this.C0;
    }

    public final int y() {
        return this.G0;
    }

    public final boolean z() {
        return this.F0;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.E0 = str;
    }

    public final void c(boolean z) {
        this.F0 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    public final void c(List<? extends Ad2> list) {
        ArrayList a2 = com.niming.weipa.utils.j.a(new String[0]);
        for (Ad2 ad2 : list) {
            a2.add(ad2.getCover());
        }
        if (a2.size() == 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) a(R.id.bannerContainer);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) a(R.id.bannerContainer);
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        Banner banner = (Banner) a(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
        banner.setVisibility(0);
        TextView tvTitle = (TextView) a(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        tvTitle.setText(((Ad2) list.get(0)).getTitle());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new com.niming.weipa.ui.focus_on.adapter.c(a2, 0.0f, 2, null);
        Banner banner2 = (Banner) a(R.id.banner);
        if (banner2 != null) {
            Context context = getContext();
            if (context != null) {
                banner2.addBannerLifecycleObserver((FragmentActivity) context);
                banner2.setIndicator(new CircleIndicator(getContext()));
                banner2.setAdapter((com.niming.weipa.ui.focus_on.adapter.c) objectRef.element);
                banner2.addOnPageChangeListener(new b(objectRef, list));
                TextView tvTitle2 = (TextView) a(R.id.tvTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvTitle2, "tvTitle");
                tvTitle2.setText(((Ad2) list.get(0)).getTitle());
                banner2.setOnBannerListener(new c(objectRef, list));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    public final void b(int i2) {
        this.G0 = i2;
    }

    public final void a(@Nullable FloorSearchData floorSearchData) {
        this.B0 = floorSearchData;
    }

    public final void a(@NotNull w wVar) {
        Intrinsics.checkParameterIsNotNull(wVar, "<set-?>");
        this.D0 = wVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("isGodLady")) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        this.F0 = valueOf.booleanValue();
        this.G0 = this.F0 ? 2 : 1;
        ((TipView) a(R.id.tvAddress)).setTip("全国");
        C();
        B();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        A();
        D();
    }
}
