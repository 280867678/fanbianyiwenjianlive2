package tencent.p631ti;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.maomi.dsp.video_list.MaoMiDSPVideoListActivity;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPUser;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiRecommendDSPRequest;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiUserDSPRequest;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p538qi.MMApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: tencent.ti.k */
/* loaded from: classes.dex */
public final class MaoMiDSPVideoFragment extends BaseNiDongDeFragment implements MaoMiDSPAdapter.AbstractC5506a {

    /* renamed from: v0 */
    public static final C5508a f20809v0 = new C5508a(null);

    /* renamed from: i0 */
    public MaoMiDSPAdapter f20811i0;

    /* renamed from: j0 */
    public boolean f20812j0;

    /* renamed from: l0 */
    public RecyclerView f20814l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f20815m0;

    /* renamed from: n0 */
    public DSPDKController f20816n0;

    /* renamed from: h0 */
    public Map<Integer, View> f20810h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f20813k0 = true;

    /* renamed from: o0 */
    public int f20817o0 = -1;

    /* renamed from: p0 */
    public String f20818p0 = "";

    /* renamed from: q0 */
    public int f20819q0 = -1;

    /* renamed from: r0 */
    public int f20820r0 = 1;

    /* renamed from: s0 */
    public int f20821s0 = -1;

    /* renamed from: t0 */
    public int f20822t0 = -1;

    /* renamed from: u0 */
    public final Map<String, String> f20823u0 = new LinkedHashMap();

    /* compiled from: MaoMiDSPVideoFragment.kt */
    /* renamed from: tencent.ti.k$a */
    /* loaded from: classes.dex */
    public static final class C5508a {
        public C5508a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final MaoMiDSPVideoFragment m3301a(int i, String str, int i2, int i3) {
            C5964j.m2153e(str, "requestParams");
            MaoMiDSPVideoFragment kVar = new MaoMiDSPVideoFragment();
            Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
            e.putInt("key_activity_param_3", i2);
            e.putInt("key_activity_param_4", i3);
            kVar.m936R0(e);
            return kVar;
        }
    }

    public MaoMiDSPVideoFragment() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f20811i0 = new MaoMiDSPAdapter(this, this);
        ViewPager2 viewPager2 = (ViewPager2) m3305e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        MaoMiDSPAdapter jVar = this.f20811i0;
        if (jVar != null) {
            viewPager2.setAdapter(jVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C5509l(this));
            View childAt = ((ViewPager2) m3305e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f20814l0 = (RecyclerView) childAt;
            this.f20816n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f20815m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f20816n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m3305e1(R.id.refreshLayout)).f3268B = false;
                m3302h1(this.f20820r0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p631ti.MaoMiDSPAdapter.AbstractC5506a
    /* renamed from: b */
    public void mo3306b(Object obj) {
        C5964j.m2153e(obj, "userInfo");
        if (this.f20817o0 == -1) {
            MaoMiDSPUser maoMiDSPUser = obj instanceof MaoMiDSPUser ? (MaoMiDSPUser) obj : null;
            if (maoMiDSPUser != null) {
                ActivityC6903p K0 = m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                String valueOf = String.valueOf(maoMiDSPUser.getId());
                String nickname = maoMiDSPUser.getNickname();
                C5964j.m2153e(K0, "activity");
                C5964j.m2153e(valueOf, "param");
                C5964j.m2153e(nickname, "navTitle");
                Intent intent = new Intent(K0, MaoMiDSPVideoListActivity.class);
                intent.putExtra("key_activity_param_1", 0);
                intent.putExtra("key_activity_param_2", valueOf);
                intent.putExtra("key_activity_param_3", nickname);
                m926W0(intent);
            }
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20810h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f20823u0.clear();
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f20817o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f20818p0 = string;
            this.f20819q0 = bundle.getInt("key_activity_param_3", -1);
            this.f20821s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f20821s0;
        if (i != -1) {
            this.f20820r0 = i;
        }
    }

    /* renamed from: e1 */
    public View m3305e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20810h0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: f1 */
    public final void m3304f1() {
        ((SmartRefreshLayout) m3305e1(R.id.refreshLayout)).m11329q();
        this.f20812j0 = false;
    }

    /* renamed from: g1 */
    public final void m3303g1() {
        RecyclerView recyclerView = this.f20814l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i = 0;
            while (i < childCount) {
                i++;
                RecyclerView recyclerView2 = this.f20814l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.maomi.dsp.video.MaoMiDSPAdapter.VH");
                    MaoMiDSPAdapter.C5507b bVar = (MaoMiDSPAdapter.C5507b) tag;
                    if (bVar.f20800a == this.f20822t0) {
                        VideoView<ExoMediaPlayer> videoView = this.f20815m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f20815m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        MaoMiDSPAdapter jVar = this.f20811i0;
                        if (jVar != null) {
                            MaoMiDSPVideo maoMiDSPVideo = jVar.f20799c.get(this.f20822t0);
                            VideoView<ExoMediaPlayer> videoView3 = this.f20815m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(maoMiDSPVideo.getVideo(), this.f20823u0);
                            }
                            DSPDKController dSPDKController = this.f20816n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f20803d, true);
                                bVar.f20804e.addView(this.f20815m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f20815m0;
                                if (videoView4 != null) {
                                    videoView4.start();
                                    return;
                                }
                                return;
                            }
                            C5964j.m2147k("mController");
                            throw null;
                        }
                        C5964j.m2147k("dspAdapter");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("mViewPagerImpl");
                    throw null;
                }
            }
            return;
        }
        C5964j.m2147k("mViewPagerImpl");
        throw null;
    }

