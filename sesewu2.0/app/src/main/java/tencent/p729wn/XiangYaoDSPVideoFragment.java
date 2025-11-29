package tencent.p729wn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoTag;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
import com.qq.ssw.v2.nidongde.xiangyao.search.XiangYaoDSPSearchActivity;
import com.qq.ssw.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListActivity;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1554s0;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p636tn.XiangYaoApi;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: tencent.wn.p */
/* loaded from: classes.dex */
public final class XiangYaoDSPVideoFragment extends BaseNiDongDeFragment implements XiangYaoDSPAdapter.AbstractC6265a {

    /* renamed from: t0 */
    public static final C6267a f23861t0 = new C6267a(null);

    /* renamed from: i0 */
    public XiangYaoDSPAdapter f23863i0;

    /* renamed from: j0 */
    public boolean f23864j0;

    /* renamed from: l0 */
    public RecyclerView f23866l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f23867m0;

    /* renamed from: n0 */
    public DSPDKController f23868n0;

    /* renamed from: h0 */
    public Map<Integer, View> f23862h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f23865k0 = true;

    /* renamed from: o0 */
    public int f23869o0 = -1;

    /* renamed from: p0 */
    public String f23870p0 = "";

    /* renamed from: q0 */
    public int f23871q0 = -1;

    /* renamed from: r0 */
    public int f23872r0 = 1;

    /* renamed from: s0 */
    public int f23873s0 = -1;

