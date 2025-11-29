package com.hex.wanshiwu.v2.nidongde.xiangyao.video;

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
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoTag;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiangyao.search.XiangYaoDSPSearchActivity;
import com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListActivity;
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
import p013c.p059c.p060a.p072g.p077c.p132L.p135c.C1360a;
import p013c.p059c.p060a.p072g.p077c.p132L.p135c.C1365f;
import p013c.p059c.p060a.p072g.p077c.p132L.p135c.C1367h;
import p013c.p059c.p060a.p072g.p077c.p132L.p135c.C1370k;
import p013c.p059c.p060a.p072g.p077c.p132L.p135c.C1372m;
import us.ljj.vip01.C5413R;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: XiangYaoDSPVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPVideoFragment */
/* loaded from: classes2.dex */
public final class XiangYaoDSPVideoFragment extends BaseNiDongDeFragment implements XiangYaoDSPAdapter.DSPAdapterClickListener {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31812ea = new Companion(null);

    /* renamed from: fa */
    public XiangYaoDSPAdapter f31813fa;

    /* renamed from: ga */
    public boolean f31814ga;

    /* renamed from: ia */
    public RecyclerView f31816ia;
    @Nullable

    /* renamed from: ja */
    public VideoView<ExoMediaPlayer> f31817ja;

    /* renamed from: ka */
    public DSPDKController f31818ka;

    /* renamed from: ha */
    public boolean f31815ha = true;

    /* renamed from: la */
    public int f31819la = -1;
    @NotNull

    /* renamed from: ma */
    public String f31820ma = "";

    /* renamed from: na */
    public int f31821na = -1;

    /* renamed from: oa */
    public int f31822oa = 1;

    /* renamed from: pa */
    public int f31823pa = -1;

