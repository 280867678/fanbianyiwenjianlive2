package cd;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.AppCompatDelegateImplV9;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.Window;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(14)
/* renamed from: cd.̗̙̖̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22915 extends AppCompatDelegateImplV9 {

    /* renamed from: ̙̗̖̗̖̗  reason: not valid java name and contains not printable characters */
    private static final String f69579 = "appcompat:local_night_mode";

    /* renamed from: ̖̗̖̗̙̗  reason: not valid java name and contains not printable characters */
    private C22921 f69581;

    /* renamed from: ̙̗̖̗̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69582;

    /* renamed from: ̖̗̖̗̖̙  reason: not valid java name and contains not printable characters */
    private int f69580 = -100;

    /* renamed from: ̙̗̙̖̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69583 = true;

    /* renamed from: ̖ */
    public View m68790(View view, String str, Context context, AttributeSet attributeSet) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22915(Context context, Window window, AbstractC22982 r3) {
        super(context, window, r3);
    }

    public void onCreate(Bundle bundle) {
        C22915.super.onCreate(bundle);
        if (bundle != null && this.f69580 == -100) {
            this.f69580 = bundle.getInt(CryptoBox.decrypt("E351250BE29B5C37A191596D0CD56827F1D32CFC880A82D466EBBA2A47E5604E"), -100);
        }
    }

    /* renamed from: ̖̖̙̙  reason: not valid java name and contains not printable characters */
    public boolean m73396(int i) {
        return C22915.super.̖̖̙̙(i) || this.̙̙̗̖̗̖.hasFeature(i);
    }

    /* renamed from: ̗ */
    Window.Callback mo68787(Window.Callback callback) {
        return new C22914(this, callback);
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public void m73401(boolean z) {
        this.f69583 = z;
    }

    /* renamed from: ̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    public boolean m73398() {
        return this.f69583;
    }

    /* renamed from: ̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    public boolean m73400() {
        int nightMode = getNightMode();
        int i = mo73397(nightMode);
        boolean z = i != -1 ? m73394(i) : false;
        if (nightMode == 0) {
            m73392();
            this.f69581.setup();
        }
        this.f69582 = true;
        return z;
    }

    public void onStart() {
        C22915.super.onStart();
        m73400();
    }

    public void onStop() {
        C22915.super.onStop();
        C22921 r0 = this.f69581;
        if (r0 != null) {
            r0.cleanup();
        }
    }

    /* renamed from: ̖̖̖̙  reason: not valid java name and contains not printable characters */
    public void m73395(int i) {
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
                if (this.f69580 != i) {
                    this.f69580 = i;
                    if (this.f69582) {
                        m73400();
                        return;
                    }
                    return;
                }
                return;
            default:
                Log.i(CryptoBox.decrypt("8B3DC8AF4D499A70E80F0F06699ED885BE9BA87D16C1DE90"), CryptoBox.decrypt("5F2E61072A676430926510DEB82816BF660029AC4740EC37A0522B359AA60F7B7A5C44732E8F4149918C8429D6A96552"));
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̙̖̙  reason: not valid java name and contains not printable characters */
    public int mo73397(int i) {
        if (i == -100) {
            return -1;
        }
        if (i != 0) {
            return i;
        }
        m73392();
        return this.f69581.m73403();
    }

    private int getNightMode() {
        int i = this.f69580;
        return i != -100 ? i : ̙̖̙̙̖();
    }

    public void onSaveInstanceState(Bundle bundle) {
        C22915.super.onSaveInstanceState(bundle);
        int i = this.f69580;
        if (i != -100) {
            bundle.putInt(CryptoBox.decrypt("E351250BE29B5C37A191596D0CD56827F1D32CFC880A82D466EBBA2A47E5604E"), i);
        }
    }

    public void onDestroy() {
        C22915.super.onDestroy();
        C22921 r0 = this.f69581;
        if (r0 != null) {
            r0.cleanup();
        }
    }

    /* renamed from: ̙̙̙̙  reason: not valid java name and contains not printable characters */
    private boolean m73394(int i) {
        Resources resources = this.mContext.getResources();
        Configuration configuration = resources.getConfiguration();
        int i2 = configuration.uiMode & 48;
        int i3 = i == 2 ? 32 : 16;
        if (i2 == i3) {
            return false;
        }
        if (m73393()) {
            ((Activity) this.mContext).recreate();
            return true;
        }
        Configuration configuration2 = new Configuration(configuration);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        resources.updateConfiguration(configuration2, displayMetrics);
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        C22871.m68879(resources);
        return true;
    }

    /* renamed from: ̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private void m73392() {
        if (this.f69581 == null) {
            this.f69581 = new C22921(this, C22885.m68820(this.mContext));
        }
    }

    @AbstractC22993
    /* renamed from: ̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    final C22921 m73399() {
        m73392();
        return this.f69581;
    }

    /* renamed from: ̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean m73393() {
        if (!this.f69582 || !(this.mContext instanceof Activity)) {
            return false;
        }
        try {
            return (this.mContext.getPackageManager().getActivityInfo(new ComponentName(this.mContext, this.mContext.getClass()), 0).configChanges & 512) == 0;
        } catch (PackageManager.NameNotFoundException e) {
            Log.d(CryptoBox.decrypt("8B3DC8AF4D499A70E80F0F06699ED885BE9BA87D16C1DE90"), CryptoBox.decrypt("09C834454C4204D57A4DEF4BC71267803FC35ED6B59F0C141912EFF48B70D23E9BD7E80AA1F80B9F"), e);
            return true;
        }
    }
}
