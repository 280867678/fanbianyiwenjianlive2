package tencent.p316jd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.qq.entity.HeiKeJiV3Data;
import com.qq.ssw.v2.analytics.AnalyticsHandler;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.api.model.NiDongDeADResponse;
import com.qq.ssw.v2.model.p006ad.ADVAppData;
import com.qq.ssw6.R;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p048as.CompletableFromRunnable;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p109cq.C1437g;
import tencent.p109cq.LauncherAdapter;
import tencent.p109cq.VAppData;
import tencent.p109cq.VAppLaunchUI;
import tencent.p128dd.ADRefreshEvent;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p143ds.SingleFromCallable;
import tencent.p173eq.ADBanner;
import tencent.p173eq.ADBannerAdapter;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p468oa.C4098j;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p762xp.ADRepo;
import tencent.p762xp.AccountRepo;
import tencent.p762xp.SPRepo;
import tencent.p764xr.C6840a;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.x */
/* loaded from: classes.dex */
public class C2683x extends BaseFragment implements VAppLaunchUI {

    /* renamed from: x0 */
    public static final String f11823x0 = C2683x.class.getSimpleName();

    /* renamed from: i0 */
    public RecyclerView f11827i0;

    /* renamed from: j0 */
    public Banner f11828j0;

    /* renamed from: k0 */
    public SwipeRefreshLayout f11829k0;

    /* renamed from: l0 */
    public View f11830l0;

    /* renamed from: m0 */
    public LauncherAdapter f11831m0;

    /* renamed from: n0 */
    public StaggeredGridLayoutManager f11832n0;

    /* renamed from: q0 */
    public AwesomeOneBtnDialog f11835q0;

    /* renamed from: r0 */
    public AwesomeOneBtnDialog f11836r0;

    /* renamed from: s0 */
    public AwesomeTwoBtnDialog f11837s0;

    /* renamed from: t0 */
    public AwesomeTwoBtnDialog f11838t0;

    /* renamed from: u0 */
    public AwesomeOneBtnDialog f11839u0;

    /* renamed from: w0 */
    public ADBannerAdapter f11841w0;

    /* renamed from: f0 */
    public final ForegroundColorSpan f11824f0 = new ForegroundColorSpan(XJUtil.m3453y(R.color.self_color_D08136));

    /* renamed from: g0 */
    public final ForegroundColorSpan f11825g0 = new ForegroundColorSpan(XJUtil.m3453y(R.color.self_color_FFE581));

    /* renamed from: h0 */
    public final C1437g f11826h0 = new C1437g();

    /* renamed from: o0 */
    public C4098j f11833o0 = new C4098j();

    /* renamed from: p0 */
    public final BroadcastReceiver f11834p0 = new C2685b();

    /* renamed from: v0 */
    public final LauncherAdapter.C1434a.AbstractC1435a f11840v0 = new C2686c();

    /* compiled from: HeiKeJiDashboardFragment.java */
    /* renamed from: tencent.jd.x$a */
    /* loaded from: classes.dex */
    public class C2684a implements Consumer<ADModel> {

        /* renamed from: a */
        public final /* synthetic */ List f11842a;

        public C2684a(C2683x xVar, List list) {
            this.f11842a = list;
        }

        @Override // java.util.function.Consumer
        public void accept(ADModel aDModel) {
            ADModel aDModel2 = aDModel;
            this.f11842a.add(new ADBanner(aDModel2.getIcon(), aDModel2.getHref()));
        }
    }

