package com.one.cucumber.p292ui;

import android.app.DownloadManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.bumptech.glide.request.RequestOptions;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8924d;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.tinker.PatchService;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.UserParamsBean;
import com.one.cucumber.entity.event.StartEvent;
import com.one.cucumber.entity.main.ChannelBean;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p278c.C8866a;
import com.one.cucumber.p278c.p279a.RunnableC8870a;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8985a;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.StartActivity;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.receiver.InstallReceiver;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10620ad;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10647ax;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10710o;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.p300c.C10688a;
import com.one.cucumber.video.VideoHeadService;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.success.wtsecret.wtsecret.AbstractC12051o;
import com.success.wtsecret.wtsecret.C12050n;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.tencent.bugly.crashreport.CrashReport;
import com.tomatolive.library.TomatoLiveSDK;
import de.greenrobot.event.EventBus;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.ui.StartActivity */
/* loaded from: classes4.dex */
public class StartActivity extends BaseActivity implements AbstractC12051o {

    /* renamed from: a */
    private static final String f31058a = "StartActivity-启动";

    /* renamed from: b */
    private ViewGroup f31059b;

    /* renamed from: c */
    private ImageView f31060c;

    /* renamed from: d */
    private ImageView f31061d;

    /* renamed from: e */
    private TextView f31062e;

    /* renamed from: f */
    private TextView f31063f;

    /* renamed from: g */
    private LinearLayout f31064g;

    /* renamed from: h */
    private C10647ax f31065h;

    /* renamed from: i */
    private List<StartUpCombine.StartPageAdBean> f31066i;

    /* renamed from: l */
    private boolean f31069l;

    /* renamed from: m */
    private boolean f31070m;

    /* renamed from: n */
    private StartUpCombine.StartPageAdBean f31071n;

    /* renamed from: j */
    private boolean f31067j = false;

    /* renamed from: k */
    private boolean f31068k = false;

    /* renamed from: o */
    private boolean f31072o = false;

