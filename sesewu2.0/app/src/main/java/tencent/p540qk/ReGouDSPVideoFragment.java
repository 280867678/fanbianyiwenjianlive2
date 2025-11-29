package tencent.p540qk;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouDSPPlayUrlRequest;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouTag;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouUserInfo;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouVideoPlayUrlResponse;
import com.qq.ssw.v2.nidongde.regou.dsp.video_list.ReGouDSPVideoListActivity;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1526e0;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p478ok.ReGouAccountRepo;
import tencent.p478ok.ReGouApi;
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

/* renamed from: tencent.qk.p */
/* loaded from: classes.dex */
public final class ReGouDSPVideoFragment extends BaseNiDongDeFragment implements ReGouDSPAdapter.AbstractC4674a {

    /* renamed from: w0 */
    public static final C4676a f18249w0 = new C4676a(null);

    /* renamed from: i0 */
    public ReGouDSPAdapter f18251i0;

    /* renamed from: j0 */
    public boolean f18252j0;

    /* renamed from: l0 */
    public RecyclerView f18254l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f18255m0;

    /* renamed from: n0 */
    public DSPDKController f18256n0;

    /* renamed from: h0 */
    public Map<Integer, View> f18250h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f18253k0 = true;

    /* renamed from: o0 */
    public int f18257o0 = -1;

    /* renamed from: p0 */
    public String f18258p0 = "";

    /* renamed from: q0 */
    public int f18259q0 = -1;

    /* renamed from: r0 */
    public int f18260r0 = 1;

    /* renamed from: s0 */
    public int f18261s0 = -1;

    /* renamed from: t0 */
    public int f18262t0 = -1;

    /* renamed from: u0 */
    public final Map<String, String> f18263u0 = new LinkedHashMap();

    /* renamed from: v0 */
    public final Map<String, String> f18264v0 = new LinkedHashMap();

