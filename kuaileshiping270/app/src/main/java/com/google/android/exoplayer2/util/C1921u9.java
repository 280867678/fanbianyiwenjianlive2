package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.C1567kd;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.util.u9 */
/* loaded from: classes6.dex */
public final class C1921u9 {
    public static boolean OooO0O0;
    public static boolean OooO0OO;
    public static C1921u9 OooO0Oo;
    public int OooO00o = C1318dc.OooO0o0("invalid.payload.count", 0);

    /* renamed from: com.google.android.exoplayer2.util.u9$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o {
        public int OooO00o;
        public Set<EnumC1430gg> OooO0O0;
        public int OooO0OO;

        public OooO00o() {
            if (C1921u9.OooO0OO) {
                this.OooO00o = C1318dc.OooO0o0("drop.frame.count", 0);
                this.OooO0O0 = new TreeSet();
                String OooO0oO = C1318dc.OooO0oO("drop.frame.types", "");
                if (!TextUtils.isEmpty(OooO0oO)) {
                    for (String str : OooO0oO.split(",")) {
                        try {
                            this.OooO0O0.add(EnumC1430gg.OooO00o(Integer.parseInt(str)));
                        } catch (NumberFormatException e) {
                            C1779qa.OooO0OO(5, "SDKLogManager", "Cannot retrieve frame type from preferences: " + e.getMessage());
                        }
                    }
                }
                this.OooO0OO = C1318dc.OooO0o0("auto.end.timed.events", 0);
            }
        }

        public final synchronized void OooO00o() {
            if (C1921u9.OooO0OO) {
                int i = this.OooO0OO + 1;
                this.OooO0OO = i;
                C1318dc.OooO0O0("auto.end.timed.events", i);
            }
        }

        public final synchronized void OooO0O0(EnumC1430gg ggVar) {
            if (C1921u9.OooO0OO) {
                this.OooO00o++;
                this.OooO0O0.add(ggVar);
                C1318dc.OooO0O0("drop.frame.count", this.OooO00o);
                StringBuilder sb = new StringBuilder();
                for (EnumC1430gg ggVar2 : this.OooO0O0) {
                    if (sb.length() != 0) {
                        sb.append(',');
                    }
                    sb.append(ggVar2.OooO0Oo);
                }
                C1318dc.OooO0Oo("drop.frame.types", sb.toString());
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.u9$OooO0O0 */
    /* loaded from: classes6.dex */
    public enum OooO0O0 {
        UNKNOWN(0),
        SUCCEED(1),
        IOEXCEPTION(2),
        EOF(3),
        PAYLOAD_ERROR(4),
        FRAME_MISSING(5);
        
        public String OooO0Oo = null;
        public int OooO0o0 = 0;
        public int OooO0o = 0;
        public List<EnumC1430gg> OooO0oO = null;
        public Set<EnumC1430gg> OooO0oo = null;

        OooO0O0(int i) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.u9$OooO0OO */
    /* loaded from: classes6.dex */
    public static class OooO0OO {
        public int OooO00o = 0;

        public final void OooO00o(int i) {
            this.OooO00o += i;
        }
    }

    public static synchronized C1921u9 OooO00o() {
        C1921u9 u9Var;
        synchronized (C1921u9.class) {
            if (OooO0Oo == null) {
                OooO0Oo = new C1921u9();
            }
            u9Var = OooO0Oo;
        }
        return u9Var;
    }

    public static void OooO0OO(String str, String str2, Throwable th) {
        Map emptyMap = Collections.emptyMap();
        if (C1704o8.OooOo0()) {
            C1526j8.OooO0OO(str, str2, th, emptyMap);
            C1779qa.OooO0OO(4, "SDKLogManager", "Log SDK internal errors. " + str2 + "SDKLogManager");
        }
    }

    public static void OooO0Oo(String str, Map<String, String> map) {
        if (OooO0OO && C1704o8.OooOo0()) {
            C1704o8.OooOOoo().OooOOo0(str, C1567kd.OooO00o.SDK_LOG, map);
            C1779qa.OooO0OO(4, "SDKLogManager", "Log SDK events: " + str + " with " + map);
        }
    }

    public static void OooO0o(String str, Map<String, String> map) {
        if (OooO0O0 && C1704o8.OooOo0()) {
            C1704o8.OooOOoo().OooOOo0(str, C1567kd.OooO00o.SDK_LOG, map);
            C1779qa.OooO0OO(4, "SDKLogManager", "Log SDK internal events. " + str + "SDKLogManager");
        }
    }

    public final synchronized void OooO0O0(OooO0O0 oooO0O0) {
        if (OooO0OO) {
            HashMap hashMap = new HashMap();
            hashMap.put("fl.length", String.valueOf(oooO0O0.OooO0o0));
            hashMap.put("fl.frame.count", String.valueOf(oooO0O0.OooO0o));
            hashMap.put("fl.last.frame.type", String.valueOf((oooO0O0.OooO0oO == null || oooO0O0.OooO0oO.isEmpty()) ? EnumC1430gg.UNKNOWN : oooO0O0.OooO0oO.get(oooO0O0.OooO0oO.size() - 1)));
            hashMap.put("fl.failure.type", String.valueOf(oooO0O0));
            hashMap.put("fl.failure.reason", oooO0O0.OooO0Oo);
            hashMap.put("fl.mandatory.frames", String.valueOf(oooO0O0.OooO0oo));
            oooO0O0.OooO0Oo = null;
            oooO0O0.OooO0o0 = 0;
            oooO0O0.OooO0o = 0;
            oooO0O0.OooO0oO = null;
            oooO0O0.OooO0oo = null;
            int i = this.OooO00o + 1;
            this.OooO00o = i;
            C1318dc.OooO0O0("invalid.payload.count", i);
            OooO0Oo("Flurry.SDKReport.PayloadError", hashMap);
        }
    }

    public final synchronized void OooO0o0() {
        if (OooO0OO) {
            OooO0OO OooO0O02 = C1208ac.OooO00o().OooO0OO.OooO0O0();
            OooO00o OooO0Oo2 = C1208ac.OooO00o().OooO00o.OooO00o.OooO0Oo();
            HashMap hashMap = new HashMap();
            hashMap.put("fl.invalid.payload.count", String.valueOf(this.OooO00o));
            hashMap.put("fl.payload.queue.size", String.valueOf(OooO0O02.OooO00o));
            hashMap.put("fl.drop.frame.count", String.valueOf(OooO0Oo2.OooO00o));
            hashMap.put("fl.drop.frame.types", String.valueOf(OooO0Oo2.OooO0O0));
            hashMap.put("fl.auto.end.timed.events", String.valueOf(OooO0Oo2.OooO0OO));
            this.OooO00o = 0;
            OooO0O02.OooO00o = 0;
            OooO0Oo2.OooO00o = 0;
            OooO0Oo2.OooO0O0.clear();
            OooO0Oo2.OooO0OO = 0;
            C1318dc.OooO0O0("invalid.payload.count", 0);
            C1318dc.OooO0O0("drop.frame.count", 0);
            C1318dc.OooO0Oo("drop.frame.types", "");
            C1318dc.OooO0O0("auto.end.timed.events", 0);
            OooO0Oo("Flurry.SDKReport.SessionSummary", hashMap);
        }
    }
}
