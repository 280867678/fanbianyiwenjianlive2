package tencent.p823zo;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSP;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSPListResponse;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p792yo.YJApi;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: YJDSPVideoFragment.kt */
/* renamed from: tencent.zo.k */
/* loaded from: classes.dex */
public final class C7284k extends BaseNiDongDeFragment implements YJDSPAdapter.AbstractC7282a {

    /* renamed from: r0 */
    public static final /* synthetic */ int f27601r0 = 0;

    /* renamed from: i0 */
    public YJDSPAdapter f27603i0;

    /* renamed from: j0 */
    public boolean f27604j0;

    /* renamed from: l0 */
    public RecyclerView f27606l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f27607m0;

    /* renamed from: n0 */
    public DSPDKController f27608n0;

    /* renamed from: h0 */
    public Map<Integer, View> f27602h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f27605k0 = true;

    /* renamed from: o0 */
    public int f27609o0 = -1;

    /* renamed from: p0 */
    public int f27610p0 = 1;

    /* renamed from: q0 */
    public int f27611q0 = -1;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f27603i0 = new YJDSPAdapter(this, this);
        ViewPager2 viewPager2 = (ViewPager2) m43e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        YJDSPAdapter iVar = this.f27603i0;
        if (iVar != null) {
            viewPager2.setAdapter(iVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new YJDSPVideoFragment(this));
            View childAt = ((ViewPager2) m43e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f27606l0 = (RecyclerView) childAt;
            this.f27608n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f27607m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f27608n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
                classicsHeader.m11345m(R.color.avf_bg);
                classicsHeader.m11347k(R.color.white);
                ((SmartRefreshLayout) m43e1(R.id.refreshLayout)).m11341A(classicsHeader);
                ((SmartRefreshLayout) m43e1(R.id.refreshLayout)).setBackgroundColor(m939Q().getColor(R.color.avf_bg));
                if (this.f27609o0 == -1) {
                    ((SmartRefreshLayout) m43e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.zo.c
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C7284k kVar = C7284k.this;
                            int i = C7284k.f27601r0;
                            C5964j.m2153e(kVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            int i2 = kVar.f27611q0;
                            if (i2 == -1) {
                                i2 = 1;
                            }
                            kVar.m40h1(i2);
                        }
                    };
                }
                m40h1(this.f27610p0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p823zo.YJDSPAdapter.AbstractC7282a
    /* renamed from: c */
    public void mo46c(Object obj) {
        C5964j.m2153e(obj, "video");
        YJDSP yjdsp = (YJDSP) obj;
        if (yjdsp != null) {
            VideoDetailsActivityV2.m11432D(m946M0(), new Video(yjdsp.getParam(), yjdsp.getTitle(), yjdsp.getCover(), "", EnumC4689a.YaoJing.serviceName, ""), Boolean.FALSE, null);
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27602h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f27609o0 = bundle.getInt("key_activity_param_1", -1);
            C5964j.m2154d(bundle.getString("key_activity_param_2", ""), "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            bundle.getInt("key_activity_param_3", -1);
            this.f27611q0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f27611q0;
        if (i != -1) {
            this.f27610p0 = i;
        }
    }

    /* renamed from: e1 */
    public View m43e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27602h0;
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
    public final void m42f1() {
        ((SmartRefreshLayout) m43e1(R.id.refreshLayout)).m11329q();
        this.f27604j0 = false;
    }

    /* renamed from: g1 */
    public final void m41g1(int i) {
        RecyclerView recyclerView = this.f27606l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f27606l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.yaojing.dsp.YJDSPAdapter.VH");
                    YJDSPAdapter.C7283b bVar = (YJDSPAdapter.C7283b) tag;
                    if (bVar.f27592a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f27607m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f27607m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        YJDSPAdapter iVar = this.f27603i0;
                        if (iVar != null) {
                            String videoUrl = iVar.f27591c.get(i).getVideoUrl();
                            VideoView<ExoMediaPlayer> videoView3 = this.f27607m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(videoUrl, C4211b.m5263h(new Tuples("User-Agent", " Lavf/57.83.100")));
                            }
                            DSPDKController dSPDKController = this.f27608n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f27595d, true);
                                bVar.f27596e.addView(this.f27607m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f27607m0;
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
    public final void m40h1(final int i) {
        if (!this.f27604j0) {
            if (i == 1) {
                this.f27605k0 = true;
            }
            if (this.f27605k0) {
                this.f27604j0 = true;
                Objects.requireNonNull(YJApi.f26635a);
                YJApi iVar = YJApi.C7078a.f26637b;
                if (iVar != null) {
                    CompositeDisposable aVar = this.f9200e0;
                    TreeMap treeMap = new TreeMap();
                    XJUtil.m3474d(treeMap);
                    C5964j.m2154d(treeMap, "buildRequestParam(TreeMap())");
                    aVar.mo1729c(iVar.m497c(treeMap).m3712c(C7280f.f27586a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zo.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            final C7284k kVar = C7284k.this;
                            int i2 = i;
                            int i3 = C7284k.f27601r0;
                            C5964j.m2153e(kVar, "this$0");
                            List<YJDSP> list = ((YJDSPListResponse) obj).getList();
                            if (list.isEmpty()) {
                                kVar.m42f1();
                                return;
                            }
                            kVar.f27610p0 = i2;
                            if (i2 == 1 || i2 == kVar.f27611q0) {
                                YJDSPAdapter iVar2 = kVar.f27603i0;
                                if (iVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    iVar2.f27591c.clear();
                                    iVar2.f27591c.addAll(list);
                                    iVar2.notifyDataSetChanged();
                                    ((ViewPager2) kVar.m43e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.zo.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C7284k kVar2 = C7284k.this;
                                            int i4 = C7284k.f27601r0;
                                            C5964j.m2153e(kVar2, "this$0");
                                            kVar2.m41g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                YJDSPAdapter iVar3 = kVar.f27603i0;
                                if (iVar3 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = iVar3.f27591c.size();
                                    iVar3.f27591c.addAll(list);
                                    iVar3.notifyItemRangeChanged(size, iVar3.f27591c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            kVar.m42f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.zo.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C7284k kVar = C7284k.this;
                            Throwable th = (Throwable) obj;
                            int i2 = C7284k.f27601r0;
                            C5964j.m2153e(kVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            kVar.m42f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f27607m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f27602h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f27607m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f27607m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
