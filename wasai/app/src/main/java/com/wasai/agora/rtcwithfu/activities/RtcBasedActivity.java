package com.wasai.agora.rtcwithfu.activities;

import android.os.Bundle;
import android.support.p036v7.app.AppCompatActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.openlive.p441a.EventHandler;

/* loaded from: classes2.dex */
public abstract class RtcBasedActivity extends AppCompatActivity implements EventHandler {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().addFlags(128);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m5034a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m5033b(this);
    }

    /* renamed from: a */
    protected AppManager m5035a() {
        return (AppManager) getApplication();
    }

    /* renamed from: a */
    private void m5034a(EventHandler cVar) {
        m5035a().m4503a(cVar);
    }

    /* renamed from: b */
    private void m5033b(EventHandler cVar) {
        m5035a().m4497b(cVar);
    }
}
