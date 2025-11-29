package com.tencent.qmsp.sdk.g.f;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.transition.Transition;
import com.tencent.qmsp.sdk.base.c;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f6683a = Uri.parse("content://cn.nubia.identity/identity");

    public static String a(Context context, String str) {
        Exception e2;
        Bundle bundle;
        String string;
        StringBuilder sb;
        String str2 = null;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f6683a);
                bundle = acquireUnstableContentProviderClient.call("getAAID", str, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(f6683a, "getAAID", str, (Bundle) null);
            }
        } catch (Exception e3) {
            e2 = e3;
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
            c.c(sb.toString());
            return string;
        } catch (Exception e4) {
            e2 = e4;
            str2 = string;
            e2.printStackTrace();
            return str2;
        }
    }

    public static boolean a(Context context) {
        Bundle bundle;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f6683a);
                bundle = acquireUnstableContentProviderClient.call("isSupport", null, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(f6683a, "isSupport", (String) null, (Bundle) null);
            }
            if (bundle.getInt("code", -1) == 0) {
                c.c("NubiaLog succeed");
                return bundle.getBoolean("issupport", true);
            }
            String string = bundle.getString("message");
            StringBuilder sb = new StringBuilder();
            sb.append("NubiaLog failed:");
            sb.append(string);
            c.c(sb.toString());
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static String b(Context context) {
        Exception e2;
        Bundle bundle;
        String string;
        StringBuilder sb;
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f6683a);
                bundle = acquireUnstableContentProviderClient.call("getOAID", null, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(f6683a, "getOAID", (String) null, (Bundle) null);
            }
        } catch (Exception e3) {
            e2 = e3;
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
            c.c(sb.toString());
            return string;
        } catch (Exception e4) {
            e2 = e4;
            str = string;
            e2.printStackTrace();
            return str;
        }
    }
}
