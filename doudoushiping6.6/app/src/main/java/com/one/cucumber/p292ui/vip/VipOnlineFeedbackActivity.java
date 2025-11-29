package com.one.cucumber.p292ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.SpanUtils;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.VipOrderBean;
import com.one.cucumber.entity.event.VipChooseOrderEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.NullMenuEditText;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p451a.C17380d;
import com.zhihu.matisse.p452b.p453a.C17383a;
import de.greenrobot.event.EventBus;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.util.ArrayList;
import org.jsoup.helper.C21214b;

/* renamed from: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity */
/* loaded from: classes4.dex */
public class VipOnlineFeedbackActivity extends BaseActivity {

    /* renamed from: l */
    public static final long f35936l = 1000;

    /* renamed from: m */
    public static final String f35937m = "type";

    /* renamed from: o */
    private static final int f35938o = 1;

    /* renamed from: p */
    private static final int f35939p = 2;

    /* renamed from: s */
    private static final int f35940s = 20;

    /* renamed from: v */
    private static final int f35941v = 8;

    /* renamed from: w */
    private static long f35942w;

    /* renamed from: a */
    ImageView f35943a;

    /* renamed from: b */
    RelativeLayout f35944b;

    /* renamed from: c */
    TextView f35945c;

    /* renamed from: d */
    TextView f35946d;

    /* renamed from: e */
    TextView f35947e;

    /* renamed from: f */
    TextView f35948f;

    /* renamed from: g */
    TextView f35949g;

    /* renamed from: h */
    TextView f35950h;

    /* renamed from: i */
    LinearLayout f35951i;

    /* renamed from: j */
    TextView f35952j;

    /* renamed from: k */
    NullMenuEditText f35953k;

    /* renamed from: n */
    private ImageView f35954n;

    /* renamed from: q */
    private boolean f35955q;

    /* renamed from: r */
    private VipOrderBean f35956r;

    /* renamed from: t */
    private String f35957t;

    /* renamed from: u */
    private String f35958u;

    /* renamed from: x */
    private int f35959x;

