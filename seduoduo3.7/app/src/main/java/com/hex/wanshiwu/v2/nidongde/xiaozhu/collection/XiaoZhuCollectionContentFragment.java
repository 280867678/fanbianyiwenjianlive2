package com.hex.wanshiwu.v2.nidongde.xiaozhu.collection;

import android.content.res.ColorStateList;
import android.os.Bundle;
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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p137M.p139b.C1397f;
import us.ljj.vip01.C5413R;

/* compiled from: XiaoZhuCollectionContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionContentFragment */
/* loaded from: classes2.dex */
public final class XiaoZhuCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31860fa = new Companion(null);

    /* renamed from: ga */
    public XiaoZhuCollectionContentListAdapter f31861ga;

    /* renamed from: ha */
    public int f31862ha;

    /* renamed from: ia */
    public int f31863ia;
    @NotNull

    /* renamed from: ja */
    public String f31864ja = "";

    /* compiled from: XiaoZhuCollectionContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiaoZhuCollectionContentFragment m10032a(@NotNull String collectionId, @NotNull String title) {
            Intrinsics.m3923c(collectionId, "collectionId");
            Intrinsics.m3923c(title, "title");
            XiaoZhuCollectionContentFragment xiaoZhuCollectionContentFragment = new XiaoZhuCollectionContentFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", collectionId);
            bundle.putString(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE, title);
            xiaoZhuCollectionContentFragment.m38703m(bundle);
            return xiaoZhuCollectionContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m10035a(XiaoZhuCollectionContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f31862ha = Integer.parseInt(string);
        String string2 = m38812Da().getString(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE);
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(KEY_TOOLBAR_TITLE)!!");
        this.f31864ja = string2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter = this.f31861ga;
        if (xiaoZhuCollectionContentListAdapter != null) {
            return xiaoZhuCollectionContentListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31861ga = new XiaoZhuCollectionContentListAdapter(this, R.layout.xz_collection_cotent_item);
        XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter = this.f31861ga;
        if (xiaoZhuCollectionContentListAdapter != null) {
            xiaoZhuCollectionContentListAdapter.m31943r().m31815c(true);
            XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter2 = this.f31861ga;
            if (xiaoZhuCollectionContentListAdapter2 != null) {
                xiaoZhuCollectionContentListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.M.b.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiaoZhuCollectionContentFragment.m10037a(XiaoZhuCollectionContentFragment.this);
                    }
                });
                XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter3 = this.f31861ga;
                if (xiaoZhuCollectionContentListAdapter3 != null) {
                    xiaoZhuCollectionContentListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.M.b.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiaoZhuCollectionContentFragment.m10034a(XiaoZhuCollectionContentFragment.this, baseQuickAdapter, view, i);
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
        (R == null ? null : R.findViewById(C5413R.C5417id.app_bar)).setBackgroundColor(m38807G().getColor(R.color.xz_toolbar));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f31864ja);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R4 = m38794R();
        ((ImageView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_back))).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.M.b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiaoZhuCollectionContentFragment.m10035a(XiaoZhuCollectionContentFragment.this, view2);
            }
        });
    }

    /* renamed from: Wa */
    public final void m10040Wa() {
        if (XiaoZhuApi.f31834a.m10081a() != null) {
            final int i = this.f31863ia + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            XiaoZhuApi a = XiaoZhuApi.f31834a.m10081a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(XiaoZhuApi.DefaultImpls.m10077a(a, this.f31862ha, (i - 1) * 10, (i * 10) - 1, null, null, 24, null).m5687b((Function) C1397f.f7407a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.M.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuCollectionContentFragment.m10036a(XiaoZhuCollectionContentFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.M.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuCollectionContentFragment.m10033a(XiaoZhuCollectionContentFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 2.0f, true);
        }
        this.f31863ia = 0;
        m10040Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.xz_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.xz_bg));
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.xz_toolbar);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
    }

    /* renamed from: a */
    public static final void m10037a(XiaoZhuCollectionContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10040Wa();
    }

    /* renamed from: a */
    public static final void m10034a(XiaoZhuCollectionContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiaoZhuVideo xiaoZhuVideo = obj instanceof XiaoZhuVideo ? (XiaoZhuVideo) obj : null;
        if (xiaoZhuVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiaoZhuVideo.getId()), xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_3_4(), Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28948b, (Object) xiaoZhuVideo.getUploadedPath()), Platform.XIAO_ZHU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XIAO_ZHU_SHI_PIN.f31561ua, xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_3_4(), String.valueOf(xiaoZhuVideo.getId()), Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28948b, (Object) xiaoZhuVideo.getUploadedPath()), this$0.f31864ja));
        }
    }

    /* renamed from: a */
    public static final List m10038a(XiaoZhuChannelContentResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getVideos();
    }

    /* renamed from: a */
    public static final void m10036a(XiaoZhuCollectionContentFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter = this$0.f31861ga;
        if (xiaoZhuCollectionContentListAdapter != null) {
            xiaoZhuCollectionContentListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10039a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10033a(XiaoZhuCollectionContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter = this$0.f31861ga;
        if (xiaoZhuCollectionContentListAdapter != null) {
            xiaoZhuCollectionContentListAdapter.m31943r().m31810h();
            XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter2 = this$0.f31861ga;
            if (xiaoZhuCollectionContentListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiaoZhuCollectionContentListAdapter2.m31943r(), false, 1, null);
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
    public final void m10039a(int i, List<XiaoZhuVideo> list) {
        if (list.isEmpty()) {
            XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter = this.f31861ga;
            if (xiaoZhuCollectionContentListAdapter != null) {
                BaseLoadMoreModule.m31824a(xiaoZhuCollectionContentListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter2 = this.f31861ga;
                if (xiaoZhuCollectionContentListAdapter2 != null) {
                    xiaoZhuCollectionContentListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                XiaoZhuCollectionContentListAdapter xiaoZhuCollectionContentListAdapter3 = this.f31861ga;
                if (xiaoZhuCollectionContentListAdapter3 != null) {
                    xiaoZhuCollectionContentListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31863ia = i;
        }
    }
}
