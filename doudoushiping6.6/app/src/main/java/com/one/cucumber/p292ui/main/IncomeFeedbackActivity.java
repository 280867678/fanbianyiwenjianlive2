package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.FeedBackImgAdapter;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CashWithdrawRecordBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.ImageBean;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.C9326o;
import com.one.cucumber.retrofit.C9330p;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.tomatolive.library.http.RequestParams;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.xiaomi.mipush.sdk.C16737c;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.AbstractC19973ac;
import okhttp3.C20160x;
import okhttp3.C20161y;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.C21214b;

/* renamed from: com.one.cucumber.ui.main.IncomeFeedbackActivity */
/* loaded from: classes4.dex */
public class IncomeFeedbackActivity extends BaseActivity {

    /* renamed from: a */
    private static final int f32427a = 23;

    /* renamed from: b */
    private static final int f32428b = 123;

    /* renamed from: c */
    private RecyclerView f32429c;

    /* renamed from: d */
    private FeedBackImgAdapter f32430d;

    /* renamed from: e */
    private EditText f32431e;

    /* renamed from: f */
    private List<String> f32432f;

    /* renamed from: g */
    private String f32433g;

    /* renamed from: h */
    private TextView f32434h;

    /* renamed from: i */
    private TextView f32435i;

    /* renamed from: j */
    private TextView f32436j;

    /* renamed from: k */
    private TextView f32437k;

    /* renamed from: l */
    private UserInfoBean f32438l;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32434h.setText(getResources().getString(C8607R.string.txt_income_feedback));
        this.f32434h.setVisibility(0);
        this.f32438l = C10633an.m36595a().m36558l();
        if (this.f32438l == null) {
            finish();
        }
        m39466a();
        m39456d();
    }

    /* renamed from: a */
    private void m39466a() {
        this.f32432f = new ArrayList();
        this.f32432f.add("add");
        this.f32430d = new FeedBackImgAdapter(C8607R.C8611layout.item_feedback_img, this.f32432f);
        this.f32429c.setLayoutManager(new GridLayoutManager(this, 3));
        this.f32429c.setAdapter(this.f32430d);
        this.f32430d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                new RxPermissions(IncomeFeedbackActivity.this).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.1.1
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
                        C17384c a = C17381b.m18542a(IncomeFeedbackActivity.this).m18538a(MimeType.ofImage(), false).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
                        a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18511e(false).m18525a(new C17383a()).m18506j(23);
                    }
                });
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_income_feedback;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_submit, C8607R.C8610id.iv_back, C8607R.C8610id.tv_information);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32429c = (RecyclerView) findViewById(C8607R.C8610id.rv_img);
        this.f32431e = (EditText) findViewById(C8607R.C8610id.et_feedback);
        this.f32434h = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32435i = (TextView) findViewById(C8607R.C8610id.tv_order);
        this.f32436j = (TextView) findViewById(C8607R.C8610id.tv_account);
        this.f32437k = (TextView) findViewById(C8607R.C8610id.tv_date);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_submit) {
            m39457c();
            if (this.f32435i.getText().toString().equals("")) {
                C10650ay.m36467a("请选择订单");
            } else if (this.f32431e.getText().toString().equals("")) {
                C10650ay.m36467a("请填写反馈问题描述");
            } else if (this.f32431e.getText().toString().length() < 10) {
                C10650ay.m36467a("详情描述不能小于10个字");
            } else if (C10680c.m36294f(this.f32431e.getText().toString())) {
                C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
            } else if (this.f32432f.get(0).equals("add")) {
                m39458b(this.f32433g);
            } else {
                m39461a(this.f32432f.get(0));
            }
        } else if (id == C8607R.C8610id.tv_information) {
            startActivityForResult(new Intent(this, IncomeOrderActivity.class), 123);
        }
    }

    /* renamed from: a */
    public void m39461a(String str) {
        C20161y.C20163b bVar;
        showWaitingDialog();
        File file = new File(str);
        try {
            bVar = C20161y.C20163b.m7604a("file", URLEncoder.encode(file.getName(), "UTF-8"), AbstractC19973ac.create(C20160x.m7622b(C21214b.f65834d), file));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bVar = null;
        }
        C9326o.m40402a(1003).m40401b().m40444a(C8915i.m41417a(1003), bVar).m15426a(C9330p.m40389a()).subscribe(new AbstractC17742ag<ImageBean>() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.2
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar2) {
            }

            /* renamed from: a */
            public void onNext(ImageBean imageBean) {
                IncomeFeedbackActivity.this.hideWaitingDialog();
                IncomeFeedbackActivity.this.m39458b(imageBean.getUrl());
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                C10650ay.m36467a(th.getMessage());
                IncomeFeedbackActivity.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39458b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orderId", this.f32435i.getText());
            jSONObject.put("feedbackType", 1);
            jSONObject.put("phone", this.f32438l.getPhone());
            jSONObject.put("description", this.f32431e.getText().toString());
            jSONObject.put(C16323b.f50959s, str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29277cn, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.4
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.3
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                C10650ay.m36467a(httpResult.msg);
                IncomeFeedbackActivity.this.m39459b();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39459b() {
        this.f32432f.clear();
        this.f32432f.add("add");
        this.f32430d.notifyDataSetChanged();
        this.f32431e.setText("");
    }

    /* renamed from: c */
    private void m39457c() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < this.f32432f.size() - 1; i++) {
            stringBuffer.append(this.f32432f.get(i));
            stringBuffer.append(C16737c.f52602r);
        }
        if (stringBuffer.length() > 0) {
            this.f32433g = stringBuffer.substring(0, stringBuffer.length() - 1);
        } else {
            this.f32433g = "";
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 23) {
            if (i == 123 && i2 == -1) {
                m39465a((CashWithdrawRecordBean) intent.getSerializableExtra(IncomeOrderActivity.f32459a));
            }
        } else if (i2 == -1) {
            List<String> b = C17381b.m18536b(intent);
            this.f32432f.clear();
            this.f32432f.add(b.get(0));
            this.f32430d.notifyDataSetChanged();
        }
    }

    /* renamed from: d */
    private void m39456d() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, 1);
        hashMap.put(RequestParams.PAGE_SIZE, 1);
        C9314l.m40425a(this.mContext, C8915i.f29273cj, new TypeToken<HttpResult<ArrayList<CashWithdrawRecordBean>>>() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.6
        }.getType(), (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<CashWithdrawRecordBean>>() { // from class: com.one.cucumber.ui.main.IncomeFeedbackActivity.5
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<CashWithdrawRecordBean>> httpResult) {
                IncomeFeedbackActivity.this.m39460a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<CashWithdrawRecordBean>> httpResult) {
                IncomeFeedbackActivity.this.m39460a(httpResult.data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39460a(ArrayList<CashWithdrawRecordBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            m39465a(arrayList.get(0));
        }
    }

    /* renamed from: a */
    private void m39465a(CashWithdrawRecordBean cashWithdrawRecordBean) {
        this.f32437k.setText(cashWithdrawRecordBean.getCreate_time());
        this.f32436j.setText(cashWithdrawRecordBean.getWithdraw_account());
        this.f32435i.setText(cashWithdrawRecordBean.getOrder_id());
    }
}
