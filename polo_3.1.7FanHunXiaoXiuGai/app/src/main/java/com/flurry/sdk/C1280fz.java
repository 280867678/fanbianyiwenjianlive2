package com.flurry.sdk;

import android.os.SystemClock;
import com.flurry.sdk.AbstractC1278fy;
import com.flurry.sdk.C1300gk;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.flurry.sdk.fz */
/* loaded from: classes.dex */
public final class C1280fz implements AbstractC1278fy {

    /* renamed from: a */
    public Map<EnumC1395jo, AbstractC1397jq> f2910a;

    /* renamed from: f */
    public AtomicBoolean f2915f;

    /* renamed from: g */
    public AbstractC1277fx f2916g;

    /* renamed from: h */
    public boolean f2917h = false;

    /* renamed from: i */
    public Timer f2918i = null;

    /* renamed from: j */
    public TimerTask f2919j = null;

    /* renamed from: b */
    public long f2911b = Long.MIN_VALUE;

    /* renamed from: c */
    public long f2912c = Long.MIN_VALUE;

    /* renamed from: d */
    public long f2913d = Long.MIN_VALUE;

    /* renamed from: e */
    public int f2914e = EnumC1049bd.BACKGROUND.f2375d;

    /* renamed from: k */
    public EnumC1284b f2920k = EnumC1284b.INACTIVE;

    /* renamed from: com.flurry.sdk.fz$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C12822 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2923a = new int[EnumC1284b.values().length];

        static {
            try {
                f2923a[EnumC1284b.FOREGROUND_RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2923a[EnumC1284b.FOREGROUND_ENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2923a[EnumC1284b.BACKGROUND_RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2923a[EnumC1284b.BACKGROUND_ENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2923a[EnumC1284b.INACTIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.flurry.sdk.fz$a */
    /* loaded from: classes.dex */
    public class C1283a extends TimerTask {
        public C1283a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            C1280fz.this.m19391b();
            C1280fz fzVar = C1280fz.this;
            C1050be.m19806a().m19803b();
            if (fzVar.f2913d <= 0) {
                fzVar.f2913d = SystemClock.elapsedRealtime();
            }
            if (C1280fz.m19397a(fzVar.f2911b)) {
                fzVar.m19388b(C1386jg.m19339a(fzVar.f2911b, fzVar.f2912c, fzVar.f2913d, fzVar.f2914e));
            } else {
                C1150cy.m19609a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            AbstractC1278fy.EnumC1279a aVar = AbstractC1278fy.EnumC1279a.REASON_SESSION_FINALIZE;
            fzVar.m19388b(C1367io.m19342a(aVar.ordinal(), aVar.f2909j));
            fzVar.m19392a(false);
            fzVar.m19387c();
        }
    }

    /* renamed from: com.flurry.sdk.fz$b */
    /* loaded from: classes.dex */
    public enum EnumC1284b {
        INACTIVE,
        FOREGROUND_RUNNING,
        FOREGROUND_ENDING,
        BACKGROUND_RUNNING,
        BACKGROUND_ENDING
    }

