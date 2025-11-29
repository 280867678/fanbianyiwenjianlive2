package com.hex.wanshiwu.v2.nidongde.zhibo.actor;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.ZhiBoApi;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBActorModel;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategoryContentResponse;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeContent;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBReMenData;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBReMenResponse;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p173T.p174a.C1609a;
import p013c.p059c.p060a.p072g.p077c.p173T.p174a.C1613e;
import p013c.p059c.p060a.p072g.p077c.p173T.p174a.C1614f;
import us.ljj.vip01.C5413R;

/* compiled from: ZBActorsFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.actor.ZBActorsFragment */
/* loaded from: classes2.dex */
public final class ZBActorsFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32155fa = new Companion(null);

    /* renamed from: ga */
    public ZBActorsAdapter f32156ga;

    /* renamed from: ha */
    public int f32157ha;
    @NotNull

    /* renamed from: ia */
    public String f32158ia = "";
    @NotNull

    /* renamed from: ja */
    public String f32159ja = "";

    /* compiled from: ZBActorsFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.actor.ZBActorsFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZBActorsFragment m9298a(@NotNull String requestUrl, @NotNull String navTitle, int i) {
            Intrinsics.m3923c(requestUrl, "requestUrl");
            Intrinsics.m3923c(navTitle, "navTitle");
            ZBActorsFragment zBActorsFragment = new ZBActorsFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", requestUrl);
            bundle.putString("key_activity_param_3", navTitle);
            zBActorsFragment.m38703m(bundle);
            return zBActorsFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            this.f32157ha = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_3");
            Intrinsics.m3934a((Object) string);
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_3)!!");
            this.f32158ia = string;
            String string2 = j.getString("key_activity_param_2");
            Intrinsics.m3934a((Object) string2);
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2)!!");
            this.f32159ja = string2;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 4 : 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        ZBActorsAdapter zBActorsAdapter = this.f32156ga;
        if (zBActorsAdapter != null) {
            return zBActorsAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14510a(8), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f32156ga = new ZBActorsAdapter(this, R.layout.zb_actor_item);
        ZBActorsAdapter zBActorsAdapter = this.f32156ga;
        if (zBActorsAdapter != null) {
            zBActorsAdapter.m31943r().m31815c(false);
            ZBActorsAdapter zBActorsAdapter2 = this.f32156ga;
            if (zBActorsAdapter2 != null) {
                zBActorsAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.T.a.b
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        ZBActorsFragment.m9305a(ZBActorsFragment.this, baseQuickAdapter, view, i);
                    }
                });
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final Single<List<ZBActorModel>> m9307Va() {
        if (this.f32157ha == 1) {
            ZhiBoApi a = ZhiBoApi.f32160a.m9294a();
            Intrinsics.m3934a(a);
            Single<List<ZBActorModel>> a2 = a.m9295c(this.f32159ja).m5665a(C1609a.f7639a).m5665a(C1614f.f7644a);
            Intrinsics.m3926b(a2, "{\n                ZhiBoApi.api!!.fetchFirstJuHeCategoryContent(requestUrl)\n                        .map { it.zhubo }\n                        .map {\n                            it.map {\n                                ZBActorModel(it.address, it.img, it.title)\n                            }\n                        }\n            }");
            return a2;
        }
        String FIRST_TAB_API = AppConst.ZhiBoConfig.f29005a;
        Intrinsics.m3926b(FIRST_TAB_API, "FIRST_TAB_API");
        ZhiBoApi a3 = ZhiBoApi.f32160a.m9294a();
        Intrinsics.m3934a(a3);
        Single a4 = a3.m9297a(FIRST_TAB_API).m5665a(C1613e.f7643a);
        Intrinsics.m3926b(a4, "{\n                url = com.hex.wanshiwu.v2.config.AppConst.ZhiBoConfig.FIRST_TAB_API\n                ZhiBoApi.api!!.fetchReMen(url)\n                        .map {\n                            it.data.info.get(0).list.map {\n                                ZBActorModel(it.pull, it.avatar, it.user_nicename)\n                            }\n                        }\n            }");
        return a4;
    }

    /* renamed from: Wa */
    public final void m9306Wa() {
        if (ZhiBoApi.f32160a.m9294a() != null) {
            this.f29027ca.mo5602b(m9307Va().m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.T.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZBActorsFragment.m9303a(ZBActorsFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.T.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZBActorsFragment.m9304a(ZBActorsFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        if (this.f32157ha == 0) {
            recyclerView.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
        } else {
            recyclerView.setBackgroundColor(m38807G().getColor(R.color.white));
        }
    }

    /* renamed from: b */
    public final void m9299b(List<ZBActorModel> list) {
        if (list.isEmpty()) {
            ZBActorsAdapter zBActorsAdapter = this.f32156ga;
            if (zBActorsAdapter != null) {
                BaseLoadMoreModule.m31824a(zBActorsAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            ZBActorsAdapter zBActorsAdapter2 = this.f32156ga;
            if (zBActorsAdapter2 != null) {
                zBActorsAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m9306Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
        if (this.f32157ha == 0) {
            refreshLayout.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
        } else {
            refreshLayout.setBackgroundColor(m38807G().getColor(R.color.white));
        }
    }

    /* renamed from: a */
    public static final void m9305a(ZBActorsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ZBActorModel zBActorModel = obj instanceof ZBActorModel ? (ZBActorModel) obj : null;
        if (zBActorModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(zBActorModel.getAddress(), zBActorModel.getTitle(), zBActorModel.getImg(), zBActorModel.getAddress(), Platform.ZhiBo.f31562va, ""), false, new Report.VideoTrackingModel(Platform.ZhiBo.f31561ua, zBActorModel.getTitle(), zBActorModel.getImg(), zBActorModel.getAddress(), zBActorModel.getAddress(), "直播"));
        }
    }

    /* renamed from: a */
    public static final List m9302a(ZBFirstJuHeCategoryContentResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getZhubo();
    }

    /* renamed from: a */
    public static final List m9301a(ZBReMenResponse it) {
        Intrinsics.m3923c(it, "it");
        List<ZBReMenData> list = it.getData().getInfo().get(0).getList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (ZBReMenData zBReMenData : list) {
            arrayList.add(new ZBActorModel(zBReMenData.getPull(), zBReMenData.getAvatar(), zBReMenData.getUser_nicename()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m9303a(ZBActorsFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZBActorsAdapter zBActorsAdapter = this$0.f32156ga;
        if (zBActorsAdapter != null) {
            zBActorsAdapter.m31943r().m31810h();
            ZBActorsAdapter zBActorsAdapter2 = this$0.f32156ga;
            if (zBActorsAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zBActorsAdapter2.m31943r(), false, 1, null);
                Intrinsics.m3926b(it, "it");
                this$0.m9299b(it);
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9304a(ZBActorsFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZBActorsAdapter zBActorsAdapter = this$0.f32156ga;
        if (zBActorsAdapter != null) {
            zBActorsAdapter.m31943r().m31810h();
            ZBActorsAdapter zBActorsAdapter2 = this$0.f32156ga;
            if (zBActorsAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zBActorsAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final List m9300a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ZBFirstJuHeContent zBFirstJuHeContent = (ZBFirstJuHeContent) it2.next();
            arrayList.add(new ZBActorModel(zBFirstJuHeContent.getAddress(), zBFirstJuHeContent.getImg(), zBFirstJuHeContent.getTitle()));
        }
        return arrayList;
    }
}
