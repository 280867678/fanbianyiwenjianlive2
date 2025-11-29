package tencent.p505pg;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1543n;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p226gg.KSApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.pg.f */
/* loaded from: classes.dex */
public final class KSVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f17246p0 = 0;

    /* renamed from: l0 */
    public KSVideosListAdapter f17248l0;

    /* renamed from: m0 */
    public int f17249m0;

    /* renamed from: n0 */
    public KSTab f17250n0;

    /* renamed from: k0 */
    public Map<Integer, View> f17247k0 = new LinkedHashMap();

    /* renamed from: o0 */
    public int f17251o0 = EnumC4689a.KS.type;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f17247k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_1");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…e(KEY_ACTIVITY_PARAM_1)!!");
        this.f17250n0 = (KSTab) parcelable;
        this.f17251o0 = m948L0().getInt("key_activity_param_2");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17247k0;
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        smartRefreshLayout.m11341A(new ClassicsHeader(m946M0()));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f17249m0 = 0;
        m4905o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KSVideosListAdapter gVar = this.f17248l0;
        if (gVar != null) {
            return gVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f17247k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KSVideosListAdapter gVar = new KSVideosListAdapter(this, R.layout.ks_video_item);
        this.f17248l0 = gVar;
        gVar.m8741i().m9960i(true);
        KSVideosListAdapter gVar2 = this.f17248l0;
        if (gVar2 != null) {
            LoadMoreModule i = gVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.pg.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    KSVideoFragment fVar = KSVideoFragment.this;
                    int i2 = KSVideoFragment.f17246p0;
                    C5964j.m2153e(fVar, "this$0");
                    fVar.m4905o1();
                }
            };
            i.m9960i(true);
            KSVideosListAdapter gVar3 = this.f17248l0;
            if (gVar3 != null) {
                gVar3.f8760i = new AbstractC2229c() { // from class: tencent.pg.a
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        KSVideoFragment fVar = KSVideoFragment.this;
                        int i3 = KSVideoFragment.f17246p0;
                        C5964j.m2153e(fVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
                        if (kSVideo != null) {
                            EnumC4689a aVar = EnumC4689a.KS;
                            VideoDetailsActivityV2.m11432D(fVar.m946M0(), new Video(String.valueOf(kSVideo.getId()), kSVideo.getTitle(), kSVideo.getThumbImg(), kSVideo.getVideoUrl(), aVar.serviceName, kSVideo.getKw()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, kSVideo.getTitle(), kSVideo.getThumbImg(), String.valueOf(kSVideo.getId()), kSVideo.getVideoUrl(), ""));
                        }
                    }
                };
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m4905o1() {
        Single<KSResponse<KSVideosResponse>> kVar;
        Objects.requireNonNull(KSApi.f9886a);
        if (KSApi.C2158a.f9888b != null) {
            final int i = this.f17249m0 + 1;
            CompositeDisposable aVar = this.f9200e0;
            KSTab kSTab = this.f17250n0;
            if (kSTab != null) {
                if (C5964j.m2157a(kSTab.getType(), "recommend")) {
                    int i2 = this.f17251o0;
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
                    jSONObject.put("official", i2 == EnumC4689a.KS.type ? "0" : "1");
                    jSONObject.put("page", String.valueOf(i));
                    String encode = EncryptUtil.encode(jSONObject.toString());
                    C5964j.m2154d(encode, "data");
                    KSRequest kSRequest = new KSRequest(encode, 0L, false, 6, null);
                    Objects.requireNonNull(KSApi.f9886a);
                    KSApi iVar = KSApi.C2158a.f9888b;
                    C5964j.m2155c(iVar);
                    kVar = iVar.m8422g(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1");
                } else {
                    KSTab kSTab2 = this.f17250n0;
                    if (kSTab2 != null) {
                        String params = kSTab2.getParams();
                        int i3 = this.f17251o0;
                        C5964j.m2153e(params, "tag");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("bundle_id", C1543n.f7655e);
                        jSONObject2.put("new_player", C1543n.f7656f);
                        jSONObject2.put("oauth_type", "android");
                        jSONObject2.put("oauth_id", C1543n.f7652b);
                        jSONObject2.put("theme", "kslive");
                        jSONObject2.put("version", C1543n.f7653c);
                        jSONObject2.put("token", "");
                        for (String str2 : C1543n.f7659i) {
                            C5964j.m2154d(str2, "crack_header");
                            List p2 = C0969e.m9836p(str2, new String[]{","}, false, 0, 6);
                            jSONObject2.put((String) p2.get(0), p2.get(1));
                        }
                        jSONObject2.put("limit", "24");
                        jSONObject2.put("official", i3 == EnumC4689a.KS.type ? "0" : "1");
                        jSONObject2.put("page", String.valueOf(i));
                        jSONObject2.put("tag", params);
                        String encode2 = EncryptUtil.encode(jSONObject2.toString());
                        C5964j.m2154d(encode2, "data");
                        KSRequest kSRequest2 = new KSRequest(encode2, 0L, false, 6, null);
                        Objects.requireNonNull(KSApi.f9886a);
                        KSApi iVar2 = KSApi.C2158a.f9888b;
                        C5964j.m2155c(iVar2);
                        kVar = iVar2.m8419j(kSRequest2.getTimestamp(), kSRequest2.getData(), kSRequest2.getSign(), "v1");
                    } else {
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                }
                aVar.mo1729c(kVar.m3712c(C4345e.f17245a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pg.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        KSVideoFragment fVar = KSVideoFragment.this;
                        int i4 = i;
                        List list = (List) obj;
                        int i5 = KSVideoFragment.f17246p0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        KSVideosListAdapter gVar = fVar.f17248l0;
                        if (gVar != null) {
                            gVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                KSVideosListAdapter gVar2 = fVar.f17248l0;
                                if (gVar2 != null) {
                                    LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                if (i4 == 1) {
                                    KSVideosListAdapter gVar3 = fVar.f17248l0;
                                    if (gVar3 != null) {
                                        gVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    KSVideosListAdapter gVar4 = fVar.f17248l0;
                                    if (gVar4 != null) {
                                        gVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                fVar.f17249m0 = i4;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.pg.c
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        KSVideoFragment fVar = KSVideoFragment.this;
                        Throwable th = (Throwable) obj;
                        int i4 = KSVideoFragment.f17246p0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        KSVideosListAdapter gVar = fVar.f17248l0;
                        if (gVar != null) {
                            gVar.m8741i().m9963f();
                            KSVideosListAdapter gVar2 = fVar.f17248l0;
                            if (gVar2 != null) {
                                LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }));
                return;
            }
            C5964j.m2147k("navInfo");
            throw null;
        }
    }
}