    /* renamed from: p */
    private boolean f31073p = false;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(C8607R.style.AppTheme);
        setNavigationBarTranslucent();
        super.onCreate(bundle);
        initView();
        m40329b();
        EventBus.getDefault().post(new StartEvent());
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        C7741b.m43995a(this, (View) null);
        m40337a();
        C10680c.m36260x();
        this.f31060c.setImageResource(C8607R.C8609drawable.start_long);
    }

    /* renamed from: a */
    private void m40337a() {
        if (this.f31064g.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            int statusBarHeight = CommonUtil.getStatusBarHeight(this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f31064g.getLayoutParams();
            layoutParams.topMargin = statusBarHeight;
            layoutParams.rightMargin = CommonUtil.dip2px(this, 20.0f);
            this.f31064g.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: b */
    private void m40329b() {
        try {
            CrashReport.initCrashReport(this, C8890b.f28918p, true);
        } catch (Exception unused) {
        }
        C10633an a = C10633an.m36595a();
        a.m36582a(C8911g.f29002L, System.currentTimeMillis() + "");
        C10633an.m36595a().m36584a(C8911g.f29021aD, 0);
        if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29024aG))) {
            C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29750f, Integer.toString(C10680c.m36267s()), Integer.toString(Integer.parseInt(C8915i.f29237c.replace("dd", ""))), Integer.toString(C10633an.m36595a().m36551s()));
            C10633an.m36595a().m36582a(C8911g.f29024aG, "");
        }
    }

    public void onEventMainThread(StartEvent startEvent) {
        m40326c();
    }

    /* renamed from: c */
    private void m40326c() {
        new RxPermissions(this).request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE").subscribe(new C93511());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.StartActivity$1 */
    /* loaded from: classes4.dex */
    public class C93511 implements AbstractC17742ag<Boolean> {
        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
        }

        C93511() {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            StartActivity.this.f31065h = C10647ax.m36480a();
            if (!StartActivity.this.f31070m) {
                C8866a.m41471a().execute(new Runnable() { // from class: com.one.cucumber.ui.-$$Lambda$StartActivity$1$VKw2GUkj43yLNOTcahtVN4LakdU
                    @Override // java.lang.Runnable
                    public final void run() {
                        StartActivity.C93511.this.m40295a();
                    }
                });
            }
            C1002b.m70391a(StartActivity.f31058a).mo70352c("开始拉取域名", new Object[0]);
            String f = C10633an.m36595a().m36566f(C8911g.f29067c);
            boolean b = C10633an.m36595a().m36574b(C8911g.f29006P, false);
            StartActivity.this.f31069l = TextUtils.isEmpty(f) || !b;
            C1002b.m70391a(StartActivity.f31058a).mo70352c("是否串行：%s", Boolean.valueOf(StartActivity.this.f31069l));
            if (!StartActivity.this.f31069l) {
                C1002b.m70391a(StartActivity.f31058a).mo70352c("开始异步调用log接口", new Object[0]);
                StartActivity.this.m40318f();
                StartActivity.this.m40302n();
                StartActivity.this.m40300o();
                StartActivity.this.m40308k();
                StartActivity.this.m40312i();
                StartActivity.this.m40306l();
                StartActivity.this.m40304m();
                StartActivity.this.f31072o = true;
                StartActivity.this.m40323d();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40295a() {
            C12050n.m31516a(StartActivity.this);
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            if (bool.booleanValue()) {
                C10620ad.m36682a(StartActivity.this.getApplication());
            }
            C8961a.m41243a().m41240a(C10620ad.m36684a());
            C8961a.m41243a().m41239b(C10620ad.m36684a());
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            StartActivity.this.f31073p = true;
            StartActivity.this.m40323d();
        }
    }

    @Override // com.success.wtsecret.wtsecret.AbstractC12051o
    public void serverConnected(int i, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
        if (i == 2) {
            this.f31070m = true;
            C1002b.m70391a(f31058a).mo70352c("serverConnected: 域名准备成功 %s", Thread.currentThread().getName());
            if (this.f31069l) {
                C1002b.m70391a(f31058a).mo70352c("开始串行调用log接口", new Object[0]);
                m40318f();
            }
            TomatoLiveSDK.getSingleton().updateServerUrl(C8915i.m41417a(1010), C8915i.m41417a(1011), C8915i.m41417a(1012));
            TomatoLiveSDK.getSingleton().updateDataReportUrl(C8915i.m41417a(1016));
            TomatoLiveSDK.getSingleton().initSDKSendRequestData();
        } else if (i == 3) {
            if (this.f31069l) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    C8985a.m41175c(arrayList.get(i2));
                }
                if (arrayList2.size() == arrayList3.size()) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        C8985a.m41174c(arrayList2.get(i3), arrayList3.get(i3));
                    }
                }
                C1002b.m70391a(f31058a).mo70346e("拉取所有的域名请求都失败了", new Object[0]);
                StartFailActivity.m40290a(getmContext());
                return;
            }
            TomatoLiveSDK.getSingleton().updateServerUrl(C8915i.m41417a(1010), C8915i.m41417a(1011), C8915i.m41417a(1012));
            TomatoLiveSDK.getSingleton().updateDataReportUrl(C8915i.m41417a(1016));
            TomatoLiveSDK.getSingleton().initSDKSendRequestData();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_start;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.ll_jump, C8607R.C8610id.start_img);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31059b = (ViewGroup) findViewById(C8607R.C8610id.start_load_root);
        this.f31060c = (ImageView) findViewById(C8607R.C8610id.welcome_img);
        this.f31061d = (ImageView) findViewById(C8607R.C8610id.start_img);
        this.f31062e = (TextView) findViewById(C8607R.C8610id.jump);
        this.f31063f = (TextView) findViewById(C8607R.C8610id.tv_count_down);
        this.f31064g = (LinearLayout) findViewById(C8607R.C8610id.ll_jump);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        List<StartUpCombine.StartPageAdBean> list;
        int id = view.getId();
        if (id == C8607R.C8610id.ll_jump) {
            if (this.f31068k) {
                C10647ax axVar = this.f31065h;
                if (axVar != null) {
                    axVar.m36477b();
                }
                C8967c.m41225a(C8987b.C8997c.C8998a.f29676b);
                m40316g();
            }
        } else if (id == C8607R.C8610id.start_img && (list = this.f31066i) != null && list.size() > 0) {
            String linkAddr = this.f31071n.getLinkAddr();
            if (!TextUtils.isEmpty(linkAddr)) {
                C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29742h, C9025c.C9026a.f29742h, this.f31066i.get(0).getAdName());
                C10606a.m36732a(this.f31071n);
                if (this.f31071n.getDownloadFlag() != 0) {
                    try {
                        if (!this.f31067j) {
                            this.f31067j = true;
                            Uri parse = Uri.parse(linkAddr);
                            String lastPathSegment = parse.getLastPathSegment();
                            InstallReceiver.f30771a = lastPathSegment;
                            DownloadManager.Request request = new DownloadManager.Request(parse);
                            request.setVisibleInDownloadsUi(true);
                            request.setNotificationVisibility(1);
                            request.allowScanningByMediaScanner();
                            request.setMimeType("application/vnd.android.package-archive");
                            request.setDestinationInExternalPublicDir("/download/", lastPathSegment);
                            InstallReceiver.f30772b = ((DownloadManager) getSystemService(C10723w.f36409h)).enqueue(request);
                            C10650ay.m36464b("下载任务已执行，请在下拉列表中查看", 1000);
                        }
                    } catch (Exception unused) {
                        if (this.f31071n.getBrowserFlag() == 1) {
                            openBrower(this.f31071n.getLinkAddr() + "?Seq=" + C10633an.m36595a().m36575b(C8911g.f29067c, "") + "&Authorization=" + C10633an.m36595a().m36569e());
                            return;
                        }
                        openBrower(linkAddr);
                    }
                } else if (this.f31071n.getBrowserFlag() == 1) {
                    openBrower(this.f31071n.getLinkAddr() + "?Seq=" + C10633an.m36595a().m36575b(C8911g.f29067c, "") + "&Authorization=" + C10633an.m36595a().m36569e());
                } else {
                    openBrower(linkAddr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m40323d() {
        if (this.f31072o && this.f31073p) {
            m40320e();
        }
    }

    /* renamed from: e */
    private void m40320e() {
        StartUpCombine i = C10633an.m36595a().m36561i();
        if (i != null) {
            m40335a(i);
        } else {
            m40316g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m40318f() {
        C8932e.m41312a(C9025c.C9037ah.f29797a, C9025c.C9037ah.f29798b, C9025c.C9037ah.f29799c);
        C8967c.m41225a(C8987b.C8997c.C8998a.f29675a);
        C1002b.m70391a(f31058a).mo70352c("initAppLog: 开始调用active/log接口", new Object[0]);
        C8866a.m41471a().execute(new RunnableC8870a(this, new RunnableC8870a.AbstractC8873a() { // from class: com.one.cucumber.ui.StartActivity.3
            @Override // com.one.cucumber.p278c.p279a.RunnableC8870a.AbstractC8873a
            /* renamed from: a */
            public void mo40292a(long j) {
                StartActivity.this.f31059b.setVisibility(8);
                StartActivity.this.m40336a(j, 1);
                if (StartActivity.this.f31069l) {
                    StartActivity.this.m40308k();
                    StartActivity.this.m40302n();
                    StartActivity.this.m40300o();
                    StartActivity.this.m40312i();
                    StartActivity.this.m40306l();
                    StartActivity.this.m40304m();
                    StartActivity.this.f31072o = true;
                    StartActivity.this.m40323d();
                }
            }

            @Override // com.one.cucumber.p278c.p279a.RunnableC8870a.AbstractC8873a
            /* renamed from: b */
            public void mo40291b(long j) {
                StartActivity.this.m40336a(j, 0);
            }

            @Override // com.one.cucumber.p278c.p279a.RunnableC8870a.AbstractC8873a
            /* renamed from: a */
            public void mo40293a() {
                C1002b.m70391a(StartActivity.f31058a).mo70346e("所有请求都失败了", new Object[0]);
                if (StartActivity.this.f31069l) {
                    StartFailActivity.m40290a(StartActivity.this.getmContext());
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40336a(long j, int i) {
        if (i == 0) {
            C1002b.AbstractC1005b a = C1002b.m70391a(f31058a);
            a.mo70346e("requestLogTime: 耗时：" + j + " 请求失败！", new Object[0]);
        } else {
            C1002b.AbstractC1005b a2 = C1002b.m70391a(f31058a);
            a2.mo70352c("requestLogTime: 耗时：" + j + " 请求成功！", new Object[0]);
        }
        C8940b.m41307a(C8915i.f29257cT).m41250a(AopConstants.TIME_KEY, Long.valueOf(j)).m41250a("reqTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).m41250a(TransferTable.f7661e, Integer.valueOf(i)).m41244d();
    }

    /* renamed from: a */
    public void m40335a(StartUpCombine startUpCombine) {
        if (m40314h()) {
            LauncherActivity.m40364a(this);
            finish();
            return;
        }
        this.f31066i = startUpCombine.getStartPageAd();
        m40330a(this.f31066i);
    }

    /* renamed from: a */
    private void m40330a(List<StartUpCombine.StartPageAdBean> list) {
        String str;
        if (list == null || list.size() == 0) {
            m40316g();
            return;
        }
        int b = C10633an.m36595a().m36577b(C8911g.f29015Y) % list.size();
        this.f31071n = C10606a.m36738a().m36727a(list);
        if (this.f31071n == null) {
            m40316g();
            return;
        }
        int b2 = (int) C10714r.m36109b();
        int a = (int) C10714r.m36115a();
        List<StartUpCombine.StartPageAdBean.CfgAdRslDtoListBean> cfgAdRslDtoList = this.f31071n.getCfgAdRslDtoList();
        if (cfgAdRslDtoList == null || cfgAdRslDtoList.size() == 0) {
            m40316g();
            return;
        }
        if (a / b2 >= 2) {
            int i = 0;
            while (true) {
                if (i >= cfgAdRslDtoList.size()) {
                    str = "";
                    break;
                } else if (cfgAdRslDtoList.get(i).getResolution().endsWith("1080*2280")) {
                    str = cfgAdRslDtoList.get(i).getThumbnail();
                    break;
                } else {
                    i++;
                }
            }
        } else if (cfgAdRslDtoList.size() <= 1) {
            str = cfgAdRslDtoList.get(0).getThumbnail();
        } else {
            str = cfgAdRslDtoList.get(1).getThumbnail();
        }
        if (!TextUtils.isEmpty(str)) {
            C8930b.m41340a(this.f31061d, str, (RequestOptions) null);
        }
        int showSec = this.f31071n.getShowSec();
        this.f31064g.setVisibility(0);
        this.f31063f.setText(String.valueOf(showSec));
        this.f31065h.m36479a(showSec, new C10647ax.AbstractC10649a() { // from class: com.one.cucumber.ui.StartActivity.4
            @Override // com.one.cucumber.utils.C10647ax.AbstractC10649a
            /* renamed from: a */
            public void mo36473a(int i2) {
                StartActivity.this.f31063f.setText(String.valueOf(i2));
            }

            @Override // com.one.cucumber.utils.C10647ax.AbstractC10649a
            /* renamed from: a */
            public void mo36474a() {
                StartActivity.this.f31068k = true;
                StartActivity.this.f31063f.setVisibility(8);
                StartActivity.this.f31062e.setVisibility(0);
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29015Y, b + 1);
    }

    /* renamed from: g */
    private void m40316g() {
        C10633an.m36595a().m36580a(C8911g.f29046ag, false);
        if (!m40314h() || C10680c.m36258z()) {
            MainActivity.m39427a(this);
        } else {
            LauncherActivity.m40364a(this);
        }
        finish();
    }

    /* renamed from: h */
    private boolean m40314h() {
        return getSharedPreferences("Launcher", 0).getBoolean("Launcher", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m40312i() {
        C8940b.m41306a(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.StartActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                UserInfoBean userInfoBean;
                ArrayList<UserInfoBean> arrayList = baseModel2.dataList;
                if (arrayList != null && arrayList.size() > 0 && (userInfoBean = arrayList.get(0)) != null) {
                    C10710o a = C10710o.m36132a();
                    a.m36130a(userInfoBean.getUserId() + "");
                    C10633an.m36595a().m36587a(userInfoBean);
                    C8967c.m41223b(String.valueOf(userInfoBean.getUserId()));
                    if (userInfoBean.getIsFree() == 0) {
                        C8942a.m41298b();
                    }
                    C10688a a2 = C10688a.m36253a();
                    a2.m36250a(userInfoBean.getChannelCode() + AbstractC17582d.f55805a + userInfoBean.getSubchannelCode(), "2");
                    if (!StartActivity.this.isLogin()) {
                        StartActivity.this.m40310j();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m40310j() {
        C8940b.m41306a(C8915i.f29281cr, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.ui.StartActivity.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    C10633an.m36595a().m36582a(C8911g.f29005O, baseModel2.dataList.get(0).getToken());
                    C10633an.m36595a().m36591a(baseModel2.dataList.get(0));
                    C10688a.m36253a().m36252a(StartActivity.this.getmContext());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m40308k() {
        C8940b.m41306a(C8915i.f29364j, StartUpCombine.class).m41253a(new RequestCallback<StartUpCombine>() { // from class: com.one.cucumber.ui.StartActivity.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<StartUpCombine> baseModel2, boolean z) {
                ArrayList<StartUpCombine> arrayList = baseModel2.dataList;
                if (arrayList != null && arrayList.size() > 0) {
                    StartUpCombine startUpCombine = arrayList.get(0);
                    C10633an.m36595a().m36588a(startUpCombine);
                    C10633an.m36595a().m36580a(C8911g.f29026aI, TextUtils.equals(startUpCombine.getParamList().getCheck_key(), "0"));
                    PatchService.m41486a(StartActivity.this.getmContext(), startUpCombine.getPatchData());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m40306l() {
        C8940b.m41306a(C8915i.f29179av, ParamBean.class).m41253a(new RequestCallback<ParamBean>() { // from class: com.one.cucumber.ui.StartActivity.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ParamBean> baseModel2, boolean z) {
                ArrayList<ParamBean> arrayList = baseModel2.dataList;
                if (arrayList != null) {
                    C10633an.m36595a().m36589a(arrayList.get(0));
                    String ccSwitch = arrayList.get(0).getCcSwitch();
                    String ccAddress = arrayList.get(0).getCcAddress();
                    if (!TextUtils.isEmpty(ccSwitch) && ccSwitch.endsWith("1")) {
                        new C8924d(StartActivity.this.mContext, ccAddress);
                    }
                    C10633an.m36595a().m36584a(C8911g.f29062aw, arrayList.get(0).getOnline_pay_show_first());
                    String share_content = arrayList.get(0).getShare_content();
                    C10633an.m36595a().m36582a(C8911g.f29041ab, share_content);
                    C10633an.m36595a().m36582a(C8911g.f29042ac, arrayList.get(0).getShareUri());
                    C10633an.m36595a().m36582a(C8911g.f29041ab, share_content);
                    C10633an.m36595a().m36584a(C8911g.f29021aD, arrayList.get(0).getNet_speed_switch());
                    C10633an.m36595a().m36580a(C8911g.f29026aI, TextUtils.equals(arrayList.get(0).getCheck_key(), "0"));
                    C10633an.m36595a().m36584a(C8911g.f29027aJ, arrayList.get(0).getShare_switch());
                }
            }
        });
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        C8932e.m41312a(C9025c.C9085s.f29987a, C9025c.C9085s.f29987a, C9025c.C9085s.f29988b);
        C8932e.m41312a(C9025c.C9065e.f29916a, C9025c.C9065e.f29917b, C9025c.C9065e.f29918c);
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m40304m() {
        C8940b.m41306a(C8915i.f29279cp, UserParamsBean.class).m41253a(new RequestCallback<UserParamsBean>() { // from class: com.one.cucumber.ui.StartActivity.9
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserParamsBean> baseModel2, boolean z) {
                ArrayList<UserParamsBean> arrayList = baseModel2.dataList;
                if (arrayList != null && arrayList.get(0) != null) {
                    C10633an.m36595a().m36584a(C8911g.f29032aO, arrayList.get(0).getIsReward());
                    C10633an.m36595a().m36582a(C8911g.f29030aM, arrayList.get(0).getShare_url());
                    C10633an.m36595a().m36582a(C8911g.f29063ax, arrayList.get(0).getPotato_url());
                    C10633an.m36595a().m36582a(C8911g.f29064ay, arrayList.get(0).getMovHeader());
                    C10633an.m36595a().m36582a(C8911g.f29065az, arrayList.get(0).getMovWatermark());
                    VideoHeadService.m35938a(StartActivity.this.getmContext(), arrayList.get(0).getMovHeader());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<UserParamsBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10633an.m36595a().m36582a(C8911g.f29064ay, "");
                C10633an.m36595a().m36582a(C8911g.f29065az, "");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m40302n() {
        C10606a.m36738a().m36720c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m40300o() {
        C10700h.m36195a().m36187b();
        m40298p();
        m40296q();
    }

    /* renamed from: p */
    private void m40298p() {
        C8940b.m41306a(C10633an.m36595a().m36568e("manualMode") ? C8915i.f29216bf : C8915i.f29217bg, ChannelBean.class).m41254a(4).m41253a(new RequestCallback<ChannelBean>() { // from class: com.one.cucumber.ui.StartActivity.10
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ChannelBean> baseModel2, boolean z) {
            }
        });
    }

    /* renamed from: q */
    private void m40296q() {
        C8940b.m41306a(C8915i.f29369o, MovBean.class).m41254a(2).m41253a(new RequestCallback<MovBean>() { // from class: com.one.cucumber.ui.StartActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MovBean> baseModel2, boolean z) {
            }
        });
    }
}