    /* renamed from: h1 */
    public final void m3302h1(final int i) {
        Single kVar;
        if (!this.f20812j0) {
            if (i == 1) {
                this.f20813k0 = true;
            }
            if (this.f20813k0) {
                this.f20812j0 = true;
                MMApi.C4647a aVar = MMApi.f18193a;
                Objects.requireNonNull(aVar);
                if (MMApi.C4647a.f18195b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    if (this.f20817o0 == 0) {
                        MaoMiUserDSPRequest maoMiUserDSPRequest = new MaoMiUserDSPRequest(null, null, 0, i, 0, 0, Integer.parseInt(this.f20818p0), 55, null);
                        Objects.requireNonNull(aVar);
                        MMApi eVar = MMApi.C4647a.f18195b;
                        C5964j.m2155c(eVar);
                        String s = OkHttpUtils.m3776s(this.f9202g0.m5363h(maoMiUserDSPRequest));
                        C5964j.m2154d(s, "encrypt(gson.toJson(request))");
                        kVar = eVar.m4507g(s).m3712c(C5504g.f20794a);
                        C5964j.m2154d(kVar, "{\n                //点击用户…          }\n            }");
                    } else {
                        MaoMiRecommendDSPRequest maoMiRecommendDSPRequest = new MaoMiRecommendDSPRequest(null, null, i, 0, 0, 27, null);
                        Objects.requireNonNull(aVar);
                        MMApi eVar2 = MMApi.C4647a.f18195b;
                        C5964j.m2155c(eVar2);
                        String s2 = OkHttpUtils.m3776s(this.f9202g0.m5363h(maoMiRecommendDSPRequest));
                        C5964j.m2154d(s2, "encrypt(gson.toJson(request))");
                        kVar = eVar2.m4510d(s2).m3712c(C5503f.f20793a);
                        C5964j.m2154d(kVar, "{\n                val re…          }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3712c(C5500c.f20789a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ti.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i2;
                            final MaoMiDSPVideoFragment kVar2 = MaoMiDSPVideoFragment.this;
                            int i3 = i;
                            List list = (List) obj;
                            MaoMiDSPVideoFragment.C5508a aVar3 = MaoMiDSPVideoFragment.f20809v0;
                            C5964j.m2153e(kVar2, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                kVar2.m3304f1();
                                return;
                            }
                            kVar2.f20820r0 = i3;
                            if (i3 == 1 || i3 == kVar2.f20821s0) {
                                ArrayList arrayList = new ArrayList();
                                if (kVar2.f20817o0 != -1) {
                                    Iterator it = list.iterator();
                                    int i4 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i2 = -1;
                                            break;
                                        }
                                        if (((MaoMiDSPVideo) it.next()).getId() == kVar2.f20819q0) {
                                            i2 = i4;
                                            break;
                                        }
                                        i4++;
                                    }
                                    if (i2 == -1 || i2 == 0) {
                                        arrayList.addAll(list);
                                    } else {
                                        outline.m3600t0(list, outline.m3610o0(list, i2, arrayList, 0, i2, i2, 1), arrayList);
                                    }
                                } else {
                                    arrayList.addAll(list);
                                }
                                MaoMiDSPAdapter jVar = kVar2.f20811i0;
                                if (jVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    jVar.f20799c.clear();
                                    jVar.f20799c.addAll(arrayList);
                                    jVar.notifyDataSetChanged();
                                    ((ViewPager2) kVar2.m3305e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.ti.h
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            MaoMiDSPVideoFragment kVar3 = MaoMiDSPVideoFragment.this;
                                            MaoMiDSPVideoFragment.C5508a aVar4 = MaoMiDSPVideoFragment.f20809v0;
                                            C5964j.m2153e(kVar3, "this$0");
                                            kVar3.f20822t0 = 0;
                                            kVar3.m3303g1();
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                MaoMiDSPAdapter jVar2 = kVar2.f20811i0;
                                if (jVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = jVar2.f20799c.size();
                                    jVar2.f20799c.addAll(list);
                                    jVar2.notifyItemRangeChanged(size, jVar2.f20799c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            kVar2.m3304f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.ti.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            MaoMiDSPVideoFragment kVar2 = MaoMiDSPVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            MaoMiDSPVideoFragment.C5508a aVar3 = MaoMiDSPVideoFragment.f20809v0;
                            C5964j.m2153e(kVar2, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            kVar2.m3304f1();
                        }
                    }));
                }
            }
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        VideoView<ExoMediaPlayer> videoView = this.f20815m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f20810h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f20815m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f20815m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
