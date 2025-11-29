package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.play;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSApi;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSUser;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.player.KSExoVideoView;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.search.KSDSPSearchActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.videos.KSDSPVideoListActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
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
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C1987a;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C1993g;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C1995i;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C1996j;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C1999m;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C2001o;
import us.ljj.vip01.C5413R;

/* compiled from: KSDSPVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPVideoFragment */
/* loaded from: classes2.dex */
public final class KSDSPVideoFragment extends BaseNiDongDeFragment implements KSDSPAdapter.DSPAdapterClickListener {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30188ea = new Companion(null);

    /* renamed from: fa */
    public KSDSPAdapter f30189fa;

    /* renamed from: ga */
    public boolean f30190ga;

    /* renamed from: ia */
    public RecyclerView f30192ia;
    @Nullable

    /* renamed from: ja */
    public KSExoVideoView f30193ja;

    /* renamed from: ka */
    public DSPDKController f30194ka;

    /* renamed from: ha */
    public boolean f30191ha = true;

    /* renamed from: la */
    public int f30195la = -1;
    @NotNull

    /* renamed from: ma */
    public String f30196ma = "";

    /* renamed from: na */
    public int f30197na = -1;

    /* renamed from: oa */
    public int f30198oa = 1;

    /* renamed from: pa */
    public int f30199pa = -1;

    /* compiled from: KSDSPVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static /* synthetic */ KSDSPVideoFragment m12984a(Companion companion, int i, String str, int i2, int i3, int i4, Object obj) {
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
            return companion.m12985a(i, str, i2, i3);
        }

