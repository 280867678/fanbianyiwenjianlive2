package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.C2952b;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.C3685hk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.connector.AbstractC4016a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.Debug;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.d */
/* loaded from: classes.dex */
public final class C4028d {

    /* renamed from: a */
    private static final Set<String> f22969a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", FirebaseAnalytics.C4011a.f22866f, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* renamed from: b */
    private static final List<String> f22970b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd", FirebaseAnalytics.C4011a.f22864d);

    /* renamed from: c */
    private static final List<String> f22971c = Arrays.asList(Debug.f31904c, "app", "am");

    /* renamed from: d */
    private static final List<String> f22972d = Arrays.asList("_r", "_dbg");

    /* renamed from: e */
    private static final List<String> f22973e = Arrays.asList((String[]) C2952b.m18476a((Object[][]) new String[][]{AppMeasurement.C3474e.f21043b, AppMeasurement.C3474e.f21044c}));

    /* renamed from: f */
    private static final List<String> f22974f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: a */
    public static boolean m14247a(@NonNull String str) {
        return !f22971c.contains(str);
    }

    /* renamed from: a */
    public static boolean m14246a(@NonNull String str, @Nullable Bundle bundle) {
        if (f22970b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        for (String str2 : f22972d) {
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m14242b(@NonNull String str) {
        return !f22969a.contains(str);
    }

    /* renamed from: a */
    public static boolean m14245a(@NonNull String str, @NonNull String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if (AppMeasurement.C3474e.f20617a.equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f22973e.contains(str2)) {
            return false;
        }
        for (String str3 : f22974f) {
            if (str2.matches(str3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m14248a(AbstractC4016a.C4019c cVar) {
        String str;
        if (cVar == null || (str = cVar.f22942a) == null || str.isEmpty()) {
            return false;
        }
        if ((cVar.f22944c != null && C3685hk.m16135a(cVar.f22944c) == null) || !m14247a(str) || !m14245a(str, cVar.f22943b)) {
            return false;
        }
        if (cVar.f22952k != null && (!m14246a(cVar.f22952k, cVar.f22953l) || !m14244a(str, cVar.f22952k, cVar.f22953l))) {
            return false;
        }
        if (cVar.f22949h != null && (!m14246a(cVar.f22949h, cVar.f22950i) || !m14244a(str, cVar.f22949h, cVar.f22950i))) {
            return false;
        }
        if (cVar.f22947f != null) {
            return m14246a(cVar.f22947f, cVar.f22948g) && m14244a(str, cVar.f22947f, cVar.f22948g);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m14244a(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.lang.String r5, @androidx.annotation.Nullable android.os.Bundle r6) {
        /*
            java.lang.String r0 = "_cmp"
            boolean r5 = r0.equals(r5)
            r0 = 1
            if (r5 != 0) goto L_0x000a
            return r0
        L_0x000a:
            boolean r5 = m14247a(r4)
            r1 = 0
            if (r5 != 0) goto L_0x0012
            return r1
        L_0x0012:
            if (r6 != 0) goto L_0x0015
            return r1
        L_0x0015:
            java.util.List<java.lang.String> r5 = com.google.firebase.analytics.connector.internal.C4028d.f22972d
            java.util.Iterator r5 = r5.iterator()
        L_0x001b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x002e
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r6.containsKey(r2)
            if (r2 == 0) goto L_0x001b
            return r1
        L_0x002e:
            r5 = -1
            int r2 = r4.hashCode()
            r3 = 101200(0x18b50, float:1.41811E-40)
            if (r2 == r3) goto L_0x0057
            r3 = 101230(0x18b6e, float:1.41853E-40)
            if (r2 == r3) goto L_0x004d
            r3 = 3142703(0x2ff42f, float:4.403865E-39)
            if (r2 == r3) goto L_0x0043
            goto L_0x0061
        L_0x0043:
            java.lang.String r2 = "fiam"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x0061
            r4 = 2
            goto L_0x0062
        L_0x004d:
            java.lang.String r2 = "fdl"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x0061
            r4 = 1
            goto L_0x0062
        L_0x0057:
            java.lang.String r2 = "fcm"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x0061
            r4 = 0
            goto L_0x0062
        L_0x0061:
            r4 = -1
        L_0x0062:
            switch(r4) {
                case 0: goto L_0x0076;
                case 1: goto L_0x006e;
                case 2: goto L_0x0066;
                default: goto L_0x0065;
            }
        L_0x0065:
            return r1
        L_0x0066:
            java.lang.String r4 = "_cis"
            java.lang.String r5 = "fiam_integration"
            r6.putString(r4, r5)
            return r0
        L_0x006e:
            java.lang.String r4 = "_cis"
            java.lang.String r5 = "fdl_integration"
            r6.putString(r4, r5)
            return r0
        L_0x0076:
            java.lang.String r4 = "_cis"
            java.lang.String r5 = "fcm_integration"
            r6.putString(r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.C4028d.m14244a(java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    /* renamed from: b */
    public static AppMeasurement.ConditionalUserProperty m14243b(AbstractC4016a.C4019c cVar) {
        AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
        conditionalUserProperty.mOrigin = cVar.f22942a;
        conditionalUserProperty.mActive = cVar.f22955n;
        conditionalUserProperty.mCreationTimestamp = cVar.f22954m;
        conditionalUserProperty.mExpiredEventName = cVar.f22952k;
        if (cVar.f22953l != null) {
            conditionalUserProperty.mExpiredEventParams = new Bundle(cVar.f22953l);
        }
        conditionalUserProperty.mName = cVar.f22943b;
        conditionalUserProperty.mTimedOutEventName = cVar.f22947f;
        if (cVar.f22948g != null) {
            conditionalUserProperty.mTimedOutEventParams = new Bundle(cVar.f22948g);
        }
        conditionalUserProperty.mTimeToLive = cVar.f22951j;
        conditionalUserProperty.mTriggeredEventName = cVar.f22949h;
        if (cVar.f22950i != null) {
            conditionalUserProperty.mTriggeredEventParams = new Bundle(cVar.f22950i);
        }
        conditionalUserProperty.mTriggeredTimestamp = cVar.f22956o;
        conditionalUserProperty.mTriggerEventName = cVar.f22945d;
        conditionalUserProperty.mTriggerTimeout = cVar.f22946e;
        if (cVar.f22944c != null) {
            conditionalUserProperty.mValue = C3685hk.m16135a(cVar.f22944c);
        }
        return conditionalUserProperty;
    }

    /* renamed from: a */
    public static AbstractC4016a.C4019c m14249a(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        AbstractC4016a.C4019c cVar = new AbstractC4016a.C4019c();
        cVar.f22942a = conditionalUserProperty.mOrigin;
        cVar.f22955n = conditionalUserProperty.mActive;
        cVar.f22954m = conditionalUserProperty.mCreationTimestamp;
        cVar.f22952k = conditionalUserProperty.mExpiredEventName;
        if (conditionalUserProperty.mExpiredEventParams != null) {
            cVar.f22953l = new Bundle(conditionalUserProperty.mExpiredEventParams);
        }
        cVar.f22943b = conditionalUserProperty.mName;
        cVar.f22947f = conditionalUserProperty.mTimedOutEventName;
        if (conditionalUserProperty.mTimedOutEventParams != null) {
            cVar.f22948g = new Bundle(conditionalUserProperty.mTimedOutEventParams);
        }
        cVar.f22951j = conditionalUserProperty.mTimeToLive;
        cVar.f22949h = conditionalUserProperty.mTriggeredEventName;
        if (conditionalUserProperty.mTriggeredEventParams != null) {
            cVar.f22950i = new Bundle(conditionalUserProperty.mTriggeredEventParams);
        }
        cVar.f22956o = conditionalUserProperty.mTriggeredTimestamp;
        cVar.f22945d = conditionalUserProperty.mTriggerEventName;
        cVar.f22946e = conditionalUserProperty.mTriggerTimeout;
        if (conditionalUserProperty.mValue != null) {
            cVar.f22944c = C3685hk.m16135a(conditionalUserProperty.mValue);
        }
        return cVar;
    }

    /* renamed from: c */
    public static boolean m14241c(String str) {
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

    /* renamed from: d */
    public static boolean m14240d(String str) {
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

    /* renamed from: e */
    public static String m14239e(String str) {
        String a = AppMeasurement.C3470a.m16207a(str);
        return a != null ? a : str;
    }

    /* renamed from: f */
    public static String m14238f(String str) {
        String b = AppMeasurement.C3470a.m16206b(str);
        return b != null ? b : str;
    }
}
