package tencent.p257hg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSUser;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.nidongde.p012ks.dsp.player.KSExoVideoView;
import com.qq.ssw.v2.nidongde.p012ks.dsp.search.KSDSPSearchActivity;
import com.qq.ssw.v2.nidongde.p012ks.dsp.videos.KSDSPVideoListActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.widget.dsp.DSPDKController;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p049at.C0969e;
import tencent.p127dc.C1543n;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p205fq.DSPDKRenderViewFactory;
import tencent.p226gg.KSApi;
import tencent.p362ks.Schedulers;
import tencent.p474og.KSHandler;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.hg.r */
/* loaded from: classes.dex */
public final class KSDSPVideoFragment extends BaseNiDongDeFragment implements KSDSPAdapter.AbstractC2290a {

    /* renamed from: t0 */
    public static final C2292a f10300t0 = new C2292a(null);

    /* renamed from: i0 */
    public KSDSPAdapter f10302i0;

    /* renamed from: j0 */
    public boolean f10303j0;

    /* renamed from: l0 */
    public RecyclerView f10305l0;

    /* renamed from: m0 */
    public KSExoVideoView f10306m0;

    /* renamed from: n0 */
    public DSPDKController f10307n0;

    /* renamed from: h0 */
    public Map<Integer, View> f10301h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public boolean f10304k0 = true;

    /* renamed from: o0 */
    public int f10308o0 = -1;

    /* renamed from: p0 */
    public String f10309p0 = "";

    /* renamed from: q0 */
    public int f10310q0 = -1;

    /* renamed from: r0 */
    public int f10311r0 = 1;

    /* renamed from: s0 */
    public int f10312s0 = -1;

    /* compiled from: KSDSPVideoFragment.kt */
    /* renamed from: tencent.hg.r$a */
    /* loaded from: classes.dex */
    public static final class C2292a {
        public C2292a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final KSDSPVideoFragment m8264a(int i, String str, int i2, int i3) {
            C5964j.m2153e(str, "requestParams");
            KSDSPVideoFragment rVar = new KSDSPVideoFragment();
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

    @Override // tencent.p257hg.KSDSPAdapter.AbstractC2290a
    /* renamed from: a */
    public void mo8271a(Object obj) {
        C5964j.m2153e(obj, "dataBeClicked");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            m926W0(KSDSPVideoListActivity.m11561C(K0, 1, str, str));
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f10302i0 = new KSDSPAdapter(this, this);
        if (this.f10308o0 == -1) {
            ((ImageView) m8268e1(R.id.icon_dsp_search)).setVisibility(0);
            ((ImageView) m8268e1(R.id.icon_dsp_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.hg.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KSDSPVideoFragment rVar = KSDSPVideoFragment.this;
                    KSDSPVideoFragment.C2292a aVar = KSDSPVideoFragment.f10300t0;
                    C5964j.m2153e(rVar, "this$0");
                    ActivityC6903p K0 = rVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    rVar.m926W0(new Intent(K0, KSDSPSearchActivity.class));
                }
            });
        }
        ViewPager2 viewPager2 = (ViewPager2) m8268e1(R.id.dsp_container);
        viewPager2.setOffscreenPageLimit(4);
        viewPager2.setOrientation(1);
        KSDSPAdapter qVar = this.f10302i0;
        if (qVar != null) {
            viewPager2.setAdapter(qVar);
            viewPager2.setOverScrollMode(2);
            viewPager2.registerOnPageChangeCallback(new C2293s(this));
            View childAt = ((ViewPager2) m8268e1(R.id.dsp_container)).getChildAt(0);
            Objects.requireNonNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.f10305l0 = (RecyclerView) childAt;
            this.f10307n0 = new DSPDKController(m946M0());
            KSExoVideoView kSExoVideoView = new KSExoVideoView(m946M0());
            this.f10306m0 = kSExoVideoView;
            kSExoVideoView.setLooping(true);
            kSExoVideoView.setRenderViewFactory(new DSPDKRenderViewFactory());
            DSPDKController dSPDKController = this.f10307n0;
            if (dSPDKController != null) {
                kSExoVideoView.setVideoController(dSPDKController);
                ((SmartRefreshLayout) m8268e1(R.id.refreshLayout)).f3268B = false;
                m8265h1(this.f10311r0);
                return;
            }
            C5964j.m2147k("mController");
            throw null;
        }
        C5964j.m2147k("dspAdapter");
        throw null;
    }