        @NotNull
        /* renamed from: a */
        public final KSDSPVideoFragment m12985a(int i, @NotNull String requestParams, int i2, int i3) {
            Intrinsics.m3923c(requestParams, "requestParams");
            KSDSPVideoFragment kSDSPVideoFragment = new KSDSPVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", requestParams);
            bundle.putInt("key_activity_param_3", i2);
            bundle.putInt("key_activity_param_4", i3);
            kSDSPVideoFragment.m38703m(bundle);
            return kSDSPVideoFragment;
        }
    }

    /* renamed from: c */
    public static final List m12994c(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KSVideosResponse) it.getData()).getList();
    }

    /* renamed from: e */
    public static final List m12987e(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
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
        m13011Pa();
        m13010Qa();
        m13008Sa();
        m13009Ra();
        m12986f(this.f30198oa);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30195la = j.getInt("key_activity_param_1", -1);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f30196ma = string;
            this.f30197na = j.getInt("key_activity_param_3", -1);
            this.f30199pa = j.getInt("key_activity_param_4", -1);
        }
        int i = this.f30199pa;
        if (i != -1) {
            this.f30198oa = i;
        }
    }

    /* renamed from: Na */
    public final void m13013Na() {
        ToastUtils.m8718a((CharSequence) "数据获取失败,请稍后重试");
    }

    /* renamed from: Oa */
    public final void m13012Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f30190ga = false;
    }

    /* renamed from: Pa */
    public final void m13011Pa() {
        this.f30189fa = new KSDSPAdapter(this, this);
    }

    /* renamed from: Qa */
    public final void m13010Qa() {
        View view = null;
        if (this.f30195la == -1) {
            View R = m38794R();
            ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.icon_dsp_search))).setVisibility(0);
            View R2 = m38794R();
            ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.icon_dsp_search))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.a.a.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    KSDSPVideoFragment.m13002a(KSDSPVideoFragment.this, view2);
                }
            });
        }
        View R3 = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R3 == null ? null : R3.findViewById(C5413R.C5417id.dsp_container));
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        KSDSPAdapter kSDSPAdapter = this.f30189fa;
        if (kSDSPAdapter != null) {
            viewPager2.setAdapter(kSDSPAdapter);
            viewPager2.setOverScrollMode(2);
            viewPager2.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPVideoFragment$initDSPUI$2$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    KSDSPAdapter kSDSPAdapter2;
                    int i2;
                    KSDSPVideoFragment.this.m12989e(i);
                    int i3 = i + 1 + 3;
                    kSDSPAdapter2 = KSDSPVideoFragment.this.f30189fa;
                    if (kSDSPAdapter2 == null) {
                        Intrinsics.m3918f("dspAdapter");
                        throw null;
                    } else if (i3 > kSDSPAdapter2.m13024f().size()) {
                        KSDSPVideoFragment kSDSPVideoFragment = KSDSPVideoFragment.this;
                        i2 = kSDSPVideoFragment.f30198oa;
                        kSDSPVideoFragment.m12986f(i2 + 1);
                    }
                }
            });
            View R4 = m38794R();
            if (R4 != null) {
                view = R4.findViewById(C5413R.C5417id.dsp_container);
            }
            View childAt = ((ViewPager2) view).getChildAt(0);
            if (childAt != null) {
                this.f30192ia = (RecyclerView) childAt;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        }
        Intrinsics.m3918f("dspAdapter");
        throw null;
    }

    /* renamed from: Ra */
    public final void m13009Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8524d(false);
    }

    /* renamed from: Sa */
    public final void m13008Sa() {
        this.f30194ka = new DSPDKController(m38810Ea());
        this.f30193ja = new KSExoVideoView(m38810Ea());
        KSExoVideoView kSExoVideoView = this.f30193ja;
        if (kSExoVideoView != null) {
            kSExoVideoView.setLooping(true);
            kSExoVideoView.setRenderViewFactory(DSPDKRenderViewFactory.create());
            DSPDKController dSPDKController = this.f30194ka;
            if (dSPDKController != null) {
                kSExoVideoView.setVideoController(dSPDKController);
            } else {
                Intrinsics.m3918f("mController");
                throw null;
            }
        }
    }

    /* renamed from: d */
    public final Single<List<KSVideo>> m12991d(int i) {
        int i2 = this.f30195la;
        if (i2 == 0) {
            KSRequest b = KSHandler.f30347a.m12815b(i, this.f30196ma);
            KSApi a = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a);
            Single a2 = a.m13041f(b.getTimestamp(), b.getData(), b.getSign()).m5665a(C1987a.f8055a);
            Intrinsics.m3926b(a2, "{\n                //点击用户头像跳转过来\n                val request = KSHandler.buildDSPFetchVideosByUserRequest(page, requestParams)\n                KSApi.api!!\n                    .fetchDSPVideosByUser(\n                        request.timestamp,\n                        request.data,\n                        request.sign\n                    ).map { it.data }\n            }");
            return a2;
        } else if (i2 == 1) {
            KSRequest a3 = KSHandler.f30347a.m12821a(i, this.f30196ma);
            KSApi a4 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a4);
            Single a5 = a4.m13042e(a3.getTimestamp(), a3.getData(), a3.getSign()).m5665a(C1996j.f8066a);
            Intrinsics.m3926b(a5, "{\n                //点击tag跳转过来\n                val request = KSHandler.buildDSPFetchVideosByTagRequest(page, requestParams)\n                KSApi.api!!\n                    .fetchDSPVideosByTag(\n                        request.timestamp,\n                        request.data,\n                        request.sign\n                    ).map { it.data }\n            }");
            return a5;
        } else if (i2 == 2) {
            KSRequest a6 = KSHandler.f30347a.m12823a(i);
            KSApi a7 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a7);
            Single a8 = a7.m13045b(a6.getTimestamp(), a6.getData(), a6.getSign()).m5665a(C1999m.f8070a);
            Intrinsics.m3926b(a8, "{\n                val request = KSHandler.buildDSPDailyVideoRequest(page)\n                KSApi.api!!\n                    .fetchDSPDaily(\n                        request.timestamp,\n                        request.data,\n                        request.sign\n                    ).map { it.data.list }\n            }");
            return a8;
        } else if (i2 != 3) {
            KSRequest b2 = KSHandler.f30347a.m12816b(i);
            KSApi a9 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a9);
            Single a10 = a9.m13040g(b2.getTimestamp(), b2.getData(), b2.getSign()).m5665a(C1995i.f8065a);
            Intrinsics.m3926b(a10, "{\n                val request = KSHandler.buildDSPRecommendVideosRequest(page)\n                KSApi.api!!\n                    .fetchDSPRecommendVideos(\n                        request.timestamp,\n                        request.data,\n                        request.sign\n                    ).map { it.data }\n            }");
            return a10;
        } else {
            KSRequest a11 = KSHandler.f30347a.m12818a(this.f30196ma, this.f30198oa);
            KSApi a12 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a12);
            Single a13 = a12.m13047a(a11.getTimestamp(), a11.getData(), a11.getSign()).m5665a(C1993g.f8063a);
            Intrinsics.m3926b(a13, "{\n                val request = KSHandler.buildSearchRequest(requestParams, currentPage)\n                //搜索点击过来的\n                KSApi.api!!.search(\n                    request.timestamp,\n                    request.data,\n                    request.sign\n                ).map {\n                    it.data.list\n                }\n            }");
            return a13;
        }
    }

    /* renamed from: f */
    public final void m12986f(final int i) {
        if (!this.f30190ga) {
            if (i == 1) {
                this.f30191ha = true;
            }
            if (this.f30191ha) {
                this.f30190ga = true;
                if (KSApi.f30158a.m13039a() != null) {
                    this.f29027ca.mo5602b(m12991d(i).m5665a(C2001o.f8072a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.a.a.b
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            KSDSPVideoFragment.m13003a(KSDSPVideoFragment.this, i, (List) obj);
                        }
                    }, new Consumer() { // from class: c.c.a.g.c.m.a.a.e
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            KSDSPVideoFragment.m13001a(KSDSPVideoFragment.this, (Throwable) obj);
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
        KSExoVideoView kSExoVideoView = this.f30193ja;
        if (kSExoVideoView != null) {
            kSExoVideoView.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: na */
    public void mo361na() {
        super.mo361na();
        KSExoVideoView kSExoVideoView = this.f30193ja;
        if (kSExoVideoView != null) {
            kSExoVideoView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        KSExoVideoView kSExoVideoView = this.f30193ja;
        if (kSExoVideoView != null) {
            kSExoVideoView.resume();
        }
    }

    /* renamed from: c */
    public static final void m12993c(KSDSPVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12989e(0);
    }

    /* renamed from: e */
    public final void m12988e(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(view);
            }
        }
    }

    /* renamed from: a */
    public static final List m13006a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: b */
    public static final List m12998b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p361ks.dsp.play.KSDSPAdapter.DSPAdapterClickListener
    /* renamed from: c */
    public void mo12992c(@NotNull Object video) {
        Intrinsics.m3923c(video, "video");
        KSVideo kSVideo = video instanceof KSVideo ? (KSVideo) video : null;
        if (kSVideo != null) {
            VideoDetailsActivityV2.startActivity(m38810Ea(), new Video(String.valueOf(kSVideo.getId()), kSVideo.getTitle(), kSVideo.getThumbImg(), "", Platform.KS.f31562va, kSVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m13003a(KSDSPVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13007a(i, it);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p361ks.dsp.play.KSDSPAdapter.DSPAdapterClickListener
    /* renamed from: b */
    public void mo12995b(@NotNull Object userInfo) {
        String nickname;
        Intrinsics.m3923c(userInfo, "userInfo");
        Integer num = null;
        KSVideo kSVideo = userInfo instanceof KSVideo ? (KSVideo) userInfo : null;
        if (kSVideo != null) {
            KSDSPVideoListActivity.Companion companion = KSDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            KSUser user = kSVideo.getUser();
            if (user != null) {
                num = Integer.valueOf(user.getUid());
            }
            String valueOf = String.valueOf(num);
            KSUser user2 = kSVideo.getUser();
            String str = "";
            if (!(user2 == null || (nickname = user2.getNickname()) == null)) {
                str = nickname;
            }
            m38757b(companion.m12953a(Ca, 0, valueOf, str));
        }
    }

    /* renamed from: a */
    public static final void m13001a(KSDSPVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13013Na();
        this$0.m13012Oa();
    }

    /* renamed from: e */
    public final void m12989e(int i) {
        RecyclerView recyclerView = this.f30192ia;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            if (childCount > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    RecyclerView recyclerView2 = this.f30192ia;
                    if (recyclerView2 != null) {
                        Object tag = recyclerView2.getChildAt(i2).getTag();
                        if (tag != null) {
                            KSDSPAdapter.C4282VH vh = (KSDSPAdapter.C4282VH) tag;
                            if (vh.m13018e() == i) {
                                KSExoVideoView kSExoVideoView = this.f30193ja;
                                if (kSExoVideoView != null) {
                                    kSExoVideoView.release();
                                }
                                m12988e(this.f30193ja);
                                KSDSPAdapter kSDSPAdapter = this.f30189fa;
                                if (kSDSPAdapter != null) {
                                    String playURL = kSDSPAdapter.m13024f().get(i).getPlayURL();
                                    KSExoVideoView kSExoVideoView2 = this.f30193ja;
                                    if (kSExoVideoView2 != null) {
                                        kSExoVideoView2.setUrl(playURL);
                                    }
                                    DSPDKController dSPDKController = this.f30194ka;
                                    if (dSPDKController != null) {
                                        dSPDKController.addControlComponent(vh.m13016g(), true);
                                        vh.m13019d().addView(this.f30193ja, 0);
                                        KSExoVideoView kSExoVideoView3 = this.f30193ja;
                                        if (kSExoVideoView3 != null) {
                                            kSExoVideoView3.start();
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
                            throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPAdapter.VH");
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
    public final void m13007a(int i, List<KSVideo> list) {
        if (list.isEmpty()) {
            boolean z = this.f30190ga;
            m13012Oa();
            return;
        }
        this.f30198oa = i;
        View view = null;
        if (i == 1 || i == this.f30199pa) {
            ArrayList arrayList = new ArrayList();
            if (this.f30195la != -1) {
                Iterator<KSVideo> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it.next().getId() == this.f30197na) {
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
            KSDSPAdapter kSDSPAdapter = this.f30189fa;
            if (kSDSPAdapter != null) {
                kSDSPAdapter.m13025b(arrayList);
                View R = m38794R();
                if (R != null) {
                    view = R.findViewById(C5413R.C5417id.dsp_container);
                }
                ((ViewPager2) view).postDelayed(new Runnable() { // from class: c.c.a.g.c.m.a.a.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        KSDSPVideoFragment.m12993c(KSDSPVideoFragment.this);
                    }
                }, 500L);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        } else {
            KSDSPAdapter kSDSPAdapter2 = this.f30189fa;
            if (kSDSPAdapter2 != null) {
                kSDSPAdapter2.m13027a(list);
            } else {
                Intrinsics.m3918f("dspAdapter");
                throw null;
            }
        }
        m13012Oa();
    }

    /* renamed from: a */
    public static final void m13002a(KSDSPVideoFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        KSDSPSearchActivity.Companion companion = KSDSPSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m12983a(Ca));
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p361ks.dsp.play.KSDSPAdapter.DSPAdapterClickListener
    /* renamed from: a */
    public void mo13000a(@NotNull Object dataBeClicked) {
        Intrinsics.m3923c(dataBeClicked, "dataBeClicked");
        String str = dataBeClicked instanceof String ? (String) dataBeClicked : null;
        if (str != null) {
            KSDSPVideoListActivity.Companion companion = KSDSPVideoListActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            m38757b(companion.m12953a(Ca, 1, str, str));
        }
    }

    /* renamed from: a */
    public static final List m12999a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (((KSVideo) obj).is_ad() == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final List m12990d(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KSVideosResponse) it.getData()).getList();
    }
}
