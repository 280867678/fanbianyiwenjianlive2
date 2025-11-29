package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.tbs.video.interfaces.AbstractC8664a;

/* loaded from: classes9.dex */
public class VideoActivity extends Activity {
    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C8591r.m634a(this).m636a(i, i2, intent);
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
            C8591r.m634a(super.getApplicationContext()).m633a((String) null, bundleExtra, (AbstractC8664a) null);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C8591r.m634a(this).m635a(this, 4);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C8591r.m634a(this).m635a(this, 3);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        C8591r.m634a(this).m635a(this, 2);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C8591r.m634a(this).m635a(this, 1);
    }
}
