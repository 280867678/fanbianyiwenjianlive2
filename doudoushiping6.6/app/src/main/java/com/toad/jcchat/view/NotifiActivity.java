package com.toad.jcchat.view;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.Toolbar;
import android.widget.CompoundButton;
import android.widget.Switch;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.SPUtils;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.toad.jcchat.C13465R;

/* loaded from: classes5.dex */
public class NotifiActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    Toolbar f48124a;

    /* renamed from: b */
    Switch f48125b;

    /* renamed from: c */
    Switch f48126c;

    /* renamed from: d */
    Switch f48127d;

    /* renamed from: a */
    public void m25642a() {
        this.f48125b.setChecked(((Boolean) SPUtils.getData("set_notify", Boolean.TRUE)).booleanValue());
        this.f48126c.setChecked(((Boolean) SPUtils.getData("set_sound", Boolean.TRUE)).booleanValue());
        this.f48127d.setChecked(((Boolean) SPUtils.getData("set_shake", Boolean.TRUE)).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_notifi);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48124a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("通知与声音");
        this.f48125b = (Switch) findViewById(C13465R.C13468id.sw_notify);
        this.f48126c = (Switch) findViewById(C13465R.C13468id.sw_sound);
        this.f48127d = (Switch) findViewById(C13465R.C13468id.sw_shake);
        m25642a();
        this.f48125b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.toad.jcchat.view.NotifiActivity.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SPUtils.putData("set_notify", Boolean.valueOf(z));
                NotifiActivity.this.m25642a();
            }
        });
        this.f48126c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.toad.jcchat.view.NotifiActivity.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SPUtils.putData("set_sound", Boolean.valueOf(z));
                NotifiActivity.this.m25642a();
            }
        });
        this.f48127d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.toad.jcchat.view.NotifiActivity.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SPUtils.putData("set_shake", Boolean.valueOf(z));
                NotifiActivity.this.m25642a();
            }
        });
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
