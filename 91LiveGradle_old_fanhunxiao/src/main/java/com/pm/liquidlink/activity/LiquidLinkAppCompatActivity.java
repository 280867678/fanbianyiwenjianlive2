package com.pm.liquidlink.activity;

import android.content.Intent;
import android.os.Bundle;
import android.support.p005v7.app.AppCompatActivity;
import com.pm.liquidlink.LiquidLink;
import com.pm.liquidlink.listener.AppWakeUpAdapter;
import com.pm.liquidlink.model.AppData;

/* renamed from: com.pm.liquidlink.activity.LiquidLinkAppCompatActivity */
public abstract class LiquidLinkAppCompatActivity extends AppCompatActivity {
    Intent liquidlinkIntent;
    AppWakeUpAdapter liquidlinkWakeUpAdapter;

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.ComponentActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.liquidlinkWakeUpAdapter = new AppWakeUpAdapter() {
            /* class com.p086pm.liquidlink.activity.LiquidLinkAppCompatActivity.C27091 */

            @Override // com.p086pm.liquidlink.listener.AppWakeUpAdapter
            public void onWakeUp(AppData appData) {
                LiquidLinkAppCompatActivity.this.wakeup(appData);
            }
        };
        this.liquidlinkIntent = getIntent();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        this.liquidlinkIntent = null;
        this.liquidlinkWakeUpAdapter = null;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.liquidlinkIntent = intent;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onStart() {
        super.onStart();
        LiquidLink.getWakeUpYYB(this.liquidlinkIntent, this.liquidlinkWakeUpAdapter);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onStop() {
        super.onStop();
        getIntent().removeExtra("liquidlink_intent");
    }

    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.putExtra("liquidlink_intent", true);
        super.startActivityForResult(intent, i, bundle);
    }

    /* access modifiers changed from: protected */
    public abstract void wakeup(AppData appData);
}
