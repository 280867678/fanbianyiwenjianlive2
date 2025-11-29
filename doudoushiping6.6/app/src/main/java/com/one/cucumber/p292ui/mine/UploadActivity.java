package com.one.cucumber.p292ui.mine;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.p292ui.main.ScanActivity;
import com.one.cucumber.utils.C10680c;

/* renamed from: com.one.cucumber.ui.mine.UploadActivity */
/* loaded from: classes4.dex */
public class UploadActivity extends BackBaseActivity {

    /* renamed from: d */
    private LinearLayout f33280d;

    /* renamed from: e */
    private RelativeLayout f33281e;

    /* renamed from: f */
    private TextView f33282f;

    /* renamed from: a */
    public static void m38806a(Context context) {
        context.startActivity(new Intent(context, UploadActivity.class));
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.rl_pc, C8607R.C8610id.rl_phone, C8607R.C8610id.tv_scan, C8607R.C8610id.tv_copy);
    }

    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f33282f.setText(C8915i.m41417a(1015));
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.rl_pc) {
            m38805b(true);
        } else if (id == C8607R.C8610id.rl_phone) {
            C10680c.m36341a((Activity) this, (BaseFragment) null);
        } else if (id == C8607R.C8610id.tv_scan) {
            ScanActivity.m39320a(this);
            finish();
        } else if (id == C8607R.C8610id.tv_copy) {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
            ClipData newPlainText = ClipData.newPlainText("", C8915i.m41417a(1015));
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(newPlainText);
                Toast.makeText(this.mContext, "已复制", 0).show();
            }
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(this, intent, i, i2);
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.upload_video;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_upload;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33280d = (LinearLayout) findViewById(C8607R.C8610id.ll_upload_guide);
        this.f33281e = (RelativeLayout) findViewById(C8607R.C8610id.rl_upload_scan);
        this.f33282f = (TextView) findViewById(C8607R.C8610id.tv_pc_web);
    }

    /* renamed from: b */
    private void m38805b(boolean z) {
        int i = 8;
        this.f33280d.setVisibility(z ? 8 : 0);
        RelativeLayout relativeLayout = this.f33281e;
        if (z) {
            i = 0;
        }
        relativeLayout.setVisibility(i);
    }
}
