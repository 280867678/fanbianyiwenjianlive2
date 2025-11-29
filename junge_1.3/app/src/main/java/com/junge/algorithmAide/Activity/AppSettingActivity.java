package com.junge.algorithmAide.Activity;

import a.b.c.j;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import b.c.a.a.e;
import b.c.a.a.g;
import b.c.a.a.h;
import b.c.a.a.i;
import b.c.a.a.k;
import b.c.a.a.l;
import b.c.a.a.m;
import b.c.a.a.n;
import b.c.a.g.f;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class AppSettingActivity extends j {
    public String A;
    public Toolbar p;
    public SwitchCompat q;
    public SwitchCompat r;
    public SwitchCompat s;
    public SwitchCompat t;
    public SwitchCompat u;
    public SwitchCompat v;
    public SwitchCompat w;
    public SwitchCompat x;
    public SwitchCompat y;
    public String z;

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_setting);
        Intent intent = getIntent();
        this.A = intent.getStringExtra("appName");
        this.z = intent.getStringExtra("packageName");
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.p = toolbar;
        toolbar.setTitle(this.A + "-" + this.z);
        SwitchCompat switchCompat = (SwitchCompat) findViewById(R.id.app_switch);
        this.q = switchCompat;
        switchCompat.setChecked(f.a("config", this.z, false));
        this.q.setOnCheckedChangeListener(new b.c.a.a.f(this));
        SwitchCompat switchCompat2 = (SwitchCompat) findViewById(R.id.digest_switch);
        this.r = switchCompat2;
        switchCompat2.setChecked(f.a(this.z, "digestSwitch", false));
        this.r.setOnCheckedChangeListener(new g(this));
        SwitchCompat switchCompat3 = (SwitchCompat) findViewById(R.id.mac_switch);
        this.x = switchCompat3;
        switchCompat3.setChecked(f.a(this.z, "macSwitch", false));
        this.x.setOnCheckedChangeListener(new h(this));
        SwitchCompat switchCompat4 = (SwitchCompat) findViewById(R.id.cipher_switch);
        this.s = switchCompat4;
        switchCompat4.setChecked(f.a(this.z, "cipherSwitch", false));
        this.s.setOnCheckedChangeListener(new i(this));
        SwitchCompat switchCompat5 = (SwitchCompat) findViewById(R.id.log_switch);
        this.t = switchCompat5;
        switchCompat5.setChecked(f.a(this.z, "logSwitch", false));
        this.t.setOnCheckedChangeListener(new b.c.a.a.j(this));
        SwitchCompat switchCompat6 = (SwitchCompat) findViewById(R.id.dialog_switch);
        this.u = switchCompat6;
        switchCompat6.setChecked(f.a(this.z, "dialogSwitch", false));
        this.u.setOnCheckedChangeListener(new k(this));
        SwitchCompat switchCompat7 = (SwitchCompat) findViewById(R.id.exit_switch);
        this.v = switchCompat7;
        switchCompat7.setChecked(f.a(this.z, "exitSwitch", false));
        this.v.setOnCheckedChangeListener(new l(this));
        SwitchCompat switchCompat8 = (SwitchCompat) findViewById(R.id.justTrustMePlush_Switch);
        this.w = switchCompat8;
        switchCompat8.setChecked(f.a(this.z, "justTrustMePlushSwitch", false));
        this.w.setOnCheckedChangeListener(new m(this));
        SwitchCompat switchCompat9 = (SwitchCompat) findViewById(R.id.file_Switch);
        this.y = switchCompat9;
        switchCompat9.setChecked(f.a(this.z, "fileSwitch", false));
        this.y.setOnCheckedChangeListener(new n(this));
        ((Button) findViewById(R.id.addClass)).setOnClickListener(new e(this));
    }
}
