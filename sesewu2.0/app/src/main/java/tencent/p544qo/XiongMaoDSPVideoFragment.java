package tencent.p544qo;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoTag;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchActivity;
import com.qq.ssw.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideoListActivity;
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
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: tencent.qo.q */
/* loaded from: classes.dex */
public final class XiongMaoDSPVideoFragment extends BaseNiDongDeFragment implements XiongMaoDSPAdapter.AbstractC4708a {

    /* renamed from: t0 */
    public static final C4710a f18394t0 = new C4710a(null);

    /* renamed from: i0 */
    public XiongMaoDSPAdapter f18396i0;

    /* renamed from: j0 */
    public boolean f18397j0;

    /* renamed from: l0 */
    public RecyclerView f18399l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f18400m0;

    /* renamed from: n0 */
    public DSPDKController f18401n0;

    /* renamed from: h0 */
    public Map<Integer, View> f18395h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f18398k0 = true;

    /* renamed from: o0 */
    public int f18402o0 = -1;

    /* renamed from: p0 */
    public String f18403p0 = "";

    /* renamed from: q0 */
    public int f18404q0 = -1;

    /* renamed from: r0 */
    public int f18405r0 = 1;

    /* renamed from: s0 */
    public int f18406s0 = -1;

    /* compiled from: XiongMaoDSPVideoFragment.kt */
    /* renamed from: tencent.qo.q$a */
    /* loaded from: classes.dex */
    public static final class C4710a {
        public C4710a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final XiongMaoDSPVideoFragment m4481a(int i, String str, int i2, int i3) {
            C5964j.m2153e(str, "requestParams");
            XiongMaoDSPVideoFragment qVar = new XiongMaoDSPVideoFragment();
            Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
            e.putInt("key_activity_param_3", i2);
            e.putInt("key_activity_param_4", i3);
            qVar.m936R0(e);
            return qVar;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p544qo.XiongMaoDSPAdapter.AbstractC4708a
    /* renamed from: a */
    public void mo4487a(Object obj) {
        C5964j.m2153e(obj, "dataBeClicked");
        XiongMaoTag xiongMaoTag = obj instanceof XiongMaoTag ? (XiongMaoTag) obj : null;
        if (xiongMaoTag != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(XiongMaoDSPVideoListActivity.m11400C(K0, 0, String.valueOf(xiongMaoTag.getId()), xiongMaoTag.getName()));
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f18396i0 = new XiongMaoDSPAdapter(this, this);
        if (this.f18402o0 == -1) {
            ((ImageView) m4485e1(R.id.icon_dsp_search)).setVisibility(0);
            ((ImageView) m4485e1(R.id.icon_dsp_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.qo.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XiongMaoDSPVideoFragment qVar = XiongMaoDSPVideoFragment.this;
                    XiongMaoDSPVideoFragment.C4710a aVar = XiongMaoDSPVideoFragment.f18394t0;
                    C5964j.m2153e(qVar, "this$0");
                    ActivityC6903p K0 = qVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    qVar.m926W0(new Intent(K0, XiongMaoDSPSearchActivity.class));
                }
            });
        }
        ViewPager2 viewPager2 = (ViewPager2) m4485e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        XiongMaoDSPAdapter pVar = this.f18396i0;
        if (pVar != null) {
            viewPager2.setAdapter(pVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C4711r(this));
            View childAt = ((ViewPager2) m4485e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f18399l0 = (RecyclerView) childAt;
            this.f18401n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f18400m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f18401n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m4485e1(R.id.refreshLayout)).f3268B = false;
                m4482h1(this.f18405r0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p544qo.XiongMaoDSPAdapter.AbstractC4708a
    /* renamed from: b */
    public void mo4486b(Object obj) {
        C5964j.m2153e(obj, "userInfo");
        if (((XiongMaoVideo) obj) != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) obj;
            String user_id = xiongMaoVideo.getUser_id();
            if (user_id == null) {
                user_id = "";
            }
            m926W0(XiongMaoDSPVideoListActivity.m11400C(K0, 0, user_id, xiongMaoVideo.getUser_detail().getUsername()));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f18395h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f18402o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f18403p0 = string;
            this.f18404q0 = bundle.getInt("key_activity_param_3", -1);
            this.f18406s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f18406s0;
        if (i != -1) {
            this.f18405r0 = i;
        }
        StringBuilder T = outline.m3646T("dataFrom ");
        T.append(this.f18402o0);
        T.append(" requestParams ");
        T.append(this.f18403p0);
        T.append(" needPlayVideoId ");
        T.append(this.f18404q0);
        T.append(" needRequestPage ");
        T.append(this.f18405r0);
        Log.d("XiongMaoDSPDKFragment", T.toString());
    }

    /* renamed from: e1 */
    public View m4485e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f18395h0;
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
    public final void m4484f1() {
        ((SmartRefreshLayout) m4485e1(R.id.refreshLayout)).m11329q();
        this.f18397j0 = false;
    }

    /* renamed from: g1 */
    public final void m4483g1(int i) {
        RecyclerView recyclerView = this.f18399l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f18399l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter.VH");
                    XiongMaoDSPAdapter.C4709b bVar = (XiongMaoDSPAdapter.C4709b) tag;
                    if (bVar.f18386a == i) {
                        VideoView<ExoMediaPlayer> videoView = this.f18400m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f18400m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        XiongMaoDSPAdapter pVar = this.f18396i0;
                        if (pVar != null) {
                            String url = pVar.f18385c.get(i).getUrl();
                            VideoView<ExoMediaPlayer> videoView3 = this.f18400m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(url);
                            }
                            DSPDKController dSPDKController = this.f18401n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f18389d, true);
                                bVar.f18390e.addView(this.f18400m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f18400m0;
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
    public final void m4482h1(final int i) {
        Single kVar;
        if (!this.f18397j0) {
            if (i == 1) {
                this.f18398k0 = true;
            }
            if (this.f18398k0) {
                this.f18397j0 = true;
                XiongMaoApi.C2979a aVar = XiongMaoApi.f12943a;
                Objects.requireNonNull(aVar);
                if (XiongMaoApi.C2979a.f12945b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    int i2 = this.f18402o0;
                    if (i2 == 0) {
                        Objects.requireNonNull(aVar);
                        XiongMaoApi aVar3 = XiongMaoApi.C2979a.f12945b;
                        C5964j.m2155c(aVar3);
                        kVar = aVar3.m7334c(this.f18403p0, -1, i).m3712c(C4698e.f18371a);
                        C5964j.m2154d(kVar, "{\n                //点击用户…          }\n            }");
                    } else if (i2 == 1) {
                        Objects.requireNonNull(aVar);
                        XiongMaoApi aVar4 = XiongMaoApi.C2979a.f12945b;
                        C5964j.m2155c(aVar4);
                        kVar = aVar4.m7333d(i, this.f18403p0).m3712c(C4699f.f18372a);
                        C5964j.m2154d(kVar, "{\n                //点击ta…          }\n            }");
                    } else if (i2 == 2) {
                        Objects.requireNonNull(aVar);
                        XiongMaoApi aVar5 = XiongMaoApi.C2979a.f12945b;
                        C5964j.m2155c(aVar5);
                        kVar = XJUtil.m3464n(aVar5, i, 0, 2, null).m3712c(C4704k.f18378a).m3712c(C4706m.f18380a);
                        C5964j.m2154d(kVar, "{\n                XiongM…          }\n            }");
                    } else if (i2 != 3) {
                        Objects.requireNonNull(aVar);
                        XiongMaoApi aVar6 = XiongMaoApi.C2979a.f12945b;
                        C5964j.m2155c(aVar6);
                        kVar = aVar6.m7335b(i).m3712c(C4707n.f18381a);
                        C5964j.m2154d(kVar, "{\n                XiongM…          }\n            }");
                    } else {
                        Objects.requireNonNull(aVar);
                        XiongMaoApi aVar7 = XiongMaoApi.C2979a.f12945b;
                        C5964j.m2155c(aVar7);
                        kVar = aVar7.m7328i(i, 1, this.f18403p0).m3712c(C4705l.f18379a);
                        C5964j.m2154d(kVar, "{\n                //搜索点击…          }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.qo.j
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i3;
                            final XiongMaoDSPVideoFragment qVar = XiongMaoDSPVideoFragment.this;
                            int i4 = i;
                            List list = (List) obj;
                            XiongMaoDSPVideoFragment.C4710a aVar8 = XiongMaoDSPVideoFragment.f18394t0;
                            C5964j.m2153e(qVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                qVar.m4484f1();
                                return;
                            }
                            qVar.f18405r0 = i4;
                            if (i4 == 1 || i4 == qVar.f18406s0) {
                                ArrayList arrayList = new ArrayList();
                                if (qVar.f18402o0 != -1) {
                                    Iterator it = list.iterator();
                                    int i5 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i3 = -1;
                                            break;
                                        }
                                        if (((XiongMaoVideo) it.next()).getId() == qVar.f18404q0) {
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
                                XiongMaoDSPAdapter pVar = qVar.f18396i0;
                                if (pVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    pVar.f18385c.clear();
                                    pVar.f18385c.addAll(arrayList);
                                    pVar.notifyDataSetChanged();
                                    ((ViewPager2) qVar.m4485e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.qo.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            XiongMaoDSPVideoFragment qVar2 = XiongMaoDSPVideoFragment.this;
                                            XiongMaoDSPVideoFragment.C4710a aVar9 = XiongMaoDSPVideoFragment.f18394t0;
                                            C5964j.m2153e(qVar2, "this$0");
                                            qVar2.m4483g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                XiongMaoDSPAdapter pVar2 = qVar.f18396i0;
                                if (pVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = pVar2.f18385c.size();
                                    pVar2.f18385c.addAll(list);
                                    pVar2.notifyItemRangeChanged(size, pVar2.f18385c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            qVar.m4484f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.qo.h
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            XiongMaoDSPVideoFragment qVar = XiongMaoDSPVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            XiongMaoDSPVideoFragment.C4710a aVar8 = XiongMaoDSPVideoFragment.f18394t0;
                            C5964j.m2153e(qVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            qVar.m4484f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f18400m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f18395h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f18400m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f18400m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