    public C1280fz(AbstractC1277fx fxVar) {
        this.f2916g = fxVar;
        if (this.f2910a == null) {
            this.f2910a = new HashMap();
        }
        this.f2910a.clear();
        this.f2910a.put(EnumC1395jo.SESSION_INFO, null);
        this.f2910a.put(EnumC1395jo.APP_STATE, null);
        this.f2910a.put(EnumC1395jo.APP_INFO, null);
        this.f2910a.put(EnumC1395jo.REPORTED_ID, null);
        this.f2910a.put(EnumC1395jo.DEVICE_PROPERTIES, null);
        this.f2910a.put(EnumC1395jo.SESSION_ID, null);
        this.f2910a = this.f2910a;
        this.f2915f = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public static boolean m19397a(long j) {
        return j > 0;
    }

    /* renamed from: c */
    private void m19384c(AbstractC1397jq jqVar) {
        if (this.f2916g != null) {
            C1150cy.m19609a(3, "SessionRule", "Appending Frame:" + jqVar.mo19322e());
            this.f2916g.mo19401a(jqVar);
        }
    }

    /* renamed from: d */
    private boolean m19383d() {
        boolean z = true;
        for (Map.Entry<EnumC1395jo, AbstractC1397jq> entry : this.f2910a.entrySet()) {
            if (entry.getValue() == null) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: e */
    private void m19382e() {
        if (this.f2911b <= 0) {
            C1150cy.m19609a(6, "SessionRule", "Finalize session " + this.f2911b);
            return;
        }
        m19391b();
        C1050be.m19806a().m19803b();
        this.f2913d = SystemClock.elapsedRealtime();
        if (m19397a(this.f2911b)) {
            m19388b(C1386jg.m19339a(this.f2911b, this.f2912c, this.f2913d, this.f2914e));
        } else {
            C1150cy.m19609a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        AbstractC1278fy.EnumC1279a aVar = AbstractC1278fy.EnumC1279a.REASON_SESSION_FINALIZE;
        m19388b(C1367io.m19342a(aVar.ordinal(), aVar.f2909j));
        m19392a(false);
        m19387c();
    }

    @Override // com.flurry.sdk.AbstractC1278fy
    /* renamed from: a */
    public final void mo19398a() {
        m19382e();
    }

    /* renamed from: b */
    public final void m19388b(AbstractC1397jq jqVar) {
        if (this.f2916g != null) {
            C1150cy.m19609a(3, "SessionRule", "Forwarding Frame:" + jqVar.mo19322e());
            this.f2916g.mo19399b(jqVar);
        }
    }

    @Override // com.flurry.sdk.AbstractC1278fy
    /* renamed from: a */
    public final void mo19393a(AbstractC1397jq jqVar) {
        if (jqVar.mo19325a().equals(EnumC1395jo.FLUSH_FRAME)) {
            C1368ip ipVar = (C1368ip) jqVar.mo19321f();
            if (!AbstractC1278fy.EnumC1279a.REASON_SESSION_FINALIZE.f2909j.equals(ipVar.f3065b)) {
                if (!AbstractC1278fy.EnumC1279a.REASON_STICKY_SET_COMPLETE.f2909j.equals(ipVar.f3065b)) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    m19396a(this.f2912c, elapsedRealtime, "Flush In Middle");
                    m19388b(C1386jg.m19339a(this.f2911b, this.f2912c, elapsedRealtime, this.f2914e));
                }
                AbstractC1397jq jqVar2 = this.f2910a.get(EnumC1395jo.SESSION_ID);
                if (jqVar2 != null) {
                    m19384c(jqVar2);
                    return;
                }
                return;
            }
            return;
        }
        if (jqVar.mo19325a().equals(EnumC1395jo.REPORTING)) {
            C1319gz gzVar = (C1319gz) jqVar.mo19321f();
            int i = C12822.f2923a[this.f2920k.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                C1150cy.m19609a(6, "SessionRule", "Unreachable Code");
                            } else if (m19389b(gzVar)) {
                                this.f2917h = gzVar.f3010f;
                                m19395a(EnumC1284b.FOREGROUND_RUNNING);
                                m19394a(gzVar);
                            } else if (m19385c(gzVar)) {
                                m19395a(EnumC1284b.BACKGROUND_RUNNING);
                                m19394a(gzVar);
                            }
                        } else if (m19389b(gzVar)) {
                            m19382e();
                            m19395a(EnumC1284b.FOREGROUND_RUNNING);
                            m19394a(gzVar);
                        } else if (m19385c(gzVar)) {
                            m19391b();
                            this.f2913d = Long.MIN_VALUE;
                            m19395a(EnumC1284b.BACKGROUND_RUNNING);
                        }
                    } else if (m19389b(gzVar)) {
                        m19382e();
                        m19395a(EnumC1284b.FOREGROUND_RUNNING);
                        m19394a(gzVar);
                    } else {
                        if (gzVar.f3005a.equals(EnumC1049bd.BACKGROUND) && gzVar.f3009e.equals(EnumC1048bc.SESSION_END)) {
                            m19390b(gzVar.f3008d);
                            m19395a(EnumC1284b.BACKGROUND_ENDING);
                        }
                    }
                } else if (m19389b(gzVar)) {
                    m19391b();
                    this.f2913d = Long.MIN_VALUE;
                    m19395a(EnumC1284b.FOREGROUND_RUNNING);
                }
            } else if (gzVar.f3005a.equals(EnumC1049bd.FOREGROUND)) {
                if (this.f2917h && !gzVar.f3010f) {
                    this.f2917h = false;
                }
                if ((gzVar.f3005a.equals(EnumC1049bd.FOREGROUND) && gzVar.f3009e.equals(EnumC1048bc.SESSION_END)) && (this.f2917h || !gzVar.f3010f)) {
                    m19390b(gzVar.f3008d);
                    m19395a(EnumC1284b.FOREGROUND_ENDING);
                }
            }
        }
        if (jqVar.mo19325a().equals(EnumC1395jo.ANALYTICS_ERROR) && ((C1303gl) jqVar.mo19321f()).f2962g == C1300gk.EnumC1301a.UNRECOVERABLE_CRASH.f2950d) {
            m19391b();
            this.f2913d = SystemClock.elapsedRealtime();
            if (m19397a(this.f2911b)) {
                m19396a(this.f2912c, this.f2913d, "Process Crash");
                m19388b(C1386jg.m19339a(this.f2911b, this.f2912c, this.f2913d, this.f2914e));
            } else {
                C1150cy.m19609a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
        }
        if (jqVar.mo19325a().equals(EnumC1395jo.CCPA_DELETION)) {
            AbstractC1278fy.EnumC1279a aVar = AbstractC1278fy.EnumC1279a.REASON_DATA_DELETION;
            m19384c(C1367io.m19342a(aVar.ordinal(), aVar.f2909j));
        }
        EnumC1395jo a = jqVar.mo19325a();
        if (this.f2910a.containsKey(a)) {
            C1150cy.m19609a(3, "SessionRule", "Adding Sticky Frame:" + jqVar.mo19322e());
            this.f2910a.put(a, jqVar);
        }
        if (!this.f2915f.get() && m19383d()) {
            this.f2915f.set(true);
            AbstractC1278fy.EnumC1279a aVar2 = AbstractC1278fy.EnumC1279a.REASON_STICKY_SET_COMPLETE;
            m19384c(C1367io.m19342a(aVar2.ordinal(), aVar2.f2909j));
            int b = C1241fe.m19451b("last_streaming_http_error_code", Integer.MIN_VALUE);
            String b2 = C1241fe.m19449b("last_streaming_http_error_message", "");
            String b3 = C1241fe.m19449b("last_streaming_http_report_identifier", "");
            if (b != Integer.MIN_VALUE) {
                C1200dz.m19511a(b, b2, b3, false);
                C1241fe.m19455a("last_streaming_http_error_code");
                C1241fe.m19455a("last_streaming_http_error_message");
                C1241fe.m19455a("last_streaming_http_report_identifier");
            }
            int b4 = C1241fe.m19451b("last_legacy_http_error_code", Integer.MIN_VALUE);
            String b5 = C1241fe.m19449b("last_legacy_http_error_message", "");
            String b6 = C1241fe.m19449b("last_legacy_http_report_identifier", "");
            if (b4 != Integer.MIN_VALUE) {
                C1200dz.m19511a(b4, b5, b6, false);
                C1241fe.m19455a("last_legacy_http_error_code");
                C1241fe.m19455a("last_legacy_http_error_message");
                C1241fe.m19455a("last_legacy_http_report_identifier");
            }
            C1241fe.m19453a("last_streaming_session_id", this.f2911b);
            HashMap hashMap = new HashMap();
            hashMap.put("streaming.session.id", String.valueOf(this.f2911b));
            C1050be.m19806a();
            C1050be.m19802b("Session Ids", hashMap);
            C1050be.m19806a().m19803b();
        } else if (this.f2915f.get() && jqVar.mo19325a().equals(EnumC1395jo.NOTIFICATION)) {
            C1050be.m19806a();
            C1050be.m19802b("Flush Token Refreshed", Collections.emptyMap());
            AbstractC1278fy.EnumC1279a aVar3 = AbstractC1278fy.EnumC1279a.REASON_PUSH_TOKEN_REFRESH;
            m19384c(C1367io.m19342a(aVar3.ordinal(), aVar3.f2909j));
        }
    }

