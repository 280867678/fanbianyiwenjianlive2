package com.pgl.sys.ces;

import android.content.Context;
import com.ali.auth.third.login.LoginConstants;
import com.pgl.sys.ces.a.a;
import com.stub.StubApp;
import java.security.MessageDigest;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class c {
    public static String a() {
        try {
            Context origApplicationContext = b.a().f5542b != null ? b.a().f5542b : StubApp.getOrigApplicationContext(a.a().getApplicationContext());
            return d.i.a.b.a.a(MessageDigest.getInstance("SHA1").digest(origApplicationContext.getPackageManager().getPackageInfo(origApplicationContext.getPackageName(), 64).signatures[0].toByteArray())).toUpperCase();
        } catch (Throwable unused) {
            return "0000000000000000000000000000000000000000";
        }
    }

    public static String a(String str) {
        int timeInMillis = (int) (Calendar.getInstance().getTimeInMillis() / 1000);
        b.a();
        String b2 = b.b();
        String c2 = b.c();
        try {
            return d.i.a.b.a.a((byte[]) a.meta(601, null, (str + LoginConstants.UNDER_LINE + b2 + LoginConstants.UNDER_LINE + c2 + LoginConstants.UNDER_LINE + timeInMillis).getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }
}
