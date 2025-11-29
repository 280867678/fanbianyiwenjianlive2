package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.video_list;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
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
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p147d.C1436a;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p147d.C1440e;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p147d.C1442g;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoAVVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.video_list.XiongMaoAVVideosFragment */
/* loaded from: classes2.dex */
public final class XiongMaoAVVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31915fa = new Companion(null);

    /* renamed from: ga */
    public int f31916ga;
    @NotNull

    /* renamed from: ha */
    public String f31917ha = "";

    /* renamed from: ia */
    public XiongMaoAVVideosAdapter f31918ia;

    /* compiled from: XiongMaoAVVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.video_list.XiongMaoAVVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoAVVideosFragment m9894a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            XiongMaoAVVideosFragment xiongMaoAVVideosFragment = new XiongMaoAVVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            xiongMaoAVVideosFragment.m38703m(bundle);
            return xiongMaoAVVideosFragment;
        }
    }

    /* renamed from: b */
    public static final List m9896b(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f31917ha = string;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 3 : 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this.f31918ia;
        if (xiongMaoAVVideosAdapter != null) {
            return xiongMaoAVVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31918ia = new XiongMaoAVVideosAdapter(this, R.layout.you_shou_video_item);
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this.f31918ia;
        if (xiongMaoAVVideosAdapter != null) {
            xiongMaoAVVideosAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.N.a.d.b
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    XiongMaoAVVideosFragment.m9901a(XiongMaoAVVideosFragment.this);
                }
            });
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter2 = this.f31918ia;
            if (xiongMaoAVVideosAdapter2 != null) {
                xiongMaoAVVideosAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.a.d.d
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        XiongMaoAVVideosFragment.m9899a(XiongMaoAVVideosFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m9904Va() {
        if (XiongMaoApi.f31878a.m9980a() != null) {
            final int i = this.f31916ga + 1;
            this.f29027ca.mo5602b(m9895d(i).m5665a(C1440e.f7451a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.a.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVVideosFragment.m9900a(XiongMaoAVVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.a.d.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVVideosFragment.m9898a(XiongMaoAVVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: d */
    public final Single<List<XiongMaoVideo>> m9895d(int i) {
        if (this.f31917ha.length() == 0) {
            XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a);
            Single a2 = a.m9981d(i).m5665a(C1442g.f7454a);
            Intrinsics.m3926b(a2, "{\n            //排行榜\n            XiongMaoApi.api!!.fetchRankVideos(page).map {\n                it.data\n            }\n        }");
            return a2;
        }
        XiongMaoApi a3 = XiongMaoApi.f31878a.m9980a();
        Intrinsics.m3934a(a3);
        Single a4 = a3.m9985a("", this.f31917ha, i).m5665a(C1436a.f7447a);
        Intrinsics.m3926b(a4, "{\n            XiongMaoApi.api!!.fetchTargetClassVideos(\"\", path, page).map {\n                it.data\n            }\n        }");
        return a4;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31916ga = 0;
        m9904Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m9901a(XiongMaoAVVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9904Va();
    }

    /* renamed from: a */
    public static final void m9899a(XiongMaoAVVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
        if (xiongMaoVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiongMaoVideo.getId()), xiongMaoVideo.getTitle(), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()), xiongMaoVideo.getUrl(), Platform.XiongMao.f31562va, String.valueOf(xiongMaoVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final List m9902a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m9900a(XiongMaoAVVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this$0.f31918ia;
        if (xiongMaoAVVideosAdapter != null) {
            xiongMaoAVVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9903a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9898a(XiongMaoAVVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this$0.f31918ia;
        if (xiongMaoAVVideosAdapter != null) {
            xiongMaoAVVideosAdapter.m31943r().m31810h();
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter2 = this$0.f31918ia;
            if (xiongMaoAVVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiongMaoAVVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9903a(int i, List<XiongMaoVideo> list) {
        if (list.isEmpty()) {
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this.f31918ia;
            if (xiongMaoAVVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(xiongMaoAVVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter2 = this.f31918ia;
            if (xiongMaoAVVideosAdapter2 != null) {
                xiongMaoAVVideosAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter3 = this.f31918ia;
            if (xiongMaoAVVideosAdapter3 != null) {
                xiongMaoAVVideosAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31916ga = i;
    }

    /* renamed from: a */
    public static final List m9897a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
