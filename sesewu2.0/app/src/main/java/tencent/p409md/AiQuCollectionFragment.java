package tencent.p409md;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryDetailRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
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
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p347kd.AiQuApi;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.md.h */
/* loaded from: classes.dex */
public final class AiQuCollectionFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f13741q0 = 0;

    /* renamed from: n0 */
    public AiQuVideoAdapter f13744n0;

    /* renamed from: o0 */
    public int f13745o0;

    /* renamed from: l0 */
    public Map<Integer, View> f13742l0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f13743m0 = "";

    /* renamed from: p0 */
    public String f13746p0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.aq_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13742l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            String string = bundle.getString("KEY_NI_DONG_DE_PARAM_COLLECTION_ID", "");
            C5964j.m2154d(string, "getString(KEY_NI_DONG_DE_PARAM_COLLECTION_ID, \"\")");
            this.f13743m0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13742l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.aq_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.aq_toolbar);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.md.b
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                AiQuCollectionFragment hVar = AiQuCollectionFragment.this;
                int i = AiQuCollectionFragment.f13741q0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.aq_bg));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f13745o0 = 0;
        m7053p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        AiQuVideoAdapter iVar = this.f13744n0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13742l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        AiQuVideoAdapter iVar = new AiQuVideoAdapter(this, R.layout.ai_qu_video_item);
        this.f13744n0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            AiQuVideoAdapter iVar2 = this.f13744n0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.md.e
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        AiQuCollectionFragment hVar = AiQuCollectionFragment.this;
                        int i2 = AiQuCollectionFragment.f13741q0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m7053p1();
                    }
                };
                i.m9960i(true);
                AiQuVideoAdapter iVar3 = this.f13744n0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.md.d
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            AiQuCollectionFragment hVar = AiQuCollectionFragment.this;
                            int i3 = AiQuCollectionFragment.f13741q0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
                            if (aiQuVideoModel != null) {
                                EnumC4689a aVar = EnumC4689a.AI_QU_SHI_PIN;
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), hVar.f13746p0));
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
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.aq_toolbar));
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.aq_navigator_text_color));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.aq_navigator_text_color)));
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.md.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiQuCollectionFragment hVar = AiQuCollectionFragment.this;
                int i = AiQuCollectionFragment.f13741q0;
                C5964j.m2153e(hVar, "this$0");
                hVar.m950K0().finish();
            }
        });
    }

    /* renamed from: p1 */
    public final void m7053p1() {
        Objects.requireNonNull(AiQuApi.f12791a);
        AiQuApi eVar = AiQuApi.C2892a.f12793b;
        if (eVar != null) {
            final int i = this.f13745o0 + 1;
            this.f9200e0.mo1729c(eVar.m7369f(new AiQuHomeCategoryDetailRequest(i, this.f13743m0, 0, 4, null)).m3723h(C3231a.f13733a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.md.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuCollectionFragment hVar = AiQuCollectionFragment.this;
                    int i2 = i;
                    AiQuHomeCategoryModel aiQuHomeCategoryModel = (AiQuHomeCategoryModel) obj;
                    int i3 = AiQuCollectionFragment.f13741q0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AiQuVideoAdapter iVar = hVar.f13744n0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(aiQuHomeCategoryModel, "it");
                        List<AiQuVideoModel> movies = aiQuHomeCategoryModel.getMovies();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = movies.iterator();
                        while (true) {
                            boolean z = true;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((AiQuVideoModel) next).getVideo_url() == null) {
                                z = false;
                            }
                            if (z) {
                                arrayList.add(next);
                            }
                        }
                        if (i2 == 1) {
                            hVar.f13746p0 = aiQuHomeCategoryModel.getName();
                            ((TextView) hVar.mo59e1(R.id.nav_title)).setText(hVar.f13746p0);
                            AiQuVideoAdapter iVar2 = hVar.f13744n0;
                            if (iVar2 != null) {
                                iVar2.m8735r(arrayList);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            AiQuVideoAdapter iVar3 = hVar.f13744n0;
                            if (iVar3 != null) {
                                iVar3.m8747b(arrayList);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        hVar.f13745o0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.md.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuCollectionFragment hVar = AiQuCollectionFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = AiQuCollectionFragment.f13741q0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AiQuVideoAdapter iVar = hVar.f13744n0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        AiQuVideoAdapter iVar2 = hVar.f13744n0;
                        if (iVar2 != null) {
                            LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
