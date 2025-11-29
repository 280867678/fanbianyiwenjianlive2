package com.one.cucumber.p292ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.entity.event.StartEvent;
import com.one.cucumber.utils.C10709n;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.ui.StartFailActivity */
/* loaded from: classes4.dex */
public class StartFailActivity extends BaseActivity {

    /* renamed from: a */
    private TextView f31084a;

    /* renamed from: b */
    private TextView f31085b;

    /* renamed from: c */
    private final String f31086c = "https://ding666.app";

    /* renamed from: a */
    public static void m40290a(Context context) {
        context.startActivity(new Intent(context, StartFailActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f31084a.setMovementMethod(LinkMovementMethod.getInstance());
        this.f31084a.setText(Html.fromHtml(getString(C8607R.string.txt_start_error3) + "<a href='https://ding666.app'>https://ding666.app</a>"));
        String replace = getString(C8607R.string.txt_start_error4).replace(C10709n.f36359a, "<a href='" + C8890b.C8893c.f28928b + "'>" + getString(C8607R.string.txt_start_error5) + "</a>");
        this.f31085b.setMovementMethod(LinkMovementMethod.getInstance());
        this.f31085b.setText(Html.fromHtml(replace));
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        EventBus.getDefault().post(new StartEvent());
        super.onBackPressed();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_try, C8607R.C8610id.tv_download);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.tv_try) {
            EventBus.getDefault().post(new StartEvent());
            finish();
        } else if (id == C8607R.C8610id.tv_download) {
            openBrower("https://ding666.app");
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_start_fail;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31084a = (TextView) findViewById(C8607R.C8610id.tv_domain);
        this.f31085b = (TextView) findViewById(C8607R.C8610id.tv_potato);
    }
}
