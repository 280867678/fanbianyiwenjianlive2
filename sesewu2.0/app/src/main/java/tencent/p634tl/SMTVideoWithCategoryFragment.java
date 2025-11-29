package tencent.p634tl;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTCategory;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw.v2.nidongde.smt.video.SMTVideosActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1532h0;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p603sl.SMTApi;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.tl.i */
/* loaded from: classes.dex */
public final class SMTVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f20840p0 = 0;

    /* renamed from: l0 */
    public KSTab f20842l0;

    /* renamed from: m0 */
    public int f20843m0;

    /* renamed from: k0 */
    public Map<Integer, View> f20841k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public final SMTVideoWithCategoryListAdapter f20844n0 = new SMTVideoWithCategoryListAdapter(this, R.layout.hg_index_item_header, R.layout.smt_index_video_item);

    /* renamed from: o0 */
    public final Map<Integer, String> f20845o0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20841k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("key_activity_param_1");
            C5964j.m2155c(parcelable);
            C5964j.m2154d(parcelable, "getParcelable(KEY_ACTIVITY_PARAM_1)!!");
            this.f20842l0 = (KSTab) parcelable;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20841k0;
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
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.tl.h
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                SMTVideoWithCategoryFragment iVar = SMTVideoWithCategoryFragment.this;
                int i = SMTVideoWithCategoryFragment.f20840p0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(fVar, "it");
                iVar.m3296o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f20843m0 = 0;
        m3296o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f20844n0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSectionAverageGapItemDecoration(4.0f, 4.0f, 4.0f, 8.0f);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20841k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        SMTVideoWithCategoryListAdapter jVar = this.f20844n0;
        jVar.f8760i = new AbstractC2229c() { // from class: tencent.tl.f
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                SMTVideoWithCategoryFragment iVar = SMTVideoWithCategoryFragment.this;
                int i2 = SMTVideoWithCategoryFragment.f20840p0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    SMTVideo sMTVideo = obj2 instanceof SMTVideo ? (SMTVideo) obj2 : null;
                    if (sMTVideo != null) {
                        VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", EnumC4689a.SMT.serviceName, String.valueOf(sMTVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        jVar.f8761j = new OnItemChildClickListener() { // from class: tencent.tl.e
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                SMTVideoWithCategoryFragment iVar = SMTVideoWithCategoryFragment.this;
                int i2 = SMTVideoWithCategoryFragment.f20840p0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    SMTCategory sMTCategory = (SMTCategory) aVar.f9906b;
                    ActivityC6903p K0 = iVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    String str = C5964j.m2157a(sMTCategory.getType(), "daily") ? "smt_9_4_daily" : "smt_9_4_category";
                    String valueOf = String.valueOf(sMTCategory.getCat_id());
                    C5964j.m2153e(K0, UContent.f3484Q);
                    C5964j.m2153e(str, "videoFrom");
                    C5964j.m2153e(valueOf, "requestParam");
                    Intent intent = new Intent(K0, SMTVideosActivity.class);
                    intent.putExtra("key_activity_param_1", str);
                    intent.putExtra("key_activity_param_2", valueOf);
                    iVar.m926W0(intent);
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m3296o1() {
        CompositeDisposable aVar;
        Single kVar;
        SMTApi.C5340a aVar2 = SMTApi.f20345a;
        Objects.requireNonNull(aVar2);
        if (SMTApi.C5340a.f20347b != null) {
            final int i = this.f20843m0 + 1;
            CompositeDisposable aVar3 = this.f9200e0;
            KSTab kSTab = this.f20842l0;
            if (kSTab != null) {
                if (C5964j.m2157a(kSTab.getType(), "feature")) {
                    JSONObject jSONObject = new JSONObject();
                    aVar = aVar3;
                    jSONObject.put("bundle_id", C1532h0.f7590g);
                    jSONObject.put("new_player", C1532h0.f7589f);
                    jSONObject.put("oauth_type", "android");
                    jSONObject.put("oauth_id", C1532h0.f7587d);
                    jSONObject.put("version", C1532h0.f7586c);
                    jSONObject.put("token", C1532h0.f7588e);
                    jSONObject.put("app_flag", "av");
                    String encode = EncryptUtil.encode(jSONObject.toString());
                    C5964j.m2154d(encode, "data");
                    KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
                    Objects.requireNonNull(aVar2);
                    SMTApi hVar = SMTApi.C5340a.f20347b;
                    C5964j.m2155c(hVar);
                    kVar = hVar.m3498d(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C5515d.f20835a);
                    C5964j.m2154d(kVar, "{\n                val re…          }\n            }");
                } else {
                    aVar = aVar3;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("bundle_id", C1532h0.f7590g);
                    jSONObject2.put("new_player", C1532h0.f7589f);
                    jSONObject2.put("oauth_type", "android");
                    jSONObject2.put("oauth_id", C1532h0.f7587d);
                    jSONObject2.put("version", C1532h0.f7586c);
                    jSONObject2.put("token", C1532h0.f7588e);
                    jSONObject2.put("app_flag", "av");
                    String encode2 = EncryptUtil.encode(jSONObject2.toString());
                    C5964j.m2154d(encode2, "data");
                    KSRequest kSRequest2 = new KSRequest(encode2, System.currentTimeMillis(), true);
                    Objects.requireNonNull(aVar2);
                    SMTApi hVar2 = SMTApi.C5340a.f20347b;
                    C5964j.m2155c(hVar2);
                    kVar = hVar2.m3492j(kSRequest2.getTimestamp(), kSRequest2.getData(), kSRequest2.getSign(), "v1").m3712c(C5518g.f20838a);
                    C5964j.m2154d(kVar, "{\n                val re…          }\n            }");
                }
                aVar.mo1729c(kVar.m3712c(new AbstractC5961d() { // from class: tencent.tl.a
                    @Override // tencent.p702vr.AbstractC5961d
                    public final Object apply(Object obj) {
                        SMTVideoWithCategoryFragment iVar = SMTVideoWithCategoryFragment.this;
                        List<SMTCategory> list = (List) obj;
                        int i2 = SMTVideoWithCategoryFragment.f20840p0;
                        C5964j.m2153e(iVar, "this$0");
                        C5964j.m2153e(list, "it");
                        ArrayList Z = outline.m3640Z(iVar.f20845o0);
                        for (SMTCategory sMTCategory : list) {
                            List<SMTVideo> list2 = sMTCategory.getList();
                            Object obj2 = null;
                            if (list2 != null) {
                                Iterator<T> it = list2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (((SMTVideo) next).getCanPlay()) {
                                        obj2 = next;
                                        break;
                                    }
                                }
                                obj2 = (SMTVideo) obj2;
                            }
                            if (obj2 != null) {
                                Z.add(new CommonIndexSectionModel(true, sMTCategory));
                                for (SMTVideo sMTVideo : sMTCategory.getList()) {
                                    if (sMTVideo.getCanPlay()) {
                                        Z.add(new CommonIndexSectionModel(false, sMTVideo));
                                        iVar.f20845o0.put(Integer.valueOf(sMTVideo.getId()), sMTCategory.getName());
                                    }
                                }
                            }
                        }
                        return Z;
                    }
                }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tl.c
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        SMTVideoWithCategoryFragment iVar = SMTVideoWithCategoryFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = SMTVideoWithCategoryFragment.f20840p0;
                        C5964j.m2153e(iVar, "this$0");
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LoadMoreModule.m9962g(iVar.f20844n0.m8741i(), false, 1, null);
                        } else {
                            if (i2 == 1) {
                                iVar.f20844n0.m8735r(list);
                            } else {
                                iVar.f20844n0.m8747b(list);
                            }
                            iVar.f20843m0 = i2;
                        }
                        ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                        iVar.f20844n0.m8741i().m9963f();
                    }
                }, new AbstractC5960c() { // from class: tencent.tl.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        SMTVideoWithCategoryFragment iVar = SMTVideoWithCategoryFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = SMTVideoWithCategoryFragment.f20840p0;
                        C5964j.m2153e(iVar, "this$0");
                        ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                        iVar.f20844n0.m8741i().m9963f();
                        LoadMoreModule.m9962g(iVar.f20844n0.m8741i(), false, 1, null);
                        AnimatorSetCompat.m2317s0("无更多更数据");
                    }
                }));
                return;
            }
            C5964j.m2147k("navInfo");
            throw null;
        }
    }
}
