package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.login.LoginActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.ScanConfimFragment */
/* loaded from: classes4.dex */
public class ScanConfimFragment extends BaseFragment {

    /* renamed from: e */
    public static final int f32638e = 1;

    /* renamed from: a */
    Button f32639a;

    /* renamed from: b */
    String f32640b;

    /* renamed from: c */
    ImageView f32641c;

    /* renamed from: d */
    TextView f32642d;

    /* renamed from: a */
    public void m39315a(String str) {
        this.f32640b = str;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f32639a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.ScanConfimFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ScanConfimFragment.this.m39316a();
                ScanConfimFragment.this.showWaitingDialog();
            }
        });
        return onCreateView;
    }

    /* renamed from: a */
    public void m39316a() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29151aT);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("qrCode", this.f32640b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 1));
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        getActivity().finish();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        boolean handleResponseError = super.handleResponseError(message);
        hideWaitingDialog();
        ((ScanActivity) getActivity()).m39319a(((BaseModel) message.obj).msg);
        return handleResponseError;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        super.handleTokenTimeOut(message);
        LoginActivity.m39795a(this.mContext);
        return false;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_scan_confim;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32639a = (Button) findViewById(C8607R.C8610id.enter_Login);
        this.f32641c = (ImageView) findViewById(C8607R.C8610id.img_back);
        this.f32642d = (TextView) findViewById(C8607R.C8610id.tv_close);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back, C8607R.C8610id.tv_close);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.img_back) {
            getActivity().finish();
        } else if (id == C8607R.C8610id.tv_close) {
            getActivity().finish();
        }
    }
}
