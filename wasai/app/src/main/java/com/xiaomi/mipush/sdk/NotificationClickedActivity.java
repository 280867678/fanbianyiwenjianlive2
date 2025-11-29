package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* loaded from: classes2.dex */
public final class NotificationClickedActivity extends Activity {

    /* renamed from: a */
    private Handler f23804a;

    /* renamed from: b */
    private BroadcastReceiver f23805b;

    /* renamed from: a */
    private void m3065a(Intent intent) {
        if (intent != null) {
            try {
                Intent intent2 = (Intent) intent.getParcelableExtra("mipush_serviceIntent");
                if (intent2 != null) {
                    intent2.putExtra("is_clicked_activity_call", true);
                    AbstractC6188c.m3168b("clicked activity start service.");
                    startService(intent2);
                }
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = 1;
        attributes.width = 1;
        attributes.gravity = 8388659;
        window.setAttributes(attributes);
        this.f23804a = new Handler();
        this.f23804a.postDelayed(new RunnableC6287u(this), 3000L);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_clicked_activity_finish");
        this.f23805b = new C6288v(this);
        try {
            registerReceiver(this.f23805b, intentFilter, C6235aq.m2932a(this), null);
        } catch (Exception unused) {
        }
        m3065a(getIntent());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f23804a.removeCallbacksAndMessages(null);
        try {
            unregisterReceiver(this.f23805b);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m3065a(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