    /* compiled from: HeiKeJiDashboardFragment.java */
    /* renamed from: tencent.jd.x$b */
    /* loaded from: classes.dex */
    public class C2685b extends BroadcastReceiver {
        public C2685b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = C2683x.f11823x0;
            String str2 = C2683x.f11823x0;
            Log.d(str2, intent.getAction());
            Log.d(str2, intent.getDataString());
            String dataString = intent.getDataString();
            if (dataString != null && !dataString.isEmpty()) {
                int indexOf = dataString.indexOf(":");
                C2683x xVar = C2683x.this;
                String action = intent.getAction();
                String substring = dataString.substring(indexOf + 1);
                Objects.requireNonNull(xVar);
                Log.d(str2, "updateTargetAppStatus");
                new CompletableFromRunnable(new RunnableC2669n0(xVar, substring)).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a()).m3731b(new C2667m0(xVar, action, substring));
            }
        }
    }

    /* compiled from: HeiKeJiDashboardFragment.java */
    /* renamed from: tencent.jd.x$c */
    /* loaded from: classes.dex */
    public class C2686c implements LauncherAdapter.C1434a.AbstractC1435a {
        public C2686c() {
        }
    }

    /* compiled from: HeiKeJiDashboardFragment.java */
    /* renamed from: tencent.jd.x$d */
    /* loaded from: classes.dex */
    public class C2687d implements AbstractC5960c<List<VAppData>> {
        public C2687d() {
        }

        @Override // tencent.p702vr.AbstractC5960c
        public void accept(List<VAppData> list) {
            List<VAppData> list2 = list;
            C2683x xVar = C2683x.this;
            xVar.f11832n0.m12180v(XJUtil.m3482D(xVar.m946M0()) ? 6 : 4);
            LauncherAdapter cVar = xVar.f11831m0;
            cVar.f7035a.clear();
            cVar.f7035a.addAll(list2);
            cVar.notifyDataSetChanged();
            C2683x.this.f11829k0.setRefreshing(false);
        }
    }

    /* compiled from: HeiKeJiDashboardFragment.java */
    /* renamed from: tencent.jd.x$e */
    /* loaded from: classes.dex */
    public class CallableC2688e implements Callable<List<VAppData>> {

        /* renamed from: a */
        public final /* synthetic */ HeiKeJiV3Data f11843a;

        public CallableC2688e(HeiKeJiV3Data heiKeJiV3Data) {
            this.f11843a = heiKeJiV3Data;
        }

        @Override // java.util.concurrent.Callable
        public List<VAppData> call() {
            PackageInfo packageInfo;
            C2683x xVar = C2683x.this;
            HeiKeJiV3Data heiKeJiV3Data = this.f11843a;
            String str = C2683x.f11823x0;
            Objects.requireNonNull(xVar);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < heiKeJiV3Data.apks.size(); i++) {
                VAppData parse = VAppData.parse(heiKeJiV3Data.apks.get(i));
                try {
                    packageInfo = AbstractApplicationC3661k.f15444c.getPackageManager().getPackageInfo(parse.appPkg, 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfo = null;
                }
                if (packageInfo != null) {
                    parse.isInstalled = true;
                    if (packageInfo.versionCode != parse.versionCode.intValue()) {
                        parse.isNeedUpdate = true;
                    }
                }
                if (heiKeJiV3Data.apks.get(i).isFree != 0) {
                    arrayList.add(parse);
                } else {
                    arrayList2.add(parse);
                }
            }
            for (int i2 = 0; i2 < 8 && i2 < arrayList2.size(); i2++) {
                ((VAppData) arrayList2.get(i2)).isHot = true;
            }
            List<NiDongDeADResponse> list = heiKeJiV3Data.adverts;
            ArrayList arrayList3 = new ArrayList();
            for (NiDongDeADResponse niDongDeADResponse : list) {
                arrayList3.add(new ADVAppData(niDongDeADResponse.getTitle(), niDongDeADResponse.getHref(), niDongDeADResponse.getIcon(), niDongDeADResponse.getPkgName()));
            }
            ArrayList arrayList4 = new ArrayList();
            long g1 = xVar.m7713g1();
            if (!AccountRepo.m1210d().m1205i()) {
                arrayList4.addAll(arrayList3);
                arrayList4.addAll(arrayList2);
            } else if (!AccountRepo.m1210d().m1207g()) {
                arrayList4.addAll(arrayList3);
                arrayList4.addAll(arrayList2);
            } else if (g1 > 0) {
                arrayList4.addAll(arrayList2);
                arrayList4.addAll(arrayList3);
            } else {
                arrayList4.addAll(arrayList2.subList(0, 4));
                arrayList4.addAll(arrayList3);
                arrayList4.addAll(arrayList2.subList(4, arrayList2.size()));
            }
            return arrayList4;
        }
    }

    /* renamed from: c1 */
    public static void m7717c1(C2683x xVar) {
        xVar.f11830l0.setVisibility(0);
    }

    /* renamed from: d1 */
    public static void m7716d1(C2683x xVar, VAppData dVar) {
        Objects.requireNonNull(xVar);
        String str = dVar.appTitle;
        String str2 = dVar.shareUrl;
        C5964j.m2153e(str, "appName");
        C5964j.m2153e(str2, "appUrl");
        C2682w wVar = new C2682w();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putString("key_activity_param_2", str2);
        wVar.m936R0(bundle);
        wVar.m971d1(xVar.m949L(), "hei_ke_ji_app_share_dialog");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        this.f11827i0 = (RecyclerView) view.findViewById(R.id.niDongDeContainer);
        this.f11828j0 = (Banner) view.findViewById(R.id.adContainer);
        this.f11829k0 = (SwipeRefreshLayout) view.findViewById(R.id.refreshContainer);
        this.f11830l0 = view.findViewById(R.id.error_view);
        mo47a1();
        this.f11826h0.f7044a = this;
        m7714f1();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        m950K0().registerReceiver(this.f11834p0, intentFilter);
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ni_dong_de_dashboard;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f11830l0.setOnClickListener(new View$OnClickListenerC2689y(this));
        this.f11827i0.setHasFixedSize(true);
        int r = (int) OkHttpUtils.m3777r(15.0f);
        this.f11827i0.addItemDecoration(new GridSpacingItemDecoration(r, true, r, r));
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(3, 1);
        this.f11832n0 = staggeredGridLayoutManager;
        this.f11827i0.setLayoutManager(staggeredGridLayoutManager);
        this.f11827i0.setItemAnimator(null);
        LauncherAdapter cVar = new LauncherAdapter(new C2647c0(this), this.f11840v0);
        this.f11831m0 = cVar;
        this.f11827i0.setAdapter(cVar);
        this.f11829k0.setColorSchemeResources(R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary, R.color.colorPrimary);
        this.f11829k0.setOnRefreshListener(new C2690z(this));
        ADBannerAdapter dVar = new ADBannerAdapter(this, null);
        this.f11841w0 = dVar;
        this.f11828j0.setAdapter(dVar);
        this.f11828j0.addBannerLifecycleObserver(this);
        m7712h1();
        long g1 = m7713g1();
        if (g1 > 0) {
            this.f11827i0.postDelayed(new RunnableC2675q0(this), g1);
        }
    }

    /* renamed from: e1 */
    public final void m7715e1(HeiKeJiV3Data heiKeJiV3Data) {
        this.f9200e0.mo1729c(new SingleFromCallable(new CallableC2688e(heiKeJiV3Data)).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new C2687d(), C6840a.f25597d));
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        AwesomeOneBtnDialog hVar = new AwesomeOneBtnDialog(m946M0());
        this.f11835q0 = hVar;
        hVar.m3420f("温馨提示");
        this.f11835q0.m3418h("去给权限");
        AwesomeOneBtnDialog hVar2 = this.f11835q0;
        hVar2.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new C2665l0(this), hVar2));
        AwesomeOneBtnDialog hVar3 = new AwesomeOneBtnDialog(m946M0());
        this.f11836r0 = hVar3;
        hVar3.m3420f("温馨提示");
        this.f11836r0.m3418h("即刻安装");
        AwesomeTwoBtnDialog jVar = new AwesomeTwoBtnDialog(m946M0());
        this.f11837s0 = jVar;
        jVar.m3420f("温馨提示");
        this.f11837s0.m3416h("去分享");
        this.f11837s0.m3415i("即刻安装");
        AwesomeTwoBtnDialog jVar2 = new AwesomeTwoBtnDialog(m946M0());
        this.f11838t0 = jVar2;
        jVar2.m3420f("温馨提示");
        this.f11838t0.m3415i("更新");
        this.f11838t0.m3416h("去卸载");
    }

    /* renamed from: f1 */
    public final void m7714f1() {
        this.f11829k0.setRefreshing(true);
        this.f11830l0.setVisibility(8);
        m7711i1();
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        aVar.mo1729c(aVar2.m9673a(AppApiService.C1054a.f6006b.m9686j(AppApiRequestBuilder.f6002a.m9701a())).m3709f(new C2671o0(this), new C2673p0(this)));
    }

    /* renamed from: g1 */
    public final long m7713g1() {
        Objects.requireNonNull(SPRepo.m1193e());
        int i = SPRepo.f25592c.f6189a.getInt("sp_not_show_ad_time_duration", 0);
        if (i == 0) {
            return 0L;
        }
        long currentTimeMillis = ((i * 60) * 1000) - (System.currentTimeMillis() - SPRepo.m1193e().m1196b().longValue());
        if (currentTimeMillis <= 0) {
            return 0L;
        }
        return currentTimeMillis;
    }

    /* renamed from: h1 */
    public final void m7712h1() {
        ADRepo aVar = ADRepo.f25573a;
        List<ADModel> a = ADRepo.m1216a();
        if (a != null) {
            ArrayList arrayList = new ArrayList(a.size());
            a.forEach(new C2684a(this, arrayList));
            this.f11841w0.setDatas(arrayList);
        }
    }

    /* renamed from: i1 */
    public final void m7711i1() {
        String c = SPRepo.m1193e().m1195c();
        if (!c.isEmpty()) {
            try {
                m7715e1((HeiKeJiV3Data) this.f11833o0.m5369b(c, HeiKeJiV3Data.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        C6308c.m1725b().m1715l(this);
        m950K0().unregisterReceiver(this.f11834p0);
        this.f11826h0.f7044a = null;
        super.mo39l0();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiveRefreshADEvent(ADRefreshEvent aVar) {
        m7712h1();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        AnalyticsHandler.INSTANCE.logScreen("heikeji_dashboard");
    }
}