    /* compiled from: XiangYaoDSPVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static /* synthetic */ XiangYaoDSPVideoFragment m10105a(Companion companion, int i, String str, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = -1;
            }
            if ((i4 & 2) != 0) {
                str = "";
            }
            if ((i4 & 4) != 0) {
                i2 = -1;
            }
            if ((i4 & 8) != 0) {
                i3 = -1;
            }
            return companion.m10106a(i, str, i2, i3);
        }

        @NotNull
        /* renamed from: a */
        public final XiangYaoDSPVideoFragment m10106a(int i, @NotNull String requestParams, int i2, int i3) {
            Intrinsics.m3923c(requestParams, "requestParams");
            XiangYaoDSPVideoFragment xiangYaoDSPVideoFragment = new XiangYaoDSPVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", requestParams);
            bundle.putInt("key_activity_param_3", i2);
            bundle.putInt("key_activity_param_4", i3);
            xiangYaoDSPVideoFragment.m38703m(bundle);
            return xiangYaoDSPVideoFragment;
        }
    }

    /* renamed from: c */
    public static final List m10114c(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: e */
    public static final List m10108e(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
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
        m10130Pa();
        m10129Qa();
        m10127Sa();
        m10128Ra();
        m10107f(this.f31822oa);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f31819la = j.getInt("key_activity_param_1", -1);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f31820ma = string;
            this.f31821na = j.getInt("key_activity_param_3", -1);
            this.f31823pa = j.getInt("key_activity_param_4", -1);
        }
        int i = this.f31823pa;
        if (i != -1) {
            this.f31822oa = i;
        }
    }

    /* renamed from: Na */
    public final void m10132Na() {
        ToastUtils.m8718a((CharSequence) "数据获取失败,请稍后重试");
    }

    /* renamed from: Oa */
    public final void m10131Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31814ga = false;
    }

    /* renamed from: Pa */
    public final void m10130Pa() {
        this.f31813fa = new XiangYaoDSPAdapter(this, this);
    }

    /* renamed from: Qa */
    public final void m10129Qa() {
        View view = null;
        if (this.f31819la == -1) {
            View R = m38794R();
            ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.icon_dsp_search))).setVisibility(0);
            View R2 = m38794R();
            ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.icon_dsp_search))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.L.c.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XiangYaoDSPVideoFragment.m10121a(XiangYaoDSPVideoFragment.this, view2);
                }
            });
        }
        View R3 = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R3 == null ? null : R3.findViewById(C5413R.C5417id.dsp_container));
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        XiangYaoDSPAdapter xiangYaoDSPAdapter = this.f31813fa;
        if (xiangYaoDSPAdapter != null) {
            viewPager2.setAdapter(xiangYaoDSPAdapter);
            viewPager2.setOverScrollMode(2);
            viewPager2.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPVideoFragment$initDSPUI$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    XiangYaoDSPAdapter xiangYaoDSPAdapter2;
                    int i2;
                    XiangYaoDSPVideoFragment.this.m10110e(i);
                    int i3 = i + 1 + 3;
                    xiangYaoDSPAdapter2 = XiangYaoDSPVideoFragment.this.f31813fa;
                    if (xiangYaoDSPAdapter2 == null) {
                        Intrinsics.m3918f("dspAdapter");
                        throw null;
                    } else if (i3 > xiangYaoDSPAdapter2.m10143f().size()) {
                        XiangYaoDSPVideoFragment xiangYaoDSPVideoFragment = XiangYaoDSPVideoFragment.this;
                        i2 = xiangYaoDSPVideoFragment.f31822oa;
                        xiangYaoDSPVideoFragment.m10107f(i2 + 1);
                    }
                }
            });
            View R4 = m38794R();
            if (R4 != null) {
                view = R4.findViewById(C5413R.C5417id.dsp_container);
            }
            View childAt = ((ViewPager2) view).getChildAt(0);
            if (childAt != null) {
                this.f31816ia = (RecyclerView) childAt;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        }
        Intrinsics.m3918f("dspAdapter");
        throw null;
    }

    /* renamed from: Ra */
    public final void m10128Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8524d(false);
    }

    /* renamed from: Sa */
    public final void m10127Sa() {
        this.f31818ka = new DSPDKController(m38810Ea());
        this.f31817ja = new VideoView<>(m38810Ea());
        VideoView<ExoMediaPlayer> videoView = this.f31817ja;
        if (videoView != null) {
            videoView.setLooping(true);
            videoView.setRenderViewFactory(DSPDKRenderViewFactory.create());
            DSPDKController dSPDKController = this.f31818ka;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
            } else {
                Intrinsics.m3918f("mController");
                throw null;
            }
        }
    }

    /* renamed from: d */
    public final Single<List<XiangYaoVideo>> m10112d(int i) {
        int i2 = this.f31819la;
        if (i2 == 0) {
            XiangYaoApi a = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a);
            Single<List<XiangYaoVideo>> a2 = XiangYaoApi.DefaultImpls.m10209a(a, (String) null, i, this.f31820ma, (String) null, 9, (Object) null).m5665a(C1370k.f7375a);
            Intrinsics.m3926b(a2, "{\n                //点击用户头像跳转过来\n                XiangYaoApi.api!!\n                    .fetchDSPByUser(\n                        page = page,\n                        userId = requestParams\n                    ).map {\n                        it.data.data\n                    }\n            }");
            return a2;
        } else if (i2 == 1) {
            XiangYaoApi a3 = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a3);
            Single<List<XiangYaoVideo>> a4 = XiangYaoApi.DefaultImpls.m10206b(a3, null, i, this.f31820ma, null, 9, null).m5665a(C1367h.f7371a);
            Intrinsics.m3926b(a4, "{\n                //点击tag跳转过来\n                XiangYaoApi.api!!\n                    .fetchVideoByTag(\n                        page = page,\n                        tagId = requestParams\n                    ).map {\n                        it.data.data\n                    }\n            }");
            return a4;
        } else if (i2 == 2) {
            XiangYaoApi a5 = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a5);
            Single<List<XiangYaoVideo>> a6 = XiangYaoApi.DefaultImpls.m10210a(a5, null, i, null, 5, null).m5665a(C1360a.f7364a);
            Intrinsics.m3926b(a6, "{\n                XiangYaoApi.api!!\n                    .fetchDailyVideos(\n                        page = page,\n                    ).map {\n                        it.data.data\n                    }\n            }");
            return a6;
        } else if (i2 != 3) {
            XiangYaoApi a7 = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a7);
            Single<List<XiangYaoVideo>> a8 = XiangYaoApi.DefaultImpls.m10207b(a7, null, i, null, 5, null).m5665a(C1372m.f7378a);
            Intrinsics.m3926b(a8, "{\n                XiangYaoApi.api!!\n                    .fetchRecommendDSPVideos(\n                        page = page\n                    ).map {\n                        it.data.data\n                    }\n            }");
            return a8;
        } else {
            XiangYaoApi a9 = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a9);
            Single<List<XiangYaoVideo>> a10 = XiangYaoApi.DefaultImpls.m10208a(a9, (String) null, this.f31820ma, i, (String) null, 9, (Object) null).m5665a(C1365f.f7369a);
            Intrinsics.m3926b(a10, "{\n                XiangYaoApi.api!!\n                    .search(\n                        keyword = requestParams,\n                        page = page\n                    ).map {\n                        it.data.data\n                    }\n            }");
            return a10;
        }
    }

    /* renamed from: f */
    public final void m10107f(final int i) {
        if (!this.f31814ga) {
            if (i == 1) {
                this.f31815ha = true;
            }
            if (this.f31815ha) {
                this.f31814ga = true;
                if (XiangYaoApi.f31775a.m10213a() != null) {
                    this.f29027ca.mo5602b(m10112d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.L.c.i
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            XiangYaoDSPVideoFragment.m10122a(XiangYaoDSPVideoFragment.this, i, (List) obj);
                        }
                    }, new Consumer() { // from class: c.c.a.g.c.L.c.j
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            XiangYaoDSPVideoFragment.m10120a(XiangYaoDSPVideoFragment.this, (Throwable) obj);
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
        VideoView<ExoMediaPlayer> videoView = this.f31817ja;
        if (videoView != null) {
            videoView.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: na */
    public void mo361na() {
        super.mo361na();
        VideoView<ExoMediaPlayer> videoView = this.f31817ja;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        VideoView<ExoMediaPlayer> videoView = this.f31817ja;
        if (videoView != null) {
            videoView.resume();
        }
    }

    /* renamed from: c */
    public static final void m10113c(XiangYaoDSPVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10110e(0);
    }

    /* renamed from: e */
    public final void m10109e(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* renamed from: a */
    public static final List m10125a(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: b */
    public static final List m10118b(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: a */
    public static final void m10122a(XiangYaoDSPVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10126a(i, it);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.xiangyao.video.XiangYaoDSPAdapter.DSPAdapterClickListener
    /* renamed from: b */
    public void mo10115b(@NotNull Object userInfo) {
        Intrinsics.m3923c(userInfo, "userInfo");
        XiangYaoVideo xiangYaoVideo = userInfo instanceof XiangYaoVideo ? (XiangYaoVideo) userInfo : null;
        if (xiangYaoVideo != null) {
            XiangYaoDSPVideoListActivity.Companion companion = XiangYaoDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            m38757b(companion.m10104a(Ca, 0, String.valueOf(xiangYaoVideo.getUser_id()), xiangYaoVideo.getNickname()));
        }
    }

    /* renamed from: a */
    public static final void m10120a(XiangYaoDSPVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10132Na();
        this$0.m10131Oa();
    }

    /* renamed from: e */
    public final void m10110e(int i) {
        RecyclerView recyclerView = this.f31816ia;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    RecyclerView recyclerView2 = this.f31816ia;
                    if (recyclerView2 != null) {
                        Object tag = recyclerView2.getChildAt(i2).getTag();
                        if (tag != null) {
                            XiangYaoDSPAdapter.C4336VH vh = (XiangYaoDSPAdapter.C4336VH) tag;
                            if (vh.m10137e() == i) {
                                VideoView<ExoMediaPlayer> videoView = this.f31817ja;
                                if (videoView != null) {
                                    videoView.release();
                                }
                                m10109e(this.f31817ja);
                                XiangYaoDSPAdapter xiangYaoDSPAdapter = this.f31813fa;
                                if (xiangYaoDSPAdapter != null) {
                                    String play_url = xiangYaoDSPAdapter.m10143f().get(i).getPlay_url();
                                    VideoView<ExoMediaPlayer> videoView2 = this.f31817ja;
                                    if (videoView2 != null) {
                                        videoView2.setUrl(play_url);
                                    }
                                    DSPDKController dSPDKController = this.f31818ka;
                                    if (dSPDKController != null) {
                                        dSPDKController.addControlComponent(vh.m10135g(), true);
                                        vh.m10138d().addView(this.f31817ja, 0);
                                        VideoView<ExoMediaPlayer> videoView3 = this.f31817ja;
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
                            throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPAdapter.VH");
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
    public final void m10126a(int i, List<XiangYaoVideo> list) {
        if (list.isEmpty()) {
            boolean z = this.f31814ga;
            m10131Oa();
            return;
        }
        this.f31822oa = i;
        View view = null;
        if (i == 1 || i == this.f31823pa) {
            ArrayList arrayList = new ArrayList();
            if (this.f31819la != -1) {
                Iterator<XiangYaoVideo> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it.next().getId() == this.f31821na) {
                        break;
                    }
                    i2++;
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
            XiangYaoDSPAdapter xiangYaoDSPAdapter = this.f31813fa;
            if (xiangYaoDSPAdapter != null) {
                xiangYaoDSPAdapter.m10144b(arrayList);
                View R = m38794R();
                if (R != null) {
                    view = R.findViewById(C5413R.C5417id.dsp_container);
                }
                ((ViewPager2) view).postDelayed(new Runnable() { // from class: c.c.a.g.c.L.c.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        XiangYaoDSPVideoFragment.m10113c(XiangYaoDSPVideoFragment.this);
                    }
                }, 500L);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        } else {
            XiangYaoDSPAdapter xiangYaoDSPAdapter2 = this.f31813fa;
            if (xiangYaoDSPAdapter2 != null) {
                xiangYaoDSPAdapter2.m10145a(list);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        }
        m10131Oa();
    }

    /* renamed from: d */
    public static final List m10111d(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: a */
    public static final void m10121a(XiangYaoDSPVideoFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        XiangYaoDSPSearchActivity.Companion companion = XiangYaoDSPSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m10187a(Ca));
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.xiangyao.video.XiangYaoDSPAdapter.DSPAdapterClickListener
    /* renamed from: a */
    public void mo10119a(@NotNull Object dataBeClicked) {
        Intrinsics.m3923c(dataBeClicked, "dataBeClicked");
        XiangYaoTag xiangYaoTag = dataBeClicked instanceof XiangYaoTag ? (XiangYaoTag) dataBeClicked : null;
        if (xiangYaoTag != null) {
            XiangYaoDSPVideoListActivity.Companion companion = XiangYaoDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            m38757b(companion.m10104a(Ca, 1, String.valueOf(xiangYaoTag.getId()), xiangYaoTag.getName()));
        }
    }
}
