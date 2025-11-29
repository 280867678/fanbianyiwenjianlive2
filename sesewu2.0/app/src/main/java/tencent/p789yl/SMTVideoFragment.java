package tencent.p789yl;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1532h0;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p603sl.SMTApi;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.yl.i */
/* loaded from: classes.dex */
public final class SMTVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f26596o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f26597k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public SMTVideosListAdapter f26598l0;

    /* renamed from: m0 */
    public int f26599m0;

    /* renamed from: n0 */
    public KSTab f26600n0;

    public SMTVideoFragment() {
        EnumC4689a aVar = EnumC4689a.KS;
    }

    /* renamed from: p1 */
    public static final SMTVideoFragment m516p1(KSTab kSTab, int i) {
        C5964j.m2153e(kSTab, "navInfo");
        SMTVideoFragment iVar = new SMTVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_activity_param_1", kSTab);
        bundle.putInt("key_activity_param_2", i);
        iVar.m936R0(bundle);
        return iVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f26597k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_1");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…e(KEY_ACTIVITY_PARAM_1)!!");
        this.f26600n0 = (KSTab) parcelable;
        m948L0().getInt("key_activity_param_2");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26597k0;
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
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f26599m0 = 0;
        m517o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        SMTVideosListAdapter mVar = this.f26598l0;
        if (mVar != null) {
            return mVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(4), (int) OkHttpUtils.m3769z(4), 0, 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f26597k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        SMTVideosListAdapter mVar = new SMTVideosListAdapter(this, R.layout.smt_video_item);
        this.f26598l0 = mVar;
        mVar.m8741i().m9960i(true);
        SMTVideosListAdapter mVar2 = this.f26598l0;
        if (mVar2 != null) {
            LoadMoreModule i = mVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.yl.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    SMTVideoFragment iVar = SMTVideoFragment.this;
                    int i2 = SMTVideoFragment.f26596o0;
                    C5964j.m2153e(iVar, "this$0");
                    iVar.m517o1();
                }
            };
            i.m9960i(true);
            SMTVideosListAdapter mVar3 = this.f26598l0;
            if (mVar3 != null) {
                mVar3.f8760i = new AbstractC2229c() { // from class: tencent.yl.g
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        SMTVideoFragment iVar = SMTVideoFragment.this;
                        int i3 = SMTVideoFragment.f26596o0;
                        C5964j.m2153e(iVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        SMTVideo sMTVideo = obj instanceof SMTVideo ? (SMTVideo) obj : null;
                        if (sMTVideo != null) {
                            VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", EnumC4689a.SMT.serviceName, String.valueOf(sMTVideo.getId())), Boolean.FALSE, null);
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
    public final void m517o1() {
        final SMTVideoFragment iVar;
        Single kVar;
        SMTApi.C5340a aVar = SMTApi.f20345a;
        Objects.requireNonNull(aVar);
        if (SMTApi.C5340a.f20347b != null) {
            final int i = this.f26599m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            KSTab kSTab = this.f26600n0;
            if (kSTab != null) {
                if (C5964j.m2157a(kSTab.getType(), "smt_9_4_daily")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bundle_id", C1532h0.f7590g);
                    jSONObject.put("new_player", C1532h0.f7589f);
                    jSONObject.put("oauth_type", "android");
                    jSONObject.put("oauth_id", C1532h0.f7587d);
                    jSONObject.put("version", C1532h0.f7586c);
                    jSONObject.put("token", C1532h0.f7588e);
                    jSONObject.put("app_flag", "av");
                    jSONObject.put("date", "");
                    jSONObject.put("page", String.valueOf(i));
                    String encode = EncryptUtil.encode(jSONObject.toString());
                    C5964j.m2154d(encode, "data");
                    KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
                    Objects.requireNonNull(aVar);
                    SMTApi hVar = SMTApi.C5340a.f20347b;
                    C5964j.m2155c(hVar);
                    kVar = hVar.m3495g(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C7050c.f26589a);
                    C5964j.m2154d(kVar, "{\n            val reques…              }\n        }");
                } else {
                    KSTab kSTab2 = this.f26600n0;
                    if (kSTab2 == null) {
                        C5964j.m2147k("navInfo");
                        throw null;
                    } else if (C5964j.m2157a(kSTab2.getType(), "smt_9_4_category")) {
                        KSTab kSTab3 = this.f26600n0;
                        if (kSTab3 != null) {
                            String params = kSTab3.getParams();
                            C5964j.m2153e(params, "category");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("bundle_id", C1532h0.f7590g);
                            jSONObject2.put("new_player", C1532h0.f7589f);
                            jSONObject2.put("oauth_type", "android");
                            jSONObject2.put("oauth_id", C1532h0.f7587d);
                            jSONObject2.put("version", C1532h0.f7586c);
                            jSONObject2.put("token", C1532h0.f7588e);
                            jSONObject2.put("app_flag", "av");
                            jSONObject2.put("cat", params);
                            jSONObject2.put("page", String.valueOf(i));
                            String encode2 = EncryptUtil.encode(jSONObject2.toString());
                            C5964j.m2154d(encode2, "data");
                            KSRequest kSRequest2 = new KSRequest(encode2, System.currentTimeMillis(), true);
                            Objects.requireNonNull(aVar);
                            SMTApi hVar2 = SMTApi.C5340a.f20347b;
                            C5964j.m2155c(hVar2);
                            kVar = hVar2.m3490l(kSRequest2.getTimestamp(), kSRequest2.getData(), kSRequest2.getSign(), "v1").m3712c(C7051d.f26590a);
                            C5964j.m2154d(kVar, "{\n            val reques…              }\n        }");
                        } else {
                            C5964j.m2147k("navInfo");
                            throw null;
                        }
                    } else {
                        KSTab kSTab4 = this.f26600n0;
                        if (kSTab4 != null) {
                            C5964j.m2153e(kSTab4, "navInfo");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("bundle_id", C1532h0.f7590g);
                            jSONObject3.put("new_player", C1532h0.f7589f);
                            jSONObject3.put("oauth_type", "android");
                            jSONObject3.put("oauth_id", C1532h0.f7587d);
                            jSONObject3.put("version", C1532h0.f7586c);
                            jSONObject3.put("token", C1532h0.f7588e);
                            jSONObject3.put("app_flag", "av");
                            jSONObject3.put("cat", kSTab4.getParams());
                            jSONObject3.put("page", String.valueOf(i));
                            String encode3 = EncryptUtil.encode(jSONObject3.toString());
                            C5964j.m2154d(encode3, "data");
                            KSRequest kSRequest3 = new KSRequest(encode3, System.currentTimeMillis(), true);
                            Objects.requireNonNull(aVar);
                            SMTApi hVar3 = SMTApi.C5340a.f20347b;
                            C5964j.m2155c(hVar3);
                            StringBuilder sb = new StringBuilder();
                            sb.append(C1532h0.f7585b);
                            sb.append("/api.php/");
                            iVar = this;
                            KSTab kSTab5 = iVar.f26600n0;
                            if (kSTab5 != null) {
                                sb.append((Object) kSTab5.getApi());
                                kVar = hVar3.m3493i(sb.toString(), kSRequest3.getTimestamp(), kSRequest3.getData(), kSRequest3.getSign(), "v1").m3712c(C7052e.f26591a);
                                C5964j.m2154d(kVar, "{\n            val reques…              }\n        }");
                                aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yl.a
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        SMTVideoFragment iVar2 = SMTVideoFragment.this;
                                        int i2 = i;
                                        List list = (List) obj;
                                        int i3 = SMTVideoFragment.f26596o0;
                                        C5964j.m2153e(iVar2, "this$0");
                                        ((SmartRefreshLayout) iVar2.mo59e1(R.id.refreshLayout)).m11329q();
                                        SMTVideosListAdapter mVar = iVar2.f26598l0;
                                        if (mVar != null) {
                                            mVar.m8741i().m9963f();
                                            C5964j.m2154d(list, "it");
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj2 : list) {
                                                if (((SMTVideo) obj2).getCanPlay()) {
                                                    arrayList.add(obj2);
                                                }
                                            }
                                            if (list.isEmpty()) {
                                                SMTVideosListAdapter mVar2 = iVar2.f26598l0;
                                                if (mVar2 != null) {
                                                    LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
                                                } else {
                                                    C5964j.m2147k("adapter");
                                                    throw null;
                                                }
                                            } else {
                                                if (i2 == 1) {
                                                    SMTVideosListAdapter mVar3 = iVar2.f26598l0;
                                                    if (mVar3 != null) {
                                                        mVar3.m8735r(arrayList);
                                                    } else {
                                                        C5964j.m2147k("adapter");
                                                        throw null;
                                                    }
                                                } else {
                                                    SMTVideosListAdapter mVar4 = iVar2.f26598l0;
                                                    if (mVar4 != null) {
                                                        mVar4.m8747b(arrayList);
                                                    } else {
                                                        C5964j.m2147k("adapter");
                                                        throw null;
                                                    }
                                                }
                                                iVar2.f26599m0 = i2;
                                            }
                                        } else {
                                            C5964j.m2147k("adapter");
                                            throw null;
                                        }
                                    }
                                }, new AbstractC5960c() { // from class: tencent.yl.f
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        SMTVideoFragment iVar2 = SMTVideoFragment.this;
                                        Throwable th = (Throwable) obj;
                                        int i2 = SMTVideoFragment.f26596o0;
                                        C5964j.m2153e(iVar2, "this$0");
                                        ((SmartRefreshLayout) iVar2.mo59e1(R.id.refreshLayout)).m11329q();
                                        SMTVideosListAdapter mVar = iVar2.f26598l0;
                                        if (mVar != null) {
                                            mVar.m8741i().m9963f();
                                            SMTVideosListAdapter mVar2 = iVar2.f26598l0;
                                            if (mVar2 != null) {
                                                LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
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
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                }
                iVar = this;
                aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yl.a
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        SMTVideoFragment iVar2 = SMTVideoFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = SMTVideoFragment.f26596o0;
                        C5964j.m2153e(iVar2, "this$0");
                        ((SmartRefreshLayout) iVar2.mo59e1(R.id.refreshLayout)).m11329q();
                        SMTVideosListAdapter mVar = iVar2.f26598l0;
                        if (mVar != null) {
                            mVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (((SMTVideo) obj2).getCanPlay()) {
                                    arrayList.add(obj2);
                                }
                            }
                            if (list.isEmpty()) {
                                SMTVideosListAdapter mVar2 = iVar2.f26598l0;
                                if (mVar2 != null) {
                                    LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                if (i2 == 1) {
                                    SMTVideosListAdapter mVar3 = iVar2.f26598l0;
                                    if (mVar3 != null) {
                                        mVar3.m8735r(arrayList);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    SMTVideosListAdapter mVar4 = iVar2.f26598l0;
                                    if (mVar4 != null) {
                                        mVar4.m8747b(arrayList);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                iVar2.f26599m0 = i2;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.yl.f
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        SMTVideoFragment iVar2 = SMTVideoFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = SMTVideoFragment.f26596o0;
                        C5964j.m2153e(iVar2, "this$0");
                        ((SmartRefreshLayout) iVar2.mo59e1(R.id.refreshLayout)).m11329q();
                        SMTVideosListAdapter mVar = iVar2.f26598l0;
                        if (mVar != null) {
                            mVar.m8741i().m9963f();
                            SMTVideosListAdapter mVar2 = iVar2.f26598l0;
                            if (mVar2 != null) {
                                LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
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
