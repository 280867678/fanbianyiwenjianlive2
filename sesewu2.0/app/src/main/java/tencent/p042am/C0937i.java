package tencent.p042am;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeRecommendVideosResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import tencent.p105cm.TianMeiFakeHandler;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p546qq.OnRefreshListener;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p820zl.TianMeiFakeApi;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: TianMeiFakeDSPVideoFragment.kt */
/* renamed from: tencent.am.i */
/* loaded from: classes.dex */
public final class C0937i extends BaseNiDongDeFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f5581r0 = 0;

    /* renamed from: i0 */
    public TianMeiFakeDSPAdapter f5583i0;

    /* renamed from: j0 */
    public boolean f5584j0;

    /* renamed from: l0 */
    public RecyclerView f5586l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f5587m0;

    /* renamed from: n0 */
    public DSPDKController f5588n0;

    /* renamed from: h0 */
    public Map<Integer, View> f5582h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f5585k0 = true;

    /* renamed from: o0 */
    public int f5589o0 = -1;

    /* renamed from: p0 */
    public int f5590p0 = 1;

    /* renamed from: q0 */
    public int f5591q0 = -1;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f5583i0 = new TianMeiFakeDSPAdapter(this);
        ViewPager2 viewPager2 = (ViewPager2) m9864e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        TianMeiFakeDSPAdapter gVar = this.f5583i0;
        if (gVar != null) {
            viewPager2.setAdapter(gVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new TianMeiFakeDSPVideoFragment(this));
            View childAt = ((ViewPager2) m9864e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f5586l0 = (RecyclerView) childAt;
            this.f5588n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f5587m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f5588n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
                classicsHeader.m11345m(R.color.avf_bg);
                classicsHeader.m11347k(R.color.white);
                ((SmartRefreshLayout) m9864e1(R.id.refreshLayout)).m11341A(classicsHeader);
                ((SmartRefreshLayout) m9864e1(R.id.refreshLayout)).setBackgroundColor(m939Q().getColor(R.color.avf_bg));
                if (this.f5589o0 == -1) {
                    ((SmartRefreshLayout) m9864e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.am.d
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C0937i iVar = C0937i.this;
                            int i = C0937i.f5581r0;
                            C5964j.m2153e(iVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            int i2 = iVar.f5591q0;
                            if (i2 == -1) {
                                i2 = 1;
                            }
                            iVar.m9861h1(i2);
                        }
                    };
                }
                m9861h1(this.f5590p0);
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
        this.f5582h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f5589o0 = bundle.getInt("key_activity_param_1", -1);
            C5964j.m2154d(bundle.getString("key_activity_param_2", ""), "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            bundle.getInt("key_activity_param_3", -1);
            this.f5591q0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f5591q0;
        if (i != -1) {
            this.f5590p0 = i;
        }
    }

    /* renamed from: e1 */
    public View m9864e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5582h0;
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
    public final void m9863f1() {
        ((SmartRefreshLayout) m9864e1(R.id.refreshLayout)).m11329q();
        this.f5584j0 = false;
    }

    /* renamed from: g1 */
    public final void m9862g1(int i) {
        RecyclerView recyclerView = this.f5586l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f5586l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPAdapter.VH");
                    TianMeiFakeDSPAdapter.C0936a aVar = (TianMeiFakeDSPAdapter.C0936a) tag;
                    if (aVar.f5573a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f5587m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f5587m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        TianMeiFakeDSPAdapter gVar = this.f5583i0;
                        if (gVar != null) {
                            String link = gVar.f5572b.get(i).getLink();
                            VideoView<ExoMediaPlayer> videoView3 = this.f5587m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(link, TianMeiFakeHandler.f6988a.m9340c());
                            }
                            DSPDKController dSPDKController = this.f5588n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(aVar.f5576d, true);
                                aVar.f5577e.addView(this.f5587m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f5587m0;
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
    public final void m9861h1(final int i) {
        if (!this.f5584j0) {
            if (i == 1) {
                this.f5585k0 = true;
            }
            if (this.f5585k0) {
                this.f5584j0 = true;
                Objects.requireNonNull(TianMeiFakeApi.f27558a);
                TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
                if (iVar != null) {
                    this.f9200e0.mo1729c(iVar.m71k(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("limit", "100")))).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.am.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            final C0937i iVar2 = C0937i.this;
                            int i2 = i;
                            int i3 = C0937i.f5581r0;
                            C5964j.m2153e(iVar2, "this$0");
                            List<TianMeiFakeVideo> list = ((TianMeiFakeRecommendVideosResponse) ((TianMeiFakeResponse) obj).getData()).getList();
                            if (list.isEmpty()) {
                                iVar2.m9863f1();
                                return;
                            }
                            iVar2.f5590p0 = i2;
                            if (i2 == 1 || i2 == iVar2.f5591q0) {
                                TianMeiFakeDSPAdapter gVar = iVar2.f5583i0;
                                if (gVar != null) {
                                    C5964j.m2153e(list, "data");
                                    gVar.f5572b.clear();
                                    gVar.f5572b.addAll(list);
                                    gVar.notifyDataSetChanged();
                                    ((ViewPager2) iVar2.m9864e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.am.c
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C0937i iVar3 = C0937i.this;
                                            int i4 = C0937i.f5581r0;
                                            C5964j.m2153e(iVar3, "this$0");
                                            iVar3.m9862g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                TianMeiFakeDSPAdapter gVar2 = iVar2.f5583i0;
                                if (gVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = gVar2.f5572b.size();
                                    gVar2.f5572b.addAll(list);
                                    gVar2.notifyItemRangeChanged(size, gVar2.f5572b.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            iVar2.m9863f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.am.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C0937i iVar2 = C0937i.this;
                            Throwable th = (Throwable) obj;
                            int i2 = C0937i.f5581r0;
                            C5964j.m2153e(iVar2, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            iVar2.m9863f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f5587m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f5582h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f5587m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f5587m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
