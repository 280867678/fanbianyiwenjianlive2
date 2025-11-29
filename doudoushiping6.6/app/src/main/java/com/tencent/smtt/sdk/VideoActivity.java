package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.tbs.video.interfaces.AbstractC13302a;

/* loaded from: classes5.dex */
public class VideoActivity extends Activity {
    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C13229r.m26835a(this).m26837a(i, i2, intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        super.requestWindowFeature(1);
        super.getWindow().setFormat(-3);
        Intent intent = super.getIntent();
        Bundle bundleExtra = intent != null ? intent.getBundleExtra("extraData") : null;
        if (bundleExtra != null) {
            bundleExtra.putInt("callMode", 1);
            C13229r.m26835a(super.getApplicationContext()).m26834a((String) null, bundleExtra, (AbstractC13302a) null);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C13229r.m26835a(this).m26836a(this, 4);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C13229r.m26835a(this).m26836a(this, 3);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        C13229r.m26835a(this).m26836a(this, 2);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C13229r.m26835a(this).m26836a(this, 1);
    }
}
