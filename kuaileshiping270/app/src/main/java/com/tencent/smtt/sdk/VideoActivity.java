package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.tbs.video.interfaces.AbstractC2732a;

/* loaded from: classes4.dex */
public class VideoActivity extends Activity {
    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C2637s.m464a(this).m466a(i, i2, intent);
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
            C2637s.m464a(super.getApplicationContext()).m463a((String) null, bundleExtra, (AbstractC2732a) null);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C2637s.m464a(this).m465a(this, 4);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C2637s.m464a(this).m465a(this, 3);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C2637s.m464a(this).m465a(this, 2);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        C2637s.m464a(this).m465a(this, 1);
    }
}
