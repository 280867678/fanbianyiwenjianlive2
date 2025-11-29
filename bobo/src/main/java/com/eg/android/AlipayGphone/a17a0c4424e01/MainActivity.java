package com.eg.android.AlipayGphone.a17a0c4424e01;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.navigationhybrid.ReactAppCompatActivity;

public class MainActivity extends ReactAppCompatActivity {
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Intent intent = new Intent("onConfigurationChanged");
        intent.putExtra("newConfig", configuration);
        sendBroadcast(intent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.SupportActivity, me.listenzz.navigation.AwesomeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeActivity
    public boolean handleBackPressed() {
        moveTaskToBack(false);
        return true;
    }
}
