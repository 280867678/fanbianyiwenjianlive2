package com.p054pm.liquidlink.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.p054pm.liquidlink.LiquidLink;
import com.p054pm.liquidlink.listener.AppWakeUpAdapter;
import com.p054pm.liquidlink.model.AppData;

/* renamed from: com.pm.liquidlink.activity.LiquidLinkAppCompatActivity */
/* loaded from: classes8.dex */
public abstract class LiquidLinkAppCompatActivity extends AppCompatActivity {
    Intent liquidlinkIntent;
    AppWakeUpAdapter liquidlinkWakeUpAdapter;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.liquidlinkWakeUpAdapter = new AppWakeUpAdapter() { // from class: com.pm.liquidlink.activity.LiquidLinkAppCompatActivity.1
            @Override // com.p054pm.liquidlink.listener.AppWakeUpAdapter
            public void onWakeUp(AppData appData) {
                LiquidLinkAppCompatActivity.this.wakeup(appData);
            }
        };
        this.liquidlinkIntent = getIntent();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.liquidlinkIntent = null;
        this.liquidlinkWakeUpAdapter = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.liquidlinkIntent = intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        LiquidLink.getWakeUpYYB(this.liquidlinkIntent, this.liquidlinkWakeUpAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        getIntent().removeExtra("liquidlink_intent");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.putExtra("liquidlink_intent", true);
        super.startActivityForResult(intent, i, bundle);
    }

    protected abstract void wakeup(AppData appData);
}