    @Override // tencent.p257hg.KSDSPAdapter.AbstractC2290a
    /* renamed from: b */
    public void mo8270b(Object obj) {
        String str;
        C5964j.m2153e(obj, "userInfo");
        KSVideo kSVideo = (KSVideo) obj;
        if (kSVideo != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            KSUser user = kSVideo.getUser();
            String valueOf = String.valueOf(user == null ? null : Integer.valueOf(user.getUid()));
            KSUser user2 = kSVideo.getUser();
            if (user2 == null || (str = user2.getNickname()) == null) {
                str = "";
            }
            m926W0(KSDSPVideoListActivity.m11561C(K0, 0, valueOf, str));
        }
    }

    @Override // tencent.p257hg.KSDSPAdapter.AbstractC2290a
    /* renamed from: c */
    public void mo8269c(Object obj) {
        C5964j.m2153e(obj, "video");
        KSVideo kSVideo = (KSVideo) obj;
        if (kSVideo != null) {
            VideoDetailsActivityV2.m11432D(m946M0(), new Video(String.valueOf(kSVideo.getId()), kSVideo.getTitle(), kSVideo.getThumbImg(), "", EnumC4689a.KS.serviceName, kSVideo.getKw()), Boolean.FALSE, null);
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10301h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f10308o0 = bundle.getInt("key_activity_param_1", -1);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f10309p0 = string;
            this.f10310q0 = bundle.getInt("key_activity_param_3", -1);
            this.f10312s0 = bundle.getInt("key_activity_param_4", -1);
        }
        int i = this.f10312s0;
        if (i != -1) {
            this.f10311r0 = i;
        }
    }

    /* renamed from: e1 */
    public View m8268e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10301h0;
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
    public final void m8267f1() {
        ((SmartRefreshLayout) m8268e1(R.id.refreshLayout)).m11329q();
        this.f10303j0 = false;
    }

