package tencent.p783yf;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.main.view.Menu;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHChannel;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw.v2.nidongde.p010kh.collection.KHCollectionActivity;
import com.qq.ssw.v2.nidongde.p010kh.label.KHLabelsActivity;
import com.qq.ssw.v2.nidongde.p010kh.p011pd.KHPDActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p195fg.KHUtil;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.yf.l */
/* loaded from: classes.dex */
public final class KHIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f26496k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f26497h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final KHIndexAdapter f26498i0 = new KHIndexAdapter(this, R.layout.kh_list_item_header, R.layout.kh_video_item);

    /* renamed from: j0 */
    public final Map<String, String> f26499j0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.kh_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((SmartRefreshLayout) m541e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.yf.i
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(fVar, "it");
                lVar.m540f1();
            }
        };
        ((Menu) m541e1(R.id.kh_top_zq)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yf.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                ActivityC6903p K0 = lVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                Intent intent = new Intent(K0, KHLabelsActivity.class);
                intent.putExtra("key_activity_param_1", 1);
                lVar.m926W0(intent);
            }
        });
        ((Menu) m541e1(R.id.kh_top_pd)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yf.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                ActivityC6903p K0 = lVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                lVar.m926W0(KHPDActivity.m11571C(K0, "频道", 2));
            }
        });
        ((Menu) m541e1(R.id.kh_top_rw)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yf.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                ActivityC6903p K0 = lVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                lVar.m926W0(KHPDActivity.m11571C(K0, "人物", 3));
            }
        });
        ((Menu) m541e1(R.id.kh_top_hj)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                ActivityC6903p K0 = lVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                lVar.m926W0(KHPDActivity.m11571C(K0, "合集", 4));
            }
        });
        KHIndexAdapter kVar = this.f26498i0;
        kVar.f8760i = new AbstractC2229c() { // from class: tencent.yf.b
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i2 = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                KHVideo kHVideo = null;
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    if (obj2 instanceof KHVideo) {
                        kHVideo = (KHVideo) obj2;
                    }
                    if (kHVideo != null) {
                        EnumC4689a aVar2 = EnumC4689a.KH;
                        VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", aVar2.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar2.type, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", lVar.f26499j0.get(kHVideo.getId())));
                    }
                }
            }
        };
        kVar.f8761j = new OnItemChildClickListener() { // from class: tencent.yf.h
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                KHIndexFragment lVar = KHIndexFragment.this;
                int i2 = KHIndexFragment.f26496k0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                KHChannel kHChannel = null;
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    if (obj2 instanceof KHChannel) {
                        kHChannel = (KHChannel) obj2;
                    }
                    if (kHChannel != null) {
                        ActivityC6903p K0 = lVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        lVar.m926W0(KHCollectionActivity.m11574C(K0, C5964j.m2157a(kHChannel.getFlag(), "3") ? kHChannel.getModuleId() : kHChannel.getChannelId(), kHChannel.getName(), C5964j.m2157a(kHChannel.getFlag(), "3") ? 6 : 0));
                    }
                }
            }
        };
        ((RecyclerView) m541e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(6.0f, 0.0f, 6.0f, 0.0f, (RecyclerView) m541e1(R.id.recycler_view));
        ((RecyclerView) m541e1(R.id.recycler_view)).setAdapter(this.f26498i0);
        ((SmartRefreshLayout) m541e1(R.id.swipe_refresh_layout)).m11331l();
        m540f1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f26497h0.clear();
    }

    /* renamed from: e1 */
    public View m541e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26497h0;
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
    public final void m540f1() {
        KHApi.C5871a aVar = KHApi.f22597a;
        Objects.requireNonNull(aVar);
        if (KHApi.C5871a.f22599b != null) {
            Map<String, String> c = KHUtil.m8563c();
            KHCommonRequest a = KHUtil.m8565a(null);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            KHApi aVar3 = KHApi.C5871a.f22599b;
            C5964j.m2155c(aVar3);
            C5964j.m2154d(c, "headers");
            C5964j.m2155c(a);
            aVar2.mo1729c(aVar3.m2209m(c, a).m3712c(new AbstractC5961d() { // from class: tencent.yf.j
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    KHIndexFragment lVar = KHIndexFragment.this;
                    KHResponse kHResponse = (KHResponse) obj;
                    int i = KHIndexFragment.f26496k0;
                    C5964j.m2153e(lVar, "this$0");
                    C5964j.m2153e(kHResponse, "it");
                    lVar.f26499j0.clear();
                    ArrayList arrayList = new ArrayList();
                    for (KHChannel kHChannel : (List) kHResponse.getData()) {
                        arrayList.add(new CommonIndexSectionModel(true, kHChannel));
                        for (KHVideo kHVideo : kHChannel.getPList()) {
                            arrayList.add(new CommonIndexSectionModel(false, kHVideo));
                            lVar.f26499j0.put(kHVideo.getId(), kHChannel.getName());
                        }
                    }
                    return arrayList;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yf.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHIndexFragment lVar = KHIndexFragment.this;
                    List list = (List) obj;
                    int i = KHIndexFragment.f26496k0;
                    C5964j.m2153e(lVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) lVar.m541e1(R.id.swipe_refresh_layout)).m11328r(500);
                    lVar.f26498i0.m8735r(list);
                }
            }, C6994c.f26487a));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f26497h0.clear();
    }
}
