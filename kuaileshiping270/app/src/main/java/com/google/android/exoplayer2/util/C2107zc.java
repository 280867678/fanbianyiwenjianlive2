package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import com.google.android.exoplayer2.util.AbstractC2070yc;
import com.google.android.exoplayer2.util.C1462hd;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.util.zc */
/* loaded from: classes6.dex */
public final class C2107zc implements AbstractC2070yc {
    public Map<EnumC1430gg, AbstractC1499ig> OooO00o;
    public AtomicBoolean OooO0O0;
    public AbstractC2033xc OooO0OO;
    public boolean OooO0Oo = false;
    public Timer OooO0o0 = null;
    public TimerTask OooO0o = null;
    public long OooO0oO = Long.MIN_VALUE;
    public long OooO0oo = Long.MIN_VALUE;
    public long OooO = Long.MIN_VALUE;
    public int OooOO0 = EnumC1886t9.BACKGROUND.OooO0Oo;
    public OooO0o OooOO0O = OooO0o.INACTIVE;

    /* renamed from: com.google.android.exoplayer2.util.zc$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ boolean OooO0o;

        public OooO00o(boolean z) {
            this.OooO0o = z;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            if (this.OooO0o) {
                C1813r9 r9Var = C1856sg.OooO00o().OooOO0O;
                C2107zc zcVar = C2107zc.this;
                r9Var.OooOo(zcVar.OooO0oO, zcVar.OooO0oo);
            }
            C1813r9 r9Var2 = C1856sg.OooO00o().OooOO0O;
            r9Var2.OooOOOO.set(this.OooO0o);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.zc$OooO0O0 */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[OooO0o.values().length];
            OooO00o = iArr;
            try {
                iArr[OooO0o.FOREGROUND_RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0o.FOREGROUND_ENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[OooO0o.BACKGROUND_RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[OooO0o.BACKGROUND_ENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[OooO0o.INACTIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.zc$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends TimerTask {
        public OooO0OO() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            C2107zc.this.OooO0oO();
            C2107zc zcVar = C2107zc.this;
            C1921u9.OooO00o().OooO0o0();
            if (zcVar.OooO <= 0) {
                zcVar.OooO = SystemClock.elapsedRealtime();
            }
            if (C2107zc.OooO0o(zcVar.OooO0oO)) {
                zcVar.OooO(C2110zf.OooO0o0(zcVar.OooO0oO, zcVar.OooO0oo, zcVar.OooO, zcVar.OooOO0));
            } else {
                C1779qa.OooO0OO(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            AbstractC2070yc.OooO00o oooO00o = AbstractC2070yc.OooO00o.REASON_SESSION_FINALIZE;
            zcVar.OooO(C1429gf.OooO0o0(oooO00o.ordinal(), oooO00o.OooO0Oo));
            zcVar.OooO0o0(false);
            zcVar.OooOO0O();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.zc$OooO0o */
    /* loaded from: classes6.dex */
    public enum OooO0o {
        INACTIVE,
        FOREGROUND_RUNNING,
        FOREGROUND_ENDING,
        BACKGROUND_RUNNING,
        BACKGROUND_ENDING
    }

    public C2107zc(AbstractC2033xc xcVar) {
        this.OooO0OO = xcVar;
        if (this.OooO00o == null) {
            this.OooO00o = new HashMap();
        }
        this.OooO00o.clear();
        this.OooO00o.put(EnumC1430gg.SESSION_INFO, null);
        this.OooO00o.put(EnumC1430gg.APP_STATE, null);
        this.OooO00o.put(EnumC1430gg.APP_INFO, null);
        this.OooO00o.put(EnumC1430gg.REPORTED_ID, null);
        this.OooO00o.put(EnumC1430gg.DEVICE_PROPERTIES, null);
        this.OooO00o.put(EnumC1430gg.SESSION_ID, null);
        this.OooO00o = this.OooO00o;
        this.OooO0O0 = new AtomicBoolean(false);
    }

    public static void OooO0O0(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.session.elapsed.start.time", String.valueOf(j));
        if (j2 != Long.MIN_VALUE) {
            hashMap.put("fl.session.elapsed.end.time", String.valueOf(j2));
            hashMap.put("fl.session.duration", String.valueOf(j2 - j));
        }
        hashMap.put("fl.session.message", str);
        C1921u9.OooO00o();
        C1921u9.OooO0o("Session Duration", hashMap);
    }

    public static boolean OooO0o(long j) {
        return j > 0;
    }

    public static boolean OooOO0(C1925ud udVar) {
        return udVar.OooO0O0.equals(EnumC1886t9.FOREGROUND) && udVar.OooO0o.equals(EnumC1849s9.SESSION_START);
    }

    public static boolean OooOOO(C1925ud udVar) {
        return udVar.OooO0O0.equals(EnumC1886t9.BACKGROUND) && udVar.OooO0o.equals(EnumC1849s9.SESSION_START);
    }

    public final void OooO(AbstractC1499ig igVar) {
        if (this.OooO0OO != null) {
            C1779qa.OooO0OO(3, "SessionRule", "Forwarding Frame:" + igVar.OooO0O0());
            this.OooO0OO.OooO0OO(igVar);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2070yc
    public final void OooO00o(AbstractC1499ig igVar) {
        if (igVar.mo938a().equals(EnumC1430gg.FLUSH_FRAME)) {
            C1464hf hfVar = (C1464hf) igVar.mo961f();
            if (!AbstractC2070yc.OooO00o.REASON_SESSION_FINALIZE.OooO0Oo.equals(hfVar.OooO0OO)) {
                if (!AbstractC2070yc.OooO00o.REASON_STICKY_SET_COMPLETE.OooO0Oo.equals(hfVar.OooO0OO)) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    OooO0O0(this.OooO0oo, elapsedRealtime, "Flush In Middle");
                    OooO(C2110zf.OooO0o0(this.OooO0oO, this.OooO0oo, elapsedRealtime, this.OooOO0));
                }
                AbstractC1499ig igVar2 = this.OooO00o.get(EnumC1430gg.SESSION_ID);
                if (igVar2 != null) {
                    OooOOO0(igVar2);
                    return;
                }
                return;
            }
            return;
        }
        if (igVar.mo938a().equals(EnumC1430gg.REPORTING)) {
            C1925ud udVar = (C1925ud) igVar.mo961f();
            int i = OooO0O0.OooO00o[this.OooOO0O.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                C1779qa.OooO0OO(6, "SessionRule", "Unreachable Code");
                            } else if (OooOO0(udVar)) {
                                this.OooO0Oo = udVar.OooO0oO;
                                OooO0OO(OooO0o.FOREGROUND_RUNNING);
                                OooO0Oo(udVar);
                            } else if (OooOOO(udVar)) {
                                OooO0OO(OooO0o.BACKGROUND_RUNNING);
                                OooO0Oo(udVar);
                            }
                        } else if (OooOO0(udVar)) {
                            OooOOOo();
                            OooO0OO(OooO0o.FOREGROUND_RUNNING);
                            OooO0Oo(udVar);
                        } else if (OooOOO(udVar)) {
                            OooO0oO();
                            this.OooO = Long.MIN_VALUE;
                            OooO0OO(OooO0o.BACKGROUND_RUNNING);
                        }
                    } else if (OooOO0(udVar)) {
                        OooOOOo();
                        OooO0OO(OooO0o.FOREGROUND_RUNNING);
                        OooO0Oo(udVar);
                    } else {
                        if (udVar.OooO0O0.equals(EnumC1886t9.BACKGROUND) && udVar.OooO0o.equals(EnumC1849s9.SESSION_END)) {
                            OooO0oo(udVar.OooO0o0);
                            OooO0OO(OooO0o.BACKGROUND_ENDING);
                        }
                    }
                } else if (OooOO0(udVar)) {
                    OooO0oO();
                    this.OooO = Long.MIN_VALUE;
                    OooO0OO(OooO0o.FOREGROUND_RUNNING);
                }
            } else if (udVar.OooO0O0.equals(EnumC1886t9.FOREGROUND)) {
                if (this.OooO0Oo && !udVar.OooO0oO) {
                    this.OooO0Oo = false;
                }
                if ((udVar.OooO0O0.equals(EnumC1886t9.FOREGROUND) && udVar.OooO0o.equals(EnumC1849s9.SESSION_END)) && (this.OooO0Oo || !udVar.OooO0oO)) {
                    OooO0oo(udVar.OooO0o0);
                    OooO0OO(OooO0o.FOREGROUND_ENDING);
                }
            }
        }
        if (igVar.mo938a().equals(EnumC1430gg.ANALYTICS_ERROR) && ((C1496id) igVar.mo961f()).OooO0oo == C1462hd.OooO00o.UNRECOVERABLE_CRASH.OooO0Oo) {
            OooO0oO();
            this.OooO = SystemClock.elapsedRealtime();
            if (OooO0o(this.OooO0oO)) {
                OooO0O0(this.OooO0oo, this.OooO, "Process Crash");
                OooO(C2110zf.OooO0o0(this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0));
            } else {
                C1779qa.OooO0OO(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
        }
        if (igVar.mo938a().equals(EnumC1430gg.CCPA_DELETION)) {
            AbstractC2070yc.OooO00o oooO00o = AbstractC2070yc.OooO00o.REASON_DATA_DELETION;
            OooOOO0(C1429gf.OooO0o0(oooO00o.ordinal(), oooO00o.OooO0Oo));
        }
        EnumC1430gg a = igVar.mo938a();
        if (this.OooO00o.containsKey(a)) {
            C1779qa.OooO0OO(3, "SessionRule", "Adding Sticky Frame:" + igVar.OooO0O0());
            this.OooO00o.put(a, igVar);
        }
        if (!this.OooO0O0.get() && OooOOOO()) {
            this.OooO0O0.set(true);
            AbstractC2070yc.OooO00o oooO00o2 = AbstractC2070yc.OooO00o.REASON_STICKY_SET_COMPLETE;
            OooOOO0(C1429gf.OooO0o0(oooO00o2.ordinal(), oooO00o2.OooO0Oo));
            int OooO0o0 = C1318dc.OooO0o0("last_streaming_http_error_code", Integer.MIN_VALUE);
            String OooO0oO = C1318dc.OooO0oO("last_streaming_http_error_message", "");
            String OooO0oO2 = C1318dc.OooO0oO("last_streaming_http_report_identifier", "");
            if (OooO0o0 != Integer.MIN_VALUE) {
                C1780qb.OooO0o0(OooO0o0, OooO0oO, OooO0oO2, false);
                C1318dc.OooO00o("last_streaming_http_error_code");
                C1318dc.OooO00o("last_streaming_http_error_message");
                C1318dc.OooO00o("last_streaming_http_report_identifier");
            }
            int OooO0o02 = C1318dc.OooO0o0("last_legacy_http_error_code", Integer.MIN_VALUE);
            String OooO0oO3 = C1318dc.OooO0oO("last_legacy_http_error_message", "");
            String OooO0oO4 = C1318dc.OooO0oO("last_legacy_http_report_identifier", "");
            if (OooO0o02 != Integer.MIN_VALUE) {
                C1780qb.OooO0o0(OooO0o02, OooO0oO3, OooO0oO4, false);
                C1318dc.OooO00o("last_legacy_http_error_code");
                C1318dc.OooO00o("last_legacy_http_error_message");
                C1318dc.OooO00o("last_legacy_http_report_identifier");
            }
            C1318dc.OooO0OO("last_streaming_session_id", this.OooO0oO);
            HashMap hashMap = new HashMap();
            hashMap.put("streaming.session.id", String.valueOf(this.OooO0oO));
            C1921u9.OooO00o();
            C1921u9.OooO0o("Session Ids", hashMap);
            C1921u9.OooO00o().OooO0o0();
        } else if (this.OooO0O0.get() && igVar.mo938a().equals(EnumC1430gg.NOTIFICATION)) {
            C1921u9.OooO00o();
            C1921u9.OooO0o("Flush Token Refreshed", Collections.emptyMap());
            AbstractC2070yc.OooO00o oooO00o3 = AbstractC2070yc.OooO00o.REASON_PUSH_TOKEN_REFRESH;
            OooOOO0(C1429gf.OooO0o0(oooO00o3.ordinal(), oooO00o3.OooO0Oo));
        }
    }

    public final void OooO0OO(OooO0o oooO0o) {
        if (this.OooOO0O.equals(oooO0o)) {
            C1779qa.OooO0OO(3, "SessionRule", "Invalid state transition.");
            return;
        }
        C1779qa.OooO0OO(3, "SessionRule", "Previous session state: " + this.OooOO0O.name());
        this.OooOO0O = oooO0o;
        C1779qa.OooO0OO(3, "SessionRule", "Current session state: " + this.OooOO0O.name());
    }

    public final void OooO0Oo(C1925ud udVar) {
        if (!udVar.OooO0o.equals(EnumC1849s9.SESSION_START)) {
            C1779qa.OooO0OO(3, "SessionRule", "Only generate session id during session start");
        } else if (this.OooO0oO == Long.MIN_VALUE && this.OooO00o.get(EnumC1430gg.SESSION_ID) == null) {
            C1779qa.OooO0OO(3, "SessionRule", "Generating Session Id:" + udVar.OooO0OO);
            this.OooO0oO = udVar.OooO0OO;
            this.OooO0oo = SystemClock.elapsedRealtime();
            this.OooOO0 = udVar.OooO0O0.OooO0Oo == 1 ? 2 : 0;
            if (OooO0o(this.OooO0oO)) {
                OooO0O0(this.OooO0oo, this.OooO, "Generate Session Id");
                OooOOO0(C2110zf.OooO0o0(this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0));
            } else {
                C1779qa.OooO0OO(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            OooO0o0(true);
        }
    }

    public final void OooO0o0(boolean z) {
        AbstractC2033xc xcVar = this.OooO0OO;
        if (xcVar != null) {
            xcVar.OooO0O0(new OooO00o(z));
        }
    }

    public final synchronized void OooO0oO() {
        if (this.OooO0o0 != null) {
            this.OooO0o0.cancel();
            this.OooO0o0 = null;
        }
        if (this.OooO0o != null) {
            this.OooO0o.cancel();
            this.OooO0o = null;
        }
    }

    public final void OooO0oo(long j) {
        OooO0oO();
        this.OooO = SystemClock.elapsedRealtime();
        if (OooO0o(this.OooO0oO)) {
            OooO0O0(this.OooO0oo, this.OooO, "Start Session Finalize Timer");
            OooOOO0(C2110zf.OooO0o0(this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0));
        } else {
            C1779qa.OooO0OO(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        OooOO0o(j);
    }

    public final void OooOO0O() {
        C1779qa.OooO0OO(3, "SessionRule", "Reset session rule");
        this.OooO00o.put(EnumC1430gg.SESSION_ID, null);
        this.OooO0O0.set(false);
        this.OooO0oO = Long.MIN_VALUE;
        this.OooO0oo = Long.MIN_VALUE;
        this.OooO = Long.MIN_VALUE;
        this.OooOO0O = OooO0o.INACTIVE;
        this.OooO0Oo = false;
    }

    public final synchronized void OooOO0o(long j) {
        if (this.OooO0o0 != null) {
            OooO0oO();
        }
        this.OooO0o0 = new Timer("FlurrySessionTimer");
        OooO0OO oooO0OO = new OooO0OO();
        this.OooO0o = oooO0OO;
        this.OooO0o0.schedule(oooO0OO, j);
    }

    public final void OooOOO0(AbstractC1499ig igVar) {
        if (this.OooO0OO != null) {
            C1779qa.OooO0OO(3, "SessionRule", "Appending Frame:" + igVar.OooO0O0());
            this.OooO0OO.OooO00o(igVar);
        }
    }

    public final boolean OooOOOO() {
        boolean z = true;
        for (Map.Entry<EnumC1430gg, AbstractC1499ig> entry : this.OooO00o.entrySet()) {
            if (entry.getValue() == null) {
                z = false;
            }
        }
        return z;
    }

    public final void OooOOOo() {
        if (this.OooO0oO <= 0) {
            C1779qa.OooO0OO(6, "SessionRule", "Finalize session " + this.OooO0oO);
            return;
        }
        OooO0oO();
        C1921u9.OooO00o().OooO0o0();
        this.OooO = SystemClock.elapsedRealtime();
        if (OooO0o(this.OooO0oO)) {
            OooO(C2110zf.OooO0o0(this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0));
        } else {
            C1779qa.OooO0OO(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        AbstractC2070yc.OooO00o oooO00o = AbstractC2070yc.OooO00o.REASON_SESSION_FINALIZE;
        OooO(C1429gf.OooO0o0(oooO00o.ordinal(), oooO00o.OooO0Oo));
        OooO0o0(false);
        OooOO0O();
    }
}
