package com.one.cucumber.p292ui.p294ad;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.support.p014f.C0460a;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.receiver.InstallReceiver;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10723w;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.ui.ad.BackstageAdvertiSementActivity */
/* loaded from: classes4.dex */
public class BackstageAdvertiSementActivity extends BaseActivity {

    /* renamed from: d */
    private static final int f31103d = 2;

    /* renamed from: e */
    private static final int f31104e = 3;

    /* renamed from: a */
    ImageView f31105a;

    /* renamed from: b */
    ImageView f31106b;

    /* renamed from: c */
    TextView f31107c;

    /* renamed from: g */
    private int f31109g;

    /* renamed from: h */
    private int f31110h;

    /* renamed from: i */
    private List<StartUpCombine.StartPageAdBean> f31111i;

    /* renamed from: j */
    private int f31112j;

    /* renamed from: k */
    private StartUpCombine f31113k;

    /* renamed from: l */
    private boolean f31114l;

    /* renamed from: f */
    private C17788a f31108f = new C17788a();

    /* renamed from: m */
    private boolean f31115m = false;

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
        }
        return false;
    }

    /* renamed from: e */
    static /* synthetic */ int m40273e(BackstageAdvertiSementActivity backstageAdvertiSementActivity) {
        int i = backstageAdvertiSementActivity.f31110h;
        backstageAdvertiSementActivity.f31110h = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43991b(this);
        this.f31106b.setImageResource(C8607R.C8609drawable.start_long);
        this.f31113k = C10633an.m36595a().m36561i();
        StartUpCombine startUpCombine = this.f31113k;
        if (startUpCombine != null) {
            this.f31111i = startUpCombine.getStartPageAd();
            m40278a(this.f31111i);
        }
        this.f31105a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.ad.BackstageAdvertiSementActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BackstageAdvertiSementActivity.this.f31111i != null && BackstageAdvertiSementActivity.this.f31111i.size() > 0) {
                    String linkAddr = ((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j)).getLinkAddr();
                    if (!TextUtils.isEmpty(linkAddr)) {
                        C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29741g, C9025c.C9026a.f29741g, ((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(0)).getAdName());
                        C10606a.m36732a((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j));
                        if (((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j)).getDownloadFlag() != 0) {
                            try {
                                if (!BackstageAdvertiSementActivity.this.f31115m) {
                                    BackstageAdvertiSementActivity.this.f31115m = true;
                                    Uri parse = Uri.parse(linkAddr);
                                    String lastPathSegment = parse.getLastPathSegment();
                                    InstallReceiver.f30771a = lastPathSegment;
                                    DownloadManager.Request request = new DownloadManager.Request(parse);
                                    request.setVisibleInDownloadsUi(true);
                                    request.setNotificationVisibility(1);
                                    request.allowScanningByMediaScanner();
                                    request.setMimeType("application/vnd.android.package-archive");
                                    request.setDestinationInExternalPublicDir("/download/", lastPathSegment);
                                    InstallReceiver.f30772b = ((DownloadManager) BackstageAdvertiSementActivity.this.getSystemService(C10723w.f36409h)).enqueue(request);
                                    C10650ay.m36464b("下载任务已执行，请在下拉列表中查看", 1000);
                                }
                            } catch (Exception unused) {
                                if (((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j)).getBrowserFlag() == 1) {
                                    BackstageAdvertiSementActivity backstageAdvertiSementActivity = BackstageAdvertiSementActivity.this;
                                    backstageAdvertiSementActivity.openBrower(((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j)).getLinkAddr() + "?Seq=" + C10633an.m36595a().m36575b(C8911g.f29067c, "") + "&Authorization=" + C10633an.m36595a().m36569e());
                                } else {
                                    BackstageAdvertiSementActivity.this.openBrower(linkAddr);
                                }
                                BackstageAdvertiSementActivity.this.finish();
                            }
                        } else {
                            if (((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j)).getBrowserFlag() == 1) {
                                BackstageAdvertiSementActivity backstageAdvertiSementActivity2 = BackstageAdvertiSementActivity.this;
                                backstageAdvertiSementActivity2.openBrower(((StartUpCombine.StartPageAdBean) BackstageAdvertiSementActivity.this.f31111i.get(BackstageAdvertiSementActivity.this.f31112j)).getLinkAddr() + "?Seq=" + C10633an.m36595a().m36575b(C8911g.f29067c, "") + "&Authorization=" + C10633an.m36595a().m36569e());
                            } else {
                                BackstageAdvertiSementActivity.this.openBrower(linkAddr);
                            }
                            BackstageAdvertiSementActivity.this.finish();
                        }
                    }
                }
            }
        });
        moveTaskToBack(true);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_backstage_ad_layout;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.ad_count_down);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31105a = (ImageView) findViewById(C8607R.C8610id.start_img);
        this.f31106b = (ImageView) findViewById(C8607R.C8610id.welcome_img);
        this.f31107c = (TextView) findViewById(C8607R.C8610id.ad_count_down);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.ad_count_down && this.f31110h <= 0) {
            finish();
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10650ay.m36467a(((BaseModel) message.obj).msg);
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
    }

    /* renamed from: a */
    public static void m40281a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, BackstageAdvertiSementActivity.class);
        context.startActivity(intent);
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return super.onKeyDown(i, keyEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C10624ag.m36660a("jinmu", "BackstageAdvertiSementActivity,onResume");
        if (this.f31114l) {
            this.f31110h = this.f31109g;
            m40282a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C10624ag.m36660a("jinmu", "BackstageAdvertiSementActivity,onPause");
        this.f31114l = true;
        m40277b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m40277b();
        C10633an.m36595a().m36580a(C8911g.f29046ag, false);
    }

    /* renamed from: a */
    private void m40282a() {
        this.f31108f.m17132a();
        this.f31108f.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.ad.BackstageAdvertiSementActivity.2
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                TextView textView = BackstageAdvertiSementActivity.this.f31107c;
                textView.setText(BackstageAdvertiSementActivity.this.f31110h + C0460a.f1900ef);
                if (BackstageAdvertiSementActivity.this.f31110h > 0) {
                    BackstageAdvertiSementActivity.m40273e(BackstageAdvertiSementActivity.this);
                } else {
                    C10624ag.m36660a("DDDDDDDDD", "initAd?finish44444444");
                    BackstageAdvertiSementActivity.this.finish();
                }
                C10624ag.m36660a("DDDDDDDDD", "BackstageAdShowPlayerAd?=" + BackstageAdvertiSementActivity.this.f31110h);
            }
        }));
    }

    /* renamed from: a */
    private void m40278a(List<StartUpCombine.StartPageAdBean> list) {
        String str;
        if (list == null || list.size() == 0) {
            C10624ag.m36660a("DDDDDDDDD", "initAd?finish1111");
            finish();
            return;
        }
        C10624ag.m36653d("adImageUrl", C8915i.m41417a(2));
        this.f31112j = C10633an.m36595a().m36577b(C8911g.f29015Y) % list.size();
        StartUpCombine.StartPageAdBean startPageAdBean = list.get(this.f31112j);
        if (startPageAdBean == null) {
            C10624ag.m36660a("DDDDDDDDD", "initAd?finish2222");
            finish();
            return;
        }
        int b = (int) C10714r.m36109b();
        int a = (int) C10714r.m36115a();
        new RelativeLayout.LayoutParams(b, a);
        List<StartUpCombine.StartPageAdBean.CfgAdRslDtoListBean> cfgAdRslDtoList = startPageAdBean.getCfgAdRslDtoList();
        if (cfgAdRslDtoList == null || cfgAdRslDtoList.size() == 0) {
            C10624ag.m36660a("DDDDDDDDD", "initAd?finish33333");
            finish();
            return;
        }
        int i = 0;
        if (a / b >= 2) {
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
            C8930b.m41340a(this.f31105a, str, (RequestOptions) null);
        }
        this.f31109g = startPageAdBean.getShowSec();
        this.f31110h = this.f31109g;
        m40282a();
        C10633an.m36595a().m36584a(C8911g.f29015Y, this.f31112j + 1);
    }

    /* renamed from: b */
    private void m40277b() {
        C17788a aVar = this.f31108f;
        if (aVar != null) {
            aVar.m17132a();
        }
    }
}
