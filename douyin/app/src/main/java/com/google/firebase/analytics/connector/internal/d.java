package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.b;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.b6;
import com.google.android.gms.measurement.internal.d6;
import com.google.android.gms.measurement.internal.k7;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.a.a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.s0;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f7012a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", FirebaseAnalytics.a.f, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f7013b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd", FirebaseAnalytics.a.f6988d);

    /* renamed from: c  reason: collision with root package name */
    private static final List<String> f7014c = Arrays.asList(s0.f10237c, "app", "am");

    /* renamed from: d  reason: collision with root package name */
    private static final List<String> f7015d = Arrays.asList("_r", "_dbg");
    private static final List<String> e = Arrays.asList((String[]) b.a((Object[][]) new String[][]{d6.f6458a, d6.f6459b}));
    private static final List<String> f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    public static boolean a(@NonNull String str) {
        return !f7014c.contains(str);
    }

    public static boolean b(@NonNull String str) {
        return !f7012a.contains(str);
    }

    public static boolean c(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int codePointAt = str.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            return false;
        }
        int length = str.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public static boolean d(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int codePointAt = str.codePointAt(0);
        if (!Character.isLetter(codePointAt) && codePointAt != 95) {
            return false;
        }
        int length = str.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public static String e(String str) {
        String a2 = b6.a(str);
        return a2 != null ? a2 : str;
    }

    public static String f(String str) {
        String b2 = b6.b(str);
        return b2 != null ? b2 : str;
    }

    public static boolean a(@NonNull String str, @Nullable Bundle bundle) {
        if (f7013b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        for (String str2 : f7015d) {
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    public static AppMeasurement.ConditionalUserProperty b(a.c cVar) {
        AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
        conditionalUserProperty.mOrigin = cVar.f6995a;
        conditionalUserProperty.mActive = cVar.n;
        conditionalUserProperty.mCreationTimestamp = cVar.m;
        conditionalUserProperty.mExpiredEventName = cVar.k;
        Bundle bundle = cVar.l;
        if (bundle != null) {
            conditionalUserProperty.mExpiredEventParams = new Bundle(bundle);
        }
        conditionalUserProperty.mName = cVar.f6996b;
        conditionalUserProperty.mTimedOutEventName = cVar.f;
        Bundle bundle2 = cVar.g;
        if (bundle2 != null) {
            conditionalUserProperty.mTimedOutEventParams = new Bundle(bundle2);
        }
        conditionalUserProperty.mTimeToLive = cVar.j;
        conditionalUserProperty.mTriggeredEventName = cVar.h;
        Bundle bundle3 = cVar.i;
        if (bundle3 != null) {
            conditionalUserProperty.mTriggeredEventParams = new Bundle(bundle3);
        }
        conditionalUserProperty.mTriggeredTimestamp = cVar.o;
        conditionalUserProperty.mTriggerEventName = cVar.f6998d;
        conditionalUserProperty.mTriggerTimeout = cVar.e;
        Object obj = cVar.f6997c;
        if (obj != null) {
            conditionalUserProperty.mValue = k7.a(obj);
        }
        return conditionalUserProperty;
    }

    public static boolean a(@NonNull String str, @NonNull String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if (AppMeasurement.e.f6405c.equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (e.contains(str2)) {
            return false;
        }
        for (String str3 : f) {
            if (str2.matches(str3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(a.c cVar) {
        String str;
        if (cVar == null || (str = cVar.f6995a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = cVar.f6997c;
        if ((obj != null && k7.a(obj) == null) || !a(str) || !a(str, cVar.f6996b)) {
            return false;
        }
        String str2 = cVar.k;
        if (str2 != null && (!a(str2, cVar.l) || !a(str, cVar.k, cVar.l))) {
            return false;
        }
        String str3 = cVar.h;
        if (str3 != null && (!a(str3, cVar.i) || !a(str, cVar.h, cVar.i))) {
            return false;
        }
        String str4 = cVar.f;
        if (str4 != null) {
            return a(str4, cVar.g) && a(str, cVar.f, cVar.g);
        }
        return true;
    }

    public static boolean a(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!a(str) || bundle == null) {
            return false;
        }
        for (String str3 : f7015d) {
            if (bundle.containsKey(str3)) {
                return false;
            }
        }
        char c2 = 65535;
        int hashCode = str.hashCode();
        if (hashCode != 101200) {
            if (hashCode != 101230) {
                if (hashCode == 3142703 && str.equals("fiam")) {
                    c2 = 2;
                }
            } else if (str.equals("fdl")) {
                c2 = 1;
            }
        } else if (str.equals("fcm")) {
            c2 = 0;
        }
        if (c2 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        } else if (c2 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        } else if (c2 != 2) {
            return false;
        } else {
            bundle.putString("_cis", "fiam_integration");
            return true;
        }
    }

    public static a.c a(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        a.c cVar = new a.c();
        cVar.f6995a = conditionalUserProperty.mOrigin;
        cVar.n = conditionalUserProperty.mActive;
        cVar.m = conditionalUserProperty.mCreationTimestamp;
        cVar.k = conditionalUserProperty.mExpiredEventName;
        Bundle bundle = conditionalUserProperty.mExpiredEventParams;
        if (bundle != null) {
            cVar.l = new Bundle(bundle);
        }
        cVar.f6996b = conditionalUserProperty.mName;
        cVar.f = conditionalUserProperty.mTimedOutEventName;
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            cVar.g = new Bundle(bundle2);
        }
        cVar.j = conditionalUserProperty.mTimeToLive;
        cVar.h = conditionalUserProperty.mTriggeredEventName;
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            cVar.i = new Bundle(bundle3);
        }
        cVar.o = conditionalUserProperty.mTriggeredTimestamp;
        cVar.f6998d = conditionalUserProperty.mTriggerEventName;
        cVar.e = conditionalUserProperty.mTriggerTimeout;
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            cVar.f6997c = k7.a(obj);
        }
        return cVar;
    }
}
