package com.hex.wanshiwu.v2.nidongde.maomi.novel;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeRequest;
import com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMNovelModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMResponse;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p276t.p279c.C2270a;
import us.ljj.vip01.C5413R;

/* compiled from: NovelListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.novel.NovelListFragment */
/* loaded from: classes2.dex */
public final class NovelListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31005fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public final NovelListAdapter f31006ga = new NovelListAdapter(this, R.layout.mm_novel_item);

    /* renamed from: ha */
    public int f31007ha;

    /* renamed from: ia */
    public int f31008ia;

    /* compiled from: NovelListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.novel.NovelListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NovelListFragment m11904a(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt("NOVEL_TYPE_KEY", i);
            NovelListFragment novelListFragment = new NovelListFragment();
            novelListFragment.m38703m(bundle);
            return novelListFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f31008ia = m38812Da().getInt("NOVEL_TYPE_KEY");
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
        return this.f31006ga;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31006ga.m31943r().m31815c(true);
        this.f31006ga.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.t.c.d
            @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
            /* renamed from: a */
            public final void mo10726a() {
                NovelListFragment.m11908a(NovelListFragment.this);
            }
        });
        this.f31006ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.t.c.e
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                NovelListFragment.m11906a(NovelListFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Va */
    public final void m11911Va() {
        if (MMApi.f30970a.m11958a() != null) {
            final int i = this.f31007ha + 1;
            MaoMiNovelHomeRequest maoMiNovelHomeRequest = new MaoMiNovelHomeRequest(this.f31008ia, i);
            CompositeDisposable compositeDisposable = this.f29027ca;
            MMApi a = MMApi.f30970a.m11958a();
            Intrinsics.m3934a(a);
            String b = MaoMi.m13759b(m14637La().m15437a(maoMiNovelHomeRequest));
            Intrinsics.m3926b(b, "encrypt(gson.toJson(request))");
            compositeDisposable.mo5602b(a.m11959b(b).m5687b(C2270a.f8371a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.t.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NovelListFragment.m11907a(NovelListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.t.c.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NovelListFragment.m11905a(NovelListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 2.0f, true);
        }
        this.f31007ha = 0;
        m11911Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.mm_default_bg_color));
    }

    /* renamed from: a */
    public static final void m11908a(NovelListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11911Va();
    }

    /* renamed from: a */
    public static final void m11906a(NovelListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MMNovelModel mMNovelModel = obj instanceof MMNovelModel ? (MMNovelModel) obj : null;
        if (mMNovelModel != null) {
            RouterUtil.m14688a(this$0.m38814Ca(), Uri.parse(mMNovelModel.getUrl()), mMNovelModel.getTitle());
        }
    }

    /* renamed from: a */
    public static final List m11909a(MMResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m11907a(NovelListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f31006ga.m31943r().m31810h();
        Intrinsics.m3926b(it, "it");
        this$0.m11910a(i, it);
    }

    /* renamed from: a */
    public static final void m11905a(NovelListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f31006ga.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f31006ga.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m11910a(int i, List<MMNovelModel> list) {
        if (i == 1) {
            this.f31006ga.m31976b(list);
        } else {
            this.f31006ga.m31986a((Collection) list);
        }
        this.f31007ha = i;
    }
}
