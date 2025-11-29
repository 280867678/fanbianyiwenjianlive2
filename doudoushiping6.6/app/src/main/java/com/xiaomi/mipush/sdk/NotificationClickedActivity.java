package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* loaded from: classes5.dex */
public final class NotificationClickedActivity extends Activity {

    /* renamed from: a */
    private Handler f52469a;

    /* renamed from: b */
    private BroadcastReceiver f52470b;

    /* renamed from: a */
    private void m21907a(Intent intent) {
        if (intent != null) {
            try {
                Intent intent2 = (Intent) intent.getParcelableExtra("mipush_serviceIntent");
                if (intent2 != null) {
                    intent2.putExtra("is_clicked_activity_call", true);
                    AbstractC16662c.m22018b("clicked activity start service.");
                    startService(intent2);
                }
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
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
        this.f52469a = new Handler();
        this.f52469a.postDelayed(new RunnableC16773z(this), 3000L);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_clicked_activity_finish");
        this.f52470b = new C16691aa(this);
        try {
            registerReceiver(this.f52470b, intentFilter, C16715aw.m21745a(this), null);
        } catch (Exception unused) {
        }
        m21907a(getIntent());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f52469a.removeCallbacksAndMessages(null);
        try {
            unregisterReceiver(this.f52470b);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m21907a(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
