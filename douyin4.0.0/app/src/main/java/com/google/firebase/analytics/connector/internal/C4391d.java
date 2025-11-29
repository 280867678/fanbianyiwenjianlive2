package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.C3315b;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.C4048hk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.connector.AbstractC4379a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.C7025as;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.d */
/* loaded from: classes2.dex */
public final class C4391d {

    /* renamed from: a */
    private static final Set<String> f24995a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", FirebaseAnalytics.C4374a.f24892f, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* renamed from: b */
    private static final List<String> f24996b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd", FirebaseAnalytics.C4374a.f24890d);

    /* renamed from: c */
    private static final List<String> f24997c = Arrays.asList(C7025as.f35422c, "app", "am");

    /* renamed from: d */
    private static final List<String> f24998d = Arrays.asList("_r", "_dbg");

    /* renamed from: e */
    private static final List<String> f24999e = Arrays.asList((String[]) C3315b.m21061a((Object[][]) new String[][]{AppMeasurement.C3837e.f23069b, AppMeasurement.C3837e.f23070c}));

    /* renamed from: f */
    private static final List<String> f25000f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: a */
    public static boolean m16832a(@NonNull String str) {
        return !f24997c.contains(str);
    }

    /* renamed from: a */
    public static boolean m16831a(@NonNull String str, @Nullable Bundle bundle) {
        if (f24996b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        for (String str2 : f24998d) {
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m16827b(@NonNull String str) {
        return !f24995a.contains(str);
    }

    /* renamed from: a */
    public static boolean m16830a(@NonNull String str, @NonNull String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if (AppMeasurement.C3837e.f22643a.equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f24999e.contains(str2)) {
            return false;
        }
        for (String str3 : f25000f) {
            if (str2.matches(str3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m16833a(AbstractC4379a.C4382c cVar) {
        String str;
        if (cVar == null || (str = cVar.f24968a) == null || str.isEmpty()) {
            return false;
        }
        if ((cVar.f24970c != null && C4048hk.m18720a(cVar.f24970c) == null) || !m16832a(str) || !m16830a(str, cVar.f24969b)) {
            return false;
        }
        if (cVar.f24978k != null && (!m16831a(cVar.f24978k, cVar.f24979l) || !m16829a(str, cVar.f24978k, cVar.f24979l))) {
            return false;
        }
        if (cVar.f24975h != null && (!m16831a(cVar.f24975h, cVar.f24976i) || !m16829a(str, cVar.f24975h, cVar.f24976i))) {
            return false;
        }
        if (cVar.f24973f != null) {
            return m16831a(cVar.f24973f, cVar.f24974g) && m16829a(str, cVar.f24973f, cVar.f24974g);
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
    public static boolean m16829a(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.lang.String r5, @androidx.annotation.Nullable android.os.Bundle r6) {
        /*
            java.lang.String r0 = "_cmp"
            boolean r5 = r0.equals(r5)
            r0 = 1
            if (r5 != 0) goto L_0x000a
            return r0
        L_0x000a:
            boolean r5 = m16832a(r4)
            r1 = 0
            if (r5 != 0) goto L_0x0012
            return r1
        L_0x0012:
            if (r6 != 0) goto L_0x0015
            return r1
        L_0x0015:
            java.util.List<java.lang.String> r5 = com.google.firebase.analytics.connector.internal.C4391d.f24998d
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.C4391d.m16829a(java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    /* renamed from: b */
    public static AppMeasurement.ConditionalUserProperty m16828b(AbstractC4379a.C4382c cVar) {
        AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
        conditionalUserProperty.mOrigin = cVar.f24968a;
        conditionalUserProperty.mActive = cVar.f24981n;
        conditionalUserProperty.mCreationTimestamp = cVar.f24980m;
        conditionalUserProperty.mExpiredEventName = cVar.f24978k;
        if (cVar.f24979l != null) {
            conditionalUserProperty.mExpiredEventParams = new Bundle(cVar.f24979l);
        }
        conditionalUserProperty.mName = cVar.f24969b;
        conditionalUserProperty.mTimedOutEventName = cVar.f24973f;
        if (cVar.f24974g != null) {
            conditionalUserProperty.mTimedOutEventParams = new Bundle(cVar.f24974g);
        }
        conditionalUserProperty.mTimeToLive = cVar.f24977j;
        conditionalUserProperty.mTriggeredEventName = cVar.f24975h;
        if (cVar.f24976i != null) {
            conditionalUserProperty.mTriggeredEventParams = new Bundle(cVar.f24976i);
        }
        conditionalUserProperty.mTriggeredTimestamp = cVar.f24982o;
        conditionalUserProperty.mTriggerEventName = cVar.f24971d;
        conditionalUserProperty.mTriggerTimeout = cVar.f24972e;
        if (cVar.f24970c != null) {
            conditionalUserProperty.mValue = C4048hk.m18720a(cVar.f24970c);
        }
        return conditionalUserProperty;
    }

    /* renamed from: a */
    public static AbstractC4379a.C4382c m16834a(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        AbstractC4379a.C4382c cVar = new AbstractC4379a.C4382c();
        cVar.f24968a = conditionalUserProperty.mOrigin;
        cVar.f24981n = conditionalUserProperty.mActive;
        cVar.f24980m = conditionalUserProperty.mCreationTimestamp;
        cVar.f24978k = conditionalUserProperty.mExpiredEventName;
        if (conditionalUserProperty.mExpiredEventParams != null) {
            cVar.f24979l = new Bundle(conditionalUserProperty.mExpiredEventParams);
        }
        cVar.f24969b = conditionalUserProperty.mName;
        cVar.f24973f = conditionalUserProperty.mTimedOutEventName;
        if (conditionalUserProperty.mTimedOutEventParams != null) {
            cVar.f24974g = new Bundle(conditionalUserProperty.mTimedOutEventParams);
        }
        cVar.f24977j = conditionalUserProperty.mTimeToLive;
        cVar.f24975h = conditionalUserProperty.mTriggeredEventName;
        if (conditionalUserProperty.mTriggeredEventParams != null) {
            cVar.f24976i = new Bundle(conditionalUserProperty.mTriggeredEventParams);
        }
        cVar.f24982o = conditionalUserProperty.mTriggeredTimestamp;
        cVar.f24971d = conditionalUserProperty.mTriggerEventName;
        cVar.f24972e = conditionalUserProperty.mTriggerTimeout;
        if (conditionalUserProperty.mValue != null) {
            cVar.f24970c = C4048hk.m18720a(conditionalUserProperty.mValue);
        }
        return cVar;
    }

    /* renamed from: c */
    public static boolean m16826c(String str) {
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
    public static boolean m16825d(String str) {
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
    public static String m16824e(String str) {
        String a = AppMeasurement.C3833a.m18792a(str);
        return a != null ? a : str;
    }

    /* renamed from: f */
    public static String m16823f(String str) {
        String b = AppMeasurement.C3833a.m18791b(str);
        return b != null ? b : str;
    }
}
