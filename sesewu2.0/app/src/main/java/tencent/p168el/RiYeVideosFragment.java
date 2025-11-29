package tencent.p168el;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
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

/* renamed from: tencent.el.g */
/* loaded from: classes.dex */
public final class RiYeVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f8530q0 = 0;

    /* renamed from: l0 */
    public int f8532l0;

    /* renamed from: n0 */
    public RiYeVideoAdapter f8534n0;

    /* renamed from: k0 */
    public Map<Integer, View> f8531k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f8533m0 = "";

    /* renamed from: o0 */
    public String f8535o0 = "";

    /* renamed from: p0 */
    public String f8536p0 = "1";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f8531k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f8533m0 = string;
        List p = C0969e.m9836p(string, new String[]{","}, false, 0, 6);
        this.f8535o0 = (String) p.get(0);
        this.f8536p0 = (String) p.get(1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8531k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.you_shou_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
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
        this.f8532l0 = 0;
        m8877o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        RiYeVideoAdapter fVar = this.f8534n0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8531k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        RiYeVideoAdapter fVar = new RiYeVideoAdapter(this, R.layout.you_shou_video_item);
        this.f8534n0 = fVar;
        LoadMoreModule i = fVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.el.a
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                RiYeVideosFragment gVar = RiYeVideosFragment.this;
                int i2 = RiYeVideosFragment.f8530q0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m8877o1();
            }
        };
        i.m9960i(true);
        RiYeVideoAdapter fVar2 = this.f8534n0;
        if (fVar2 != null) {
            fVar2.f8760i = new AbstractC2229c() { // from class: tencent.el.c
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    RiYeVideosFragment gVar = RiYeVideosFragment.this;
                    int i3 = RiYeVideosFragment.f8530q0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    RiYeVideo riYeVideo = obj instanceof RiYeVideo ? (RiYeVideo) obj : null;
                    if (riYeVideo != null) {
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(riYeVideo.getId()), riYeVideo.getTitle(), riYeVideo.getCover(), "", EnumC4689a.RiYe.serviceName, ""), Boolean.FALSE, null);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (r3.equals("%E6%97%A5%E9%9F%A9") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
        if (r3.equals("%E6%8E%A8%E8%8D%90") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        if (r3.equals("%E6%AC%A7%E7%BE%8E") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
        if (r3.equals("%E7%83%AD%E9%97%A8") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        if (r3.equals("%E6%9C%80%E6%96%B0") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        java.util.Objects.requireNonNull(r0);
        r0 = tencent.p788yk.RiYeApi.C7046a.f26583b;
        tencent.p703vs.C5964j.m2155c(r0);
        r0 = r0.m519g(r5.f8536p0, "1", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        if (r3.equals("%E5%9B%BD%E4%BA%A7") == false) goto L20;
     */
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8877o1() {
        /*
            r5 = this;
            tencent.yk.i$a r0 = tencent.p788yk.RiYeApi.f26581a
            java.util.Objects.requireNonNull(r0)
            tencent.yk.i r1 = tencent.p788yk.RiYeApi.C7046a.f26583b
            if (r1 != 0) goto La
            return
        La:
            int r1 = r5.f8532l0
            int r1 = r1 + 1
            tencent.tr.a r2 = r5.f9200e0
            java.lang.String r3 = r5.f8535o0
            int r4 = r3.hashCode()
            switch(r4) {
                case -1006319389: goto L47;
                case -872236461: goto L3e;
                case -227846729: goto L35;
                case 122132771: goto L2c;
                case 907276504: goto L23;
                case 1901269885: goto L1a;
                default: goto L19;
            }
        L19:
            goto L61
        L1a:
            java.lang.String r4 = "%E5%9B%BD%E4%BA%A7"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L50
            goto L61
        L23:
            java.lang.String r4 = "%E6%97%A5%E9%9F%A9"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L50
            goto L61
        L2c:
            java.lang.String r4 = "%E6%8E%A8%E8%8D%90"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L50
            goto L61
        L35:
            java.lang.String r4 = "%E6%AC%A7%E7%BE%8E"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L50
            goto L61
        L3e:
            java.lang.String r4 = "%E7%83%AD%E9%97%A8"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L50
            goto L61
        L47:
            java.lang.String r4 = "%E6%9C%80%E6%96%B0"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L50
            goto L61
        L50:
            java.util.Objects.requireNonNull(r0)
            tencent.yk.i r0 = tencent.p788yk.RiYeApi.C7046a.f26583b
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r3 = r5.f8536p0
            java.lang.String r4 = "1"
            tencent.rr.k r0 = r0.m519g(r3, r4, r1)
            goto L6f
        L61:
            java.util.Objects.requireNonNull(r0)
            tencent.yk.i r0 = tencent.p788yk.RiYeApi.C7046a.f26583b
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r3 = r5.f8536p0
            tencent.rr.k r0 = r0.m523c(r3, r1)
        L6f:
            tencent.el.d r3 = tencent.p168el.C1770d.f8527a
            tencent.rr.k r0 = r0.m3712c(r3)
            tencent.rr.j r3 = tencent.p362ks.Schedulers.f12965b
            tencent.rr.k r0 = r0.m3707h(r3)
            tencent.rr.j r3 = tencent.p609sr.AndroidSchedulers.m3436a()
            tencent.rr.k r0 = r0.m3710e(r3)
            tencent.el.b r3 = new tencent.el.b
            r3.<init>()
            tencent.el.e r1 = new tencent.el.e
            r1.<init>()
            tencent.tr.b r0 = r0.m3709f(r3, r1)
            r2.mo1729c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p168el.RiYeVideosFragment.m8877o1():void");
    }
}
