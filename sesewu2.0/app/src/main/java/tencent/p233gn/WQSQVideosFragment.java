package tencent.p233gn;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.gn.g */
/* loaded from: classes.dex */
public final class WQSQVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f9950p0 = 0;

    /* renamed from: l0 */
    public int f9952l0;

    /* renamed from: m0 */
    public WQSQNavInfo f9953m0;

    /* renamed from: o0 */
    public WQSQVideosAdapter f9955o0;

    /* renamed from: k0 */
    public Map<Integer, View> f9951k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f9954n0 = "DATA_FROM_ZHUAN_TI";

    /* renamed from: p1 */
    public static final WQSQVideosFragment m8398p1(String str, WQSQNavInfo wQSQNavInfo) {
        C5964j.m2153e(str, "dataFrom");
        C5964j.m2153e(wQSQNavInfo, "navInfo");
        WQSQVideosFragment gVar = new WQSQVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putParcelable("key_activity_param_2", wQSQNavInfo);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9951k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1", "DATA_FROM_ZHUAN_TI");
        C5964j.m2154d(string, "requireArguments().getSt…, WQSQ_DATA_FROM_ZUAN_TI)");
        this.f9954n0 = string;
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_2");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…t.KEY_ACTIVITY_PARAM_2)!!");
        this.f9953m0 = (WQSQNavInfo) parcelable;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9951k0;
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
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.zyd_text_selected_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.zyd_text_selected_color));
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
        this.f9952l0 = 0;
        m8399o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        WQSQVideosAdapter fVar = this.f9955o0;
        if (fVar != null) {
            return fVar;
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
        this.f9951k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        WQSQVideosAdapter fVar = new WQSQVideosAdapter(this, R.layout.wqsq_index_video_item);
        this.f9955o0 = fVar;
        LoadMoreModule i = fVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.gn.a
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                WQSQVideosFragment gVar = WQSQVideosFragment.this;
                int i2 = WQSQVideosFragment.f9950p0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m8399o1();
            }
        };
        i.m9960i(true);
        WQSQVideosAdapter fVar2 = this.f9955o0;
        if (fVar2 != null) {
            fVar2.f8760i = new AbstractC2229c() { // from class: tencent.gn.c
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    WQSQVideosFragment gVar = WQSQVideosFragment.this;
                    int i3 = WQSQVideosFragment.f9950p0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    WQSQVideo wQSQVideo = obj instanceof WQSQVideo ? (WQSQVideo) obj : null;
                    if (wQSQVideo != null) {
                        EnumC4689a aVar = EnumC4689a.WQSQ;
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(wQSQVideo.getId()), wQSQVideo.getName(), wQSQVideo.getLogo(), wQSQVideo.getVideo_url(), aVar.serviceName, String.valueOf(wQSQVideo.getId())), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, wQSQVideo.getName(), wQSQVideo.getLogo(), String.valueOf(wQSQVideo.getId()), wQSQVideo.getVideo_url(), ""));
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7  */
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8399o1() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p233gn.WQSQVideosFragment.m8399o1():void");
    }
}
