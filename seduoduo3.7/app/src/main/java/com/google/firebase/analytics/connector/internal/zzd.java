package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.measurement.internal.zzgy;
import com.google.android.gms.measurement.internal.zzha;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class zzd {

    /* renamed from: a */
    public static final Set<String> f26747a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* renamed from: b */
    public static final List<String> f26748b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c */
    public static final List<String> f26749c = Arrays.asList("auto", ServiceManagerNative.APP, "am");

    /* renamed from: d */
    public static final List<String> f26750d = Arrays.asList("_r", "_dbg");

    /* renamed from: e */
    public static final List<String> f26751e = Arrays.asList((String[]) ArrayUtils.m24765a(zzha.f21614a, zzha.f21615b));

    /* renamed from: f */
    public static final List<String> f26752f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: a */
    public static boolean m16652a(@NonNull String str) {
        return !f26749c.contains(str);
    }

    /* renamed from: b */
    public static boolean m16649b(@NonNull String str) {
        return !f26747a.contains(str);
    }

    /* renamed from: c */
    public static String m16647c(String str) {
        String a = zzgy.m22332a(str);
        return a != null ? a : str;
    }

    /* renamed from: a */
    public static boolean m16651a(@NonNull String str, @Nullable Bundle bundle) {
        if (f26748b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        for (String str2 : f26750d) {
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static void m16648b(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    /* renamed from: a */
    public static boolean m16650a(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m16652a(str) || bundle == null) {
            return false;
        }
        for (String str3 : f26750d) {
            if (bundle.containsKey(str3)) {
                return false;
            }
        }
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != 101200) {
            if (hashCode != 101230) {
                if (hashCode == 3142703 && str.equals("fiam")) {
                    c = 2;
                }
            } else if (str.equals("fdl")) {
                c = 1;
            }
        } else if (str.equals("fcm")) {
            c = 0;
        }
        if (c == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        } else if (c == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        } else if (c != 2) {
            return false;
        } else {
            bundle.putString("_cis", "fiam_integration");
            return true;
        }
    }
}
