package tencent.p452np;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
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

/* renamed from: tencent.np.j */
/* loaded from: classes.dex */
public final class YouShouVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f15012o0 = 0;

    /* renamed from: l0 */
    public int f15014l0;

    /* renamed from: n0 */
    public YouShouVideoAdapter f15016n0;

    /* renamed from: k0 */
    public Map<Integer, View> f15013k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f15015m0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f15013k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f15015m0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f15013k0;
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
        this.f15014l0 = 0;
        m6712o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        YouShouVideoAdapter iVar = this.f15016n0;
        if (iVar != null) {
            return iVar;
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
        this.f15013k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f15016n0 = new YouShouVideoAdapter(this, R.layout.you_shou_video_item);
        if (!C5964j.m2157a(this.f15015m0, "%E6%8E%A8%E8%8D%90")) {
            YouShouVideoAdapter iVar = this.f15016n0;
            if (iVar != null) {
                LoadMoreModule i = iVar.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.np.h
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        YouShouVideosFragment jVar = YouShouVideosFragment.this;
                        int i2 = YouShouVideosFragment.f15012o0;
                        C5964j.m2153e(jVar, "this$0");
                        jVar.m6712o1();
                    }
                };
                i.m9960i(true);
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        }
        YouShouVideoAdapter iVar2 = this.f15016n0;
        if (iVar2 != null) {
            iVar2.f8760i = new AbstractC2229c() { // from class: tencent.np.g
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    YouShouVideosFragment jVar = YouShouVideosFragment.this;
                    int i3 = YouShouVideosFragment.f15012o0;
                    C5964j.m2153e(jVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    YouShouVideo youShouVideo = obj instanceof YouShouVideo ? (YouShouVideo) obj : null;
                    if (youShouVideo != null) {
                        VideoDetailsActivityV2.m11432D(jVar.m946M0(), new Video(youShouVideo.getVid(), youShouVideo.getName(), youShouVideo.getPic(), "", EnumC4689a.YouShou.serviceName, youShouVideo.getVid()), Boolean.FALSE, null);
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

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
        if (r3.equals("%E6%9C%80%E6%96%B0") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        if (r3.equals("%E6%8E%92%E8%A1%8C") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
        java.util.Objects.requireNonNull(r0);
        r3 = tencent.p266hp.YouShouApi.C2342a.f10408b;
        tencent.p703vs.C5964j.m2155c(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
        if (tencent.p703vs.C5964j.m2157a(r12.f15015m0, "%E6%8E%92%E8%A1%8C") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
        if (tencent.p703vs.C5964j.m2157a(r12.f15015m0, "%E6%8E%92%E8%A1%8C") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
        r4 = tencent.p421mp.YouShouGenerateRequestTokenUtil.m6996a();
        tencent.p703vs.C5964j.m2154d(r4, "generateRequestToken()");
        r0 = r3.m8234f(r4, r1, 10, r7, r8).m3712c(tencent.p452np.C3553e.f15007a);
        tencent.p703vs.C5964j.m2154d(r0, "{\n                YouSho…          }\n            }");
     */
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6712o1() {
        /*
            r12 = this;
            tencent.hp.e$a r0 = tencent.p266hp.YouShouApi.f10406a
            java.util.Objects.requireNonNull(r0)
            tencent.hp.e r1 = tencent.p266hp.YouShouApi.C2342a.f10408b
            if (r1 != 0) goto La
            return
        La:
            int r1 = r12.f15014l0
            r2 = 1
            int r1 = r1 + r2
            tencent.tr.a r10 = r12.f9200e0
            java.lang.String r3 = r12.f15015m0
            int r4 = r3.hashCode()
            r5 = -1495298863(0xffffffffa6df8cd1, float:-1.5511902E-15)
            java.lang.String r6 = "%E6%8E%92%E8%A1%8C"
            java.lang.String r11 = "{\n                YouSho…          }\n            }"
            if (r4 == r5) goto L53
            r5 = -1006319389(0xffffffffc404c8e3, float:-531.13885)
            if (r4 == r5) goto L4a
            r5 = 122132771(0x7479923, float:1.5016099E-34)
            if (r4 == r5) goto L2a
            goto L59
        L2a:
            java.lang.String r4 = "%E6%8E%A8%E8%8D%90"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L33
            goto L59
        L33:
            java.util.Objects.requireNonNull(r0)
            tencent.hp.e r0 = tencent.p266hp.YouShouApi.C2342a.f10408b
            tencent.p703vs.C5964j.m2155c(r0)
            r3 = 0
            tencent.rr.k r0 = tencent.p605sn.XJUtil.m3460r(r0, r3, r2, r3)
            tencent.np.b r2 = tencent.p452np.C3550b.f15004a
            tencent.rr.k r0 = r0.m3712c(r2)
            tencent.p703vs.C5964j.m2154d(r0, r11)
            goto Lae
        L4a:
            java.lang.String r4 = "%E6%9C%80%E6%96%B0"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L76
            goto L59
        L53:
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L76
        L59:
            java.util.Objects.requireNonNull(r0)
            tencent.hp.e r3 = tencent.p266hp.YouShouApi.C2342a.f10408b
            tencent.p703vs.C5964j.m2155c(r3)
            r4 = 0
            r6 = 0
            java.lang.String r7 = r12.f15015m0
            r8 = 5
            r9 = 0
            r5 = r1
            tencent.rr.k r0 = tencent.p605sn.XJUtil.m3479G(r3, r4, r5, r6, r7, r8, r9)
            tencent.np.f r2 = tencent.p452np.C3554f.f15008a
            tencent.rr.k r0 = r0.m3712c(r2)
            tencent.p703vs.C5964j.m2154d(r0, r11)
            goto Lae
        L76:
            java.util.Objects.requireNonNull(r0)
            tencent.hp.e r3 = tencent.p266hp.YouShouApi.C2342a.f10408b
            tencent.p703vs.C5964j.m2155c(r3)
            java.lang.String r0 = r12.f15015m0
            boolean r0 = tencent.p703vs.C5964j.m2157a(r0, r6)
            r4 = 2
            if (r0 == 0) goto L89
            r7 = r2
            goto L8a
        L89:
            r7 = r4
        L8a:
            java.lang.String r0 = r12.f15015m0
            boolean r0 = tencent.p703vs.C5964j.m2157a(r0, r6)
            if (r0 == 0) goto L94
            r8 = r2
            goto L95
        L94:
            r8 = r4
        L95:
            java.lang.String r4 = tencent.p421mp.YouShouGenerateRequestTokenUtil.m6996a()
            java.lang.String r0 = "generateRequestToken()"
            tencent.p703vs.C5964j.m2154d(r4, r0)
            r6 = 10
            r5 = r1
            tencent.rr.k r0 = r3.m8234f(r4, r5, r6, r7, r8)
            tencent.np.e r2 = tencent.p452np.C3553e.f15007a
            tencent.rr.k r0 = r0.m3712c(r2)
            tencent.p703vs.C5964j.m2154d(r0, r11)
        Lae:
            tencent.np.d r2 = tencent.p452np.C3552d.f15006a
            tencent.rr.k r0 = r0.m3712c(r2)
            tencent.rr.j r2 = tencent.p362ks.Schedulers.f12965b
            tencent.rr.k r0 = r0.m3707h(r2)
            tencent.rr.j r2 = tencent.p609sr.AndroidSchedulers.m3436a()
            tencent.rr.k r0 = r0.m3710e(r2)
            tencent.np.a r2 = new tencent.np.a
            r2.<init>()
            tencent.np.c r1 = new tencent.np.c
            r1.<init>()
            tencent.tr.b r0 = r0.m3709f(r2, r1)
            r10.mo1729c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p452np.YouShouVideosFragment.m6712o1():void");
    }
}
