package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoTag;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideoListActivity;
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
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1448a;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1450c;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1451d;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1452e;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1456i;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1457j;
import us.ljj.vip01.C5413R;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: XiongMaoDSPVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPVideoFragment */
/* loaded from: classes2.dex */
public final class XiongMaoDSPVideoFragment extends BaseNiDongDeFragment implements XiongMaoDSPAdapter.DSPAdapterClickListener {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31942ea = new Companion(null);

    /* renamed from: fa */
    public XiongMaoDSPAdapter f31943fa;

    /* renamed from: ga */
    public boolean f31944ga;

    /* renamed from: ia */
    public RecyclerView f31946ia;
    @Nullable

    /* renamed from: ja */
    public VideoView<ExoMediaPlayer> f31947ja;

    /* renamed from: ka */
    public DSPDKController f31948ka;

    /* renamed from: ha */
    public boolean f31945ha = true;

    /* renamed from: la */
    public int f31949la = -1;
    @NotNull

    /* renamed from: ma */
    public String f31950ma = "";

    /* renamed from: na */
    public int f31951na = -1;

    /* renamed from: oa */
    public int f31952oa = 1;

    /* renamed from: pa */
    public int f31953pa = -1;

    /* compiled from: XiongMaoDSPVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static /* synthetic */ XiongMaoDSPVideoFragment m9830a(Companion companion, int i, String str, int i2, int i3, int i4, Object obj) {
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
            return companion.m9831a(i, str, i2, i3);
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoDSPVideoFragment m9831a(int i, @NotNull String requestParams, int i2, int i3) {
            Intrinsics.m3923c(requestParams, "requestParams");
            XiongMaoDSPVideoFragment xiongMaoDSPVideoFragment = new XiongMaoDSPVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", requestParams);
            bundle.putInt("key_activity_param_3", i2);
            bundle.putInt("key_activity_param_4", i3);
            xiongMaoDSPVideoFragment.m38703m(bundle);
            return xiongMaoDSPVideoFragment;
        }
    }

    /* renamed from: c */
    public static final List m9841c(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final List m9835e(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (XiongMaoDailyVideoResponse xiongMaoDailyVideoResponse : (Iterable) it.getData()) {
            arrayList.addAll(xiongMaoDailyVideoResponse.getVideo_list());
        }
        return arrayList;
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
        m9858Pa();
        m9857Qa();
        m9855Sa();
        m9856Ra();
        m9834f(this.f31952oa);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f31949la = j.getInt("key_activity_param_1", -1);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f31950ma = string;
            this.f31951na = j.getInt("key_activity_param_3", -1);
            this.f31953pa = j.getInt("key_activity_param_4", -1);
        }
        int i = this.f31953pa;
        if (i != -1) {
            this.f31952oa = i;
        }
        Log.d("XiongMaoDSPDKFragment", "dataFrom " + this.f31949la + " requestParams " + this.f31950ma + " needPlayVideoId " + this.f31951na + " needRequestPage " + this.f31952oa);
    }

    /* renamed from: Na */
    public final void m9860Na() {
        ToastUtils.m8718a((CharSequence) "数据获取失败,请稍后重试");
    }

