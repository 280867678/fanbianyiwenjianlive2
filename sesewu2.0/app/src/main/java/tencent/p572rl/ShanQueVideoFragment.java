package tencent.p572rl;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.qq.ssw.v2.nidongde.shanque.video.ShanQueVideosActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1534i0;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p479ol.ShanQueApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.rl.h */
/* loaded from: classes.dex */
public final class ShanQueVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f19997p0 = 0;

    /* renamed from: l0 */
    public ShanQueVideoListAdapter f19999l0;

    /* renamed from: m0 */
    public int f20000m0;

    /* renamed from: n0 */
    public String f20001n0;

    /* renamed from: k0 */
    public Map<Integer, View> f19998k0 = new LinkedHashMap();

    /* renamed from: o0 */
    public String f20002o0 = "SHAN_QUE_DATE_FROM_DASHBOARD";

    /* renamed from: p1 */
    public static final ShanQueVideoFragment m3744p1(String str, String str2) {
        C5964j.m2153e(str, "fromTabNav");
        C5964j.m2153e(str2, "navInfo");
        ShanQueVideoFragment hVar = new ShanQueVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putString("key_activity_param_2", str2);
        hVar.m936R0(bundle);
        return hVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19998k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f20002o0 = string;
        String string2 = m948L0().getString("key_activity_param_2", "SHAN_QUE_DATE_FROM_DASHBOARD");
        C5964j.m2154d(string2, "requireArguments().getSt…_QUE_DATE_FROM_DASHBOARD)");
        this.f20001n0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19998k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.comm_background_color));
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
        return new StaggeredGridLayoutManager(2, 1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f20000m0 = 0;
        m3745o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        ShanQueVideoListAdapter iVar = this.f19999l0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f19998k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        ShanQueVideoListAdapter iVar = new ShanQueVideoListAdapter(this, R.layout.shan_que_video_item);
        this.f19999l0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            ShanQueVideoListAdapter iVar2 = this.f19999l0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.rl.f
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        ShanQueVideoFragment hVar = ShanQueVideoFragment.this;
                        int i2 = ShanQueVideoFragment.f19997p0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m3745o1();
                    }
                };
                i.m9960i(true);
                ShanQueVideoListAdapter iVar3 = this.f19999l0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.rl.e
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            ShanQueVideoFragment hVar = ShanQueVideoFragment.this;
                            int i3 = ShanQueVideoFragment.f19997p0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
                            if (shanQueVideoInfo != null) {
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(shanQueVideoInfo.getPlayUrl(), shanQueVideoInfo.getTitle(), shanQueVideoInfo.getThumb(), shanQueVideoInfo.getPlayUrl(), EnumC4689a.SHAN_QUE.serviceName, shanQueVideoInfo.getUserinfo().getId()), Boolean.FALSE, null);
                            }
                        }
                    };
                    if (iVar3 != null) {
                        iVar3.f8761j = new OnItemChildClickListener() { // from class: tencent.rl.a
                            @Override // tencent.p244h3.OnItemChildClickListener
                            /* renamed from: a */
                            public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                                ShanQueVideoFragment hVar = ShanQueVideoFragment.this;
                                int i3 = ShanQueVideoFragment.f19997p0;
                                C5964j.m2153e(hVar, "this$0");
                                C5964j.m2153e(bVar, "adapter");
                                C5964j.m2153e(view, "view");
                                if (!C5964j.m2157a(hVar.f20002o0, "SHAN_QUE_DATE_FROM_USER_INFO")) {
                                    Object obj = bVar.f8752a.get(i2);
                                    ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
                                    if (shanQueVideoInfo != null) {
                                        Context M0 = hVar.m946M0();
                                        C5964j.m2154d(M0, "requireContext()");
                                        hVar.m926W0(ShanQueVideosActivity.m11460D(M0, "SHAN_QUE_DATE_FROM_USER_INFO", shanQueVideoInfo.getUserinfo().getId(), shanQueVideoInfo.getUserinfo().getUser_nicename()));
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
    public final void m3745o1() {
        String str;
        ShanQueApi.C4185a aVar = ShanQueApi.f16501a;
        Objects.requireNonNull(aVar);
        if (ShanQueApi.C4185a.f16503b != null) {
            final int i = this.f20000m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            ShanQueApi eVar = ShanQueApi.C4185a.f16503b;
            C5964j.m2155c(eVar);
            if (C5964j.m2157a(this.f20002o0, "SHAN_QUE_DATE_FROM_USER_INFO")) {
                StringBuilder sb = new StringBuilder();
                sb.append(C1534i0.f7608a);
                sb.append("/api/public/?service=Video.getHomeVideo&uid=-1&touid=");
                String str2 = this.f20001n0;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append("&p=");
                    sb.append(i);
                    str = sb.toString();
                } else {
                    C5964j.m2147k("navInfo");
                    throw null;
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C1534i0.f7608a);
                sb2.append("/api/public/?service=");
                String str3 = this.f20001n0;
                if (str3 != null) {
                    sb2.append(str3);
                    sb2.append("&uid=-1&p=");
                    sb2.append(i);
                    str = sb2.toString();
                } else {
                    C5964j.m2147k("navInfo");
                    throw null;
                }
            }
            aVar2.mo1729c(eVar.m5305b(str).m3712c(C5199b.f19990a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.rl.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ShanQueVideoFragment hVar = ShanQueVideoFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = ShanQueVideoFragment.f19997p0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    ShanQueVideoListAdapter iVar = hVar.f19999l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            ShanQueVideoListAdapter iVar2 = hVar.f19999l0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                ShanQueVideoListAdapter iVar3 = hVar.f19999l0;
                                if (iVar3 != null) {
                                    iVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                ShanQueVideoListAdapter iVar4 = hVar.f19999l0;
                                if (iVar4 != null) {
                                    iVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            hVar.f20000m0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.rl.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ShanQueVideoFragment hVar = ShanQueVideoFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = ShanQueVideoFragment.f19997p0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    ShanQueVideoListAdapter iVar = hVar.f19999l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        ShanQueVideoListAdapter iVar2 = hVar.f19999l0;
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
            }));
        }
    }
}
