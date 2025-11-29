package com.google.android.exoplayer2.util;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C1704o8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.j8 */
/* loaded from: classes6.dex */
public final class C1526j8 {

    /* renamed from: com.google.android.exoplayer2.util.j8$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o {
        public AbstractC1491i8 OooOO0;
        public AbstractC1562k8 OooO00o = null;
        public boolean OooO0O0 = false;
        public int OooO0OO = 5;
        public long OooO0Oo = 10000;
        public boolean OooO0o0 = true;
        public boolean OooO0o = true;
        public boolean OooO0oO = false;
        public int OooO0oo = C1668n8.OooO00o;
        public List<AbstractC1632m8> OooO = new ArrayList();
        public boolean OooOO0O = false;
        public boolean OooOO0o = false;

        public void OooO00o(@NonNull Context context, @NonNull String str) {
            boolean z;
            if (C1526j8.OooO0O0()) {
                if (!TextUtils.isEmpty(str)) {
                    C1742p9.OooO0O0(context);
                    C2067y9.OooO00o().OooO0O0 = str;
                    C1704o8 OooOOoo = C1704o8.OooOOoo();
                    AbstractC1562k8 k8Var = this.OooO00o;
                    boolean z2 = this.OooO0O0;
                    int i = this.OooO0OO;
                    long j = this.OooO0Oo;
                    boolean z3 = this.OooO0o0;
                    boolean z4 = this.OooO0o;
                    boolean z5 = this.OooO0oO;
                    int i2 = this.OooO0oo;
                    List<AbstractC1632m8> list = this.OooO;
                    AbstractC1491i8 i8Var = this.OooOO0;
                    boolean z6 = this.OooOO0O;
                    boolean z7 = this.OooOO0o;
                    if (C1704o8.OooOOO0.get()) {
                        C1779qa.OooOOO("FlurryAgentImpl", "Invalid call to Init. Flurry is already initialized");
                        return;
                    }
                    C1779qa.OooOOO("FlurryAgentImpl", "Initializing Flurry SDK");
                    if (C1704o8.OooOOO0.get()) {
                        C1779qa.OooOOO("FlurryAgentImpl", "Invalid call to register. Flurry is already initialized");
                    } else {
                        OooOOoo.OooOO0o = list;
                    }
                    C1208ac.OooO00o();
                    OooOOoo.OooOO0O(new C1704o8.OooO0o(OooOOoo, context, list));
                    C1603le OooO00o = C1603le.OooO00o();
                    C1856sg OooO00o2 = C1856sg.OooO00o();
                    if (OooO00o2 != null) {
                        z = z6;
                        OooO00o2.OooO00o.OooOo00(OooO00o.OooO0oO);
                        OooO00o2.OooO0O0.OooOo00(OooO00o.OooO0oo);
                        OooO00o2.OooO0OO.OooOo00(OooO00o.OooO0o0);
                        OooO00o2.OooO0Oo.OooOo00(OooO00o.OooO0o);
                        OooO00o2.OooO0o0.OooOo00(OooO00o.OooOO0O);
                        OooO00o2.OooO0o.OooOo00(OooO00o.OooO0OO);
                        OooO00o2.OooO0oO.OooOo00(OooO00o.OooO0Oo);
                        OooO00o2.OooO0oo.OooOo00(OooO00o.OooOO0);
                        OooO00o2.OooO.OooOo00(OooO00o.OooO00o);
                        OooO00o2.OooOO0.OooOo00(OooO00o.OooO);
                        OooO00o2.OooOO0O.OooOo00(OooO00o.OooO0O0);
                        OooO00o2.OooOO0o.OooOo00(OooO00o.OooOO0o);
                        OooO00o2.OooOOO.OooOo00(OooO00o.OooOOO0);
                        OooO00o2.OooOOOO.OooOo00(OooO00o.OooOOO);
                        OooO00o2.OooOOOo.OooOo00(OooO00o.OooOOOO);
                    } else {
                        z = z6;
                    }
                    C2067y9.OooO00o().OooO0OO();
                    C1856sg.OooO00o().OooO.m946a();
                    C1856sg.OooO00o().OooO0o.OooOOO = z3;
                    if (i8Var != null) {
                        C1856sg.OooO00o().OooOO0o.OooOo0O(i8Var);
                    }
                    if (z2) {
                        C1779qa.OooO0o();
                    } else {
                        C1779qa.OooO00o();
                    }
                    C1779qa.OooO0O0(i);
                    OooOOoo.OooOO0O(new C1704o8.OooO0O0(OooOOoo, j, k8Var));
                    OooOOoo.OooOO0O(new C1704o8.OooOO0O(OooOOoo, z4, z5));
                    OooOOoo.OooOO0O(new C1704o8.OooO(OooOOoo, i2, context));
                    OooOOoo.OooOO0O(new C1704o8.OooOO0(OooOOoo, z));
                    C1704o8.OooOOO0.set(true);
                    if (z7) {
                        C1779qa.OooOOO("FlurryAgentImpl", "Force start session");
                        OooOOoo.OooOo00(context.getApplicationContext());
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("API key not specified");
            }
        }
    }

    public static boolean OooO0O0() {
        if (C1780qb.OooO0oO(16)) {
            return true;
        }
        C1779qa.OooO("FlurryAgent", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
        return false;
    }

    public static void OooO0OO(@NonNull String str, @NonNull String str2, @NonNull Throwable th, @Nullable Map<String, String> map) {
        if (OooO0O0()) {
            C1704o8 OooOOoo = C1704o8.OooOOoo();
            if (!C1704o8.OooOOO0.get()) {
                C1779qa.OooOOO("FlurryAgentImpl", "Invalid call to onError. Flurry is not initialized");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            OooOOoo.OooOO0O(new C1704o8.OooO0OO(OooOOoo, str, currentTimeMillis, str2, th, hashMap));
        }
    }
}
