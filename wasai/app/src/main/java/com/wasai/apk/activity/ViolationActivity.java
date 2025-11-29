package com.wasai.apk.activity;

import android.os.Build;
import android.os.Bundle;
import android.support.p036v7.app.AppCompatActivity;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.gyf.barlibrary.ImmersionBar;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.bean.IllegalDataBean;
import com.wasai.apk.bean.IllegaluserlistBean;
import com.wasai.apk.p426a.ViolationRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ViolationActivity extends AppCompatActivity {

    /* renamed from: a */
    public List<IllegalDataBean> f21641a;

    /* renamed from: b */
    public List<IllegalDataBean> f21642b;

    /* renamed from: c */
    protected ImmersionBar f21643c;

    /* renamed from: d */
    private Unbinder f21644d;

    /* renamed from: e */
    private ViolationRecyclerAdapter f21645e;

    /* renamed from: f */
    private ViolationRecyclerAdapter f21646f;

    /* renamed from: g */
    private RecyclerView f21647g;

    /* renamed from: h */
    private RecyclerView f21648h;

    /* renamed from: i */
    private View f21649i;

    /* renamed from: j */
    private View f21650j;

    /* renamed from: k */
    private View f21651k;

    /* renamed from: l */
    private View f21652l;

    /* renamed from: m */
    private TextView f21653m;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_violation_layout);
        this.f21653m = (TextView) findViewById(R.id.illegal_word);
        this.f21644d = ButterKnife.m21584a(this);
        this.f21649i = findViewById(R.id.illegal_tv);
        this.f21650j = findViewById(R.id.illegal_content_fl);
        this.f21651k = findViewById(R.id.serious_tv);
        this.f21652l = findViewById(R.id.serious_content_fl);
        this.f21649i.setVisibility(8);
        this.f21650j.setVisibility(8);
        this.f21651k.setVisibility(8);
        this.f21652l.setVisibility(8);
        m4566b();
        m4564c();
        this.f21647g = (RecyclerView) findViewById(R.id.illegal_content_rv);
        this.f21647g.setLayoutManager(new LinearLayoutManager(this) { // from class: com.wasai.apk.activity.ViolationActivity.1
            @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.f21645e = new ViolationRecyclerAdapter(this);
        this.f21647g.setAdapter(this.f21645e);
        this.f21648h = (RecyclerView) findViewById(R.id.serious_content_rv);
        this.f21648h.setLayoutManager(new LinearLayoutManager(this) { // from class: com.wasai.apk.activity.ViolationActivity.2
            @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.f21646f = new ViolationRecyclerAdapter(this);
        this.f21648h.setAdapter(this.f21646f);
    }

    /* renamed from: c */
    private void m4564c() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4568a());
        OkHttpUtils.m387e().m380a(ChatApi.f21910cZ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<IllegaluserlistBean<IllegalDataBean>>>() { // from class: com.wasai.apk.activity.ViolationActivity.3
            /* renamed from: a */
            public void onResponse(final BaseResponse<IllegaluserlistBean<IllegalDataBean>> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null) {
                    ViolationActivity.this.f21642b = baseResponse.m_object.illegal_data;
                    ViolationActivity.this.f21641a = baseResponse.m_object.serious_data;
                    ViolationActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ViolationActivity.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!TextUtils.isEmpty(((IllegaluserlistBean) baseResponse.m_object).word)) {
                                ViolationActivity.this.f21653m.setText(((IllegaluserlistBean) baseResponse.m_object).word);
                            }
                            if (ViolationActivity.this.f21642b != null && ViolationActivity.this.f21642b.size() > 0) {
                                ViolationActivity.this.f21649i.setVisibility(0);
                                ViolationActivity.this.f21650j.setVisibility(0);
                                ViolationActivity.this.f21645e.m4907a(ViolationActivity.this.f21642b);
                            }
                            if (ViolationActivity.this.f21641a != null && ViolationActivity.this.f21641a.size() > 0) {
                                ViolationActivity.this.f21651k.setVisibility(0);
                                ViolationActivity.this.f21652l.setVisibility(0);
                                ViolationActivity.this.f21646f.m4907a(ViolationActivity.this.f21641a);
                            }
                        }
                    });
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
            }
        });
    }

    /* renamed from: a */
    public String m4568a() {
        if (AppManager.m4489h() == null) {
            return "";
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f == null) {
            return String.valueOf(SharedPreferenceHelper.m4355a(getApplicationContext()).t_id);
        }
        int i = f.t_id;
        if (i >= 0) {
            return String.valueOf(i);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.f21644d;
        if (unbinder != null) {
            unbinder.mo4074a();
        }
        ImmersionBar eVar = this.f21643c;
        if (eVar != null) {
            eVar.m9679b();
        }
    }

    /* renamed from: b */
    protected void m4566b() {
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
            return;
        }
        this.f21643c = ImmersionBar.m9685a(this);
        this.f21643c.m9681a(true).m9686a(R.color.black).m9687a();
    }
}
