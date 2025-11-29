package tencent.p740x3;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p676v1.C5708a;
import tencent.p740x3.AbstractC6494m3;
import tencent.p740x3.C6621v3;

/* renamed from: tencent.x3.n3 */
/* loaded from: classes.dex */
public final class C6511n3 implements AbstractC6494m3 {

    /* renamed from: a */
    public Map<EnumC6626v6, AbstractC6642w6> f24452a;

    /* renamed from: b */
    public AtomicBoolean f24453b;

    /* renamed from: c */
    public AbstractC6485l3 f24454c;

    /* renamed from: d */
    public boolean f24455d = false;

    /* renamed from: e */
    public Timer f24456e = null;

    /* renamed from: f */
    public TimerTask f24457f = null;

    /* renamed from: g */
    public long f24458g = Long.MIN_VALUE;

    /* renamed from: h */
    public long f24459h = Long.MIN_VALUE;

    /* renamed from: i */
    public long f24460i = Long.MIN_VALUE;

    /* renamed from: j */
    public int f24461j = EnumC6524o0.BACKGROUND.f24488d;

    /* renamed from: k */
    public EnumC6515d f24462k = EnumC6515d.INACTIVE;

    /* renamed from: tencent.x3.n3$a */
    /* loaded from: classes.dex */
    public class C6512a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ boolean f24463a;

