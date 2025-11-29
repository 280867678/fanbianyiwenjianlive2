package com.eg.android.AlipayGphone.a17a0c4424e01;

import android.os.Bundle;
import android.util.Log;
import com.navigationhybrid.ReactAppCompatActivity;
import com.rn.tools.AppToolUtil;

public class SplashActivity extends ReactAppCompatActivity {
    /* access modifiers changed from: protected */
    @Override // com.navigationhybrid.ReactAppCompatActivity, android.support.v4.app.SupportActivity, me.listenzz.navigation.AwesomeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.e("Pony", "isWifiProxy>>" + AppToolUtil.isWifiProxy(this));
    }

    private void startMainActivity() {
        finish();
    }
}
