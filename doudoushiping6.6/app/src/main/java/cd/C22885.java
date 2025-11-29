package cd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.support.p019v4.content.PermissionChecker;
import android.util.Log;
import java.util.Calendar;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22885 {
    private static final String TAG = "TwilightManager";

    /* renamed from: ̗̙̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69530 = 6;

    /* renamed from: ̗̙̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69531 = 22;

    /* renamed from: ̙̗̗̗̗̖  reason: not valid java name and contains not printable characters */
    private static C22885 f69532;
    private final Context mContext;

    /* renamed from: ̗̙̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    private final LocationManager f69533;

    /* renamed from: ̙̗̗̗̙̗  reason: not valid java name and contains not printable characters */
    private final C22884 f69534 = new C22884();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙ */
    public static C22885 m68820(@AbstractC22905 Context context) {
        if (f69532 == null) {
            Context applicationContext = context.getApplicationContext();
            f69532 = new C22885(applicationContext, (LocationManager) applicationContext.getSystemService(CryptoBox.decrypt("F77EF77EDCA39B7526C46F8C80B49A44")));
        }
        return f69532;
    }

    @AbstractC22993
    /* renamed from: ̗ */
    static void m68821(C22885 r0) {
        f69532 = r0;
    }

    @AbstractC22993
    C22885(@AbstractC22905 Context context, @AbstractC22905 LocationManager locationManager) {
        this.mContext = context;
        this.f69533 = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̙̗̖̖  reason: not valid java name and contains not printable characters */
    public boolean m73366() {
        C22884 r0 = this.f69534;
        if (m73364()) {
            return r0.f69526;
        }
        Location location = m73365();
        if (location != null) {
            m68822(location);
            return r0.f69526;
        }
        Log.i(CryptoBox.decrypt("CD4BF3489ABAB6F2BEAA5CCD367BACB8"), CryptoBox.decrypt("20E1F00375A66CF392C6E5246AAB755C32FD738DD6A03DC90D61FD80AFBE961DC7539481BF837F32F71B13CAF85F674210B0668F0C59B122082BC7B75A8B6E3AE4C4FE5B74FB3E0335427316A34FAAC61C4440D1C677F813A51C3193E7FB2E5E99F6C264B6F3955332C1FE5D9AAE6C152388C178947826DF0280D07B16A8454536B12DA909C3C3873EE19F4B5E07893C22C5C9793AB5C2F069C593B8023489EA"));
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: ̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    private Location m73365() {
        Location location = null;
        Location location2 = PermissionChecker.checkSelfPermission(this.mContext, CryptoBox.decrypt("F955D6CD6E76262A08A6B83CA55F934958368C59F7FEDE43653C1F38F7C289E807A2DA6AFFBAC330DABD258E1D5CB9D7")) == 0 ? m68823(CryptoBox.decrypt("35C30DA97BE954F3")) : null;
        if (PermissionChecker.checkSelfPermission(this.mContext, CryptoBox.decrypt("F955D6CD6E76262A08A6B83CA55F934958368C59F7FEDE4310D2A745E2F6E9F23CE3996FE363B28D")) == 0) {
            location = m68823(CryptoBox.decrypt("7AA7C41135FBFD7D"));
        }
        return (location == null || location2 == null) ? location != null ? location : location2 : location.getTime() > location2.getTime() ? location : location2;
    }

    @AbstractC22931(m73407 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    /* renamed from: ̖̙ */
    private Location m68823(String str) {
        try {
            if (this.f69533.isProviderEnabled(str)) {
                return this.f69533.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d(CryptoBox.decrypt("CD4BF3489ABAB6F2BEAA5CCD367BACB8"), CryptoBox.decrypt("D458B7B6F779CA2F86CF68E651F1C120A9C49501595173CFF2A11433EF6079D65BA47C6CC82B4274"), e);
            return null;
        }
    }

    /* renamed from: ̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private boolean m73364() {
        return this.f69534.f69527 > System.currentTimeMillis();
    }

    /* renamed from: ̗ */
    private void m68822(@AbstractC22905 Location location) {
        long j;
        C22884 r1 = this.f69534;
        long currentTimeMillis = System.currentTimeMillis();
        C22879 r11 = C22879.m73343();
        r11.m68840(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = r11.f69488;
        r11.m68840(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = r11.state == 1;
        long j3 = r11.f69487;
        long j4 = r11.f69488;
        boolean z2 = z;
        r11.m68840(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = r11.f69487;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        r1.f69526 = z2;
        r1.f69529 = j2;
        r1.f69525 = j3;
        r1.f69524 = j4;
        r1.f69528 = j5;
        r1.f69527 = j;
    }
}