        public C6512a(boolean z) {
            this.f24463a = z;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            if (this.f24463a) {
                C6456j0 j0Var = C6469j7.m1580a().f24363k;
                C6511n3 n3Var = C6511n3.this;
                long j = n3Var.f24458g;
                long j2 = n3Var.f24459h;
                j0Var.f24331j.set(j);
                j0Var.f24332k.set(j2);
                if (!j0Var.f24336o.isEmpty()) {
                    new Handler(Looper.getMainLooper()).post(new C6471k0(j0Var, new ArrayList(j0Var.f24336o)));
                }
            }
            C6456j0 j0Var2 = C6469j7.m1580a().f24363k;
            j0Var2.f24333l.set(this.f24463a);
        }
    }

    /* renamed from: tencent.x3.n3$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6513b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24465a;

        static {
            EnumC6515d.values();
            int[] iArr = new int[5];
            f24465a = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24465a[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24465a[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24465a[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24465a[0] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: tencent.x3.n3$c */
    /* loaded from: classes.dex */
    public class C6514c extends TimerTask {
        public C6514c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            C6511n3.this.m1558g();
            C6511n3 n3Var = C6511n3.this;
            synchronized (C6537p0.m1545a()) {
            }
            if (n3Var.f24460i <= 0) {
                n3Var.f24460i = SystemClock.elapsedRealtime();
            }
            if (C6511n3.m1559f(n3Var.f24458g)) {
                n3Var.m1556i(C6518n6.m1550a(n3Var.f24458g, n3Var.f24459h, n3Var.f24460i, n3Var.f24461j));
            }
            n3Var.m1556i(C6612u5.m1512a(3, AbstractC6494m3.EnumC6495a.REASON_SESSION_FINALIZE.f24419j));
            n3Var.m1560e(false);
            n3Var.m1554k();
        }
    }

    /* renamed from: tencent.x3.n3$d */
    /* loaded from: classes.dex */
    public enum EnumC6515d {
        INACTIVE,
        FOREGROUND_RUNNING,
        FOREGROUND_ENDING,
        BACKGROUND_RUNNING,
        BACKGROUND_ENDING
    }

    public C6511n3(AbstractC6485l3 l3Var) {
        this.f24454c = l3Var;
        if (this.f24452a == null) {
            this.f24452a = new HashMap();
        }
        this.f24452a.clear();
        this.f24452a.put(EnumC6626v6.SESSION_INFO, null);
        this.f24452a.put(EnumC6626v6.APP_STATE, null);
        this.f24452a.put(EnumC6626v6.APP_INFO, null);
        this.f24452a.put(EnumC6626v6.REPORTED_ID, null);
        this.f24452a.put(EnumC6626v6.DEVICE_PROPERTIES, null);
        this.f24452a.put(EnumC6626v6.SESSION_ID, null);
        this.f24452a = this.f24452a;
        this.f24453b = new AtomicBoolean(false);
    }

    /* renamed from: b */
    public static void m1563b(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.session.elapsed.start.time", String.valueOf(j));
        if (j2 != Long.MIN_VALUE) {
            hashMap.put("fl.session.elapsed.end.time", String.valueOf(j2));
            hashMap.put("fl.session.duration", String.valueOf(j2 - j));
        }
        hashMap.put("fl.session.message", str);
        C6537p0.m1545a();
    }

    /* renamed from: f */
    public static boolean m1559f(long j) {
        return j > 0;
    }

    /* renamed from: j */
    public static boolean m1555j(C6449i4 i4Var) {
        return i4Var.f24315b.equals(EnumC6524o0.FOREGROUND) && i4Var.f24319f.equals(EnumC6504n0.SESSION_START);
    }

    /* renamed from: m */
    public static boolean m1552m(C6449i4 i4Var) {
        return i4Var.f24315b.equals(EnumC6524o0.BACKGROUND) && i4Var.f24319f.equals(EnumC6504n0.SESSION_START);
    }

    @Override // tencent.p740x3.AbstractC6494m3
    /* renamed from: a */
    public final void mo1564a(AbstractC6642w6 w6Var) {
        EnumC6515d dVar = EnumC6515d.BACKGROUND_RUNNING;
        EnumC6504n0 n0Var = EnumC6504n0.SESSION_END;
        AbstractC6494m3.EnumC6495a aVar = AbstractC6494m3.EnumC6495a.REASON_STICKY_SET_COMPLETE;
        EnumC6515d dVar2 = EnumC6515d.FOREGROUND_RUNNING;
        if (w6Var.mo1464a().equals(EnumC6626v6.FLUSH_FRAME)) {
            C6625v5 v5Var = (C6625v5) w6Var.mo1489f();
            if (!AbstractC6494m3.EnumC6495a.REASON_SESSION_FINALIZE.f24419j.equals(v5Var.f24720c)) {
                if (!aVar.f24419j.equals(v5Var.f24720c)) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    m1563b(this.f24459h, elapsedRealtime, "Flush In Middle");
                    m1556i(C6518n6.m1550a(this.f24458g, this.f24459h, elapsedRealtime, this.f24461j));
                }
                AbstractC6642w6 w6Var2 = this.f24452a.get(EnumC6626v6.SESSION_ID);
                if (w6Var2 != null) {
                    m1553l(w6Var2);
                    return;
                }
                return;
            }
            return;
        }
        if (w6Var.mo1464a().equals(EnumC6626v6.REPORTING)) {
            C6449i4 i4Var = (C6449i4) w6Var.mo1489f();
            int i = C6513b.f24465a[this.f24462k.ordinal()];
            if (i == 1) {
                EnumC6524o0 o0Var = i4Var.f24315b;
                EnumC6524o0 o0Var2 = EnumC6524o0.FOREGROUND;
                if (o0Var.equals(o0Var2)) {
                    if (this.f24455d && !i4Var.f24320g) {
                        this.f24455d = false;
                    }
                    if ((i4Var.f24315b.equals(o0Var2) && i4Var.f24319f.equals(n0Var)) && (this.f24455d || !i4Var.f24320g)) {
                        m1557h(i4Var.f24318e);
                        m1562c(EnumC6515d.FOREGROUND_ENDING);
                    }
                }
            } else if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (m1555j(i4Var)) {
                                this.f24455d = i4Var.f24320g;
                                m1562c(dVar2);
                                m1561d(i4Var);
                            } else if (m1552m(i4Var)) {
                                m1562c(dVar);
                                m1561d(i4Var);
                            }
                        }
                    } else if (m1555j(i4Var)) {
                        m1551n();
                        m1562c(dVar2);
                        m1561d(i4Var);
                    } else if (m1552m(i4Var)) {
                        m1558g();
                        this.f24460i = Long.MIN_VALUE;
                        m1562c(dVar);
                    }
                } else if (m1555j(i4Var)) {
                    m1551n();
                    m1562c(dVar2);
                    m1561d(i4Var);
                } else if (i4Var.f24315b.equals(EnumC6524o0.BACKGROUND) && i4Var.f24319f.equals(n0Var)) {
                    m1557h(i4Var.f24318e);
                    m1562c(EnumC6515d.BACKGROUND_ENDING);
                }
            } else if (m1555j(i4Var)) {
                m1558g();
                this.f24460i = Long.MIN_VALUE;
                m1562c(dVar2);
            }
        }
        if (w6Var.mo1464a().equals(EnumC6626v6.ANALYTICS_ERROR) && ((C6639w3) w6Var.mo1489f()).f24804h == C6621v3.EnumC6622a.UNRECOVERABLE_CRASH.f24713d) {
            m1558g();
            this.f24460i = SystemClock.elapsedRealtime();
            if (m1559f(this.f24458g)) {
                m1563b(this.f24459h, this.f24460i, "Process Crash");
                m1556i(C6518n6.m1550a(this.f24458g, this.f24459h, this.f24460i, this.f24461j));
            }
        }
        if (w6Var.mo1464a().equals(EnumC6626v6.CCPA_DELETION)) {
            m1553l(C6612u5.m1512a(8, AbstractC6494m3.EnumC6495a.REASON_DATA_DELETION.f24419j));
        }
        EnumC6626v6 a = w6Var.mo1464a();
        if (this.f24452a.containsKey(a)) {
            w6Var.mo1493b();
            this.f24452a.put(a, w6Var);
        }
        if (!this.f24453b.get()) {
            boolean z = true;
            for (Map.Entry<EnumC6626v6, AbstractC6642w6> entry : this.f24452a.entrySet()) {
                if (entry.getValue() == null) {
                    z = false;
                }
            }
            if (z) {
                this.f24453b.set(true);
                m1553l(C6612u5.m1512a(1, aVar.f24419j));
                int t = C5708a.m2869t("last_streaming_http_error_code", Integer.MIN_VALUE);
                String x = C5708a.m2861x("last_streaming_http_error_message", "");
                String x2 = C5708a.m2861x("last_streaming_http_report_identifier", "");
                if (t != Integer.MIN_VALUE) {
                    C5708a.m2893h(t, x, x2, false);
                    C5708a.m2889j("last_streaming_http_error_code");
                    C5708a.m2889j("last_streaming_http_error_message");
                    C5708a.m2889j("last_streaming_http_report_identifier");
                }
                int t2 = C5708a.m2869t("last_legacy_http_error_code", Integer.MIN_VALUE);
                String x3 = C5708a.m2861x("last_legacy_http_error_message", "");
                String x4 = C5708a.m2861x("last_legacy_http_report_identifier", "");
                if (t2 != Integer.MIN_VALUE) {
                    C5708a.m2893h(t2, x3, x4, false);
                    C5708a.m2889j("last_legacy_http_error_code");
                    C5708a.m2889j("last_legacy_http_error_message");
                    C5708a.m2889j("last_legacy_http_report_identifier");
                }
                C5708a.m2885l("last_streaming_session_id", this.f24458g);
                new HashMap().put("streaming.session.id", String.valueOf(this.f24458g));
                C6537p0.m1545a();
                synchronized (C6537p0.m1545a()) {
                }
                return;
            }
        }
        if (this.f24453b.get() && w6Var.mo1464a().equals(EnumC6626v6.NOTIFICATION)) {
            C6537p0.m1545a();
            Collections.emptyMap();
            m1553l(C6612u5.m1512a(7, AbstractC6494m3.EnumC6495a.REASON_PUSH_TOKEN_REFRESH.f24419j));
        }
    }

    /* renamed from: c */
    public final void m1562c(EnumC6515d dVar) {
        if (!this.f24462k.equals(dVar)) {
            this.f24462k.name();
            this.f24462k = dVar;
            dVar.name();
        }
    }

    /* renamed from: d */
    public final void m1561d(C6449i4 i4Var) {
        if (i4Var.f24319f.equals(EnumC6504n0.SESSION_START) && this.f24458g == Long.MIN_VALUE && this.f24452a.get(EnumC6626v6.SESSION_ID) == null) {
            this.f24458g = i4Var.f24316c;
            this.f24459h = SystemClock.elapsedRealtime();
            this.f24461j = i4Var.f24315b.f24488d == 1 ? 2 : 0;
            if (m1559f(this.f24458g)) {
                m1563b(this.f24459h, this.f24460i, "Generate Session Id");
                m1553l(C6518n6.m1550a(this.f24458g, this.f24459h, this.f24460i, this.f24461j));
            }
            m1560e(true);
        }
    }

    /* renamed from: e */
    public final void m1560e(boolean z) {
        AbstractC6485l3 l3Var = this.f24454c;
        if (l3Var != null) {
            C6348b3.this.mo1542e(new C6512a(z));
        }
    }

    /* renamed from: g */
    public final synchronized void m1558g() {
        Timer timer = this.f24456e;
        if (timer != null) {
            timer.cancel();
            this.f24456e = null;
        }
        TimerTask timerTask = this.f24457f;
        if (timerTask != null) {
            timerTask.cancel();
            this.f24457f = null;
        }
    }

    /* renamed from: h */
    public final void m1557h(long j) {
        m1558g();
        this.f24460i = SystemClock.elapsedRealtime();
        if (m1559f(this.f24458g)) {
            m1563b(this.f24459h, this.f24460i, "Start Session Finalize Timer");
            m1553l(C6518n6.m1550a(this.f24458g, this.f24459h, this.f24460i, this.f24461j));
        }
        synchronized (this) {
            if (this.f24456e != null) {
                m1558g();
            }
            this.f24456e = new Timer("FlurrySessionTimer");
            C6514c cVar = new C6514c();
            this.f24457f = cVar;
            this.f24456e.schedule(cVar, j);
        }
    }

    /* renamed from: i */
    public final void m1556i(AbstractC6642w6 w6Var) {
        if (this.f24454c != null) {
            ((AbstractC6613u6) w6Var).mo1493b();
            C6348b3.this.m1608o(w6Var);
        }
    }

    /* renamed from: k */
    public final void m1554k() {
        this.f24452a.put(EnumC6626v6.SESSION_ID, null);
        this.f24453b.set(false);
        this.f24458g = Long.MIN_VALUE;
        this.f24459h = Long.MIN_VALUE;
        this.f24460i = Long.MIN_VALUE;
        this.f24462k = EnumC6515d.INACTIVE;
        this.f24455d = false;
    }

    /* renamed from: l */
    public final void m1553l(AbstractC6642w6 w6Var) {
        if (this.f24454c != null) {
            w6Var.mo1493b();
            C6348b3.this.m1610m(w6Var);
        }
    }

    /* renamed from: n */
    public final void m1551n() {
        if (this.f24458g > 0) {
            m1558g();
            synchronized (C6537p0.m1545a()) {
            }
            this.f24460i = SystemClock.elapsedRealtime();
            if (m1559f(this.f24458g)) {
                m1556i(C6518n6.m1550a(this.f24458g, this.f24459h, this.f24460i, this.f24461j));
            }
            m1556i(C6612u5.m1512a(3, AbstractC6494m3.EnumC6495a.REASON_SESSION_FINALIZE.f24419j));
            m1560e(false);
            m1554k();
        }
    }
}
