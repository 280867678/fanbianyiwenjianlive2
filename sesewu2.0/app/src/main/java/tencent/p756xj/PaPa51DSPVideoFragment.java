package tencent.p756xj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.xiangyao.search.XiangYaoDSPSearchActivity;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: tencent.xj.h */
/* loaded from: classes.dex */
public final class PaPa51DSPVideoFragment extends BaseNiDongDeFragment {

    /* renamed from: s0 */
    public static final C6794a f25484s0 = new C6794a(null);

    /* renamed from: j0 */
    public PaPa51DSPAdapter f25487j0;

    /* renamed from: k0 */
    public boolean f25488k0;

    /* renamed from: m0 */
    public RecyclerView f25490m0;

    /* renamed from: n0 */
    public VideoView<ExoMediaPlayer> f25491n0;

    /* renamed from: o0 */
    public DSPDKController f25492o0;

    /* renamed from: h0 */
    public Map<Integer, View> f25485h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public boolean f25486i0 = true;

    /* renamed from: l0 */
    public boolean f25489l0 = true;

    /* renamed from: p0 */
    public int f25493p0 = -1;

    /* renamed from: q0 */
    public int f25494q0 = 1;

    /* renamed from: r0 */
    public int f25495r0 = -1;

    /* compiled from: PaPa51DSPVideoFragment.kt */
    /* renamed from: tencent.xj.h$a */
    /* loaded from: classes.dex */
    public static final class C6794a {
        public C6794a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public static PaPa51DSPVideoFragment m1228a(C6794a aVar, int i, String str, int i2, int i3, int i4) {
            if ((i4 & 1) != 0) {
                i = -1;
            }
            String str2 = (i4 & 2) != 0 ? "" : null;
            if ((i4 & 4) != 0) {
                i2 = -1;
            }
            if ((i4 & 8) != 0) {
                i3 = -1;
            }
            C5964j.m2153e(str2, "requestParams");
            PaPa51DSPVideoFragment hVar = new PaPa51DSPVideoFragment();
            Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str2);
            e.putInt("key_activity_param_3", i2);
            e.putInt("key_activity_param_4", i3);
            hVar.m936R0(e);
            return hVar;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f25487j0 = new PaPa51DSPAdapter(this);
        if (this.f25493p0 == -1) {
            ((ImageView) m1232e1(R.id.icon_dsp_search)).setVisibility(0);
            ((ImageView) m1232e1(R.id.icon_dsp_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.xj.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaPa51DSPVideoFragment hVar = PaPa51DSPVideoFragment.this;
                    PaPa51DSPVideoFragment.C6794a aVar = PaPa51DSPVideoFragment.f25484s0;
                    C5964j.m2153e(hVar, "this$0");
                    ActivityC6903p K0 = hVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    hVar.m926W0(new Intent(K0, XiangYaoDSPSearchActivity.class));
                }
            });
        }
        ViewPager2 viewPager2 = (ViewPager2) m1232e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        PaPa51DSPAdapter gVar = this.f25487j0;
        if (gVar != null) {
            viewPager2.setAdapter(gVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C6795i(this));
            View childAt = ((ViewPager2) m1232e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f25490m0 = (RecyclerView) childAt;
            this.f25492o0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f25491n0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f25492o0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m1232e1(R.id.refreshLayout)).f3268B = false;
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f25485h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f25493p0 = bundle.getInt("key_activity_param_1", -1);
            C5964j.m2154d(bundle.getString("key_activity_param_2", ""), "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            bundle.getInt("key_activity_param_3", -1);
            this.f25495r0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f25495r0;
        if (i != -1) {
            this.f25494q0 = i;
        }
    }

    /* renamed from: e1 */
    public View m1232e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25485h0;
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
    public final void m1231f1() {
        ((SmartRefreshLayout) m1232e1(R.id.refreshLayout)).m11329q();
        this.f25488k0 = false;
    }

    /* renamed from: g1 */
    public final void m1230g1(int i) {
        RecyclerView recyclerView = this.f25490m0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f25490m0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.papa51.dsp.video.PaPa51DSPAdapter.VH");
                    PaPa51DSPAdapter.C6793a aVar = (PaPa51DSPAdapter.C6793a) tag;
                    if (aVar.f25475a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f25491n0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f25491n0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        PaPa51DSPAdapter gVar = this.f25487j0;
                        if (gVar != null) {
                            String videoUrl = gVar.f25474b.get(i).getVideoUrl();
                            VideoView<ExoMediaPlayer> videoView3 = this.f25491n0;
                            if (videoView3 != null) {
                                videoView3.setUrl(videoUrl);
                            }
                            DSPDKController dSPDKController = this.f25492o0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(aVar.f25478d, true);
                                aVar.f25479e.addView(this.f25491n0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f25491n0;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1229h1(final int r15) {
        /*
            r14 = this;
            boolean r0 = r14.f25488k0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            if (r15 != r0) goto La
            r14.f25489l0 = r0
        La:
            boolean r1 = r14.f25489l0
            if (r1 != 0) goto Lf
            return
        Lf:
            r14.f25488k0 = r0
            tencent.vj.i$a r1 = tencent.p694vj.PaPa51Api.f22663a
            java.util.Objects.requireNonNull(r1)
            tencent.vj.i r2 = tencent.p694vj.PaPa51Api.C5905a.f22665b
            if (r2 != 0) goto L1b
            goto L82
        L1b:
            tencent.tr.a r2 = r14.f9200e0
            int r3 = r14.f25493p0
            r4 = 2
            java.lang.String r5 = ""
            if (r3 == r4) goto L2c
            r4 = 3
            if (r3 == r4) goto L29
            r11 = r5
            goto L2f
        L29:
            java.lang.String r4 = "play"
            goto L2e
        L2c:
            java.lang.String r4 = "new"
        L2e:
            r11 = r4
        L2f:
            if (r3 != r0) goto L33
            java.lang.String r5 = "star"
        L33:
            r12 = r5
            java.util.Objects.requireNonNull(r1)
            tencent.vj.i r6 = tencent.p694vj.PaPa51Api.C5905a.f22665b
            tencent.p703vs.C5964j.m2155c(r6)
            java.lang.String r7 = tencent.p127dc.C1514a0.f7514d
            java.lang.String r0 = "CHANNEL_APK"
            tencent.p703vs.C5964j.m2154d(r7, r0)
            r8 = 10
            java.lang.String r10 = tencent.p127dc.C1514a0.f7515e
            java.lang.String r0 = "PLATFORM"
            tencent.p703vs.C5964j.m2154d(r10, r0)
            java.lang.String r13 = tencent.p127dc.C1514a0.f7516f
            java.lang.String r0 = "VERSION"
            tencent.p703vs.C5964j.m2154d(r13, r0)
            r9 = r15
            tencent.rr.k r0 = r6.m2192g(r7, r8, r9, r10, r11, r12, r13)
            tencent.xj.f r1 = tencent.p756xj.C6792f.f25472a
            tencent.rr.k r0 = r0.m3712c(r1)
            java.lang.String r1 = "PaPa51Api.api!!.fetchDSP…   ).map { it.data.rows }"
            tencent.p703vs.C5964j.m2154d(r0, r1)
            tencent.rr.j r1 = tencent.p362ks.Schedulers.f12965b
            tencent.rr.k r0 = r0.m3707h(r1)
            tencent.rr.j r1 = tencent.p609sr.AndroidSchedulers.m3436a()
            tencent.rr.k r0 = r0.m3710e(r1)
            tencent.xj.c r1 = new tencent.xj.c
            r1.<init>()
            tencent.xj.e r15 = new tencent.xj.e
            r15.<init>()
            tencent.tr.b r15 = r0.m3709f(r1, r15)
            r2.mo1729c(r15)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p756xj.PaPa51DSPVideoFragment.m1229h1(int):void");
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        VideoView<ExoMediaPlayer> videoView = this.f25491n0;
        if (videoView != null) {
            videoView.release();
        }
        this.f25485h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f25491n0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        if (this.f25486i0) {
            this.f25486i0 = false;
            m1229h1(this.f25494q0);
        }
        VideoView<ExoMediaPlayer> videoView = this.f25491n0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
