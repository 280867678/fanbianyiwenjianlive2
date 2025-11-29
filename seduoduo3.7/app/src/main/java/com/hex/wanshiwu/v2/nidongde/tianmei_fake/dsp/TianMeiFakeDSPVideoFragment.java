package com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeRecommendVideosResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKController;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKRenderViewFactory;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Tuples;
import kotlin.collections.MapsJVM;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: TianMeiFakeDSPVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPVideoFragment */
/* loaded from: classes2.dex */
public final class TianMeiFakeDSPVideoFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31391ea = new Companion(null);

    /* renamed from: fa */
    public TianMeiFakeDSPAdapter f31392fa;

    /* renamed from: ga */
    public boolean f31393ga;

    /* renamed from: ia */
    public RecyclerView f31395ia;
    @Nullable

    /* renamed from: ja */
    public VideoView<ExoMediaPlayer> f31396ja;

    /* renamed from: ka */
    public DSPDKController f31397ka;

    /* renamed from: ha */
    public boolean f31394ha = true;

    /* renamed from: la */
    public int f31398la = -1;
    @NotNull

    /* renamed from: ma */
    public String f31399ma = "";

    /* renamed from: na */
    public int f31400na = -1;

    /* renamed from: oa */
    public int f31401oa = 1;

    /* renamed from: pa */
    public int f31402pa = -1;

    /* compiled from: TianMeiFakeDSPVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiFakeDSPVideoFragment m10991a(int i, @NotNull String requestParams, int i2, int i3) {
            Intrinsics.m3923c(requestParams, "requestParams");
            TianMeiFakeDSPVideoFragment tianMeiFakeDSPVideoFragment = new TianMeiFakeDSPVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", requestParams);
            bundle.putInt("key_activity_param_3", i2);
            bundle.putInt("key_activity_param_4", i3);
            tianMeiFakeDSPVideoFragment.m38703m(bundle);
            return tianMeiFakeDSPVideoFragment;
        }
    }

    /* renamed from: c */
    public static final void m10995c(TianMeiFakeDSPVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10994d(0);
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
        m11007Pa();
        m11006Qa();
        m11004Sa();
        m11005Ra();
        m10993e(this.f31401oa);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f31398la = j.getInt("key_activity_param_1", -1);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f31399ma = string;
            this.f31400na = j.getInt("key_activity_param_3", -1);
            this.f31402pa = j.getInt("key_activity_param_4", -1);
        }
        int i = this.f31402pa;
        if (i != -1) {
            this.f31401oa = i;
        }
    }

    /* renamed from: Na */
    public final void m11009Na() {
        ToastUtils.m8718a((CharSequence) "数据获取失败,请稍后重试");
    }

    /* renamed from: Oa */
    public final void m11008Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31393ga = false;
    }

    /* renamed from: Pa */
    public final void m11007Pa() {
        this.f31392fa = new TianMeiFakeDSPAdapter(this);
    }

    /* renamed from: Qa */
    public final void m11006Qa() {
        View R = m38794R();
        View view = null;
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.dsp_container));
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        TianMeiFakeDSPAdapter tianMeiFakeDSPAdapter = this.f31392fa;
        if (tianMeiFakeDSPAdapter != null) {
            viewPager2.setAdapter(tianMeiFakeDSPAdapter);
            viewPager2.setOverScrollMode(2);
            viewPager2.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPVideoFragment$initDSPUI$1$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    TianMeiFakeDSPAdapter tianMeiFakeDSPAdapter2;
                    int i2;
                    TianMeiFakeDSPVideoFragment.this.m10994d(i);
                    int i3 = i + 1 + 3;
                    tianMeiFakeDSPAdapter2 = TianMeiFakeDSPVideoFragment.this.f31392fa;
                    if (tianMeiFakeDSPAdapter2 == null) {
                        Intrinsics.m3918f("dspAdapter");
                        throw null;
                    } else if (i3 > tianMeiFakeDSPAdapter2.m11017f().size()) {
                        TianMeiFakeDSPVideoFragment tianMeiFakeDSPVideoFragment = TianMeiFakeDSPVideoFragment.this;
                        i2 = tianMeiFakeDSPVideoFragment.f31401oa;
                        tianMeiFakeDSPVideoFragment.m10993e(i2 + 1);
                    }
                }
            });
            View R2 = m38794R();
            if (R2 != null) {
                view = R2.findViewById(C5413R.C5417id.dsp_container);
            }
            View childAt = ((ViewPager2) view).getChildAt(0);
            if (childAt != null) {
                this.f31395ia = (RecyclerView) childAt;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        }
        Intrinsics.m3918f("dspAdapter");
        throw null;
    }

    /* renamed from: Ra */
    public final void m11005Ra() {
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.avf_bg);
        classicsHeader.m8582b(R.color.white);
        View R = m38794R();
        View view = null;
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8541a(classicsHeader);
        View R2 = m38794R();
        ((SmartRefreshLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.refreshLayout))).setBackgroundColor(m38807G().getColor(R.color.avf_bg));
        if (this.f31398la == -1) {
            View R3 = m38794R();
            if (R3 != null) {
                view = R3.findViewById(C5413R.C5417id.refreshLayout);
            }
            ((SmartRefreshLayout) view).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.C.a.a
                @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
                /* renamed from: a */
                public final void mo8487a(RefreshLayout refreshLayout) {
                    TianMeiFakeDSPVideoFragment.m10999a(TianMeiFakeDSPVideoFragment.this, refreshLayout);
                }
            });
        }
    }

    /* renamed from: Sa */
    public final void m11004Sa() {
        this.f31397ka = new DSPDKController(m38810Ea());
        this.f31396ja = new VideoView<>(m38810Ea());
        VideoView<ExoMediaPlayer> videoView = this.f31396ja;
        if (videoView != null) {
            videoView.setLooping(true);
            videoView.setRenderViewFactory(DSPDKRenderViewFactory.create());
            DSPDKController dSPDKController = this.f31397ka;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
            } else {
                Intrinsics.m3918f("mController");
                throw null;
            }
        }
    }

    /* renamed from: d */
    public final void m10994d(int i) {
        RecyclerView recyclerView = this.f31395ia;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    RecyclerView recyclerView2 = this.f31395ia;
                    if (recyclerView2 != null) {
                        Object tag = recyclerView2.getChildAt(i2).getTag();
                        if (tag != null) {
                            TianMeiFakeDSPAdapter.C4315VH vh = (TianMeiFakeDSPAdapter.C4315VH) tag;
                            if (vh.m11013c() == i) {
                                VideoView<ExoMediaPlayer> videoView = this.f31396ja;
                                if (videoView != null) {
                                    videoView.release();
                                }
                                m10992e(this.f31396ja);
                                TianMeiFakeDSPAdapter tianMeiFakeDSPAdapter = this.f31392fa;
                                if (tianMeiFakeDSPAdapter != null) {
                                    String link = tianMeiFakeDSPAdapter.m11017f().get(i).getLink();
                                    VideoView<ExoMediaPlayer> videoView2 = this.f31396ja;
                                    if (videoView2 != null) {
                                        videoView2.setUrl(link, MapsJVM.m4158a(new Tuples("Referer", AppConst.TianMeiFakeConfig.f28924c)));
                                    }
                                    DSPDKController dSPDKController = this.f31397ka;
                                    if (dSPDKController != null) {
                                        dSPDKController.addControlComponent(vh.m11011e(), true);
                                        vh.m11014b().addView(this.f31396ja, 0);
                                        VideoView<ExoMediaPlayer> videoView3 = this.f31396ja;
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
                            throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPAdapter.VH");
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

    /* renamed from: e */
    public final void m10993e(final int i) {
        if (!this.f31393ga) {
            if (i == 1) {
                this.f31394ha = true;
            }
            if (this.f31394ha) {
                this.f31393ga = true;
                TianMeiFakeApi a = TianMeiFakeApi.f31363a.m11035a();
                if (a != null) {
                    this.f29027ca.mo5602b(TianMeiFakeApi.DefaultImpls.m11031a(a, 0, (String) null, 3, (Object) null).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.a.b
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            TianMeiFakeDSPVideoFragment.m11000a(TianMeiFakeDSPVideoFragment.this, i, (TianMeiFakeResponse) obj);
                        }
                    }, new Consumer() { // from class: c.c.a.g.c.C.a.d
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            TianMeiFakeDSPVideoFragment.m10998a(TianMeiFakeDSPVideoFragment.this, (Throwable) obj);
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
        VideoView<ExoMediaPlayer> videoView = this.f31396ja;
        if (videoView != null) {
            videoView.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: na */
    public void mo361na() {
        super.mo361na();
        VideoView<ExoMediaPlayer> videoView = this.f31396ja;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        VideoView<ExoMediaPlayer> videoView = this.f31396ja;
        if (videoView != null) {
            videoView.resume();
        }
    }

    /* renamed from: a */
    public static final void m10999a(TianMeiFakeDSPVideoFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        int i = this$0.f31402pa;
        if (i == -1) {
            i = 1;
        }
        this$0.m10993e(i);
    }

    /* renamed from: a */
    public static final void m11000a(TianMeiFakeDSPVideoFragment this$0, int i, TianMeiFakeResponse tianMeiFakeResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11003a(i, ((TianMeiFakeRecommendVideosResponse) tianMeiFakeResponse.getData()).getList());
    }

    /* renamed from: a */
    public static final void m10998a(TianMeiFakeDSPVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11009Na();
        this$0.m11008Oa();
    }

    /* renamed from: a */
    public final void m11003a(int i, List<TianMeiFakeVideo> list) {
        if (list.isEmpty()) {
            boolean z = this.f31393ga;
            m11008Oa();
            return;
        }
        this.f31401oa = i;
        View view = null;
        if (i == 1 || i == this.f31402pa) {
            TianMeiFakeDSPAdapter tianMeiFakeDSPAdapter = this.f31392fa;
            if (tianMeiFakeDSPAdapter != null) {
                tianMeiFakeDSPAdapter.m11018b(list);
                View R = m38794R();
                if (R != null) {
                    view = R.findViewById(C5413R.C5417id.dsp_container);
                }
                ((ViewPager2) view).postDelayed(new Runnable() { // from class: c.c.a.g.c.C.a.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        TianMeiFakeDSPVideoFragment.m10995c(TianMeiFakeDSPVideoFragment.this);
                    }
                }, 500L);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        } else {
            TianMeiFakeDSPAdapter tianMeiFakeDSPAdapter2 = this.f31392fa;
            if (tianMeiFakeDSPAdapter2 != null) {
                tianMeiFakeDSPAdapter2.m11019a(list);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        }
        m11008Oa();
    }

    /* renamed from: e */
    public final void m10992e(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }
}