    /* renamed from: b */
    public final synchronized void m19391b() {
        if (this.f2918i != null) {
            this.f2918i.cancel();
            this.f2918i = null;
        }
        if (this.f2919j != null) {
            this.f2919j.cancel();
            this.f2919j = null;
        }
    }

    /* renamed from: c */
    public final void m19387c() {
        C1150cy.m19609a(3, "SessionRule", "Reset session rule");
        this.f2910a.put(EnumC1395jo.SESSION_ID, null);
        this.f2915f.set(false);
        this.f2911b = Long.MIN_VALUE;
        this.f2912c = Long.MIN_VALUE;
        this.f2913d = Long.MIN_VALUE;
        this.f2920k = EnumC1284b.INACTIVE;
        this.f2917h = false;
    }

    /* renamed from: b */
    public static boolean m19389b(C1319gz gzVar) {
        return gzVar.f3005a.equals(EnumC1049bd.FOREGROUND) && gzVar.f3009e.equals(EnumC1048bc.SESSION_START);
    }

    /* renamed from: c */
    public static boolean m19385c(C1319gz gzVar) {
        return gzVar.f3005a.equals(EnumC1049bd.BACKGROUND) && gzVar.f3009e.equals(EnumC1048bc.SESSION_START);
    }

    /* renamed from: b */
    private void m19390b(long j) {
        m19391b();
        this.f2913d = SystemClock.elapsedRealtime();
        if (m19397a(this.f2911b)) {
            m19396a(this.f2912c, this.f2913d, "Start Session Finalize Timer");
            m19384c(C1386jg.m19339a(this.f2911b, this.f2912c, this.f2913d, this.f2914e));
        } else {
            C1150cy.m19609a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        m19386c(j);
    }

    /* renamed from: c */
    private synchronized void m19386c(long j) {
        if (this.f2918i != null) {
            m19391b();
        }
        this.f2918i = new Timer("FlurrySessionTimer");
        this.f2919j = new C1283a();
        this.f2918i.schedule(this.f2919j, j);
    }

    /* renamed from: a */
    private void m19395a(EnumC1284b bVar) {
        if (this.f2920k.equals(bVar)) {
            C1150cy.m19609a(3, "SessionRule", "Invalid state transition.");
            return;
        }
        C1150cy.m19609a(3, "SessionRule", "Previous session state: " + this.f2920k.name());
        this.f2920k = bVar;
        C1150cy.m19609a(3, "SessionRule", "Current session state: " + this.f2920k.name());
    }

    /* renamed from: a */
    private void m19394a(C1319gz gzVar) {
        if (!gzVar.f3009e.equals(EnumC1048bc.SESSION_START)) {
            C1150cy.m19609a(3, "SessionRule", "Only generate session id during session start");
        } else if (this.f2911b == Long.MIN_VALUE && this.f2910a.get(EnumC1395jo.SESSION_ID) == null) {
            C1150cy.m19609a(3, "SessionRule", "Generating Session Id:" + gzVar.f3006b);
            this.f2911b = gzVar.f3006b;
            this.f2912c = SystemClock.elapsedRealtime();
            this.f2914e = gzVar.f3005a.f2375d == 1 ? 2 : 0;
            if (m19397a(this.f2911b)) {
                m19396a(this.f2912c, this.f2913d, "Generate Session Id");
                m19384c(C1386jg.m19339a(this.f2911b, this.f2912c, this.f2913d, this.f2914e));
            } else {
                C1150cy.m19609a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            m19392a(true);
        }
    }

    /* renamed from: a */
    public final void m19392a(final boolean z) {
        AbstractC1277fx fxVar = this.f2916g;
        if (fxVar != null) {
            fxVar.mo19400a(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fz.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    if (z) {
                        C1040bb bbVar = C1415n.m19299a().f3194k;
                        C1280fz fzVar = C1280fz.this;
                        bbVar.m19812a(fzVar.f2911b, fzVar.f2912c);
                    }
                    C1040bb bbVar2 = C1415n.m19299a().f3194k;
                    bbVar2.f2350d.set(z);
                }
            });
        }
    }

    /* renamed from: a */
    public static void m19396a(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.session.elapsed.start.time", String.valueOf(j));
        if (j2 != Long.MIN_VALUE) {
            hashMap.put("fl.session.elapsed.end.time", String.valueOf(j2));
            hashMap.put("fl.session.duration", String.valueOf(j2 - j));
        }
        hashMap.put("fl.session.message", str);
        C1050be.m19806a();
        C1050be.m19802b("Session Duration", hashMap);
    }
}
