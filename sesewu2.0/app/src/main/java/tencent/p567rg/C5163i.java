package tencent.p567rg;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouDSP;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouDSPResponse;
import com.qq.ssw.v2.nidongde.kuai_gou.dsp.player.KuaiGouExoVideoView;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1545o;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p536qg.KuaiGouApi;
import tencent.p546qq.OnRefreshListener;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouDSPVideoFragment.kt */
/* renamed from: tencent.rg.i */
/* loaded from: classes.dex */
public final class C5163i extends BaseNiDongDeFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f19906r0 = 0;

    /* renamed from: i0 */
    public KuaiGouDSPAdapter f19908i0;

    /* renamed from: j0 */
    public boolean f19909j0;

    /* renamed from: l0 */
    public RecyclerView f19911l0;

    /* renamed from: m0 */
    public KuaiGouExoVideoView f19912m0;

    /* renamed from: n0 */
    public DSPDKController f19913n0;

    /* renamed from: h0 */
    public Map<Integer, View> f19907h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f19910k0 = true;

    /* renamed from: o0 */
    public int f19914o0 = -1;

    /* renamed from: p0 */
    public int f19915p0 = 1;

    /* renamed from: q0 */
    public int f19916q0 = -1;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f19908i0 = new KuaiGouDSPAdapter(this);
        ViewPager2 viewPager2 = (ViewPager2) m3755e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        KuaiGouDSPAdapter gVar = this.f19908i0;
        if (gVar != null) {
            viewPager2.setAdapter(gVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new KuaiGouDSPVideoFragment(this));
            View childAt = ((ViewPager2) m3755e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f19911l0 = (RecyclerView) childAt;
            this.f19913n0 = new DSPDKController(m946M0());
            KuaiGouExoVideoView kuaiGouExoVideoView = new KuaiGouExoVideoView(m946M0());
            this.f19912m0 = kuaiGouExoVideoView;
            kuaiGouExoVideoView.setLooping(true);
            kuaiGouExoVideoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f19913n0;
            if (dSPDKController != null) {
                kuaiGouExoVideoView.setVideoController(dSPDKController);
                ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
                classicsHeader.m11345m(R.color.avf_bg);
                classicsHeader.m11347k(R.color.white);
                ((SmartRefreshLayout) m3755e1(R.id.refreshLayout)).m11341A(classicsHeader);
                ((SmartRefreshLayout) m3755e1(R.id.refreshLayout)).setBackgroundColor(m939Q().getColor(R.color.avf_bg));
                if (this.f19914o0 == -1) {
                    ((SmartRefreshLayout) m3755e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.rg.b
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C5163i iVar = C5163i.this;
                            int i = C5163i.f19906r0;
                            C5964j.m2153e(iVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            int i2 = iVar.f19916q0;
                            if (i2 == -1) {
                                i2 = 1;
                            }
                            iVar.m3752h1(i2);
                        }
                    };
                }
                m3752h1(this.f19915p0);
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
        this.f19907h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f19914o0 = bundle.getInt("key_activity_param_1", -1);
            C5964j.m2154d(bundle.getString("key_activity_param_2", ""), "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            bundle.getInt("key_activity_param_3", -1);
            this.f19916q0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f19916q0;
        if (i != -1) {
            this.f19915p0 = i;
        }
    }

    /* renamed from: e1 */
    public View m3755e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19907h0;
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
    public final void m3754f1() {
        ((SmartRefreshLayout) m3755e1(R.id.refreshLayout)).m11329q();
        this.f19909j0 = false;
    }

    /* renamed from: g1 */
    public final void m3753g1(int i) {
        RecyclerView recyclerView = this.f19911l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f19911l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.kuai_gou.dsp.KuaiGouDSPAdapter.VH");
                    KuaiGouDSPAdapter.C5162a aVar = (KuaiGouDSPAdapter.C5162a) tag;
                    if (aVar.f19898a == i) {
                        KuaiGouExoVideoView kuaiGouExoVideoView = this.f19912m0;
                        if (kuaiGouExoVideoView != null) {
                            kuaiGouExoVideoView.release();
                        }
                        KuaiGouExoVideoView kuaiGouExoVideoView2 = this.f19912m0;
                        if (kuaiGouExoVideoView2 != null) {
                            ViewParent parent = kuaiGouExoVideoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(kuaiGouExoVideoView2);
                            }
                        }
                        KuaiGouDSPAdapter gVar = this.f19908i0;
                        if (gVar != null) {
                            String rtmp = gVar.f19897b.get(i).getRtmp();
                            KuaiGouExoVideoView kuaiGouExoVideoView3 = this.f19912m0;
                            if (kuaiGouExoVideoView3 != null) {
                                kuaiGouExoVideoView3.setUrl(rtmp);
                            }
                            DSPDKController dSPDKController = this.f19913n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(aVar.f19901d, true);
                                aVar.f19902e.addView(this.f19912m0, 0);
                                KuaiGouExoVideoView kuaiGouExoVideoView4 = this.f19912m0;
                                if (kuaiGouExoVideoView4 != null) {
                                    kuaiGouExoVideoView4.start();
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
    public final void m3752h1(final int i) {
        if (!this.f19909j0) {
            if (i == 1) {
                this.f19910k0 = true;
            }
            if (this.f19910k0) {
                this.f19909j0 = true;
                Objects.requireNonNull(KuaiGouApi.f18161a);
                KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
                if (dVar != null) {
                    CompositeDisposable aVar = this.f9200e0;
                    String str = C1545o.f7668g;
                    C5964j.m2154d(str, "DSP_API");
                    aVar.mo1729c(dVar.m4533f(str).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.rg.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            final C5163i iVar = C5163i.this;
                            int i2 = i;
                            int i3 = C5163i.f19906r0;
                            C5964j.m2153e(iVar, "this$0");
                            List<KuaiGouDSP> data = ((KuaiGouDSPResponse) obj).getData();
                            if (data.isEmpty()) {
                                iVar.m3754f1();
                                return;
                            }
                            iVar.f19915p0 = i2;
                            if (i2 == 1 || i2 == iVar.f19916q0) {
                                KuaiGouDSPAdapter gVar = iVar.f19908i0;
                                if (gVar != null) {
                                    C5964j.m2153e(data, "data");
                                    gVar.f19897b.clear();
                                    gVar.f19897b.addAll(data);
                                    gVar.notifyDataSetChanged();
                                    ((ViewPager2) iVar.m3755e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.rg.d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C5163i iVar2 = C5163i.this;
                                            int i4 = C5163i.f19906r0;
                                            C5964j.m2153e(iVar2, "this$0");
                                            iVar2.m3753g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                KuaiGouDSPAdapter gVar2 = iVar.f19908i0;
                                if (gVar2 != null) {
                                    C5964j.m2153e(data, "data");
                                    int size = gVar2.f19897b.size();
                                    gVar2.f19897b.addAll(data);
                                    gVar2.notifyItemRangeChanged(size, gVar2.f19897b.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            iVar.m3754f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.rg.c
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C5163i iVar = C5163i.this;
                            Throwable th = (Throwable) obj;
                            int i2 = C5163i.f19906r0;
                            C5964j.m2153e(iVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            iVar.m3754f1();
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
        KuaiGouExoVideoView kuaiGouExoVideoView = this.f19912m0;
        if (kuaiGouExoVideoView != null) {
            kuaiGouExoVideoView.release();
        }
        this.f19907h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        KuaiGouExoVideoView kuaiGouExoVideoView = this.f19912m0;
        if (kuaiGouExoVideoView != null) {
            kuaiGouExoVideoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        KuaiGouExoVideoView kuaiGouExoVideoView = this.f19912m0;
        if (kuaiGouExoVideoView != null) {
            kuaiGouExoVideoView.resume();
        }
    }
}
