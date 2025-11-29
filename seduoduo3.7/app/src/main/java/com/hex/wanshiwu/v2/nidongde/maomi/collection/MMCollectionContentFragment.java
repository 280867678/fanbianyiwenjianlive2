package com.hex.wanshiwu.v2.nidongde.maomi.collection;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.request.MaoMiHomeRequest;
import com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionContentModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMResponse;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideo;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideoCollectionItem;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p276t.p277a.C2259d;
import us.ljj.vip01.C5413R;

/* compiled from: MMCollectionContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionContentFragment */
/* loaded from: classes2.dex */
public final class MMCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30981fa = new Companion(null);

    /* renamed from: ga */
    public CollectionContentAdapter f30982ga;

    /* renamed from: ha */
    public String f30983ha;

    /* renamed from: ia */
    public int f30984ia;
    @NotNull

    /* renamed from: ja */
    public String f30985ja = "";

    /* compiled from: MMCollectionContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MMCollectionContentFragment m11942a(@NotNull String collectionId, @NotNull String title) {
            Intrinsics.m3923c(collectionId, "collectionId");
            Intrinsics.m3923c(title, "title");
            MMCollectionContentFragment mMCollectionContentFragment = new MMCollectionContentFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_mm_collection_id", collectionId);
            bundle.putString(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE, title);
            mMCollectionContentFragment.m38703m(bundle);
            return mMCollectionContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m11946a(MMCollectionContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_mm_collection_id");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_MM_COLLECTION_ID)!!");
        this.f30983ha = string;
        String string2 = m38812Da().getString(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE);
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(KEY_TOOLBAR_TITLE)!!");
        this.f30985ja = string2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 4 : 3);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        CollectionContentAdapter collectionContentAdapter = this.f30982ga;
        if (collectionContentAdapter != null) {
            return collectionContentAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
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
        this.f30982ga = new CollectionContentAdapter(this, R.layout.mm_index_item);
        CollectionContentAdapter collectionContentAdapter = this.f30982ga;
        if (collectionContentAdapter != null) {
            collectionContentAdapter.m31943r().m31815c(true);
            CollectionContentAdapter collectionContentAdapter2 = this.f30982ga;
            if (collectionContentAdapter2 != null) {
                collectionContentAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.t.a.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MMCollectionContentFragment.m11948a(MMCollectionContentFragment.this);
                    }
                });
                CollectionContentAdapter collectionContentAdapter3 = this.f30982ga;
                if (collectionContentAdapter3 != null) {
                    collectionContentAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.t.a.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MMCollectionContentFragment.m11945a(MMCollectionContentFragment.this, baseQuickAdapter, view, i);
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
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.app_bar)).setBackgroundColor(m38807G().getColor(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30985ja);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.black));
        View R4 = m38794R();
        ((ImageView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_back))).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.black)));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.t.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MMCollectionContentFragment.m11946a(MMCollectionContentFragment.this, view2);
            }
        });
    }

    /* renamed from: Wa */
    public final void m11950Wa() {
        if (MMApi.f30970a.m11958a() != null) {
            final int i = this.f30984ia + 1;
            String str = this.f30983ha;
            if (str != null) {
                MaoMiHomeRequest maoMiHomeRequest = new MaoMiHomeRequest(str, i);
                CompositeDisposable compositeDisposable = this.f29027ca;
                MMApi a = MMApi.f30970a.m11958a();
                Intrinsics.m3934a(a);
                String b = MaoMi.m13759b(m14637La().m15437a(maoMiHomeRequest));
                Intrinsics.m3926b(b, "encrypt(gson.toJson(request))");
                compositeDisposable.mo5602b(a.m11961a(b).m5687b(C2259d.f8359a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.t.a.f
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        MMCollectionContentFragment.m11947a(MMCollectionContentFragment.this, i, (List) obj);
                    }
                }, new Consumer() { // from class: c.c.a.g.c.t.a.h
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        MMCollectionContentFragment.m11944a(MMCollectionContentFragment.this, (Throwable) obj);
                    }
                }));
                return;
            }
            Intrinsics.m3918f("collectionId");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 2.0f, true);
        }
        this.f30984ia = 0;
        m11950Wa();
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
    public static final void m11948a(MMCollectionContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11950Wa();
    }

    /* renamed from: a */
    public static final void m11945a(MMCollectionContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MMVideo mMVideo = obj instanceof MMVideo ? (MMVideo) obj : null;
        if (mMVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mMVideo.getId()), mMVideo.getName(), mMVideo.getImage(), "", Platform.MaoMiShiPin.f31562va, ""), false, new Report.VideoTrackingModel(Platform.MaoMiShiPin.f31561ua, mMVideo.getName(), mMVideo.getImage(), String.valueOf(mMVideo.getId()), "", this$0.f30985ja));
        }
    }

    /* renamed from: a */
    public static final List m11943a(MMResponse it) {
        Intrinsics.m3923c(it, "it");
        List<MMVideoCollectionItem> videos = ((MMCollectionContentModel) it.getData()).getVideos();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(videos, 10));
        for (MMVideoCollectionItem mMVideoCollectionItem : videos) {
            arrayList.add(new MMVideo(mMVideoCollectionItem.getId(), mMVideoCollectionItem.getVideo_id(), mMVideoCollectionItem.getImage(), mMVideoCollectionItem.getVideo_name(), mMVideoCollectionItem.getRate(), ""));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11947a(MMCollectionContentFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        CollectionContentAdapter collectionContentAdapter = this$0.f30982ga;
        if (collectionContentAdapter != null) {
            collectionContentAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11949a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11944a(MMCollectionContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        CollectionContentAdapter collectionContentAdapter = this$0.f30982ga;
        if (collectionContentAdapter != null) {
            collectionContentAdapter.m31943r().m31810h();
            CollectionContentAdapter collectionContentAdapter2 = this$0.f30982ga;
            if (collectionContentAdapter2 != null) {
                BaseLoadMoreModule.m31824a(collectionContentAdapter2.m31943r(), false, 1, null);
                Log.e("MMCollectionCF", "", th);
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
    public final void m11949a(int i, List<MMVideo> list) {
        if (i == 1) {
            CollectionContentAdapter collectionContentAdapter = this.f30982ga;
            if (collectionContentAdapter != null) {
                collectionContentAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            CollectionContentAdapter collectionContentAdapter2 = this.f30982ga;
            if (collectionContentAdapter2 != null) {
                collectionContentAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f30984ia = i;
    }
}
