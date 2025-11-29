package com.hex.wanshiwu.v2.nidongde.lailiao.main;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.hex.wanshiwu.v2.nidongde.lailiao.search.LaiLiaoDSPSearchActivity;
import com.hex.wanshiwu.v2.nidongde.lailiao.video_list.LaiLiaoDSPVideoListActivity;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKController;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKRenderViewFactory;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p246n.p248b.C2052b;
import p013c.p059c.p060a.p072g.p077c.p246n.p248b.C2055e;
import p013c.p059c.p060a.p072g.p077c.p246n.p248b.C2057g;
import us.ljj.vip01.C5413R;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: LaiLiaoDSPVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPVideoFragment */
/* loaded from: classes2.dex */
public final class LaiLiaoDSPVideoFragment extends BaseNiDongDeFragment implements LaiLiaoDSPAdapter.DSPAdapterClickListener {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30384ea = new Companion(null);

    /* renamed from: fa */
    public LaiLiaoDSPAdapter f30385fa;

    /* renamed from: ga */
    public boolean f30386ga;

    /* renamed from: ia */
    public RecyclerView f30388ia;
    @Nullable

    /* renamed from: ja */
    public VideoView<ExoMediaPlayer> f30389ja;

    /* renamed from: ka */
    public DSPDKController f30390ka;

    /* renamed from: ha */
    public boolean f30387ha = true;

    /* renamed from: la */
    public int f30391la = -1;
    @NotNull

    /* renamed from: ma */
    public String f30392ma = "";
    @NotNull

    /* renamed from: na */
    public String f30393na = "";

    /* renamed from: oa */
    public int f30394oa = 1;

    /* renamed from: pa */
    public int f30395pa = -1;