    /* renamed from: Oa */
    public final void m9859Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31944ga = false;
    }

    /* renamed from: Pa */
    public final void m9858Pa() {
        this.f31943fa = new XiongMaoDSPAdapter(this, this);
    }

    /* renamed from: Qa */
    public final void m9857Qa() {
        View view = null;
        if (this.f31949la == -1) {
            View R = m38794R();
            ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.icon_dsp_search))).setVisibility(0);
            View R2 = m38794R();
            ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.icon_dsp_search))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.b.a.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XiongMaoDSPVideoFragment.m9849a(XiongMaoDSPVideoFragment.this, view2);
                }
            });
        }
        View R3 = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R3 == null ? null : R3.findViewById(C5413R.C5417id.dsp_container));
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        XiongMaoDSPAdapter xiongMaoDSPAdapter = this.f31943fa;
        if (xiongMaoDSPAdapter != null) {
            viewPager2.setAdapter(xiongMaoDSPAdapter);
            viewPager2.setOverScrollMode(2);
            viewPager2.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPVideoFragment$initDSPUI$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    XiongMaoDSPAdapter xiongMaoDSPAdapter2;
                    int i2;
                    XiongMaoDSPVideoFragment.this.m9837e(i);
                    int i3 = i + 1 + 3;
                    xiongMaoDSPAdapter2 = XiongMaoDSPVideoFragment.this.f31943fa;
                    if (xiongMaoDSPAdapter2 == null) {
                        Intrinsics.m3918f("dspAdapter");
                        throw null;
                    } else if (i3 > xiongMaoDSPAdapter2.m9870f().size()) {
                        XiongMaoDSPVideoFragment xiongMaoDSPVideoFragment = XiongMaoDSPVideoFragment.this;
                        i2 = xiongMaoDSPVideoFragment.f31952oa;
                        xiongMaoDSPVideoFragment.m9834f(i2 + 1);
                    }
                }
            });
            View R4 = m38794R();
            if (R4 != null) {
                view = R4.findViewById(C5413R.C5417id.dsp_container);
            }
            View childAt = ((ViewPager2) view).getChildAt(0);
            if (childAt != null) {
                this.f31946ia = (RecyclerView) childAt;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        }
        Intrinsics.m3918f("dspAdapter");
        throw null;
    }

    /* renamed from: Ra */
    public final void m9856Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8524d(false);
    }

    /* renamed from: Sa */
    public final void m9855Sa() {
        this.f31948ka = new DSPDKController(m38810Ea());
        this.f31947ja = new VideoView<>(m38810Ea());
        VideoView<ExoMediaPlayer> videoView = this.f31947ja;
        if (videoView != null) {
            videoView.setLooping(true);
            videoView.setRenderViewFactory(DSPDKRenderViewFactory.create());
            DSPDKController dSPDKController = this.f31948ka;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
            } else {
                Intrinsics.m3918f("mController");
                throw null;
            }
        }
    }

    /* renamed from: d */
    public final Single<List<XiongMaoVideo>> m9839d(int i) {
        int i2 = this.f31949la;
        if (i2 == 0) {
            XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a);
            Single a2 = a.m9986a(this.f31950ma, -1, i).m5665a(C1450c.f7463a);
            Intrinsics.m3926b(a2, "{\n                //点击用户头像跳转过来\n                XiongMaoApi.api!!.fetchUserVideos(requestParams, -1, page).map {\n                    it.data.filter {\n                        it.canPlay\n                    }\n                }\n            }");
            return a2;
        } else if (i2 == 1) {
            XiongMaoApi a3 = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a3);
            Single a4 = a3.m9987a(i, this.f31950ma).m5665a(C1456i.f7471a);
            Intrinsics.m3926b(a4, "{\n                //点击tag跳转过来\n                XiongMaoApi.api!!.fetchTagVideos(page, requestParams).map {\n                    it.data.filter {\n                        it.canPlay\n                    }\n                }\n            }");
            return a4;
        } else if (i2 == 2) {
            XiongMaoApi a5 = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a5);
            Single<List<XiongMaoVideo>> a6 = XiongMaoApi.DefaultImpls.m9977a(a5, i, 0, 2, null).m5665a(C1448a.f7461a).m5665a(C1451d.f7464a);
            Intrinsics.m3926b(a6, "{\n                XiongMaoApi.api!!\n                    .fetchDailyVideos(page)\n                    .map {\n                        val result = mutableListOf<XiongMaoVideo>()\n                        it.data.forEach {\n                            result.addAll(it.video_list)\n                        }\n                        result\n                    }.map {\n                        it.filter {\n                            it.canPlay\n                        }\n                    }\n            }");
            return a6;
        } else if (i2 != 3) {
            XiongMaoApi a7 = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a7);
            Single a8 = a7.m9991a(i).m5665a(C1452e.f7465a);
            Intrinsics.m3926b(a8, "{\n                XiongMaoApi.api!!.fetchRecommendDSPVideos(page).map {\n                    it.data.filter {\n                        it.canPlay\n                    }\n                }\n            }");
            return a8;
        } else {
            XiongMaoApi a9 = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a9);
            Single a10 = a9.m9988a(i, 1, this.f31950ma).m5665a(C1457j.f7472a);
            Intrinsics.m3926b(a10, "{\n                //搜索点击过来的\n                XiongMaoApi.api!!.search(page, 1, requestParams).map {\n                    it.data.filter {\n                        it.canPlay\n                    }\n                }\n            }");
            return a10;
        }
    }

    /* renamed from: f */
    public final void m9834f(final int i) {
        if (!this.f31944ga) {
            if (i == 1) {
                this.f31945ha = true;
            }
            if (this.f31945ha) {
                this.f31944ga = true;
                if (XiongMaoApi.f31878a.m9980a() != null) {
                    this.f29027ca.mo5602b(m9839d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.b.a.h
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            XiongMaoDSPVideoFragment.m9850a(XiongMaoDSPVideoFragment.this, i, (List) obj);
                        }
                    }, new Consumer() { // from class: c.c.a.g.c.N.b.a.f
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            XiongMaoDSPVideoFragment.m9848a(XiongMaoDSPVideoFragment.this, (Throwable) obj);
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
        VideoView<ExoMediaPlayer> videoView = this.f31947ja;
        if (videoView != null) {
            videoView.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: na */
    public void mo361na() {
        super.mo361na();
        VideoView<ExoMediaPlayer> videoView = this.f31947ja;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        VideoView<ExoMediaPlayer> videoView = this.f31947ja;
        if (videoView != null) {
            videoView.resume();
        }
    }

    /* renamed from: a */
    public static final List m9853a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List m9845b(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final void m9840c(XiongMaoDSPVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9837e(0);
    }

    /* renamed from: e */
    public final void m9836e(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* renamed from: a */
    public static final void m9850a(XiongMaoDSPVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9854a(i, it);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter.DSPAdapterClickListener
    /* renamed from: b */
    public void mo9842b(@NotNull Object userInfo) {
        Intrinsics.m3923c(userInfo, "userInfo");
        if ((userInfo instanceof XiongMaoVideo ? (XiongMaoVideo) userInfo : null) != null) {
            XiongMaoDSPVideoListActivity.Companion companion = XiongMaoDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) userInfo;
            String user_id = xiongMaoVideo.getUser_id();
            if (user_id == null) {
                user_id = "";
            }
            m38757b(companion.m9798a(Ca, 0, user_id, xiongMaoVideo.getUser_detail().getUsername()));
        }
    }

    /* renamed from: a */
    public static final void m9848a(XiongMaoDSPVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9860Na();
        this$0.m9859Oa();
    }

    /* renamed from: e */
    public final void m9837e(int i) {
        RecyclerView recyclerView = this.f31946ia;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    RecyclerView recyclerView2 = this.f31946ia;
                    if (recyclerView2 != null) {
                        Object tag = recyclerView2.getChildAt(i2).getTag();
                        if (tag != null) {
                            XiongMaoDSPAdapter.C4338VH vh = (XiongMaoDSPAdapter.C4338VH) tag;
                            if (vh.m9864e() == i) {
                                VideoView<ExoMediaPlayer> videoView = this.f31947ja;
                                if (videoView != null) {
                                    videoView.release();
                                }
                                m9836e(this.f31947ja);
                                XiongMaoDSPAdapter xiongMaoDSPAdapter = this.f31943fa;
                                if (xiongMaoDSPAdapter != null) {
                                    String url = xiongMaoDSPAdapter.m9870f().get(i).getUrl();
                                    VideoView<ExoMediaPlayer> videoView2 = this.f31947ja;
                                    if (videoView2 != null) {
                                        videoView2.setUrl(url);
                                    }
                                    DSPDKController dSPDKController = this.f31948ka;
                                    if (dSPDKController != null) {
                                        dSPDKController.addControlComponent(vh.m9862g(), true);
                                        vh.m9865d().addView(this.f31947ja, 0);
                                        VideoView<ExoMediaPlayer> videoView3 = this.f31947ja;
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
                            throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter.VH");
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
    public final void m9854a(int i, List<XiongMaoVideo> list) {
        if (list.isEmpty()) {
            boolean z = this.f31944ga;
            m9859Oa();
            return;
        }
        this.f31952oa = i;
        View view = null;
        if (i == 1 || i == this.f31953pa) {
            ArrayList arrayList = new ArrayList();
            if (this.f31949la != -1) {
                Iterator<XiongMaoVideo> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it.next().getId() == this.f31951na) {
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
            XiongMaoDSPAdapter xiongMaoDSPAdapter = this.f31943fa;
            if (xiongMaoDSPAdapter != null) {
                xiongMaoDSPAdapter.m9871b(arrayList);
                View R = m38794R();
                if (R != null) {
                    view = R.findViewById(C5413R.C5417id.dsp_container);
                }
                ((ViewPager2) view).postDelayed(new Runnable() { // from class: c.c.a.g.c.N.b.a.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        XiongMaoDSPVideoFragment.m9840c(XiongMaoDSPVideoFragment.this);
                    }
                }, 500L);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        } else {
            XiongMaoDSPAdapter xiongMaoDSPAdapter2 = this.f31943fa;
            if (xiongMaoDSPAdapter2 != null) {
                xiongMaoDSPAdapter2.m9872a(list);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        }
        m9859Oa();
    }

    /* renamed from: d */
    public static final List m9838d(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m9849a(XiongMaoDSPVideoFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        XiongMaoDSPSearchActivity.Companion companion = XiongMaoDSPSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9829a(Ca));
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter.DSPAdapterClickListener
    /* renamed from: a */
    public void mo9847a(@NotNull Object dataBeClicked) {
        Intrinsics.m3923c(dataBeClicked, "dataBeClicked");
        XiongMaoTag xiongMaoTag = dataBeClicked instanceof XiongMaoTag ? (XiongMaoTag) dataBeClicked : null;
        if (xiongMaoTag != null) {
            XiongMaoDSPVideoListActivity.Companion companion = XiongMaoDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            m38757b(companion.m9798a(Ca, 0, String.valueOf(xiongMaoTag.getId()), xiongMaoTag.getName()));
        }
    }

    /* renamed from: a */
    public static final List m9846a(List it) {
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
