package tencent.p100ch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.qq.ssw.v2.nidongde.lailiao.search.LaiLiaoDSPSearchActivity;
import com.qq.ssw.v2.nidongde.lailiao.video_list.LaiLiaoDSPVideoListActivity;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p037ah.LaiLiaoApi;
import tencent.p127dc.C1549q;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* compiled from: LaiLiaoDSPVideoFragment.kt */
/* renamed from: tencent.ch.n */
/* loaded from: classes.dex */
public final class C1378n extends BaseNiDongDeFragment implements LaiLiaoDSPAdapter.AbstractC1376a {

    /* renamed from: t0 */
    public static final /* synthetic */ int f6864t0 = 0;

    /* renamed from: i0 */
    public LaiLiaoDSPAdapter f6866i0;

    /* renamed from: j0 */
    public boolean f6867j0;

    /* renamed from: l0 */
    public RecyclerView f6869l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f6870m0;

    /* renamed from: n0 */
    public DSPDKController f6871n0;

    /* renamed from: h0 */
    public Map<Integer, View> f6865h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f6868k0 = true;

    /* renamed from: o0 */
    public int f6872o0 = -1;

    /* renamed from: p0 */
    public String f6873p0 = "";

    /* renamed from: q0 */
    public String f6874q0 = "";

    /* renamed from: r0 */
    public int f6875r0 = 1;

    /* renamed from: s0 */
    public int f6876s0 = -1;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p100ch.LaiLiaoDSPAdapter.AbstractC1376a
    /* renamed from: a */
    public void mo9373a(Object obj) {
        C5964j.m2153e(obj, "dataBeClicked");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            C5964j.m2153e(K0, "activity");
            C5964j.m2153e(str, "param");
            C5964j.m2153e(str, "navTitle");
            Intent intent = new Intent(K0, LaiLiaoDSPVideoListActivity.class);
            intent.putExtra("key_activity_param_1", 1);
            intent.putExtra("key_activity_param_2", str);
            intent.putExtra("key_activity_param_3", str);
            m926W0(intent);
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f6866i0 = new LaiLiaoDSPAdapter(this, this);
        if (this.f6872o0 == -1) {
            ((ImageView) m9372e1(R.id.icon_dsp_search)).setVisibility(0);
            ((ImageView) m9372e1(R.id.icon_dsp_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ch.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1378n nVar = C1378n.this;
                    int i = C1378n.f6864t0;
                    C5964j.m2153e(nVar, "this$0");
                    ActivityC6903p K0 = nVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    nVar.m926W0(new Intent(K0, LaiLiaoDSPSearchActivity.class));
                }
            });
        }
        ViewPager2 viewPager2 = (ViewPager2) m9372e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        LaiLiaoDSPAdapter lVar = this.f6866i0;
        if (lVar != null) {
            viewPager2.setAdapter(lVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new LaiLiaoDSPVideoFragment(this));
            View childAt = ((ViewPager2) m9372e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f6869l0 = (RecyclerView) childAt;
            this.f6871n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f6870m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f6871n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m9372e1(R.id.refreshLayout)).f3268B = false;
                m9369h1(this.f6875r0);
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
        this.f6865h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f6872o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f6873p0 = string;
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f6874q0 = string2;
            this.f6876s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f6876s0;
        if (i != -1) {
            this.f6875r0 = i;
        }
    }

    /* renamed from: e1 */
    public View m9372e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6865h0;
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
    public final void m9371f1() {
        ((SmartRefreshLayout) m9372e1(R.id.refreshLayout)).m11329q();
        this.f6867j0 = false;
    }