    /* compiled from: LaiLiaoDSPVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LaiLiaoDSPVideoFragment m12709a(int i, @NotNull String requestParams, @NotNull String needPlayVideoId, int i2) {
            Intrinsics.m3923c(requestParams, "requestParams");
            Intrinsics.m3923c(needPlayVideoId, "needPlayVideoId");
            LaiLiaoDSPVideoFragment laiLiaoDSPVideoFragment = new LaiLiaoDSPVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", requestParams);
            bundle.putString("key_activity_param_3", needPlayVideoId);
            bundle.putInt("key_activity_param_4", i2);
            laiLiaoDSPVideoFragment.m38703m(bundle);
            return laiLiaoDSPVideoFragment;
        }
    }

    /* renamed from: c */
    public static final void m12714c(LaiLiaoDSPVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12712e(0);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m12730Pa();
        m12729Qa();
        m12727Sa();
        m12728Ra();
        m12710f(this.f30394oa);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30391la = j.getInt("key_activity_param_1", -1);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f30392ma = string;
            String string2 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f30393na = string2;
            this.f30395pa = j.getInt("key_activity_param_4", -1);
        }
        int i = this.f30395pa;
        if (i != -1) {
            this.f30394oa = i;
        }
    }

    /* renamed from: Na */
    public final void m12732Na() {
        ToastUtils.m8718a((CharSequence) "数据获取失败,请稍后重试");
    }

    /* renamed from: Oa */
    public final void m12731Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f30386ga = false;
    }

    /* renamed from: Pa */
    public final void m12730Pa() {
        this.f30385fa = new LaiLiaoDSPAdapter(this, this);
    }

    /* renamed from: Qa */
    public final void m12729Qa() {
        View view = null;
        if (this.f30391la == -1) {
            View R = m38794R();
            ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.icon_dsp_search))).setVisibility(0);
            View R2 = m38794R();
            ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.icon_dsp_search))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.n.b.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LaiLiaoDSPVideoFragment.m12721a(LaiLiaoDSPVideoFragment.this, view2);
                }
            });
        }
        View R3 = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R3 == null ? null : R3.findViewById(C5413R.C5417id.dsp_container));
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        LaiLiaoDSPAdapter laiLiaoDSPAdapter = this.f30385fa;
        if (laiLiaoDSPAdapter != null) {
            viewPager2.setAdapter(laiLiaoDSPAdapter);
            viewPager2.setOverScrollMode(2);
            viewPager2.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPVideoFragment$initDSPUI$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    LaiLiaoDSPAdapter laiLiaoDSPAdapter2;
                    int i2;
                    LaiLiaoDSPVideoFragment.this.m12712e(i);
                    int i3 = i + 1 + 3;
                    laiLiaoDSPAdapter2 = LaiLiaoDSPVideoFragment.this.f30385fa;
                    if (laiLiaoDSPAdapter2 == null) {
                        Intrinsics.m3918f("dspAdapter");
                        throw null;
                    } else if (i3 > laiLiaoDSPAdapter2.m12742f().size()) {
                        LaiLiaoDSPVideoFragment laiLiaoDSPVideoFragment = LaiLiaoDSPVideoFragment.this;
                        i2 = laiLiaoDSPVideoFragment.f30394oa;
                        laiLiaoDSPVideoFragment.m12710f(i2 + 1);
                    }
                }
            });
            View R4 = m38794R();
            if (R4 != null) {
                view = R4.findViewById(C5413R.C5417id.dsp_container);
            }
            View childAt = ((ViewPager2) view).getChildAt(0);
            if (childAt != null) {
                this.f30388ia = (RecyclerView) childAt;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        }
        Intrinsics.m3918f("dspAdapter");
        throw null;
    }

    /* renamed from: Ra */
    public final void m12728Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8524d(false);
    }

    /* renamed from: Sa */
    public final void m12727Sa() {
        this.f30390ka = new DSPDKController(m38810Ea());
        this.f30389ja = new VideoView<>(m38810Ea());
        VideoView<ExoMediaPlayer> videoView = this.f30389ja;
        if (videoView != null) {
            videoView.setLooping(true);
            videoView.setRenderViewFactory(DSPDKRenderViewFactory.create());
            DSPDKController dSPDKController = this.f30390ka;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
            } else {
                Intrinsics.m3918f("mController");
                throw null;
            }
        }
    }

    /* renamed from: d */
    public final Single<List<LaiLiaoVideo>> m12713d(int i) {
        int i2 = this.f30391la;
        if (i2 == 1 || i2 == 3) {
            LaiLiaoApi a = LaiLiaoApi.f30356a.m12770a();
            Intrinsics.m3934a(a);
            Single<List<LaiLiaoVideo>> a2 = LaiLiaoApi.DefaultImpls.m12765a(a, (String) null, (String) null, (String) null, this.f30392ma, i, 7, (Object) null).m5665a(C2052b.f8128a);
            Intrinsics.m3926b(a2, "{\n                //点击tag跳转过来\n                LaiLiaoApi.api!!\n                    .search(\n                        key = requestParams,\n                        p = page\n\n                    ).map { it.data.info }\n            }");
            return a2;
        }
        LaiLiaoApi a3 = LaiLiaoApi.f30356a.m12770a();
        Intrinsics.m3934a(a3);
        Single<List<LaiLiaoVideo>> a4 = LaiLiaoApi.DefaultImpls.m12766a(a3, null, null, null, i, 7, null).m5665a(C2055e.f8132a);
        Intrinsics.m3926b(a4, "{\n                LaiLiaoApi.api!!\n                    .fetchRecommendDSPVideos(p = page).map { it.data.info }\n            }");
        return a4;
    }

    /* renamed from: e */
    public final void m12711e(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* renamed from: f */
    public final void m12710f(final int i) {
        if (!this.f30386ga) {
            if (i == 1) {
                this.f30387ha = true;
            }
            if (this.f30387ha) {
                this.f30386ga = true;
                if (LaiLiaoApi.f30356a.m12770a() != null) {
                    this.f29027ca.mo5602b(m12713d(i).m5665a(C2057g.f8134a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.n.b.c
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            LaiLiaoDSPVideoFragment.m12722a(LaiLiaoDSPVideoFragment.this, i, (List) obj);
                        }
                    }, new Consumer() { // from class: c.c.a.g.c.n.b.j
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            LaiLiaoDSPVideoFragment.m12720a(LaiLiaoDSPVideoFragment.this, (Throwable) obj);
                        }
                    }));
                }
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        super.mo9833la();
        VideoView<ExoMediaPlayer> videoView = this.f30389ja;
        if (videoView != null) {
            videoView.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: na */
    public void mo361na() {
        super.mo361na();
        VideoView<ExoMediaPlayer> videoView = this.f30389ja;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        VideoView<ExoMediaPlayer> videoView = this.f30389ja;
        if (videoView != null) {
            videoView.resume();
        }
    }

    /* renamed from: a */
    public static final List m12725a(LaiLiaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData().getInfo();
    }

    /* renamed from: b */
    public static final List m12717b(LaiLiaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData().getInfo();
    }

    /* renamed from: a */
    public static final void m12722a(LaiLiaoDSPVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12726a(i, it);
    }

    /* renamed from: e */
    public final void m12712e(int i) {
        RecyclerView recyclerView = this.f30388ia;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    RecyclerView recyclerView2 = this.f30388ia;
                    if (recyclerView2 != null) {
                        Object tag = recyclerView2.getChildAt(i2).getTag();
                        if (tag != null) {
                            LaiLiaoDSPAdapter.C4286VH vh = (LaiLiaoDSPAdapter.C4286VH) tag;
                            if (vh.m12736e() == i) {
                                VideoView<ExoMediaPlayer> videoView = this.f30389ja;
                                if (videoView != null) {
                                    videoView.release();
                                }
                                m12711e(this.f30389ja);
                                LaiLiaoDSPAdapter laiLiaoDSPAdapter = this.f30385fa;
                                if (laiLiaoDSPAdapter != null) {
                                    String playUrl = laiLiaoDSPAdapter.m12742f().get(i).getPlayUrl();
                                    VideoView<ExoMediaPlayer> videoView2 = this.f30389ja;
                                    if (videoView2 != null) {
                                        videoView2.setUrl(playUrl);
                                    }
                                    DSPDKController dSPDKController = this.f30390ka;
                                    if (dSPDKController != null) {
                                        dSPDKController.addControlComponent(vh.m12734g(), true);
                                        vh.m12737d().addView(this.f30389ja, 0);
                                        VideoView<ExoMediaPlayer> videoView3 = this.f30389ja;
                                        if (videoView3 != null) {
                                            videoView3.start();
                                            return;
                                        }
                                        return;
                                    }
                                    Intrinsics.m3918f("mController");
                                    throw null;
                                }
                                Intrinsics.m3918f("dspAdapter");
                                throw null;
                            } else if (i3 < childCount) {
                                i2 = i3;
                            } else {
                                return;
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPAdapter.VH");
                        }
                    } else {
                        Intrinsics.m3918f("mViewPagerImpl");
                        throw null;
                    }
                }
            }
        } else {
            Intrinsics.m3918f("mViewPagerImpl");
            throw null;
        }
    }

    /* renamed from: a */
    public static final void m12720a(LaiLiaoDSPVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12732Na();
        this$0.m12731Oa();
    }

    /* renamed from: a */
    public final void m12726a(int i, List<LaiLiaoVideo> list) {
        if (list.isEmpty()) {
            boolean z = this.f30386ga;
            m12731Oa();
            return;
        }
        this.f30394oa = i;
        View view = null;
        if (i == 1 || i == this.f30395pa) {
            ArrayList arrayList = new ArrayList();
            if (this.f30391la != -1) {
                Iterator<LaiLiaoVideo> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (Intrinsics.m3933a((Object) it.next().getId(), (Object) this.f30393na)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 == -1 || i2 == 0) {
                    arrayList.addAll(list);
                } else {
                    arrayList.add(list.get(i2));
                    arrayList.addAll(list.subList(0, i2));
                    arrayList.addAll(list.subList(i2 + 1, list.size()));
                }
            } else {
                arrayList.addAll(list);
            }
            LaiLiaoDSPAdapter laiLiaoDSPAdapter = this.f30385fa;
            if (laiLiaoDSPAdapter != null) {
                laiLiaoDSPAdapter.m12743b(arrayList);
                View R = m38794R();
                if (R != null) {
                    view = R.findViewById(C5413R.C5417id.dsp_container);
                }
                ((ViewPager2) view).postDelayed(new Runnable() { // from class: c.c.a.g.c.n.b.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        LaiLiaoDSPVideoFragment.m12714c(LaiLiaoDSPVideoFragment.this);
                    }
                }, 500L);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        } else {
            LaiLiaoDSPAdapter laiLiaoDSPAdapter2 = this.f30385fa;
            if (laiLiaoDSPAdapter2 != null) {
                laiLiaoDSPAdapter2.m12744a(list);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        }
        m12731Oa();
    }

    /* renamed from: a */
    public static final void m12721a(LaiLiaoDSPVideoFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        LaiLiaoDSPSearchActivity.Companion companion = LaiLiaoDSPSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m12708a(Ca));
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.lailiao.main.LaiLiaoDSPAdapter.DSPAdapterClickListener
    /* renamed from: a */
    public void mo12719a(@NotNull Object dataBeClicked) {
        Intrinsics.m3923c(dataBeClicked, "dataBeClicked");
        String str = dataBeClicked instanceof String ? (String) dataBeClicked : null;
        if (str != null) {
            LaiLiaoDSPVideoListActivity.Companion companion = LaiLiaoDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            m38757b(companion.m12668a(Ca, 1, str, str));
        }
    }

    /* renamed from: a */
    public static final List m12718a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (Intrinsics.m3933a((Object) ((LaiLiaoVideo) obj).is_ad(), (Object) "0")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
