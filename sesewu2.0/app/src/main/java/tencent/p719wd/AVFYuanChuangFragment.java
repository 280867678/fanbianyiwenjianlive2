package tencent.p719wd;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel;
import com.qq.ssw.v2.nidongde.avfan.yuanchuang.AVFVideosActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p564rd.AVFApi;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.wd.s */
/* loaded from: classes.dex */
public final class AVFYuanChuangFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f23727n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f23728k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public AVFYuanChuangAdapter f23729l0;

    /* renamed from: m0 */
    public int f23730m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23728k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23728k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.avf_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.avf_bg);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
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
        this.f23730m0 = 0;
        Objects.requireNonNull(AVFApi.f19867a);
        AVFApi aVar = AVFApi.C5149a.f19869b;
        if (aVar != null) {
            final int i = this.f23730m0 + 1;
            this.f9200e0.mo1729c(aVar.m3763h(0, 30).m3712c(C6201o.f23717a).m3712c(C6197k.f23712a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wd.l
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AVFYuanChuangFragment sVar = AVFYuanChuangFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = AVFYuanChuangFragment.f23727n0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AVFYuanChuangAdapter rVar = sVar.f23729l0;
                    if (rVar != null) {
                        rVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            AVFYuanChuangAdapter rVar2 = sVar.f23729l0;
                            if (rVar2 != null) {
                                rVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            AVFYuanChuangAdapter rVar3 = sVar.f23729l0;
                            if (rVar3 != null) {
                                rVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        sVar.f23730m0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.wd.n
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AVFYuanChuangFragment sVar = AVFYuanChuangFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = AVFYuanChuangFragment.f23727n0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AVFYuanChuangAdapter rVar = sVar.f23729l0;
                    if (rVar != null) {
                        rVar.m8741i().m9963f();
                        AVFYuanChuangAdapter rVar2 = sVar.f23729l0;
                        if (rVar2 != null) {
                            LoadMoreModule.m9962g(rVar2.m8741i(), false, 1, null);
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
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        AVFYuanChuangAdapter rVar = this.f23729l0;
        if (rVar != null) {
            return rVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSectionAverageGapItemDecoration(4.0f, 0.0f, 6.0f, 0.0f);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23728k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        AVFYuanChuangAdapter rVar = new AVFYuanChuangAdapter(this, R.layout.avf_yuanchuang_item_header, R.layout.avf_yuanchuang_item);
        this.f23729l0 = rVar;
        if (rVar != null) {
            rVar.f8760i = new AbstractC2229c() { // from class: tencent.wd.p
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    AVFYuanChuangFragment sVar = AVFYuanChuangFragment.this;
                    int i2 = AVFYuanChuangFragment.f23727n0;
                    C5964j.m2153e(sVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                    if (aVar != null && !aVar.f9905a) {
                        Object obj2 = aVar.f9906b;
                        AVFVideo aVFVideo = obj2 instanceof AVFVideo ? (AVFVideo) obj2 : null;
                        if (aVFVideo != null) {
                            VideoDetailsActivityV2.m11432D(sVar.m946M0(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), EnumC4689a.AVF.serviceName, aVFVideo.getKw()), Boolean.FALSE, null);
                        }
                    }
                }
            };
            if (rVar != null) {
                rVar.f8761j = new OnItemChildClickListener() { // from class: tencent.wd.m
                    @Override // tencent.p244h3.OnItemChildClickListener
                    /* renamed from: a */
                    public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                        AVFYuanChuangFragment sVar = AVFYuanChuangFragment.this;
                        int i2 = AVFYuanChuangFragment.f23727n0;
                        C5964j.m2153e(sVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        AVFYuanChuangModel aVFYuanChuangModel = null;
                        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                        if (aVar != null && aVar.f9905a) {
                            Object obj2 = aVar.f9906b;
                            if (obj2 instanceof AVFYuanChuangModel) {
                                aVFYuanChuangModel = (AVFYuanChuangModel) obj2;
                            }
                            if (aVFYuanChuangModel != null) {
                                Context M0 = sVar.m946M0();
                                C5964j.m2154d(M0, "requireContext()");
                                sVar.m926W0(AVFVideosActivity.m11610C(M0, aVFYuanChuangModel.getContentId(), aVFYuanChuangModel.getContentName(), 0));
                            }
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
}
