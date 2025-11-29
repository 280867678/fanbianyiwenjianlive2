package tencent.p198fj;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuCategory;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVIdeo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p039aj.MiGuApi;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.C1561w;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.fj.g */
/* loaded from: classes.dex */
public final class MiGuVideoListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f9336o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f9337k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f9338l0;

    /* renamed from: m0 */
    public MiGuVideoListAdapter f9339m0;

    /* renamed from: n0 */
    public MiGuCategory f9340n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9337k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_1");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…e(KEY_ACTIVITY_PARAM_1)!!");
        this.f9340n0 = (MiGuCategory) parcelable;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9337k0;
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
        recyclerView.setBackgroundResource(R.color.bl_bg);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.bl_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.bl_bg));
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
        this.f9338l0 = 0;
        m8558o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MiGuVideoListAdapter fVar = this.f9339m0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        int z = (int) OkHttpUtils.m3769z(4);
        return new CommonVideoGridSpacingItemDecoration(z, true, z, z);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9337k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MiGuVideoListAdapter fVar = new MiGuVideoListAdapter(this, R.layout.common_video_item);
        this.f9339m0 = fVar;
        LoadMoreModule i = fVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.fj.d
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                MiGuVideoListFragment gVar = MiGuVideoListFragment.this;
                int i2 = MiGuVideoListFragment.f9336o0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m8558o1();
            }
        };
        i.m9960i(true);
        MiGuVideoListAdapter fVar2 = this.f9339m0;
        if (fVar2 != null) {
            fVar2.f8760i = new AbstractC2229c() { // from class: tencent.fj.a
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    MiGuVideoListFragment gVar = MiGuVideoListFragment.this;
                    int i3 = MiGuVideoListFragment.f9336o0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    MiGuVIdeo miGuVideo = obj instanceof MiGuVIdeo ? (MiGuVIdeo) obj : null;
                    if (miGuVideo != null) {
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(miGuVideo.getId(), miGuVideo.getTitle(), "", "", EnumC4689a.MiGu.serviceName, miGuVideo.getId()), Boolean.FALSE, null);
                    }
                }
            };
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
    public final void m8558o1() {
        MiGuApi.C0915a aVar = MiGuApi.f5538a;
        Objects.requireNonNull(aVar);
        if (MiGuApi.C0915a.f5540b != null) {
            final int i = this.f9338l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            MiGuApi iVar = MiGuApi.C0915a.f5540b;
            C5964j.m2155c(iVar);
            MiGuCategory miGuCategory = this.f9340n0;
            if (miGuCategory != null) {
                String id = miGuCategory.getId();
                String str = C1561w.f7765b;
                C5964j.m2154d(str, "VERSION");
                String q = LSJUtil.m6743q(C1561w.f7766c);
                C5964j.m2154d(q, "generateSign(AppConst.MiGuConfig.IEM)");
                String str2 = C1561w.f7767d;
                C5964j.m2154d(str2, "UID");
                String str3 = C1561w.f7768e;
                C5964j.m2154d(str3, "TOKEN");
                Single<R> c = iVar.m9872d("Video.getHvideoListByclass", str, q, "android", id, str2, str3, i).m3712c(C2015b.f9330a);
                C5964j.m2154d(c, "MiGuApi.api!!.fetchVideo…   it.data.info\n        }");
                aVar2.mo1729c(c.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fj.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        MiGuVideoListFragment gVar = MiGuVideoListFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = MiGuVideoListFragment.f9336o0;
                        C5964j.m2153e(gVar, "this$0");
                        ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                        MiGuVideoListAdapter fVar = gVar.f9339m0;
                        if (fVar != null) {
                            fVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                MiGuVideoListAdapter fVar2 = gVar.f9339m0;
                                if (fVar2 != null) {
                                    LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            if (i2 == 1) {
                                MiGuVideoListAdapter fVar3 = gVar.f9339m0;
                                if (fVar3 != null) {
                                    fVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                MiGuVideoListAdapter fVar4 = gVar.f9339m0;
                                if (fVar4 != null) {
                                    fVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            gVar.f9338l0 = i2;
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, new AbstractC5960c() { // from class: tencent.fj.c
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        MiGuVideoListFragment gVar = MiGuVideoListFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = MiGuVideoListFragment.f9336o0;
                        C5964j.m2153e(gVar, "this$0");
                        ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                        MiGuVideoListAdapter fVar = gVar.f9339m0;
                        if (fVar != null) {
                            fVar.m8741i().m9963f();
                            MiGuVideoListAdapter fVar2 = gVar.f9339m0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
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
            C5964j.m2147k("data");
            throw null;
        }
    }
}
