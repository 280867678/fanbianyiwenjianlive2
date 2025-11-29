package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.tbs.video.interfaces.AbstractC4913a;

/* loaded from: classes2.dex */
public class VideoActivity extends Activity {
    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C4840p.m7851a(this).m7853a(i, i2, intent);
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
            C4840p.m7851a(super.getApplicationContext()).m7850a((String) null, bundleExtra, (AbstractC4913a) null);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C4840p.m7851a(this).m7852a(this, 4);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C4840p.m7851a(this).m7852a(this, 3);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C4840p.m7851a(this).m7852a(this, 2);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        C4840p.m7851a(this).m7852a(this, 1);
    }
}
