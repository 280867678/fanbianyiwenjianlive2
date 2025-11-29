package com.pm.liquidlink.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.pm.liquidlink.LiquidLink;
import com.pm.liquidlink.listener.AppWakeUpAdapter;
import com.pm.liquidlink.model.AppData;

public abstract class LiquidLinkAppCompatActivity extends AppCompatActivity {
    Intent liquidlinkIntent;
    AppWakeUpAdapter liquidlinkWakeUpAdapter;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.liquidlinkWakeUpAdapter = new AppWakeUpAdapter() {
            public void onWakeUp(AppData appData) {
                LiquidLinkAppCompatActivity.this.wakeup(appData);
            }
        };
        this.liquidlinkIntent = getIntent();
    }

    protected void onDestroy() {
        super.onDestroy();
        this.liquidlinkIntent = null;
        this.liquidlinkWakeUpAdapter = null;
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.liquidlinkIntent = intent;
    }

    protected void onStart() {
        super.onStart();
        LiquidLink.getWakeUpYYB(this.liquidlinkIntent, this.liquidlinkWakeUpAdapter);
    }

    protected void onStop() {
        super.onStop();
        getIntent().removeExtra("liquidlink_intent");
    }

    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.putExtra("liquidlink_intent", true);
        super.startActivityForResult(intent, i, bundle);
    }

    protected abstract void wakeup(AppData appData);
}
