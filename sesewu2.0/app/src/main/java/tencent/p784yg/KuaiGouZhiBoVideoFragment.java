package tencent.p784yg;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1545o;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p536qg.KuaiGouApi;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: tencent.yg.h */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoVideoFragment extends BaseNiDongDeFragment {

    /* renamed from: s0 */
    public static final C7008a f26518s0 = new C7008a(null);

    /* renamed from: j0 */
    public KuaiGouZhiBoVideoAdapter f26521j0;

    /* renamed from: k0 */
    public boolean f26522k0;

    /* renamed from: m0 */
    public RecyclerView f26524m0;

    /* renamed from: n0 */
    public VideoView<ExoMediaPlayer> f26525n0;

    /* renamed from: o0 */
    public DSPDKController f26526o0;

    /* renamed from: h0 */
    public Map<Integer, View> f26519h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public boolean f26520i0 = true;

    /* renamed from: l0 */
    public boolean f26523l0 = true;

    /* renamed from: p0 */
    public String f26527p0 = "";

    /* renamed from: q0 */
    public int f26528q0 = 1;

    /* renamed from: r0 */
    public int f26529r0 = -1;

    /* compiled from: KuaiGouZhiBoVideoFragment.kt */
    /* renamed from: tencent.yg.h$a */
    /* loaded from: classes.dex */
    public static final class C7008a {
        public C7008a(DefaultConstructorMarker fVar) {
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
        this.f26521j0 = new KuaiGouZhiBoVideoAdapter(this);
        ViewPager2 viewPager2 = (ViewPager2) m539e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        KuaiGouZhiBoVideoAdapter gVar = this.f26521j0;
        if (gVar != null) {
            viewPager2.setAdapter(gVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C7009i(this));
            View childAt = ((ViewPager2) m539e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f26524m0 = (RecyclerView) childAt;
            this.f26526o0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f26525n0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f26526o0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m539e1(R.id.refreshLayout)).f3268B = false;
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
        this.f26519h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f26527p0 = string;
            bundle.getInt("key_activity_param_3", -1);
            this.f26529r0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f26529r0;
        if (i != -1) {
            this.f26528q0 = i;
        }
    }

    /* renamed from: e1 */
    public View m539e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26519h0;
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
    public final void m538f1() {
        ((SmartRefreshLayout) m539e1(R.id.refreshLayout)).m11329q();
        this.f26522k0 = false;
    }

    /* renamed from: g1 */
    public final void m537g1(int i) {
        RecyclerView recyclerView = this.f26524m0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f26524m0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.kuai_gou.zhibo.actor.KuaiGouZhiBoVideoAdapter.VH");
                    KuaiGouZhiBoVideoAdapter.C7007a aVar = (KuaiGouZhiBoVideoAdapter.C7007a) tag;
                    if (aVar.f26509a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f26525n0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f26525n0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        KuaiGouZhiBoVideoAdapter gVar = this.f26521j0;
                        if (gVar != null) {
                            String rtmp = gVar.f26508b.get(i).getRtmp();
                            VideoView<ExoMediaPlayer> videoView3 = this.f26525n0;
                            if (videoView3 != null) {
                                videoView3.setUrl(rtmp);
                            }
                            DSPDKController dSPDKController = this.f26526o0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(aVar.f26512d, true);
                                aVar.f26513e.addView(this.f26525n0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f26525n0;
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
    public final void m536h1(final int i) {
        if (!this.f26522k0) {
            if (i == 1) {
                this.f26523l0 = true;
            }
            if (this.f26523l0) {
                this.f26522k0 = true;
                StringBuilder sb = new StringBuilder();
                sb.append(C1545o.f7670i);
                sb.append('/');
                String M = outline.m3653M(sb, this.f26527p0, ".json");
                Objects.requireNonNull(KuaiGouApi.f18161a);
                KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
                if (dVar != null) {
                    this.f9200e0.mo1729c(dVar.m4534e(M).m3712c(C7004c.f26502a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yg.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            final KuaiGouZhiBoVideoFragment hVar = KuaiGouZhiBoVideoFragment.this;
                            int i2 = i;
                            List list = (List) obj;
                            KuaiGouZhiBoVideoFragment.C7008a aVar = KuaiGouZhiBoVideoFragment.f26518s0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                hVar.m538f1();
                                return;
                            }
                            hVar.f26528q0 = i2;
                            if (i2 == 1 || i2 == hVar.f26529r0) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(list);
                                KuaiGouZhiBoVideoAdapter gVar = hVar.f26521j0;
                                if (gVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    gVar.f26508b.clear();
                                    gVar.f26508b.addAll(arrayList);
                                    gVar.notifyDataSetChanged();
                                    ((ViewPager2) hVar.m539e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.yg.d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            KuaiGouZhiBoVideoFragment hVar2 = KuaiGouZhiBoVideoFragment.this;
                                            KuaiGouZhiBoVideoFragment.C7008a aVar2 = KuaiGouZhiBoVideoFragment.f26518s0;
                                            C5964j.m2153e(hVar2, "this$0");
                                            hVar2.m537g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                KuaiGouZhiBoVideoAdapter gVar2 = hVar.f26521j0;
                                if (gVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = gVar2.f26508b.size();
                                    gVar2.f26508b.addAll(list);
                                    gVar2.notifyItemRangeChanged(size, gVar2.f26508b.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            hVar.m538f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.yg.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            KuaiGouZhiBoVideoFragment hVar = KuaiGouZhiBoVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            KuaiGouZhiBoVideoFragment.C7008a aVar = KuaiGouZhiBoVideoFragment.f26518s0;
                            C5964j.m2153e(hVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            hVar.m538f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f26525n0;
        if (videoView != null) {
            videoView.release();
        }
        this.f26519h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f26525n0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        if (this.f26520i0) {
            this.f26520i0 = false;
            m536h1(this.f26528q0);
        }
        VideoView<ExoMediaPlayer> videoView = this.f26525n0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
