package tencent.p075bo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo;
import com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.search.XiaoHuangShuDSPSearchActivity;
import com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video_list.XiaoHuangShuDSPVideoListActivity;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

import tencent.p127dc.C1556t0;
import tencent.p171eo.XiaoHuangShuRequestHelper;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p362ks.Schedulers;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;
import tencent.p791yn.XiaoHuangShuApi;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;

/* renamed from: tencent.bo.r */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPVideoFragment extends BaseNiDongDeFragment implements XiaoHuangShuDSPAdapter.AbstractC1143a {

    /* renamed from: v0 */
    public static final C1145a f6157v0 = new C1145a(null);

    /* renamed from: i0 */
    public XiaoHuangShuDSPAdapter f6159i0;

    /* renamed from: j0 */
    public boolean f6160j0;

    /* renamed from: l0 */
    public RecyclerView f6162l0;

    /* renamed from: m0 */
    public VideoView<ExoMediaPlayer> f6163m0;

    /* renamed from: n0 */
    public DSPDKController f6164n0;

    /* renamed from: h0 */
    public Map<Integer, View> f6158h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f6161k0 = true;

    /* renamed from: o0 */
    public int f6165o0 = -1;

    /* renamed from: p0 */
    public String f6166p0 = "";

    /* renamed from: q0 */
    public int f6167q0 = -1;

    /* renamed from: r0 */
    public int f6168r0 = 1;

    /* renamed from: s0 */
    public int f6169s0 = -1;

    /* renamed from: t0 */
    public int f6170t0 = -1;

    /* renamed from: u0 */
    public final Map<Integer, XiaoHuangShuVideo> f6171u0 = new LinkedHashMap();

    /* compiled from: XiaoHuangShuDSPVideoFragment.kt */
    /* renamed from: tencent.bo.r$a */
    /* loaded from: classes.dex */
    public static final class C1145a {
        public C1145a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final XiaoHuangShuDSPVideoFragment m9647a(int i, String str, int i2, int i3) {
            C5964j.m2153e(str, "requestParams");
            XiaoHuangShuDSPVideoFragment rVar = new XiaoHuangShuDSPVideoFragment();
            Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
            e.putInt("key_activity_param_3", i2);
            e.putInt("key_activity_param_4", i3);
            rVar.m936R0(e);
            return rVar;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ni_dong_de_common_dsp;
    }

    @Override // tencent.p075bo.XiaoHuangShuDSPAdapter.AbstractC1143a
    /* renamed from: a */
    public void mo9653a(Object obj) {
        C5964j.m2153e(obj, "dataBeClicked");
        XiaoHuangShuVideo xiaoHuangShuVideo = obj instanceof XiaoHuangShuVideo ? (XiaoHuangShuVideo) obj : null;
        if (xiaoHuangShuVideo != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            String valueOf = String.valueOf(xiaoHuangShuVideo.getTopic_id());
            String topic_title = xiaoHuangShuVideo.getTopic_title();
            if (topic_title == null) {
                topic_title = "";
            }
            m926W0(XiaoHuangShuDSPVideoListActivity.m11406C(K0, 1, valueOf, topic_title));
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f6159i0 = new XiaoHuangShuDSPAdapter(this, this);
        if (this.f6165o0 == -1) {
            ((ImageView) m9651e1(R.id.icon_dsp_search)).setVisibility(0);
            ((ImageView) m9651e1(R.id.icon_dsp_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.bo.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XiaoHuangShuDSPVideoFragment rVar = XiaoHuangShuDSPVideoFragment.this;
                    XiaoHuangShuDSPVideoFragment.C1145a aVar = XiaoHuangShuDSPVideoFragment.f6157v0;
                    C5964j.m2153e(rVar, "this$0");
                    ActivityC6903p K0 = rVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    rVar.m926W0(new Intent(K0, XiaoHuangShuDSPSearchActivity.class));
                }
            });
        }
        ViewPager2 viewPager2 = (ViewPager2) m9651e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        XiaoHuangShuDSPAdapter qVar = this.f6159i0;
        if (qVar != null) {
            viewPager2.setAdapter(qVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C1146s(this));
            View childAt = ((ViewPager2) m9651e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f6162l0 = (RecyclerView) childAt;
            this.f6164n0 = new DSPDKController(m946M0());
            VideoView<ExoMediaPlayer> videoView = new VideoView<>(m946M0());
            this.f6163m0 = videoView;
            videoView.setLooping(true);
            videoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f6164n0;
            if (dSPDKController != null) {
                videoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m9651e1(R.id.refreshLayout)).f3268B = false;
                m9648h1(this.f6168r0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p075bo.XiaoHuangShuDSPAdapter.AbstractC1143a
    /* renamed from: b */
    public void mo9652b(Object obj) {
        C5964j.m2153e(obj, "userInfo");
        XiaoHuangShuVideo xiaoHuangShuVideo = (XiaoHuangShuVideo) obj;
        if (xiaoHuangShuVideo != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(XiaoHuangShuDSPVideoListActivity.m11406C(K0, 0, String.valueOf(xiaoHuangShuVideo.getUser_id()), xiaoHuangShuVideo.getUser_name()));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f6158h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f6165o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f6166p0 = string;
            this.f6167q0 = bundle.getInt("key_activity_param_3", -1);
            this.f6169s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f6169s0;
        if (i != -1) {
            this.f6168r0 = i;
        }
    }

    /* renamed from: e1 */
    public View m9651e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6158h0;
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
    public final void m9650f1() {
        ((SmartRefreshLayout) m9651e1(R.id.refreshLayout)).m11329q();
        this.f6160j0 = false;
    }

    /* renamed from: g1 */
    public final void m9649g1() {
        RecyclerView recyclerView = this.f6162l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i = 0;
            while (i < childCount) {
                i++;
                RecyclerView recyclerView2 = this.f6162l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video.XiaoHuangShuDSPAdapter.VH");
                    XiaoHuangShuDSPAdapter.C1144b bVar = (XiaoHuangShuDSPAdapter.C1144b) tag;
                    if (bVar.f6148a == this.f6170t0) {
                        VideoView<ExoMediaPlayer> videoView = this.f6163m0;
                        if (videoView != null) {
                            videoView.release();
                        }
                        VideoView<ExoMediaPlayer> videoView2 = this.f6163m0;
                        if (videoView2 != null) {
                            ViewParent parent = videoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(videoView2);
                            }
                        }
                        XiaoHuangShuDSPAdapter qVar = this.f6159i0;
                        if (qVar != null) {
                            XiaoHuangShuVideo xiaoHuangShuVideo = qVar.f6147c.get(this.f6170t0);
                            String note_media_url = xiaoHuangShuVideo.getNote_media_url();
                            if (note_media_url == null) {
                                XiaoHuangShuVideo xiaoHuangShuVideo2 = this.f6171u0.get(Integer.valueOf(this.f6170t0));
                                note_media_url = xiaoHuangShuVideo2 == null ? null : xiaoHuangShuVideo2.getNote_media_url();
                            }
                            if (note_media_url == null || note_media_url.length() == 0) {
                                final int i2 = this.f6170t0;
                                CompositeDisposable aVar = this.f9200e0;
                                Objects.requireNonNull(XiaoHuangShuApi.f26622a);
                                XiaoHuangShuApi aVar2 = XiaoHuangShuApi.C7068a.f26624b;
                                C5964j.m2155c(aVar2);
                                XiaoHuangShuRequestHelper bVar2 = XiaoHuangShuRequestHelper.f8562a;
                                int note_id = xiaoHuangShuVideo.getNote_id();
                                JSONObject f = XiaoHuangShuRequestHelper.m8865f();
                                f.put("note_id", note_id);
                                aVar.mo1729c(aVar2.m501h(XiaoHuangShuRequestHelper.m8864g(f)).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bo.e
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        XiaoHuangShuDSPVideoFragment rVar = XiaoHuangShuDSPVideoFragment.this;
                                        int i3 = i2;
                                        XiaoHuangShuDSPVideoFragment.C1145a aVar3 = XiaoHuangShuDSPVideoFragment.f6157v0;
                                        C5964j.m2153e(rVar, "this$0");
                                        rVar.f6171u0.put(Integer.valueOf(i3), ((XiaoHuangShuResponse) obj).getData());
                                        if (rVar.f6170t0 == i3) {
                                            rVar.m9649g1();
                                        }
                                    }
                                }, new AbstractC5960c() { // from class: tencent.bo.n
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        XiaoHuangShuDSPVideoFragment rVar = XiaoHuangShuDSPVideoFragment.this;
                                        Throwable th = (Throwable) obj;
                                        XiaoHuangShuDSPVideoFragment.C1145a aVar3 = XiaoHuangShuDSPVideoFragment.f6157v0;
                                        C5964j.m2153e(rVar, "this$0");
                                        AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                                    }
                                }));
                                return;
                            }
                            VideoView<ExoMediaPlayer> videoView3 = this.f6163m0;
                            if (videoView3 != null) {
                                videoView3.setUrl(note_media_url, C1556t0.f7724f);
                            }
                            DSPDKController dSPDKController = this.f6164n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f6151d, true);
                                bVar.f6152e.addView(this.f6163m0, 0);
                                VideoView<ExoMediaPlayer> videoView4 = this.f6163m0;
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
    public final void m9648h1(final int i) {
        Single kVar;
        if (!this.f6160j0) {
            if (i == 1) {
                this.f6161k0 = true;
            }
            if (this.f6161k0) {
                this.f6160j0 = true;
                XiaoHuangShuApi.C7068a aVar = XiaoHuangShuApi.f26622a;
                Objects.requireNonNull(aVar);
                if (XiaoHuangShuApi.C7068a.f26624b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    int i2 = this.f6165o0;
                    if (i2 == 0) {
                        Objects.requireNonNull(aVar);
                        XiaoHuangShuApi aVar3 = XiaoHuangShuApi.C7068a.f26624b;
                        C5964j.m2155c(aVar3);
                        XiaoHuangShuRequestHelper bVar = XiaoHuangShuRequestHelper.f8562a;
                        kVar = aVar3.m506c(XiaoHuangShuRequestHelper.m8868c(Integer.parseInt(this.f6166p0), i)).m3712c(C1138k.f6139a);
                        C5964j.m2154d(kVar, "{\n                //点击用户…          }\n            }");
                    } else if (i2 == 1) {
                        Objects.requireNonNull(aVar);
                        XiaoHuangShuApi aVar4 = XiaoHuangShuApi.C7068a.f26624b;
                        C5964j.m2155c(aVar4);
                        XiaoHuangShuRequestHelper bVar2 = XiaoHuangShuRequestHelper.f8562a;
                        kVar = aVar4.m500i(XiaoHuangShuRequestHelper.m8869b(Integer.parseInt(this.f6166p0), i)).m3712c(C1136i.f6137a);
                        C5964j.m2154d(kVar, "{\n                //点击ta…          }\n            }");
                    } else if (i2 == 2) {
                        Objects.requireNonNull(aVar);
                        XiaoHuangShuApi aVar5 = XiaoHuangShuApi.C7068a.f26624b;
                        C5964j.m2155c(aVar5);
                        XiaoHuangShuRequestHelper bVar3 = XiaoHuangShuRequestHelper.f8562a;
                        kVar = aVar5.m505d(XiaoHuangShuRequestHelper.m8867d(Integer.parseInt(this.f6166p0), i)).m3712c(C1142o.f6143a);
                        C5964j.m2154d(kVar, "{\n                XiaoHu…          }\n            }");
                    } else if (i2 != 3) {
                        Objects.requireNonNull(aVar);
                        XiaoHuangShuApi aVar6 = XiaoHuangShuApi.C7068a.f26624b;
                        C5964j.m2155c(aVar6);
                        XiaoHuangShuRequestHelper bVar4 = XiaoHuangShuRequestHelper.f8562a;
                        ArrayList arrayList = new ArrayList();
                        if (i != 0) {
                            XiaoHuangShuDSPAdapter qVar = this.f6159i0;
                            if (qVar != null) {
                                for (XiaoHuangShuVideo xiaoHuangShuVideo : qVar.f6147c) {
                                    arrayList.add(Integer.valueOf(xiaoHuangShuVideo.getNote_id()));
                                }
                            } else {
                                C5964j.m2147k("dspAdapter");
                                throw null;
                            }
                        }
                        C5964j.m2153e(arrayList, "playedVideos");
                        JSONObject f = XiaoHuangShuRequestHelper.m8865f();
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(((Number) it.next()).intValue());
                        }
                        f.put("note_ids", jSONArray);
                        f.put("page_size", 5);
                        kVar = aVar6.m503f(XiaoHuangShuRequestHelper.m8864g(f)).m3712c(C1139l.f6140a);
                        C5964j.m2154d(kVar, "{\n                XiaoHu…data.list }\n            }");
                    } else {
                        Objects.requireNonNull(aVar);
                        XiaoHuangShuApi aVar7 = XiaoHuangShuApi.C7068a.f26624b;
                        C5964j.m2155c(aVar7);
                        XiaoHuangShuRequestHelper bVar5 = XiaoHuangShuRequestHelper.f8562a;
                        kVar = aVar7.m507b(XiaoHuangShuRequestHelper.m8866e(this.f6166p0, i)).m3712c(C1134g.f6135a);
                        C5964j.m2154d(kVar, "{\n                XiaoHu…          }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bo.f
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i3;
                            final XiaoHuangShuDSPVideoFragment rVar = XiaoHuangShuDSPVideoFragment.this;
                            int i4 = i;
                            List list = (List) obj;
                            XiaoHuangShuDSPVideoFragment.C1145a aVar8 = XiaoHuangShuDSPVideoFragment.f6157v0;
                            C5964j.m2153e(rVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                rVar.m9650f1();
                                return;
                            }
                            rVar.f6168r0 = i4;
                            if (i4 == 1 || i4 == rVar.f6169s0) {
                                ArrayList arrayList2 = new ArrayList();
                                if (rVar.f6165o0 != -1) {
                                    Iterator it2 = list.iterator();
                                    int i5 = 0;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i3 = -1;
                                            break;
                                        }
                                        if (((XiaoHuangShuVideo) it2.next()).getNote_id() == rVar.f6167q0) {
                                            i3 = i5;
                                            break;
                                        }
                                        i5++;
                                    }
                                    if (i3 == -1 || i3 == 0) {
                                        arrayList2.addAll(list);
                                    } else {
                                        outline.m3600t0(list, outline.m3610o0(list, i3, arrayList2, 0, i3, i3, 1), arrayList2);
                                    }
                                } else {
                                    arrayList2.addAll(list);
                                }
                                XiaoHuangShuDSPAdapter qVar2 = rVar.f6159i0;
                                if (qVar2 != null) {
                                    C5964j.m2153e(arrayList2, "data");
                                    qVar2.f6147c.clear();
                                    qVar2.f6147c.addAll(arrayList2);
                                    qVar2.notifyDataSetChanged();
                                    ((ViewPager2) rVar.m9651e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.bo.m
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            XiaoHuangShuDSPVideoFragment rVar2 = XiaoHuangShuDSPVideoFragment.this;
                                            XiaoHuangShuDSPVideoFragment.C1145a aVar9 = XiaoHuangShuDSPVideoFragment.f6157v0;
                                            C5964j.m2153e(rVar2, "this$0");
                                            rVar2.f6170t0 = 0;
                                            rVar2.m9649g1();
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                XiaoHuangShuDSPAdapter qVar3 = rVar.f6159i0;
                                if (qVar3 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = qVar3.f6147c.size();
                                    qVar3.f6147c.addAll(list);
                                    qVar3.notifyItemRangeChanged(size, qVar3.f6147c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            rVar.m9650f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.bo.j
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            XiaoHuangShuDSPVideoFragment rVar = XiaoHuangShuDSPVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            XiaoHuangShuDSPVideoFragment.C1145a aVar8 = XiaoHuangShuDSPVideoFragment.f6157v0;
                            C5964j.m2153e(rVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            rVar.m9650f1();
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
        VideoView<ExoMediaPlayer> videoView = this.f6163m0;
        if (videoView != null) {
            videoView.release();
        }
        this.f6158h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f6163m0;
        if (videoView != null) {
            videoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        VideoView<ExoMediaPlayer> videoView = this.f6163m0;
        if (videoView != null) {
            videoView.resume();
        }
    }
}
