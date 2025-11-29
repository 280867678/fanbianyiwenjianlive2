package com.hex.wanshiwu.v2.nidongde.qiyou.video;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p295x.p299d.C2403d;
import us.ljj.vip01.C5413R;

/* compiled from: QiYouVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.video.QiYouVideosFragment */
/* loaded from: classes2.dex */
public final class QiYouVideosFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31163fa = new Companion(null);

    /* renamed from: ga */
    public int f31164ga;
    @NotNull

    /* renamed from: ha */
    public String f31165ha = "";

    /* renamed from: ia */
    public QiYouVideosAdapter f31166ia;

    /* renamed from: ja */
    public int f31167ja;

    /* compiled from: QiYouVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.video.QiYouVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiYouVideosFragment m11499a(int i, @NotNull String navName) {
            Intrinsics.m3923c(navName, "navName");
            QiYouVideosFragment qiYouVideosFragment = new QiYouVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", navName);
            qiYouVideosFragment.m38703m(bundle);
            return qiYouVideosFragment;
        }
    }

    /* renamed from: a */
    public static final void m11503a(QiYouVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f31164ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f31165ha = string;
        }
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
        QiYouVideosAdapter qiYouVideosAdapter = this.f31166ia;
        if (qiYouVideosAdapter != null) {
            return qiYouVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31166ia = new QiYouVideosAdapter(this, R.layout.qi_you_index_video_item);
        QiYouVideosAdapter qiYouVideosAdapter = this.f31166ia;
        if (qiYouVideosAdapter != null) {
            qiYouVideosAdapter.m31943r().m31815c(true);
            QiYouVideosAdapter qiYouVideosAdapter2 = this.f31166ia;
            if (qiYouVideosAdapter2 != null) {
                qiYouVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.x.d.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        QiYouVideosFragment.m11505a(QiYouVideosFragment.this);
                    }
                });
                QiYouVideosAdapter qiYouVideosAdapter3 = this.f31166ia;
                if (qiYouVideosAdapter3 != null) {
                    qiYouVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.x.d.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            QiYouVideosFragment.m11502a(QiYouVideosFragment.this, baseQuickAdapter, view, i);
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
        super.mo9796Va();
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.x.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QiYouVideosFragment.m11503a(QiYouVideosFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f31165ha);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Wa */
    public final void m11509Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m11508Xa() {
        if (QiYouApi.f31126a.m11604a() != null) {
            final int i = this.f31167ja + 1;
            QiYouRequest a = QiYouHandler.f31159a.m11518a(String.valueOf(this.f31164ga), String.valueOf(i));
            CompositeDisposable compositeDisposable = this.f29027ca;
            QiYouApi a2 = QiYouApi.f31126a.m11604a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m11607a(a.getTimestamp(), a.getData(), a.getSign()).m5665a(C2403d.f8516a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.x.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouVideosFragment.m11504a(QiYouVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.x.d.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouVideosFragment.m11500a(QiYouVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31167ja = 0;
        m11508Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
    }

    /* renamed from: a */
    public static final List m11506a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((QiYouVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11504a(QiYouVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11509Wa();
        QiYouVideosAdapter qiYouVideosAdapter = this$0.f31166ia;
        if (qiYouVideosAdapter != null) {
            qiYouVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11507a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11500a(QiYouVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11509Wa();
        QiYouVideosAdapter qiYouVideosAdapter = this$0.f31166ia;
        if (qiYouVideosAdapter != null) {
            qiYouVideosAdapter.m31943r().m31810h();
            QiYouVideosAdapter qiYouVideosAdapter2 = this$0.f31166ia;
            if (qiYouVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(qiYouVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m11507a(int i, List<QiYouVideo> list) {
        if (list.isEmpty()) {
            QiYouVideosAdapter qiYouVideosAdapter = this.f31166ia;
            if (qiYouVideosAdapter != null) {
                qiYouVideosAdapter.m31943r().m31810h();
                QiYouVideosAdapter qiYouVideosAdapter2 = this.f31166ia;
                if (qiYouVideosAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(qiYouVideosAdapter2.m31943r(), false, 1, null);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                QiYouVideosAdapter qiYouVideosAdapter3 = this.f31166ia;
                if (qiYouVideosAdapter3 != null) {
                    qiYouVideosAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                QiYouVideosAdapter qiYouVideosAdapter4 = this.f31166ia;
                if (qiYouVideosAdapter4 != null) {
                    qiYouVideosAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31167ja = i;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.qiyou_bg);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.x.d.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                QiYouVideosFragment.m11501a(QiYouVideosFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
    }

    /* renamed from: a */
    public static final void m11501a(QiYouVideosFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m11505a(QiYouVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11508Xa();
    }

    /* renamed from: a */
    public static final void m11502a(QiYouVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        QiYouVideo qiYouVideo = obj instanceof QiYouVideo ? (QiYouVideo) obj : null;
        if (qiYouVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), "", Platform.QiYou.f31562va, String.valueOf(qiYouVideo.getId())), false, null);
        }
    }
}
