package com.toad.jcchat.view;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.p398b.AbstractC13509ag;
import com.toad.jcchat.p398b.C13568m;

/* loaded from: classes5.dex */
public class PowerActivity extends JCCoreBasicActivity implements AbstractC13959n {

    /* renamed from: a */
    Toolbar f48171a;

    /* renamed from: b */
    Switch f48172b;

    /* renamed from: c */
    Switch f48173c;

    /* renamed from: d */
    TextView f48174d;

    /* renamed from: e */
    AbstractC13509ag f48175e;

    @Override // com.toad.jcchat.view.AbstractC13959n
    /* renamed from: a */
    public void mo25566a() {
        boolean z = false;
        this.f48172b.setChecked(JCCoreInterface.getInstance().getJcCoreUserData().getAllowStranger() == 1);
        Switch r0 = this.f48173c;
        if (JCCoreInterface.getInstance().getJcCoreUserData().getAllowFriend() == 1) {
            z = true;
        }
        r0.setChecked(z);
    }

    @Override // com.toad.jcchat.view.AbstractC13959n
    /* renamed from: b */
    public void mo25565b() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13959n
    /* renamed from: c */
    public void mo25564c() {
        hideWwatDialog();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_pover);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48171a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("权限设置");
        this.f48172b = (Switch) findViewById(C13465R.C13468id.sw_allowStranger);
        this.f48173c = (Switch) findViewById(C13465R.C13468id.sw_allowFriend);
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_blacklist);
        this.f48174d = textView;
        textView.setVisibility(8);
        mo25566a();
        this.f48172b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.toad.jcchat.view.PowerActivity.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PowerActivity.this.f48175e.mo25963a(z ? 1 : 2);
            }
        });
        this.f48173c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.toad.jcchat.view.PowerActivity.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PowerActivity.this.f48175e.mo25962b(z ? 1 : 2);
            }
        });
        this.f48174d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PowerActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.f48175e = new C13568m(this, this);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