    /* compiled from: ReGouDSPVideoFragment.kt */
    /* renamed from: tencent.qk.p$a */
    /* loaded from: classes.dex */
    public static final class C4676a {
        public C4676a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final ReGouDSPVideoFragment m4495a(int i, String str, int i2, int i3) {
            C5964j.m2153e(str, "requestParams");
            ReGouDSPVideoFragment pVar = new ReGouDSPVideoFragment();
            Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
            e.putInt("key_activity_param_3", i2);
            e.putInt("key_activity_param_4", i3);
            pVar.m936R0(e);
            return pVar;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p540qk.ReGouDSPAdapter.AbstractC4674a
    /* renamed from: a */
    public void mo4501a(Object obj) {
        C5964j.m2153e(obj, "dataBeClicked");
        ReGouTag reGouTag = obj instanceof ReGouTag ? (ReGouTag) obj : null;
        if (reGouTag != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(ReGouDSPVideoListActivity.m11479C(K0, 1, String.valueOf(reGouTag.getId()), reGouTag.getName()));
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f18251i0 = new ReGouDSPAdapter(this, this);
        ViewPager2 viewPager2 = (ViewPager2) m4499e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        ReGouDSPAdapter oVar = this.f18251i0;
        if (oVar != null) {
            viewPager2.setAdapter(oVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C4677q(this));
            View childAt = ((ViewPager2) m4499e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f18254l0 = (RecyclerView) childAt;
            this.f18256n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f18255m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f18256n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m4499e1(R.id.refreshLayout)).f3268B = false;
                m4496h1(this.f18260r0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p540qk.ReGouDSPAdapter.AbstractC4674a
    /* renamed from: b */
    public void mo4500b(Object obj) {
        C5964j.m2153e(obj, "userInfo");
        ReGouUserInfo reGouUserInfo = obj instanceof ReGouUserInfo ? (ReGouUserInfo) obj : null;
        if (reGouUserInfo != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(ReGouDSPVideoListActivity.m11479C(K0, 0, String.valueOf(reGouUserInfo.getUserAccountId()), reGouUserInfo.getNickname()));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f18250h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f18263u0.clear();
        Map<String, String> map = this.f18263u0;
        String str = C1526e0.f7564g;
        C5964j.m2154d(str, "VIDEO_UA");
        map.put("User-Agent", str);
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f18257o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f18258p0 = string;
            this.f18259q0 = bundle.getInt("key_activity_param_3", -1);
            this.f18261s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f18261s0;
        if (i != -1) {
            this.f18260r0 = i;
        }
    }

    /* renamed from: e1 */
    public View m4499e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f18250h0;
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
    public final void m4498f1() {
        ((SmartRefreshLayout) m4499e1(R.id.refreshLayout)).m11329q();
        this.f18252j0 = false;
    }

    /* renamed from: g1 */
    public final void m4497g1() {
        RecyclerView recyclerView = this.f18254l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i = 0;
            while (i < childCount) {
                i++;
                RecyclerView recyclerView2 = this.f18254l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.regou.dsp.video.ReGouDSPAdapter.VH");
                    ReGouDSPAdapter.C4675b bVar = (ReGouDSPAdapter.C4675b) tag;
                    if (bVar.f18240a == this.f18262t0) {
                        VideoView<ExoMediaPlayer> videoView = this.f18255m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f18255m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        ReGouDSPAdapter oVar = this.f18251i0;
                        if (oVar != null) {
                            final ReGouDSPVideo reGouDSPVideo = oVar.f18239c.get(this.f18262t0);
                            String str = this.f18264v0.get(reGouDSPVideo.getCode());
                            if (str == null) {
                                str = "";
                            }
                            if (str.length() == 0) {
                                final int i2 = this.f18262t0;
                                CompositeDisposable aVar = this.f9200e0;
                                Objects.requireNonNull(ReGouApi.f16492a);
                                ReGouApi nVar = ReGouApi.C4179a.f16494b;
                                C5964j.m2155c(nVar);
                                aVar.mo1729c(nVar.m5313c(new ReGouDSPPlayUrlRequest(reGouDSPVideo.getCode(), 0, 0, 6, null)).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.qk.f
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        ReGouDSPVideoFragment pVar = ReGouDSPVideoFragment.this;
                                        ReGouDSPVideo reGouDSPVideo2 = reGouDSPVideo;
                                        int i3 = i2;
                                        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
                                        ReGouDSPVideoFragment.C4676a aVar2 = ReGouDSPVideoFragment.f18249w0;
                                        C5964j.m2153e(pVar, "this$0");
                                        C5964j.m2153e(reGouDSPVideo2, "$video");
                                        if (reGouBaseResponse.getCode() == 701) {
                                            Log.d("ReGouDSPVideoFragment", "热狗达到观影次数,从新注册");
                                            ReGouAccountRepo mVar = ReGouAccountRepo.f16490a;
                                            CompositeDisposable aVar3 = pVar.f9200e0;
                                            C5964j.m2154d(aVar3, "disposables");
                                            mVar.m5316a(aVar3, null);
                                            return;
                                        }
                                        pVar.f18264v0.put(reGouDSPVideo2.getCode(), ((ReGouVideoPlayUrlResponse) reGouBaseResponse.getData()).getVideoRouteVoList().get(0).fetchPlayUrl());
                                        if (pVar.f18262t0 == i3) {
                                            pVar.m4497g1();
                                        }
                                    }
                                }, new AbstractC5960c() { // from class: tencent.qk.j
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        ReGouDSPVideoFragment pVar = ReGouDSPVideoFragment.this;
                                        Throwable th = (Throwable) obj;
                                        ReGouDSPVideoFragment.C4676a aVar2 = ReGouDSPVideoFragment.f18249w0;
                                        C5964j.m2153e(pVar, "this$0");
                                        AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                                    }
                                }));
                                return;
                            }
                            VideoView<ExoMediaPlayer> videoView3 = this.f18255m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(str, this.f18263u0);
                            }
                            DSPDKController dSPDKController = this.f18256n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f18243d, true);
                                bVar.f18244e.addView(this.f18255m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f18255m0;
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
    public final void m4496h1(final int i) {
        Single kVar;
        if (!this.f18252j0) {
            if (i == 1) {
                this.f18253k0 = true;
            }
            if (this.f18253k0) {
                this.f18252j0 = true;
                ReGouApi.C4179a aVar = ReGouApi.f16492a;
                Objects.requireNonNull(aVar);
                if (ReGouApi.C4179a.f16494b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    int i2 = this.f18257o0;
                    if (i2 == 0) {
                        Objects.requireNonNull(aVar);
                        ReGouApi nVar = ReGouApi.C4179a.f16494b;
                        C5964j.m2155c(nVar);
                        kVar = LSJUtil.m6752h(nVar, Integer.parseInt(this.f18258p0), 0, 0, i, 0, 22, null).m3712c(C4673m.f18235a);
                        C5964j.m2154d(kVar, "{\n                //点击用户…         }\n\n            }");
                    } else if (i2 != 1) {
                        Objects.requireNonNull(aVar);
                        ReGouApi nVar2 = ReGouApi.C4179a.f16494b;
                        C5964j.m2155c(nVar2);
                        kVar = nVar2.m5308h(i, 10).m3712c(C4667g.f18228a);
                        C5964j.m2154d(kVar, "{\n                ReGouA…{ it.data }\n            }");
                    } else {
                        Objects.requireNonNull(aVar);
                        ReGouApi nVar3 = ReGouApi.C4179a.f16494b;
                        C5964j.m2155c(nVar3);
                        kVar = LSJUtil.m6753g(nVar3, Integer.parseInt(this.f18258p0), 0, i, 0, 10, null).m3712c(C4672l.f18234a);
                        C5964j.m2154d(kVar, "{\n                //点击ta…          }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3712c(C4668h.f18229a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.qk.k
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i3;
                            final ReGouDSPVideoFragment pVar = ReGouDSPVideoFragment.this;
                            int i4 = i;
                            List list = (List) obj;
                            ReGouDSPVideoFragment.C4676a aVar3 = ReGouDSPVideoFragment.f18249w0;
                            C5964j.m2153e(pVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                pVar.m4498f1();
                                return;
                            }
                            pVar.f18260r0 = i4;
                            if (i4 == 1 || i4 == pVar.f18261s0) {
                                ArrayList arrayList = new ArrayList();
                                if (pVar.f18257o0 != -1) {
                                    Iterator it = list.iterator();
                                    int i5 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i3 = -1;
                                            break;
                                        }
                                        if (((ReGouDSPVideo) it.next()).getId() == pVar.f18259q0) {
                                            i3 = i5;
                                            break;
                                        }
                                        i5++;
                                    }
                                    if (i3 == -1 || i3 == 0) {
                                        arrayList.addAll(list);
                                    } else {
                                        outline.m3600t0(list, outline.m3610o0(list, i3, arrayList, 0, i3, i3, 1), arrayList);
                                    }
                                } else {
                                    arrayList.addAll(list);
                                }
                                ReGouDSPAdapter oVar = pVar.f18251i0;
                                if (oVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    oVar.f18239c.clear();
                                    oVar.f18239c.addAll(arrayList);
                                    oVar.notifyDataSetChanged();
                                    ((ViewPager2) pVar.m4499e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.qk.e
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ReGouDSPVideoFragment pVar2 = ReGouDSPVideoFragment.this;
                                            ReGouDSPVideoFragment.C4676a aVar4 = ReGouDSPVideoFragment.f18249w0;
                                            C5964j.m2153e(pVar2, "this$0");
                                            pVar2.f18262t0 = 0;
                                            pVar2.m4497g1();
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                ReGouDSPAdapter oVar2 = pVar.f18251i0;
                                if (oVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = oVar2.f18239c.size();
                                    oVar2.f18239c.addAll(list);
                                    oVar2.notifyItemRangeChanged(size, oVar2.f18239c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            pVar.m4498f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.qk.i
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ReGouDSPVideoFragment pVar = ReGouDSPVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            ReGouDSPVideoFragment.C4676a aVar3 = ReGouDSPVideoFragment.f18249w0;
                            C5964j.m2153e(pVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            pVar.m4498f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f18255m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f18250h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f18255m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f18255m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
