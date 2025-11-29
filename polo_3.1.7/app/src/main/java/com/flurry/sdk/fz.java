package com.flurry.sdk;

import android.os.SystemClock;
import com.flurry.sdk.fy;
import com.flurry.sdk.gk;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class fz implements fy {

    /* renamed from: a  reason: collision with root package name */
    public Map<jo, jq> f2098a;

    /* renamed from: f  reason: collision with root package name */
    public AtomicBoolean f2103f;

    /* renamed from: g  reason: collision with root package name */
    public fx f2104g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2105h = false;

    /* renamed from: i  reason: collision with root package name */
    public Timer f2106i = null;
    public TimerTask j = null;

    /* renamed from: b  reason: collision with root package name */
    public long f2099b = Long.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public long f2100c = Long.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    public long f2101d = Long.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    public int f2102e = bd.BACKGROUND.f1607d;
    public b k = b.INACTIVE;

    /* renamed from: com.flurry.sdk.fz$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2109a = new int[b.values().length];

        static {
            try {
                f2109a[b.FOREGROUND_RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2109a[b.FOREGROUND_ENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2109a[b.BACKGROUND_RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2109a[b.BACKGROUND_ENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2109a[b.INACTIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            fz.this.b();
            fz fzVar = fz.this;
            be.a().b();
            if (fzVar.f2101d <= 0) {
                fzVar.f2101d = SystemClock.elapsedRealtime();
            }
            if (fz.a(fzVar.f2099b)) {
                fzVar.b(jg.a(fzVar.f2099b, fzVar.f2100c, fzVar.f2101d, fzVar.f2102e));
            } else {
                cy.a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            fy.a aVar = fy.a.REASON_SESSION_FINALIZE;
            fzVar.b(io.a(aVar.ordinal(), aVar.j));
            fzVar.a(false);
            fzVar.c();
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        INACTIVE,
        FOREGROUND_RUNNING,
        FOREGROUND_ENDING,
        BACKGROUND_RUNNING,
        BACKGROUND_ENDING
    }

    public fz(fx fxVar) {
        this.f2104g = fxVar;
        if (this.f2098a == null) {
            this.f2098a = new HashMap();
        }
        this.f2098a.clear();
        this.f2098a.put(jo.SESSION_INFO, null);
        this.f2098a.put(jo.APP_STATE, null);
        this.f2098a.put(jo.APP_INFO, null);
        this.f2098a.put(jo.REPORTED_ID, null);
        this.f2098a.put(jo.DEVICE_PROPERTIES, null);
        this.f2098a.put(jo.SESSION_ID, null);
        this.f2098a = this.f2098a;
        this.f2103f = new AtomicBoolean(false);
    }

    public static boolean a(long j) {
        return j > 0;
    }

    private void c(jq jqVar) {
        if (this.f2104g != null) {
            cy.a(3, "SessionRule", "Appending Frame:" + jqVar.e());
            this.f2104g.a(jqVar);
        }
    }

    private boolean d() {
        boolean z = true;
        for (Map.Entry<jo, jq> entry : this.f2098a.entrySet()) {
            if (entry.getValue() == null) {
                z = false;
            }
        }
        return z;
    }

    private void e() {
        if (this.f2099b <= 0) {
            cy.a(6, "SessionRule", "Finalize session " + this.f2099b);
            return;
        }
        b();
        be.a().b();
        this.f2101d = SystemClock.elapsedRealtime();
        if (a(this.f2099b)) {
            b(jg.a(this.f2099b, this.f2100c, this.f2101d, this.f2102e));
        } else {
            cy.a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        fy.a aVar = fy.a.REASON_SESSION_FINALIZE;
        b(io.a(aVar.ordinal(), aVar.j));
        a(false);
        c();
    }

    @Override // com.flurry.sdk.fy
    public final void a() {
        e();
    }

    public final void b(jq jqVar) {
        if (this.f2104g != null) {
            cy.a(3, "SessionRule", "Forwarding Frame:" + jqVar.e());
            this.f2104g.b(jqVar);
        }
    }

    @Override // com.flurry.sdk.fy
    public final void a(jq jqVar) {
        if (jqVar.a().equals(jo.FLUSH_FRAME)) {
            ip ipVar = (ip) jqVar.f();
            if (!fy.a.REASON_SESSION_FINALIZE.j.equals(ipVar.f2238b)) {
                if (!fy.a.REASON_STICKY_SET_COMPLETE.j.equals(ipVar.f2238b)) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    a(this.f2100c, elapsedRealtime, "Flush In Middle");
                    b(jg.a(this.f2099b, this.f2100c, elapsedRealtime, this.f2102e));
                }
                jq jqVar2 = this.f2098a.get(jo.SESSION_ID);
                if (jqVar2 != null) {
                    c(jqVar2);
                    return;
                }
                return;
            }
            return;
        }
        if (jqVar.a().equals(jo.REPORTING)) {
            gz gzVar = (gz) jqVar.f();
            int i2 = AnonymousClass2.f2109a[this.k.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                cy.a(6, "SessionRule", "Unreachable Code");
                            } else if (b(gzVar)) {
                                this.f2105h = gzVar.f2190f;
                                a(b.FOREGROUND_RUNNING);
                                a(gzVar);
                            } else if (c(gzVar)) {
                                a(b.BACKGROUND_RUNNING);
                                a(gzVar);
                            }
                        } else if (b(gzVar)) {
                            e();
                            a(b.FOREGROUND_RUNNING);
                            a(gzVar);
                        } else if (c(gzVar)) {
                            b();
                            this.f2101d = Long.MIN_VALUE;
                            a(b.BACKGROUND_RUNNING);
                        }
                    } else if (b(gzVar)) {
                        e();
                        a(b.FOREGROUND_RUNNING);
                        a(gzVar);
                    } else {
                        if (gzVar.f2185a.equals(bd.BACKGROUND) && gzVar.f2189e.equals(bc.SESSION_END)) {
                            b(gzVar.f2188d);
                            a(b.BACKGROUND_ENDING);
                        }
                    }
                } else if (b(gzVar)) {
                    b();
                    this.f2101d = Long.MIN_VALUE;
                    a(b.FOREGROUND_RUNNING);
                }
            } else if (gzVar.f2185a.equals(bd.FOREGROUND)) {
                if (this.f2105h && !gzVar.f2190f) {
                    this.f2105h = false;
                }
                if ((gzVar.f2185a.equals(bd.FOREGROUND) && gzVar.f2189e.equals(bc.SESSION_END)) && (this.f2105h || !gzVar.f2190f)) {
                    b(gzVar.f2188d);
                    a(b.FOREGROUND_ENDING);
                }
            }
        }
        if (jqVar.a().equals(jo.ANALYTICS_ERROR) && ((gl) jqVar.f()).f2148g == gk.a.UNRECOVERABLE_CRASH.f2136d) {
            b();
            this.f2101d = SystemClock.elapsedRealtime();
            if (a(this.f2099b)) {
                a(this.f2100c, this.f2101d, "Process Crash");
                b(jg.a(this.f2099b, this.f2100c, this.f2101d, this.f2102e));
            } else {
                cy.a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
        }
        if (jqVar.a().equals(jo.CCPA_DELETION)) {
            fy.a aVar = fy.a.REASON_DATA_DELETION;
            c(io.a(aVar.ordinal(), aVar.j));
        }
        jo a2 = jqVar.a();
        if (this.f2098a.containsKey(a2)) {
            cy.a(3, "SessionRule", "Adding Sticky Frame:" + jqVar.e());
            this.f2098a.put(a2, jqVar);
        }
        if (!this.f2103f.get() && d()) {
            this.f2103f.set(true);
            fy.a aVar2 = fy.a.REASON_STICKY_SET_COMPLETE;
            c(io.a(aVar2.ordinal(), aVar2.j));
            int b2 = fe.b("last_streaming_http_error_code", Integer.MIN_VALUE);
            String b3 = fe.b("last_streaming_http_error_message", "");
            String b4 = fe.b("last_streaming_http_report_identifier", "");
            if (b2 != Integer.MIN_VALUE) {
                dz.a(b2, b3, b4, false);
                fe.a("last_streaming_http_error_code");
                fe.a("last_streaming_http_error_message");
                fe.a("last_streaming_http_report_identifier");
            }
            int b5 = fe.b("last_legacy_http_error_code", Integer.MIN_VALUE);
            String b6 = fe.b("last_legacy_http_error_message", "");
            String b7 = fe.b("last_legacy_http_report_identifier", "");
            if (b5 != Integer.MIN_VALUE) {
                dz.a(b5, b6, b7, false);
                fe.a("last_legacy_http_error_code");
                fe.a("last_legacy_http_error_message");
                fe.a("last_legacy_http_report_identifier");
            }
            fe.a("last_streaming_session_id", this.f2099b);
            HashMap hashMap = new HashMap();
            hashMap.put("streaming.session.id", String.valueOf(this.f2099b));
            be.a();
            be.b("Session Ids", hashMap);
            be.a().b();
        } else if (this.f2103f.get() && jqVar.a().equals(jo.NOTIFICATION)) {
            be.a();
            be.b("Flush Token Refreshed", Collections.emptyMap());
            fy.a aVar3 = fy.a.REASON_PUSH_TOKEN_REFRESH;
            c(io.a(aVar3.ordinal(), aVar3.j));
        }
    }

    public final synchronized void b() {
        if (this.f2106i != null) {
            this.f2106i.cancel();
            this.f2106i = null;
        }
        if (this.j != null) {
            this.j.cancel();
            this.j = null;
        }
    }

    public final void c() {
        cy.a(3, "SessionRule", "Reset session rule");
        this.f2098a.put(jo.SESSION_ID, null);
        this.f2103f.set(false);
        this.f2099b = Long.MIN_VALUE;
        this.f2100c = Long.MIN_VALUE;
        this.f2101d = Long.MIN_VALUE;
        this.k = b.INACTIVE;
        this.f2105h = false;
    }

    public static boolean b(gz gzVar) {
        return gzVar.f2185a.equals(bd.FOREGROUND) && gzVar.f2189e.equals(bc.SESSION_START);
    }

    public static boolean c(gz gzVar) {
        return gzVar.f2185a.equals(bd.BACKGROUND) && gzVar.f2189e.equals(bc.SESSION_START);
    }

    private void b(long j) {
        b();
        this.f2101d = SystemClock.elapsedRealtime();
        if (a(this.f2099b)) {
            a(this.f2100c, this.f2101d, "Start Session Finalize Timer");
            c(jg.a(this.f2099b, this.f2100c, this.f2101d, this.f2102e));
        } else {
            cy.a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
        }
        c(j);
    }

    private synchronized void c(long j) {
        if (this.f2106i != null) {
            b();
        }
        this.f2106i = new Timer("FlurrySessionTimer");
        this.j = new a();
        this.f2106i.schedule(this.j, j);
    }

    private void a(b bVar) {
        if (this.k.equals(bVar)) {
            cy.a(3, "SessionRule", "Invalid state transition.");
            return;
        }
        cy.a(3, "SessionRule", "Previous session state: " + this.k.name());
        this.k = bVar;
        cy.a(3, "SessionRule", "Current session state: " + this.k.name());
    }

    private void a(gz gzVar) {
        if (!gzVar.f2189e.equals(bc.SESSION_START)) {
            cy.a(3, "SessionRule", "Only generate session id during session start");
        } else if (this.f2099b == Long.MIN_VALUE && this.f2098a.get(jo.SESSION_ID) == null) {
            cy.a(3, "SessionRule", "Generating Session Id:" + gzVar.f2186b);
            this.f2099b = gzVar.f2186b;
            this.f2100c = SystemClock.elapsedRealtime();
            this.f2102e = gzVar.f2185a.f1607d == 1 ? 2 : 0;
            if (a(this.f2099b)) {
                a(this.f2100c, this.f2101d, "Generate Session Id");
                c(jg.a(this.f2099b, this.f2100c, this.f2101d, this.f2102e));
            } else {
                cy.a(6, "SessionRule", "Session id is invalid. Not appending this session id frame.");
            }
            a(true);
        }
    }

    public final void a(final boolean z) {
        fx fxVar = this.f2104g;
        if (fxVar != null) {
            fxVar.a(new eb() { // from class: com.flurry.sdk.fz.1
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    if (z) {
                        bb bbVar = n.a().k;
                        fz fzVar = fz.this;
                        bbVar.a(fzVar.f2099b, fzVar.f2100c);
                    }
                    bb bbVar2 = n.a().k;
                    bbVar2.f1582d.set(z);
                }
            });
        }
    }

    public static void a(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.session.elapsed.start.time", String.valueOf(j));
        if (j2 != Long.MIN_VALUE) {
            hashMap.put("fl.session.elapsed.end.time", String.valueOf(j2));
            hashMap.put("fl.session.duration", String.valueOf(j2 - j));
        }
        hashMap.put("fl.session.message", str);
        be.a();
        be.b("Session Duration", hashMap);
    }
}
