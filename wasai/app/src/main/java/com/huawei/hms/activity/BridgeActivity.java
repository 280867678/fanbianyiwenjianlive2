package com.huawei.hms.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import com.huawei.hms.p330h.SafeIntent;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.p331i.UIUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.reflect.InvocationTargetException;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes.dex */
public class BridgeActivity extends Activity {

    /* renamed from: b */
    private static final int f15392b = m9288a("ro.build.hw_emui_api_level", 0);

    /* renamed from: a */
    private IBridgeActivityDelegate f15393a;

    /* renamed from: a */
    private static void m9289a(Window window, boolean z) {
        try {
            window.getClass().getMethod("setHwFloating", Boolean.TYPE).invoke(window, Boolean.valueOf(z));
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            HMSLog.m7975d("BridgeActivity", "In setHwFloating, Failed to call Window.setHwFloating()." + e.getMessage());
        }
    }

    /* renamed from: a */
    public static Intent m9290a(Activity activity, String str) {
        Intent intent = new Intent(activity, BridgeActivity.class);
        intent.putExtra("intent.extra.DELEGATE_CLASS_OBJECT", str);
        intent.putExtra("intent.extra.isfullscreen", UIUtil.m8232a(activity));
        return intent;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            m9291a();
            if (ResourceLoaderUtil.m8242a() == null) {
                ResourceLoaderUtil.m8241a(getApplicationContext());
            }
            if (!m9287b()) {
                setResult(1, null);
                finish();
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        IBridgeActivityDelegate aVar = this.f15393a;
        if (aVar != null) {
            aVar.mo7838a();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        IBridgeActivityDelegate aVar = this.f15393a;
        if (aVar != null) {
            aVar.mo7849b();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (intent != null) {
            intent = new SafeIntent(intent);
        }
        super.onActivityResult(i, i2, intent);
        IBridgeActivityDelegate aVar = this.f15393a;
        if (aVar != null && !aVar.mo7836a(i, i2, intent) && !isFinishing()) {
            setResult(i2, intent);
            finish();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        IBridgeActivityDelegate aVar = this.f15393a;
        if (aVar != null) {
            aVar.mo7835a(i, keyEvent);
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        HMSLog.m7977b("BridgeActivity", "Enter finish.");
        super.finish();
    }

    /* renamed from: a */
    private void m9291a() {
        requestWindowFeature(1);
        if (f15392b >= 9) {
            Window window = getWindow();
            window.addFlags(NTLMConstants.FLAG_UNIDENTIFIED_9);
            m9289a(window, true);
        }
    }

    /* renamed from: b */
    private boolean m9287b() {
        Intent intent = getIntent();
        if (intent == null) {
            HMSLog.m7975d("BridgeActivity", "In initialize, Must not pass in a null intent.");
            return false;
        }
        if (intent.getBooleanExtra("intent.extra.isfullscreen", false)) {
            getWindow().setFlags(1024, 1024);
        }
        String stringExtra = intent.getStringExtra("intent.extra.DELEGATE_CLASS_OBJECT");
        if (stringExtra == null) {
            HMSLog.m7975d("BridgeActivity", "In initialize, Must not pass in a null or non class object.");
            return false;
        }
        try {
            this.f15393a = (IBridgeActivityDelegate) Class.forName(stringExtra).asSubclass(IBridgeActivityDelegate.class).newInstance();
            try {
                this.f15393a.mo7833a(this);
                return true;
            } catch (RuntimeException e) {
                HMSLog.m7975d("BridgeActivity", "Run time Exception." + e.getMessage());
                return false;
            }
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            HMSLog.m7975d("BridgeActivity", "In initialize, Failed to create 'IUpdateWizard' instance." + e2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private static int m9288a(String str, int i) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return ((Integer) cls.getDeclaredMethod("getInt", String.class, Integer.TYPE).invoke(cls, str, Integer.valueOf(i))).intValue();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            HMSLog.m7975d("BridgeActivity", "An exception occurred while reading: EMUI_SDK_INT");
            return i;
        }
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        Intent intent = super.getIntent();
        return intent != null ? new SafeIntent(intent) : intent;
    }
}
