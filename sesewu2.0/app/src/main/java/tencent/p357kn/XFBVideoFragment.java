package tencent.p357kn;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xfb.api.model.XFBVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p264hn.XFBApi;
import tencent.p343k9.C2879i;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tencent.p782ye.XFBHandler;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.kn.g */
/* loaded from: classes.dex */
public final class XFBVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f12936q0 = 0;

    /* renamed from: l0 */
    public int f12938l0;

    /* renamed from: n0 */
    public XFBVideoAdapter f12940n0;

    /* renamed from: o0 */
    public int f12941o0;

    /* renamed from: k0 */
    public Map<Integer, View> f12937k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f12939m0 = "";

    /* renamed from: p0 */
    public String f12942p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f12937k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f12939m0 = string;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f12941o0 = i;
        String str = EnumC4689a.m4489b(i).serviceName;
        C5964j.m2154d(str, "of(platform).serviceName");
        this.f12942p0 = str;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12937k0;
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
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f12938l0 = 0;
        m7337o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XFBVideoAdapter fVar = this.f12940n0;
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
        this.f12937k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XFBVideoAdapter fVar = new XFBVideoAdapter(this, R.layout.wowo_video_item);
        this.f12940n0 = fVar;
        fVar.m8741i().m9960i(true);
        XFBVideoAdapter fVar2 = this.f12940n0;
        if (fVar2 != null) {
            LoadMoreModule i = fVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.kn.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    XFBVideoFragment gVar = XFBVideoFragment.this;
                    int i2 = XFBVideoFragment.f12936q0;
                    C5964j.m2153e(gVar, "this$0");
                    gVar.m7337o1();
                }
            };
            i.m9960i(true);
            XFBVideoAdapter fVar3 = this.f12940n0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.kn.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        XFBVideoFragment gVar = XFBVideoFragment.this;
                        int i3 = XFBVideoFragment.f12936q0;
                        C5964j.m2153e(gVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XFBVideo xFBVideo = obj instanceof XFBVideo ? (XFBVideo) obj : null;
                        if (xFBVideo != null) {
                            VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(xFBVideo.getId(), xFBVideo.getBiaoti(), xFBVideo.getTupian(), xFBVideo.getDizhi(), gVar.f12942p0, xFBVideo.getLeixing()), Boolean.FALSE, new Report.VideoTrackingModel(gVar.f12941o0, xFBVideo.getBiaoti(), xFBVideo.getTupian(), xFBVideo.getId(), xFBVideo.getDizhi(), gVar.f12939m0));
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m7337o1() {
        String str;
        XFBApi.C2328a aVar = XFBApi.f10377a;
        Objects.requireNonNull(aVar);
        if (XFBApi.C2328a.f10379b != null) {
            final int i = this.f12938l0 + 1;
            String str2 = this.f12939m0;
            EnumC4689a aVar2 = XFBHandler.f26482a;
            if (aVar2 != null) {
                switch (aVar2.ordinal()) {
                    case 3:
                        str = XFBHandler.m543b("laoya", str2, i, 0);
                        break;
                    case 4:
                        str = XFBHandler.m543b("huajiao", str2, i, 0);
                        break;
                    case 5:
                        str = XFBHandler.m543b("sigua", str2, i, 0);
                        break;
                    case 6:
                        str = XFBHandler.m543b("jiali", str2, i, 1);
                        break;
                    case 7:
                        str = XFBHandler.m543b("qiukui", str2, i, 1);
                        break;
                    case 8:
                        str = XFBHandler.m543b("nangua", str2, i, 1);
                        break;
                    case 9:
                        str = XFBHandler.m543b("qiezi", str2, i, 0);
                        break;
                    default:
                        str = "";
                        break;
                }
            } else {
                C2879i a = C2879i.m7398a();
                a.m7397b("XFB fetchHomeRequestUrl获取类型出错 category 为" + str2 + "使用默认值SiGua");
                str = XFBHandler.m543b("sigua", str2, i, 0);
            }
            CompositeDisposable aVar3 = this.f9200e0;
            Objects.requireNonNull(aVar);
            XFBApi aVar4 = XFBApi.C2328a.f10379b;
            C5964j.m2155c(aVar4);
            C5964j.m2154d(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            Map<String, String> a2 = XFBHandler.m544a(str);
            C5964j.m2154d(a2, "fetchCommonRequestHeader(url)");
            aVar3.mo1729c(aVar4.m8242a(str, a2).m3723h(C2976c.f12932a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.kn.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XFBVideoFragment gVar = XFBVideoFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = XFBVideoFragment.f12936q0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XFBVideoAdapter fVar = gVar.f12940n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            XFBVideoAdapter fVar2 = gVar.f12940n0;
                            if (fVar2 != null) {
                                fVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            XFBVideoAdapter fVar3 = gVar.f12940n0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f12938l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.kn.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XFBVideoFragment gVar = XFBVideoFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = XFBVideoFragment.f12936q0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XFBVideoAdapter fVar = gVar.f12940n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        XFBVideoAdapter fVar2 = gVar.f12940n0;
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
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
