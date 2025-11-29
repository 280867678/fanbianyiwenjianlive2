package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.tbs.video.interfaces.AbstractC3826a;

/* loaded from: classes2.dex */
public class VideoActivity extends Activity {
    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C3753r.m11574a(this).m11576a(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        super.requestWindowFeature(1);
        super.getWindow().setFormat(-3);
        Intent intent = super.getIntent();
        Bundle bundleExtra = intent != null ? intent.getBundleExtra("extraData") : null;
        if (bundleExtra != null) {
            bundleExtra.putInt("callMode", 1);
            C3753r.m11574a(super.getApplicationContext()).m11573a((String) null, bundleExtra, (AbstractC3826a) null);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C3753r.m11574a(this).m11575a(this, 4);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C3753r.m11574a(this).m11575a(this, 3);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C3753r.m11574a(this).m11575a(this, 2);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        C3753r.m11574a(this).m11575a(this, 1);
    }
}
