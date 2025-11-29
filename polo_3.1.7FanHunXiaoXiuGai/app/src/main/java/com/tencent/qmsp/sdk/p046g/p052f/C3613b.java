package com.tencent.qmsp.sdk.p046g.p052f;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.transition.Transition;
import com.tencent.qmsp.sdk.base.C3503c;

/* renamed from: com.tencent.qmsp.sdk.g.f.b */
/* loaded from: classes2.dex */
public class C3613b {

    /* renamed from: a */
    public static final Uri f10700a = Uri.parse("content://cn.nubia.identity/identity");

    /* renamed from: a */
    public static String m12034a(Context context, String str) {
        Exception e;
        Bundle bundle;
        String string;
        StringBuilder sb;
        String str2 = null;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f10700a);
                bundle = acquireUnstableContentProviderClient.call("getAAID", str, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(f10700a, "getAAID", str, (Bundle) null);
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (bundle.getInt("code", -1) == 0) {
                string = bundle.getString(Transition.MATCH_ID_STR);
                sb = new StringBuilder();
                sb.append("NubiaLog succeed:");
            } else {
                string = bundle.getString("message");
                sb = new StringBuilder();
                sb.append("NubiaLog failed:");
            }
            sb.append(string);
            C3503c.m12334c(sb.toString());
            return string;
        } catch (Exception e3) {
            e = e3;
            str2 = string;
            e.printStackTrace();
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m12035a(Context context) {
        Bundle bundle;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f10700a);
                bundle = acquireUnstableContentProviderClient.call("isSupport", null, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(f10700a, "isSupport", (String) null, (Bundle) null);
            }
            if (bundle.getInt("code", -1) == 0) {
                C3503c.m12334c("NubiaLog succeed");
                return bundle.getBoolean("issupport", true);
            }
            String string = bundle.getString("message");
            StringBuilder sb = new StringBuilder();
            sb.append("NubiaLog failed:");
            sb.append(string);
            C3503c.m12334c(sb.toString());
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static String m12033b(Context context) {
        Exception e;
        Bundle bundle;
        String string;
        StringBuilder sb;
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f10700a);
                bundle = acquireUnstableContentProviderClient.call("getOAID", null, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(f10700a, "getOAID", (String) null, (Bundle) null);
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (bundle.getInt("code", -1) == 0) {
                string = bundle.getString(Transition.MATCH_ID_STR);
                sb = new StringBuilder();
                sb.append("NubiaLog succeed:");
            } else {
                string = bundle.getString("message");
                sb = new StringBuilder();
                sb.append("NubiaLog failed:");
            }
            sb.append(string);
            C3503c.m12334c(sb.toString());
            return string;
        } catch (Exception e3) {
            e = e3;
            str = string;
            e.printStackTrace();
            return str;
        }
    }
}
