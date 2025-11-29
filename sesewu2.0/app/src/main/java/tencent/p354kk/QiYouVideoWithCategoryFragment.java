package tencent.p354kk;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentHeader;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.qq.ssw.v2.nidongde.qiyou.video.QiYouVideosActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p261hk.QiYouApi;
import tencent.p362ks.Schedulers;
import tencent.p416mk.QiYouHandler;
import tencent.p453nq.RefreshLayout;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.kk.s */
/* loaded from: classes.dex */
public final class QiYouVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f12896p0 = 0;

    /* renamed from: l0 */
    public QiYouNavInfo f12898l0;

    /* renamed from: m0 */
    public int f12899m0;

    /* renamed from: k0 */
    public Map<Integer, View> f12897k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public int f12900n0 = -1;

    /* renamed from: o0 */
    public final QiYouVideoWithCategoryListAdapter f12901o0 = new QiYouVideoWithCategoryListAdapter(this, R.layout.hg_index_item_header, R.layout.qi_you_index_video_item);

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f12897k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("key_activity_param_1");
            C5964j.m2155c(parcelable);
            C5964j.m2154d(parcelable, "getParcelable(KEY_ACTIVITY_PARAM_1)!!");
            this.f12898l0 = (QiYouNavInfo) parcelable;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12897k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.qiyou_bg);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.kk.h
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                int i = QiYouVideoWithCategoryFragment.f12896p0;
                C5964j.m2153e(sVar, "this$0");
                C5964j.m2153e(fVar, "it");
                sVar.m7345o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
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
        this.f12899m0 = 0;
        m7345o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f12901o0;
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
        this.f12897k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f12901o0.m8741i().m9960i(true);
        LoadMoreModule i = this.f12901o0.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.kk.g
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                int i2 = QiYouVideoWithCategoryFragment.f12896p0;
                C5964j.m2153e(sVar, "this$0");
                sVar.m7345o1();
            }
        };
        i.m9960i(true);
        QiYouVideoWithCategoryListAdapter tVar = this.f12901o0;
        tVar.f8760i = new AbstractC2229c() { // from class: tencent.kk.l
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                int i3 = QiYouVideoWithCategoryFragment.f12896p0;
                C5964j.m2153e(sVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    QiYouVideo qiYouVideo = obj2 instanceof QiYouVideo ? (QiYouVideo) obj2 : null;
                    if (qiYouVideo != null) {
                        VideoDetailsActivityV2.m11432D(sVar.m946M0(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), qiYouVideo.getPlayUrl(), EnumC4689a.QiYou.serviceName, String.valueOf(qiYouVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        tVar.f8761j = new OnItemChildClickListener() { // from class: tencent.kk.k
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                int i3 = QiYouVideoWithCategoryFragment.f12896p0;
                C5964j.m2153e(sVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) aVar.f9906b;
                    ActivityC6903p K0 = sVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    int id = qiYouShouYeContentResponse.getId();
                    QiYouShouYeContentHeader header = qiYouShouYeContentResponse.getHeader();
                    C5964j.m2155c(header);
                    String title = header.getTitle();
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(title, "navTitle");
                    Intent intent = new Intent(K0, QiYouVideosActivity.class);
                    intent.putExtra("key_activity_param_1", id);
                    intent.putExtra("key_activity_param_2", title);
                    sVar.m926W0(intent);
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
    public final void m7345o1() {
        Single kVar;
        QiYouApi.C2318a aVar = QiYouApi.f10354a;
        Objects.requireNonNull(aVar);
        if (QiYouApi.C2318a.f10356b != null) {
            final int i = this.f12899m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (i == 1) {
                QiYouHandler aVar3 = QiYouHandler.f13900a;
                QiYouNavInfo qiYouNavInfo = this.f12898l0;
                if (qiYouNavInfo != null) {
                    String valueOf = String.valueOf(qiYouNavInfo.getId());
                    C5964j.m2153e(valueOf, "nav");
                    JSONObject c = QiYouHandler.m7006c(aVar3, "index", "index", null, 4);
                    c.put("nav", valueOf);
                    String jSONObject = c.toString();
                    C5964j.m2154d(jSONObject, "jsonObject.toString()");
                    QiYouRequest qiYouRequest = new QiYouRequest(aVar3.m7005d(jSONObject));
                    Objects.requireNonNull(aVar);
                    QiYouApi aVar4 = QiYouApi.C2318a.f10356b;
                    C5964j.m2155c(aVar4);
                    kVar = aVar4.m8245b(qiYouRequest.getTimestamp(), qiYouRequest.getData(), qiYouRequest.getSign()).m3712c(C2952m.f12888a).m3712c(new AbstractC5961d() { // from class: tencent.kk.j
                        @Override // tencent.p702vr.AbstractC5961d
                        public final Object apply(Object obj) {
                            QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                            List<QiYouShouYeContentResponse> list = (List) obj;
                            int i2 = QiYouVideoWithCategoryFragment.f12896p0;
                            C5964j.m2153e(sVar, "this$0");
                            C5964j.m2153e(list, "it");
                            ArrayList arrayList = new ArrayList();
                            for (QiYouShouYeContentResponse qiYouShouYeContentResponse : list) {
                                ArrayList arrayList2 = new ArrayList();
                                for (QiYouVideo qiYouVideo : qiYouShouYeContentResponse.getItems()) {
                                    if (qiYouVideo.getCanPlay()) {
                                        arrayList2.add(qiYouVideo);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    if (qiYouShouYeContentResponse.getHeader() != null) {
                                        arrayList.add(new CommonIndexSectionModel(true, qiYouShouYeContentResponse));
                                    }
                                    Iterator it = arrayList2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(new CommonIndexSectionModel(false, (QiYouVideo) it.next()));
                                    }
                                }
                            }
                            sVar.f12900n0 = ((QiYouShouYeContentResponse) C4211b.m5267d(list)).getId();
                            return arrayList;
                        }
                    });
                    C5964j.m2154d(kVar, "QiYouApi.api!!.fetchShou… parsedData\n            }");
                } else {
                    C5964j.m2147k("navInfo");
                    throw null;
                }
            } else {
                QiYouRequest b = QiYouHandler.f13900a.m7007b(String.valueOf(this.f12900n0), String.valueOf(i));
                Objects.requireNonNull(aVar);
                QiYouApi aVar5 = QiYouApi.C2318a.f10356b;
                C5964j.m2155c(aVar5);
                kVar = aVar5.m8246a(b.getTimestamp(), b.getData(), b.getSign()).m3712c(C2953n.f12889a).m3712c(C2945f.f12881a);
                C5964j.m2154d(kVar, "QiYouApi.api!!.fetchVide… parsedData\n            }");
            }
            aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kk.o
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = QiYouVideoWithCategoryFragment.f12896p0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    sVar.f12901o0.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    if (list.isEmpty()) {
                        LoadMoreModule.m9962g(sVar.f12901o0.m8741i(), false, 1, null);
                        return;
                    }
                    if (i2 == 1) {
                        sVar.f12901o0.m8735r(list);
                    } else {
                        sVar.f12901o0.m8747b(list);
                    }
                    sVar.f12899m0 = i2;
                }
            }, new AbstractC5960c() { // from class: tencent.kk.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiYouVideoWithCategoryFragment sVar = QiYouVideoWithCategoryFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = QiYouVideoWithCategoryFragment.f12896p0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    sVar.f12901o0.m8741i().m9963f();
                    LoadMoreModule.m9962g(sVar.f12901o0.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
