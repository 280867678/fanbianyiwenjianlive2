package com.hex.wanshiwu.v2.nidongde.qiukui.hot;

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
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p289w.p291b.C2345a;
import us.ljj.vip01.C5413R;

/* compiled from: QiuKuiHotFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.hot.QiuKuiHotFragment */
/* loaded from: classes2.dex */
public final class QiuKuiHotFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31104fa = new Companion(null);

    /* renamed from: ga */
    public QiuKuiVideoAdapter f31105ga;

    /* renamed from: ha */
    public int f31106ha;

    /* renamed from: ia */
    public Platform f31107ia;

    /* compiled from: QiuKuiHotFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.hot.QiuKuiHotFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiuKuiHotFragment m11661a(@NotNull Platform currentPlatform) {
            Intrinsics.m3923c(currentPlatform, "currentPlatform");
            QiuKuiHotFragment qiuKuiHotFragment = new QiuKuiHotFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", currentPlatform.f31561ua);
            qiuKuiHotFragment.m38703m(bundle);
            return qiuKuiHotFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Platform a = Platform.m10779a(j.getInt("key_activity_param_platform", Platform.CM.f31561ua));
            Intrinsics.m3926b(a, "of(getInt(AppConst.KEY_ACTIVITY_PARAM_PLATFORM, Platform.CM.type))");
            this.f31107ia = a;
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
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31105ga;
        if (qiuKuiVideoAdapter != null) {
            return qiuKuiVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31105ga = new QiuKuiVideoAdapter(this, R.layout.qk_video_item);
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31105ga;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31815c(true);
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this.f31105ga;
            if (qiuKuiVideoAdapter2 != null) {
                qiuKuiVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.w.b.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        QiuKuiHotFragment.m11666a(QiuKuiHotFragment.this);
                    }
                });
                QiuKuiVideoAdapter qiuKuiVideoAdapter3 = this.f31105ga;
                if (qiuKuiVideoAdapter3 != null) {
                    qiuKuiVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.w.b.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            QiuKuiHotFragment.m11664a(QiuKuiHotFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Va */
    public final void m11670Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Wa */
    public final void m11669Wa() {
        QiuKuiApi a = QiuKuiApi.f31085a.m11704a();
        if (a != null) {
            final int i = this.f31106ha + 1;
            this.f29027ca.mo5602b(a.m11709a(i).m5687b(C2345a.f8455a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.w.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiHotFragment.m11665a(QiuKuiHotFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.w.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiHotFragment.m11662a(QiuKuiHotFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.qk_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31106ha = 0;
        m11669Wa();
    }

    /* renamed from: a */
    public static final List m11667a(QiuKuiResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((QiuKuiTuiJianResponse) it.getRescont()).getData();
    }

    /* renamed from: a */
    public static final void m11665a(QiuKuiHotFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11670Va();
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this$0.f31105ga;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11668a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11662a(QiuKuiHotFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11670Va();
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this$0.f31105ga;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31810h();
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this$0.f31105ga;
            if (qiuKuiVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(qiuKuiVideoAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.aq_toolbar);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.w.b.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                QiuKuiHotFragment.m11663a(QiuKuiHotFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.aq_bg));
    }

    /* renamed from: a */
    public static final void m11663a(QiuKuiHotFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m11666a(QiuKuiHotFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11669Wa();
    }

    /* renamed from: a */
    public static final void m11664a(QiuKuiHotFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        QiuKuiVideo qiuKuiVideo = obj instanceof QiuKuiVideo ? (QiuKuiVideo) obj : null;
        if (qiuKuiVideo != null) {
            Platform platform = this$0.f31107ia;
            if (platform != null) {
                Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(platform.f31561ua, qiuKuiVideo.getTitle(), qiuKuiVideo.getImg(), String.valueOf(qiuKuiVideo.getId()), "", "推荐");
                String b = RandomKeywords.m14654b();
                String valueOf = String.valueOf(qiuKuiVideo.getId());
                String title = qiuKuiVideo.getTitle();
                String img = qiuKuiVideo.getImg();
                Platform platform2 = this$0.f31107ia;
                if (platform2 != null) {
                    VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(valueOf, title, img, "", platform2.f31562va, b), false, videoTrackingModel);
                } else {
                    Intrinsics.m3918f("currentPlatform");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("currentPlatform");
                throw null;
            }
        }
    }

    /* renamed from: a */
    public final void m11668a(int i, List<QiuKuiVideo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((QiuKuiVideo) next).is_ad() == 0) {
                z = true;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31105ga;
            if (qiuKuiVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(qiuKuiVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this.f31105ga;
            if (qiuKuiVideoAdapter2 != null) {
                qiuKuiVideoAdapter2.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            QiuKuiVideoAdapter qiuKuiVideoAdapter3 = this.f31105ga;
            if (qiuKuiVideoAdapter3 != null) {
                qiuKuiVideoAdapter3.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31106ha = i;
    }
}