    /* compiled from: XiangYaoDSPVideoFragment.kt */
    /* renamed from: tencent.wn.p$a */
    /* loaded from: classes.dex */
    public static final class C6267a {
        public C6267a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final XiangYaoDSPVideoFragment m1757a(int i, String str, int i2, int i3) {
            C5964j.m2153e(str, "requestParams");
            XiangYaoDSPVideoFragment pVar = new XiangYaoDSPVideoFragment();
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

    @Override // tencent.p729wn.XiangYaoDSPAdapter.AbstractC6265a
    /* renamed from: a */
    public void mo1763a(Object obj) {
        C5964j.m2153e(obj, "dataBeClicked");
        XiangYaoTag xiangYaoTag = obj instanceof XiangYaoTag ? (XiangYaoTag) obj : null;
        if (xiangYaoTag != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(XiangYaoDSPVideoListActivity.m11408C(K0, 1, String.valueOf(xiangYaoTag.getId()), xiangYaoTag.getName()));
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f23863i0 = new XiangYaoDSPAdapter(this, this);
        if (this.f23869o0 == -1) {
            ((ImageView) m1761e1(R.id.icon_dsp_search)).setVisibility(0);
            ((ImageView) m1761e1(R.id.icon_dsp_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.wn.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XiangYaoDSPVideoFragment pVar = XiangYaoDSPVideoFragment.this;
                    XiangYaoDSPVideoFragment.C6267a aVar = XiangYaoDSPVideoFragment.f23861t0;
                    C5964j.m2153e(pVar, "this$0");
                    ActivityC6903p K0 = pVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    pVar.m926W0(new Intent(K0, XiangYaoDSPSearchActivity.class));
                }
            });
        }
        ViewPager2 viewPager2 = (ViewPager2) m1761e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        XiangYaoDSPAdapter oVar = this.f23863i0;
        if (oVar != null) {
            viewPager2.setAdapter(oVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C6268q(this));
            View childAt = ((ViewPager2) m1761e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f23866l0 = (RecyclerView) childAt;
            this.f23868n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f23867m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f23868n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m1761e1(R.id.refreshLayout)).f3268B = false;
                m1758h1(this.f23872r0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p729wn.XiangYaoDSPAdapter.AbstractC6265a
    /* renamed from: b */
    public void mo1762b(Object obj) {
        C5964j.m2153e(obj, "userInfo");
        XiangYaoVideo xiangYaoVideo = (XiangYaoVideo) obj;
        if (xiangYaoVideo != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(XiangYaoDSPVideoListActivity.m11408C(K0, 0, String.valueOf(xiangYaoVideo.getUser_id()), xiangYaoVideo.getNickname()));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23862h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f23869o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f23870p0 = string;
            this.f23871q0 = bundle.getInt("key_activity_param_3", -1);
            this.f23873s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f23873s0;
        if (i != -1) {
            this.f23872r0 = i;
        }
    }

    /* renamed from: e1 */
    public View m1761e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23862h0;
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
    public final void m1760f1() {
        ((SmartRefreshLayout) m1761e1(R.id.refreshLayout)).m11329q();
        this.f23864j0 = false;
    }

    /* renamed from: g1 */
    public final void m1759g1(int i) {
        RecyclerView recyclerView = this.f23866l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f23866l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.xiangyao.video.XiangYaoDSPAdapter.VH");
                    XiangYaoDSPAdapter.C6266b bVar = (XiangYaoDSPAdapter.C6266b) tag;
                    if (bVar.f23852a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f23867m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f23867m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        XiangYaoDSPAdapter oVar = this.f23863i0;
                        if (oVar != null) {
                            String play_url = oVar.f23851c.get(i).getPlay_url();
                            VideoView<ExoMediaPlayer> videoView3 = this.f23867m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(play_url);
                            }
                            DSPDKController dSPDKController = this.f23868n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f23855d, true);
                                bVar.f23856e.addView(this.f23867m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f23867m0;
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
    public final void m1758h1(final int i) {
        Single kVar;
        if (!this.f23864j0) {
            if (i == 1) {
                this.f23865k0 = true;
            }
            if (this.f23865k0) {
                this.f23864j0 = true;
                XiangYaoApi.C5520a aVar = XiangYaoApi.f20847a;
                Objects.requireNonNull(aVar);
                if (XiangYaoApi.C5520a.f20849b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    int i2 = this.f23869o0;
                    if (i2 == 0) {
                        Objects.requireNonNull(aVar);
                        XiangYaoApi aVar3 = XiangYaoApi.C5520a.f20849b;
                        C5964j.m2155c(aVar3);
                        kVar = XJUtil.m3466l(aVar3, null, i, this.f23870p0, null, 9, null).m3712c(C6259h.f23842a);
                        C5964j.m2154d(kVar, "{\n                //点击用户…          }\n            }");
                    } else if (i2 == 1) {
                        Objects.requireNonNull(aVar);
                        XiangYaoApi aVar4 = XiangYaoApi.C5520a.f20849b;
                        C5964j.m2155c(aVar4);
                        kVar = XJUtil.m3458t(aVar4, null, i, this.f23870p0, null, 9, null).m3712c(C6262k.f23845a);
                        C5964j.m2154d(kVar, "{\n                //点击ta…          }\n            }");
                    } else if (i2 == 2) {
                        Objects.requireNonNull(aVar);
                        XiangYaoApi aVar5 = XiangYaoApi.C5520a.f20849b;
                        C5964j.m2155c(aVar5);
                        kVar = XJUtil.m3465m(aVar5, null, i, null, 5, null).m3712c(C6256e.f23838a);
                        C5964j.m2154d(kVar, "{\n                XiangY…          }\n            }");
                    } else if (i2 != 3) {
                        Objects.requireNonNull(aVar);
                        XiangYaoApi aVar6 = XiangYaoApi.C5520a.f20849b;
                        C5964j.m2155c(aVar6);
                        String str = C1554s0.f7715a;
                        C5964j.m2154d(str, "DEVICE_ID");
                        String str2 = C1554s0.f7715a;
                        C5964j.m2154d("27", "VERSION_CODE");
                        kVar = aVar6.m3295a(str, i, "27").m3712c(C6264m.f23847a);
                        C5964j.m2154d(kVar, "{\n                XiangY…          }\n            }");
                    } else {
                        Objects.requireNonNull(aVar);
                        XiangYaoApi aVar7 = XiangYaoApi.C5520a.f20849b;
                        C5964j.m2155c(aVar7);
                        kVar = XJUtil.m3480F(aVar7, null, this.f23870p0, i, null, 9, null).m3712c(C6263l.f23846a);
                        C5964j.m2154d(kVar, "{\n                XiangY…          }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wn.f
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i3;
                            final XiangYaoDSPVideoFragment pVar = XiangYaoDSPVideoFragment.this;
                            int i4 = i;
                            List list = (List) obj;
                            XiangYaoDSPVideoFragment.C6267a aVar8 = XiangYaoDSPVideoFragment.f23861t0;
                            C5964j.m2153e(pVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                pVar.m1760f1();
                                return;
                            }
                            pVar.f23872r0 = i4;
                            if (i4 == 1 || i4 == pVar.f23873s0) {
                                ArrayList arrayList = new ArrayList();
                                if (pVar.f23869o0 != -1) {
                                    Iterator it = list.iterator();
                                    int i5 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i3 = -1;
                                            break;
                                        }
                                        if (((XiangYaoVideo) it.next()).getId() == pVar.f23871q0) {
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
                                XiangYaoDSPAdapter oVar = pVar.f23863i0;
                                if (oVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    oVar.f23851c.clear();
                                    oVar.f23851c.addAll(arrayList);
                                    oVar.notifyDataSetChanged();
                                    ((ViewPager2) pVar.m1761e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.wn.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            XiangYaoDSPVideoFragment pVar2 = XiangYaoDSPVideoFragment.this;
                                            XiangYaoDSPVideoFragment.C6267a aVar9 = XiangYaoDSPVideoFragment.f23861t0;
                                            C5964j.m2153e(pVar2, "this$0");
                                            pVar2.m1759g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                XiangYaoDSPAdapter oVar2 = pVar.f23863i0;
                                if (oVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = oVar2.f23851c.size();
                                    oVar2.f23851c.addAll(list);
                                    oVar2.notifyItemRangeChanged(size, oVar2.f23851c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            pVar.m1760f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.wn.j
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            XiangYaoDSPVideoFragment pVar = XiangYaoDSPVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            XiangYaoDSPVideoFragment.C6267a aVar8 = XiangYaoDSPVideoFragment.f23861t0;
                            C5964j.m2153e(pVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            pVar.m1760f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f23867m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f23862h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f23867m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f23867m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
