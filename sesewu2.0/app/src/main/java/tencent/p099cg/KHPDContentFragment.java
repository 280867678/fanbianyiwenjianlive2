package tencent.p099cg;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHActor;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHPD;
import com.qq.ssw.v2.nidongde.p010kh.collection.KHCollectionActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Callable;

import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p143ds.SingleFromCallable;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p195fg.KHApiDecrypt;
import tencent.p195fg.KHUtil;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p654ua.TypeToken;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.cg.j */
/* loaded from: classes.dex */
public final class KHPDContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f6836p0 = 0;

    /* renamed from: l0 */
    public Map<Integer, View> f6837l0 = new LinkedHashMap();

    /* renamed from: m0 */
    public final KHPDContentAdapter f6838m0 = new KHPDContentAdapter(this, R.layout.kh_label_contentl_item);

    /* renamed from: n0 */
    public int f6839n0 = 2;

    /* renamed from: o0 */
    public String f6840o0 = "";

    /* compiled from: KHPDContentFragment.kt */
    /* renamed from: tencent.cg.j$a */
    /* loaded from: classes.dex */
    public static final class C1365a extends TypeToken<List<? extends KHActor>> {
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.kh_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.kh_toolbar));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f6837l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f6839n0 = m948L0().getInt("key_activity_param_1");
        String string = m948L0().getString("key_activity_param_2", "");
        C5964j.m2154d(string, "requireArguments().getSt…KEY_ACTIVITY_PARAM_2, \"\")");
        this.f6840o0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6837l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.kh_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.cg.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KHPDContentFragment jVar = KHPDContentFragment.this;
                int i = KHPDContentFragment.f6836p0;
                C5964j.m2153e(jVar, "this$0");
                C5964j.m2153e(fVar, "it");
                jVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        Single kVar;
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(KHApi.f22597a);
        if (KHApi.C5871a.f22599b != null) {
            CompositeDisposable aVar = this.f9200e0;
            Map<String, String> c = KHUtil.m8563c();
            TreeMap treeMap = new TreeMap();
            if (this.f6839n0 == 2) {
                KHCommonRequest a = KHUtil.m8565a(treeMap);
                C5964j.m2155c(a);
                C5964j.m2154d(a, "buildRequestParams(extraParam)!!");
                KHApi aVar2 = KHApi.C5871a.f22599b;
                C5964j.m2155c(aVar2);
                C5964j.m2154d(c, "headers");
                kVar = aVar2.m2219c(c, a).m3712c(C1364h.f6834a);
                C5964j.m2154d(kVar, "KHApi.api!!.fetchPDs(\n  …it.data\n                }");
            } else {
                kVar = new SingleFromCallable(new Callable() { // from class: tencent.cg.d
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str;
                        KHPDContentFragment jVar = KHPDContentFragment.this;
                        int i = KHPDContentFragment.f6836p0;
                        C5964j.m2153e(jVar, "this$0");
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jVar.m946M0().getResources().getAssets().open("kh/data/actorList")));
                            str = "";
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                str = str + readLine;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            str = null;
                        }
                        return (List) jVar.f9202g0.m5368c(KHApiDecrypt.m8569a(str), new KHPDContentFragment.C1365a().getType());
                    }
                }).m3712c(C1358b.f6828a);
                C5964j.m2154d(kVar, "fromCallable {\n         …      }\n                }");
            }
            aVar.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.cg.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHPDContentFragment jVar = KHPDContentFragment.this;
                    List list = (List) obj;
                    int i = KHPDContentFragment.f6836p0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    jVar.f6838m0.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    jVar.f6838m0.m8735r(list);
                }
            }, new AbstractC5960c() { // from class: tencent.cg.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHPDContentFragment jVar = KHPDContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = KHPDContentFragment.f6836p0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    jVar.f6838m0.m8741i().m9963f();
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f6838m0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6837l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f6838m0.f8760i = new AbstractC2229c() { // from class: tencent.cg.e
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                KHPDContentFragment jVar = KHPDContentFragment.this;
                int i2 = KHPDContentFragment.f6836p0;
                C5964j.m2153e(jVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                KHPD khpd = obj instanceof KHPD ? (KHPD) obj : null;
                if (khpd != null) {
                    ActivityC6903p K0 = jVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    jVar.m926W0(KHCollectionActivity.m11574C(K0, khpd.getChannelId(), khpd.getChannelName(), jVar.f6839n0));
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.cg.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHPDContentFragment jVar = KHPDContentFragment.this;
                int i = KHPDContentFragment.f6836p0;
                C5964j.m2153e(jVar, "this$0");
                jVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f6840o0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
    }
}
