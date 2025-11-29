package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.EditText;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.FeedBackImgAdapter;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberCallbackNoEny;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.umeng.socialize.net.dplus.C16398a;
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
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.C21214b;

/* renamed from: com.one.cucumber.ui.mine.FeedbackVideoActivity */
/* loaded from: classes4.dex */
public class FeedbackVideoActivity extends BaseActivity implements ResponseObserver {

    /* renamed from: c */
    private static final int f33151c = 5;

    /* renamed from: d */
    private static final int f33152d = 8;

    /* renamed from: e */
    private static final int f33153e = 23;

    /* renamed from: a */
    RecyclerView f33154a;

    /* renamed from: b */
    EditText f33155b;

    /* renamed from: f */
    private List<String> f33156f;

    /* renamed from: g */
    private FeedBackImgAdapter f33157g;

    /* renamed from: h */
    private String f33158h;

    /* renamed from: a */
    public static void m38913a(Context context) {
        context.startActivity(new Intent(context, FeedbackVideoActivity.class));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_feedback_video;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.bt_submit, C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33154a = (RecyclerView) findViewById(C8607R.C8610id.rv_img);
        this.f33155b = (EditText) findViewById(C8607R.C8610id.et_feedback);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.bt_submit) {
            m38914a();
            if (this.f33155b.getText().toString().equals("")) {
                C10650ay.m36467a("请填写反馈问题描述");
            } else if (this.f33155b.getText().toString().length() < 10) {
                C10650ay.m36467a("详情描述不能小于10个字");
            } else if (C10680c.m36294f(this.f33155b.getText().toString())) {
                C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
            } else if (this.f33156f.get(0).equals("add")) {
                m38911a(getString(C8607R.string.video_no_enough), this.f33155b.getText().toString(), "");
            } else {
                m38912a(this.f33156f.get(0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f33156f = new ArrayList();
        this.f33156f.add("add");
        this.f33157g = new FeedBackImgAdapter(C8607R.C8611layout.item_feedback_img, this.f33156f);
        this.f33154a.setLayoutManager(new GridLayoutManager(this, 3));
        this.f33154a.setAdapter(this.f33157g);
        this.f33157g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.mine.FeedbackVideoActivity.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                new RxPermissions(FeedbackVideoActivity.this).request("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.mine.FeedbackVideoActivity.1.1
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
                        C17384c a = C17381b.m18542a(FeedbackVideoActivity.this).m18538a(MimeType.ofImage(), false).m18519a(true).m18517b(true).m18515c(true).m18528a(C8607R.style.Matisse_theme1);
                        a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(1).m18513d(false).m18511e(false).m18525a(new C17383a()).m18506j(23);
                    }
                });
            }
        });
    }

    /* renamed from: a */
    private void m38914a() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < this.f33156f.size() - 1; i++) {
            stringBuffer.append(this.f33156f.get(i));
            stringBuffer.append(C16737c.f52602r);
        }
        if (stringBuffer.length() > 0) {
            this.f33158h = stringBuffer.substring(0, stringBuffer.length() - 1);
        } else {
            this.f33158h = "";
        }
    }

    /* renamed from: a */
    public void m38912a(String str) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1003));
        cucumberParams.setMultipart(true);
        cucumberParams.addBodyParameter("file", new File(str), C21214b.f65834d);
        cucumberParams.post(new CucumberCallbackNoEny((ResponseObserver) this, 8, (Class) null, 111111));
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 23 && i2 == -1) {
            List<String> b = C17381b.m18536b(intent);
            this.f33156f.clear();
            this.f33156f.add(b.get(0));
            this.f33157g.notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m38911a(String str, String str2, String str3) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29170am);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tags", str);
            jSONObject.put(C16398a.f51310e, str2);
            jSONObject.put(C16323b.f50959s, str3);
            jSONObject.put("equiModel", C10680c.m36287i());
            jSONObject.put("os", C10680c.m36283k());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 5));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (baseModel.code == -1) {
            C10650ay.m36467a(baseModel.msg);
        } else {
            C10650ay.m36467a("提交出错");
        }
        hideWaitingDialog();
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 5) {
            C10650ay.m36466a(baseModel.msg, 0);
            finish();
        } else if (i == 8) {
            try {
                m38911a("视频不全", this.f33155b.getText().toString(), new JSONObject(baseModel.result).getString("url"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