    /* renamed from: g1 */
    public final void m8266g1(int i) {
        RecyclerView recyclerView = this.f10305l0;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                i2++;
                RecyclerView recyclerView2 = this.f10305l0;
                if (recyclerView2 != null) {
                    Object tag = recyclerView2.getChildAt(i2).getTag();
                    Objects.requireNonNull(tag, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.ks.dsp.play.KSDSPAdapter.VH");
                    KSDSPAdapter.C2291b bVar = (KSDSPAdapter.C2291b) tag;
                    if (bVar.f10291a == i) {
                        KSExoVideoView kSExoVideoView = this.f10306m0;
                        if (kSExoVideoView != null) {
                            kSExoVideoView.release();
                        }
                        KSExoVideoView kSExoVideoView2 = this.f10306m0;
                        if (kSExoVideoView2 != null) {
                            ViewParent parent = kSExoVideoView2.getParent();
                            if (parent instanceof FrameLayout) {
                                ((FrameLayout) parent).removeView(kSExoVideoView2);
                            }
                        }
                        KSDSPAdapter qVar = this.f10302i0;
                        if (qVar != null) {
                            String playURL = qVar.f10290c.get(i).getPlayURL();
                            KSExoVideoView kSExoVideoView3 = this.f10306m0;
                            if (kSExoVideoView3 != null) {
                                kSExoVideoView3.setUrl(playURL);
                            }
                            DSPDKController dSPDKController = this.f10307n0;
                            if (dSPDKController != null) {
                                dSPDKController.addControlComponent(bVar.f10294d, true);
                                bVar.f10295e.addView(this.f10306m0, 0);
                                KSExoVideoView kSExoVideoView4 = this.f10306m0;
                                if (kSExoVideoView4 != null) {
                                    kSExoVideoView4.start();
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
    public final void m8265h1(final int i) {
        Single kVar;
        Single i2;
        Single f;
        Single k;
        Single b;
        if (!this.f10303j0) {
            if (i == 1) {
                this.f10304k0 = true;
            }
            if (this.f10304k0) {
                this.f10303j0 = true;
                KSApi.C2158a aVar = KSApi.f9886a;
                Objects.requireNonNull(aVar);
                if (KSApi.C2158a.f9888b != null) {
                    CompositeDisposable aVar2 = this.f9200e0;
                    int i3 = this.f10308o0;
                    if (i3 == 0) {
                        KSRequest c = KSHandler.m5330c(i, this.f10309p0);
                        Objects.requireNonNull(aVar);
                        KSApi iVar = KSApi.C2158a.f9888b;
                        C5964j.m2155c(iVar);
                        i2 = iVar.m8420i(c.getTimestamp(), c.getData(), c.getSign(), (r12 & 8) != 0 ? "v1" : null);
                        kVar = i2.m3712c(C2284j.f10281a);
                        C5964j.m2154d(kVar, "{\n                //点击用户…{ it.data }\n            }");
                    } else if (i3 == 1) {
                        KSRequest b2 = KSHandler.m5331b(i, this.f10309p0);
                        Objects.requireNonNull(aVar);
                        KSApi iVar2 = KSApi.C2158a.f9888b;
                        C5964j.m2155c(iVar2);
                        f = iVar2.m8423f(b2.getTimestamp(), b2.getData(), b2.getSign(), (r12 & 8) != 0 ? "v1" : null);
                        kVar = f.m3712c(C2285k.f10282a);
                        C5964j.m2154d(kVar, "{\n                //点击ta…{ it.data }\n            }");
                    } else if (i3 == 2) {
                        KSRequest a = KSHandler.m5332a(i);
                        Objects.requireNonNull(aVar);
                        KSApi iVar3 = KSApi.C2158a.f9888b;
                        C5964j.m2155c(iVar3);
                        k = iVar3.m8418k(a.getTimestamp(), a.getData(), a.getSign(), (r12 & 8) != 0 ? "v1" : null);
                        kVar = k.m3712c(C2282h.f10278a);
                        C5964j.m2154d(kVar, "{\n                val re…data.list }\n            }");
                    } else if (i3 != 3) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("bundle_id", C1543n.f7655e);
                        jSONObject.put("new_player", C1543n.f7656f);
                        jSONObject.put("oauth_type", "android");
                        jSONObject.put("oauth_id", C1543n.f7652b);
                        jSONObject.put("theme", "kslive");
                        jSONObject.put("version", C1543n.f7653c);
                        jSONObject.put("token", "");
                        for (String str : C1543n.f7659i) {
                            C5964j.m2154d(str, "crack_header");
                            List p = C0969e.m9836p(str, new String[]{","}, false, 0, 6);
                            jSONObject.put((String) p.get(0), p.get(1));
                        }
                        jSONObject.put("limit", "24");
                        jSONObject.put("page", String.valueOf(i));
                        String encode = EncryptUtil.encode(jSONObject.toString());
                        C5964j.m2154d(encode, "data");
                        KSRequest kSRequest = new KSRequest(encode, 0L, false, 6, null);
                        Objects.requireNonNull(KSApi.f9886a);
                        KSApi iVar4 = KSApi.C2158a.f9888b;
                        C5964j.m2155c(iVar4);
                        kVar = iVar4.m8424e(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C2289o.f10286a);
                        C5964j.m2154d(kVar, "{\n                val re…{ it.data }\n            }");
                    } else {
                        KSRequest d = KSHandler.m5329d(this.f10309p0, this.f10311r0);
                        Objects.requireNonNull(aVar);
                        KSApi iVar5 = KSApi.C2158a.f9888b;
                        C5964j.m2155c(iVar5);
                        b = iVar5.m8427b(d.getTimestamp(), d.getData(), d.getSign(), (r12 & 8) != 0 ? "v1" : null);
                        kVar = b.m3712c(C2287m.f10284a);
                        C5964j.m2154d(kVar, "{\n                val re…          }\n            }");
                    }
                    aVar2.mo1729c(kVar.m3712c(C2281g.f10277a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.hg.i
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            int i4;
                            final KSDSPVideoFragment rVar = KSDSPVideoFragment.this;
                            int i5 = i;
                            List list = (List) obj;
                            KSDSPVideoFragment.C2292a aVar3 = KSDSPVideoFragment.f10300t0;
                            C5964j.m2153e(rVar, "this$0");
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                rVar.m8267f1();
                                return;
                            }
                            rVar.f10311r0 = i5;
                            if (i5 == 1 || i5 == rVar.f10312s0) {
                                ArrayList arrayList = new ArrayList();
                                if (rVar.f10308o0 != -1) {
                                    Iterator it = list.iterator();
                                    int i6 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i4 = -1;
                                            break;
                                        }
                                        if (((KSVideo) it.next()).getId() == rVar.f10310q0) {
                                            i4 = i6;
                                            break;
                                        }
                                        i6++;
                                    }
                                    if (i4 == -1 || i4 == 0) {
                                        arrayList.addAll(list);
                                    } else {
                                        outline.m3600t0(list, outline.m3610o0(list, i4, arrayList, 0, i4, i4, 1), arrayList);
                                    }
                                } else {
                                    arrayList.addAll(list);
                                }
                                KSDSPAdapter qVar = rVar.f10302i0;
                                if (qVar != null) {
                                    C5964j.m2153e(arrayList, "data");
                                    qVar.f10290c.clear();
                                    qVar.f10290c.addAll(arrayList);
                                    qVar.notifyDataSetChanged();
                                    ((ViewPager2) rVar.m8268e1(R.id.dsp_container)).postDelayed(new Runnable() { // from class: tencent.hg.l
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            KSDSPVideoFragment rVar2 = KSDSPVideoFragment.this;
                                            KSDSPVideoFragment.C2292a aVar4 = KSDSPVideoFragment.f10300t0;
                                            C5964j.m2153e(rVar2, "this$0");
                                            rVar2.m8266g1(0);
                                        }
                                    }, 500L);
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            } else {
                                KSDSPAdapter qVar2 = rVar.f10302i0;
                                if (qVar2 != null) {
                                    C5964j.m2153e(list, "data");
                                    int size = qVar2.f10290c.size();
                                    qVar2.f10290c.addAll(list);
                                    qVar2.notifyItemRangeChanged(size, qVar2.f10290c.size());
                                } else {
                                    C5964j.m2147k("dspAdapter");
                                    throw null;
                                }
                            }
                            rVar.m8267f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.hg.n
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            KSDSPVideoFragment rVar = KSDSPVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            KSDSPVideoFragment.C2292a aVar3 = KSDSPVideoFragment.f10300t0;
                            C5964j.m2153e(rVar, "this$0");
                            AnimatorSetCompat.m2317s0("数据获取失败,请稍后重试");
                            rVar.m8267f1();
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
        KSExoVideoView kSExoVideoView = this.f10306m0;
        if (kSExoVideoView != null) {
            kSExoVideoView.release();
        }
        this.f10301h0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: u0 */
    public void mo38u0() {
        this.f25992D = true;
        KSExoVideoView kSExoVideoView = this.f10306m0;
        if (kSExoVideoView != null) {
            kSExoVideoView.pause();
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        KSExoVideoView kSExoVideoView = this.f10306m0;
        if (kSExoVideoView != null) {
            kSExoVideoView.resume();
        }
    }
}