    /* renamed from: a */
    public static void m36802a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35942w > 1000) {
            f35942w = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            Intent intent = new Intent();
            intent.setClass(context, VipOnlineFeedbackActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f35959x = getIntent().getExtras().getInt("type");
        m36803a();
        setStatusBarFullScreen();
        m36799b();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f35953k.setHint(new SpanUtils().m59909a((CharSequence) getResources().getString(C8607R.string.pay_txt_agency_feedback_detail_des_pre)).m59904b(getResources().getColor(C8607R.color.theme)).m59893e().m59909a((CharSequence) getResources().getString(C8607R.string.pay_txt_agency_feedback_detail_des)).m59883j());
    }

    /* renamed from: a */
    public void m36803a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29187bC);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<VipOrderBean>>() { // from class: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity.1
        }.getType()));
        showWaitingDialog();
    }

    /* renamed from: a */
    public void m36800a(String str) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), "recharge/feedback");
        cucumberParams.setAsJsonContent(true);
        cucumberParams.addParameter("orderId", str);
        cucumberParams.addParameter("imgUrl", this.f35957t);
        cucumberParams.addParameter("context", this.f35953k.getText().toString());
        cucumberParams.get(new CucumberCallback(this, 2, new TypeToken<ArrayList<VipOrderBean>>() { // from class: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity.2
        }.getType()));
        showWaitingDialog();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (arrayList != null) {
                this.f35956r = (VipOrderBean) arrayList.get(0);
                this.f35948f.setText(this.f35956r.getPackage_name());
                this.f35949g.setText(this.f35956r.getGmt_create());
                this.f35950h.setText(this.f35956r.getOrder_id());
                this.f35952j.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_theme));
                this.f35952j.setTextColor(getResources().getColor(C8607R.color.button_text));
                return;
            }
            C10650ay.m36467a("没有查询到未支付的订单");
            this.f35952j.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_label_show));
            this.f35952j.setTextColor(getResources().getColor(C8607R.color.desc));
        } else if (i == 2) {
            this.f35945c.setText("反馈成功");
            this.f35946d.setText(getResources().getString(C8607R.string.pay_txt_24_feedback_queen));
            this.f35947e.setText("确认");
            this.f35944b.setVisibility(0);
        } else if (i == 8) {
            this.f35957t = baseModel.url;
            this.f35955q = true;
            C10650ay.m36467a("图片上传成功");
            C8930b.m41332c(this.f35954n, this.f35958u, C8930b.m41352a(5));
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 2) {
            C10650ay.m36467a(baseModel.msg);
        }
        return super.handleResponseError(message);
    }

    /* renamed from: b */
    public void m36799b() {
        this.f35943a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipOnlineFeedbackActivity.this.finish();
            }
        });
        this.f35951i.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipOnlineFeedbackActivity vipOnlineFeedbackActivity = VipOnlineFeedbackActivity.this;
                VipChooseOrderActivity.m36809a(vipOnlineFeedbackActivity, false, vipOnlineFeedbackActivity.f35959x);
            }
        });
        this.f35947e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipOnlineFeedbackActivity.this.f35944b.setVisibility(8);
                VipOnlineFeedbackActivity.this.finish();
            }
        });
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f35955q = false;
        EventBus.getDefault().unregister(this);
    }

    public void onEventMainThread(VipChooseOrderEvent vipChooseOrderEvent) {
        this.f35956r = vipChooseOrderEvent.vipOrderBean;
        this.f35948f.setText(this.f35956r.getPackage_name());
        this.f35949g.setText(this.f35956r.getGmt_create());
        this.f35950h.setText(this.f35956r.getOrder_id());
        this.f35952j.setBackground(getResources().getDrawable(C8607R.C8609drawable.shape_30_theme));
        this.f35952j.setTextColor(getResources().getColor(C8607R.color.button_text));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_upload_button, C8607R.C8610id.img_order_upload);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_pay_uncomplete;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35943a = (ImageView) findViewById(C8607R.C8610id.back_img);
        this.f35944b = (RelativeLayout) findViewById(C8607R.C8610id.dialog_success);
        this.f35945c = (TextView) findViewById(C8607R.C8610id.dialog_one_title);
        this.f35946d = (TextView) findViewById(C8607R.C8610id.dialog_one_content);
        this.f35947e = (TextView) findViewById(C8607R.C8610id.dialog_one_confim);
        this.f35948f = (TextView) findViewById(C8607R.C8610id.pay_order);
        this.f35949g = (TextView) findViewById(C8607R.C8610id.pay_date);
        this.f35950h = (TextView) findViewById(C8607R.C8610id.order_id);
        this.f35951i = (LinearLayout) findViewById(C8607R.C8610id.ll_choose);
        this.f35952j = (TextView) findViewById(C8607R.C8610id.tv_upload_button);
        this.f35953k = (NullMenuEditText) findViewById(C8607R.C8610id.et_feedback_detail_des);
        this.f35954n = (ImageView) findViewById(C8607R.C8610id.img_order_upload);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_upload_button) {
            if (this.f35956r == null) {
                C10650ay.m36467a("反馈订单不能为空");
            } else if (!this.f35955q) {
                C10650ay.m36465b(C8607R.string.pay_txt_upload_img, 1);
            } else if (C17380d.m18554a((CharSequence) this.f35953k.getText().toString().trim())) {
                C10650ay.m36467a("请填写反馈问题描述");
            } else if (this.f35953k.getText().toString().trim().length() < 10) {
                C10650ay.m36467a("详情描述不能小于10个字");
            } else if (C10680c.m36294f(this.f35953k.getText().toString())) {
                C10650ay.m36467a("不能输入表情");
            } else {
                m36800a(this.f35956r.getOrder_id());
            }
        } else if (id == C8607R.C8610id.img_order_upload) {
            new RxPermissions(this).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.vip.VipOnlineFeedbackActivity.6
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                /* renamed from: a */
                public void onNext(Boolean bool) {
                    if (!bool.booleanValue()) {
                        C10650ay.m36467a("请打开拍照和存储权限");
                        return;
                    }
                    C17384c a = C17381b.m18542a(VipOnlineFeedbackActivity.this).m18538a(MimeType.ofImage(), false).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
                    a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18521a(CropImageView.Style.RECTANGLE).m18511e(false).m18525a(new C17383a()).m18506j(20);
                }
            });
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 20 && i2 == -1) {
            this.f35958u = C17381b.m18536b(intent).get(0);
            m36798b(this.f35958u);
        }
    }

    /* renamed from: b */
    public void m36798b(String str) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 8, (Class) null, 111111));
    }
}
