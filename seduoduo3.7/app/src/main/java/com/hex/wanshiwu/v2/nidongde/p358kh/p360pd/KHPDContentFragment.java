package com.hex.wanshiwu.v2.nidongde.p358kh.p360pd;

import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHActor;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHPD;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.collection.KHCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHApiDecrypt;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.FileUtil;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p234g.C1964c;
import p013c.p059c.p060a.p072g.p077c.p227l.p234g.C1965d;
import us.ljj.vip01.C5413R;

/* compiled from: KHPDContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.pd.KHPDContentFragment */
/* loaded from: classes2.dex */
public final class KHPDContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30047fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public final KHPDContentAdapter f30048ga = new KHPDContentAdapter(this, R.layout.kh_label_contentl_item);

    /* renamed from: ha */
    public int f30049ha = 2;
    @NotNull

    /* renamed from: ia */
    public String f30050ia = "";

    /* compiled from: KHPDContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.pd.KHPDContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHPDContentFragment m13161a(int i, @NotNull String navTitle) {
            Intrinsics.m3923c(navTitle, "navTitle");
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", navTitle);
            KHPDContentFragment kHPDContentFragment = new KHPDContentFragment();
            kHPDContentFragment.m38703m(bundle);
            return kHPDContentFragment;
        }
    }

    /* compiled from: KHPDContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.pd.KHPDContentFragment$KHActorType */
    /* loaded from: classes2.dex */
    public static final class KHActorType extends TypeToken<List<? extends KHActor>> {
    }

    /* renamed from: a */
    public static final void m13168a(KHPDContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.kh_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.kh_toolbar));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f30049ha = m38812Da().getInt("key_activity_param_1");
        String string = m38812Da().getString("key_activity_param_2", "");
        Intrinsics.m3926b(string, "requireArguments().getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
        this.f30050ia = string;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 4);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        return this.f30048ga;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30048ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.g.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                KHPDContentFragment.m13167a(KHPDContentFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        super.mo9796Va();
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.g.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHPDContentFragment.m13168a(KHPDContentFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30050ia);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Wa */
    public final Single<List<KHPD>> m13172Wa() {
        Map<String, String> headers = KHUtil.m13048c();
        TreeMap treeMap = new TreeMap();
        if (this.f30049ha == 2) {
            KHCommonRequest a = KHUtil.m13050a(treeMap);
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(a, "buildRequestParams(extraParam)!!");
            KHApi a2 = KHApi.f29992a.m13265a();
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(headers, "headers");
            Single a3 = a2.m13276b(headers, a).m5665a(C1965d.f8032a);
            Intrinsics.m3926b(a3, "KHApi.api!!.fetchPDs(\n                        headers,\n                        params\n                ).map {\n                    it.data\n                }");
            return a3;
        }
        Single<List<KHPD>> a4 = Single.m5658b(new Callable() { // from class: c.c.a.g.c.l.g.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return KHPDContentFragment.m13169a(KHPDContentFragment.this);
            }
        }).m5665a(C1964c.f8031a);
        Intrinsics.m3926b(a4, "fromCallable {\n                    val actors = FileUtil.getFromAssets(requireContext(), \"kh/data/actorList\")\n                    gson.fromJson<List<KHActor>>(KHApiDecrypt.decrypt(actors), KHActorType().type)\n                }.map {\n                    it.map { actor ->\n                        val image = com.hex.wanshiwu.v2.config.AppConst.KHConfig.ACTOR_IMAGE_URL + Uri.parse(actor.actorUrl).path\n                        KHPD(actor.actorId, actor.actorName, image)\n                    }\n                }");
        return a4;
    }

    /* renamed from: Xa */
    public final void m13171Xa() {
        if (KHApi.f29992a.m13265a() != null) {
            this.f29027ca.mo5602b(m13172Wa().m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.g.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHPDContentFragment.m13164a(KHPDContentFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.g.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHPDContentFragment.m13165a(KHPDContentFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: b */
    public final void m13162b(List<KHPD> list) {
        this.f30048ga.m31976b(list);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m13171Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.kh_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.l.g.g
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                KHPDContentFragment.m13166a(KHPDContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    /* renamed from: a */
    public static final void m13166a(KHPDContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13167a(KHPDContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHPD khpd = obj instanceof KHPD ? (KHPD) obj : null;
        if (khpd != null) {
            KHCollectionActivity.Companion companion = KHCollectionActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13258a(Ca, khpd.getChannelId(), khpd.getChannelName(), this$0.f30049ha));
        }
    }

    /* renamed from: a */
    public static final List m13170a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final List m13169a(KHPDContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        return (List) this$0.m14637La().m15431a(KHApiDecrypt.m13085a(FileUtil.m14708a(this$0.m38810Ea(), "kh/data/actorList")), new KHActorType().getType());
    }

    /* renamed from: a */
    public static final void m13164a(KHPDContentFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f30048ga.m31943r().m31810h();
        Intrinsics.m3926b(it, "it");
        this$0.m13162b(it);
    }

    /* renamed from: a */
    public static final void m13165a(KHPDContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f30048ga.m31943r().m31810h();
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public static final List m13163a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            KHActor kHActor = (KHActor) it2.next();
            arrayList.add(new KHPD(kHActor.getActorId(), kHActor.getActorName(), Intrinsics.m3930a(AppConst.KHConfig.f28802d, (Object) Uri.parse(kHActor.getActorUrl()).getPath())));
        }
        return arrayList;
    }
}