    /* renamed from: g1 */
    public final void m9370g1(int i) {
        RecyclerView recyclerView = this.f6869l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f6869l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.lailiao.main.LaiLiaoDSPAdapter.VH");
                    LaiLiaoDSPAdapter.C1377b bVar = (LaiLiaoDSPAdapter.C1377b) tag;
                    if (bVar.f6856a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f6870m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f6870m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        LaiLiaoDSPAdapter lVar = this.f6866i0;
                        if (lVar != null) {
                            String playUrl = lVar.f6855c.get(i).getPlayUrl();
                            VideoView<ExoMediaPlayer> videoView3 = this.f6870m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(playUrl);
                            }
                            DSPDKController dSPDKController = this.f6871n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f6859d, true);
                                bVar.f6860e.addView(this.f6870m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f6870m0;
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
    public final void m9369h1(final int i) {
        Single kVar;
        if (!this.f6867j0) {
            if (i == 1) {
                this.f6868k0 = true;
            }
            if (this.f6868k0) {
                this.f6867j0 = true;
                LaiLiaoApi.C0896a aVar = LaiLiaoApi.f5511a;
                Objects.requireNonNull(aVar);
                if (LaiLiaoApi.C0896a.f5513b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    int i2 = this.f6872o0;
                    if (i2 == 1 || i2 == 3) {
                        Objects.requireNonNull(aVar);
                        LaiLiaoApi aVar3 = LaiLiaoApi.C0896a.f5513b;
                        C5964j.m2155c(aVar3);
                        kVar = OkHttpUtils.m3798D(aVar3, null, null, null, this.f6873p0, i, 7, null).m3712c(C1375j.f6851a);
                        C5964j.m2154d(kVar, "{\n                //点击ta…data.info }\n            }");
                    } else {
                        Objects.requireNonNull(aVar);
                        LaiLiaoApi aVar4 = LaiLiaoApi.C0896a.f5513b;
                        C5964j.m2155c(aVar4);
                        String str = C1549q.f7686c;
                        C5964j.m2154d(str, "USER_ID");
                        String str2 = C1549q.f7687d;
                        C5964j.m2154d(str2, "TOKEN");
                        kVar = aVar4.m9878c("Video.getVideosLive", str, str2, i).m3712c(C1369d.f6844a);
                        C5964j.m2154d(kVar, "{\n                LaiLia…data.info }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3712c(C1371f.f6846a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ch.i
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i3;
                            final C1378n nVar = C1378n.this;
                            int i4 = i;
                            List list = (List) obj;
                            int i5 = C1378n.f6864t0;
                            C5964j.m2153e(nVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                nVar.m9371f1();
                                return;
                            }
                            nVar.f6875r0 = i4;
                            if (i4 == 1 || i4 == nVar.f6876s0) {
                                ArrayList arrayList = new ArrayList();
                                if (nVar.f6872o0 != -1) {
                                    Iterator it = list.iterator();
                                    int i6 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i3 = -1;
                                            break;
                                        } else if (C5964j.m2157a(((LaiLiaoVideo) it.next()).getId(), nVar.f6874q0)) {
                                            i3 = i6;
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    }
                                    if (i3 == -1 || i3 == 0) {
                                        arrayList.addAll(list);
                                    } else {
                                        outline.m3600t0(list, outline.m3610o0(list, i3, arrayList, 0, i3, i3, 1), arrayList);
                                    }
                                } else {
                                    arrayList.addAll(list);
                                }
                                LaiLiaoDSPAdapter lVar = nVar.f6866i0;
                                if (lVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    lVar.f6855c.clear();
                                    lVar.f6855c.addAll(arrayList);
                                    lVar.notifyDataSetChanged();
                                    ((ViewPager2) nVar.m9372e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.ch.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1378n nVar2 = C1378n.this;
                                            int i7 = C1378n.f6864t0;
                                            C5964j.m2153e(nVar2, "this$0");
                                            nVar2.m9370g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                LaiLiaoDSPAdapter lVar2 = nVar.f6866i0;
                                if (lVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = lVar2.f6855c.size();
                                    lVar2.f6855c.addAll(list);
                                    lVar2.notifyItemRangeChanged(size, lVar2.f6855c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            nVar.m9371f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.ch.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C1378n nVar = C1378n.this;
                            Throwable th = (Throwable) obj;
                            int i3 = C1378n.f6864t0;
                            C5964j.m2153e(nVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            nVar.m9371f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f6870m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f6865h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f6870m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f6870m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
