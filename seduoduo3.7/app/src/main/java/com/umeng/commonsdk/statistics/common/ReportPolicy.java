package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.Defcon;

/* loaded from: classes2.dex */
public class ReportPolicy {

    /* loaded from: classes2.dex */
    public static class DebugPolicy extends ReportStrategy {

        /* renamed from: a */
        public final long f34763a = 15000;

        /* renamed from: b */
        public StatTracer f34764b;

        public DebugPolicy(StatTracer statTracer) {
            this.f34764b = statTracer;
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return System.currentTimeMillis() - UMEnvelopeBuild.m7097c(UMModuleRegister.m7073a()) >= 15000;
        }
    }

    /* loaded from: classes2.dex */
    public static class LatentPolicy extends ReportStrategy {

        /* renamed from: a */
        public long f34767a;

        /* renamed from: b */
        public long f34768b;

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return System.currentTimeMillis() - this.f34768b >= this.f34767a;
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6610a() {
            return System.currentTimeMillis() - this.f34768b < this.f34767a;
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportAtLaunch extends ReportStrategy {
        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return z;
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportByInterval extends ReportStrategy {

        /* renamed from: a */
        public static long f34769a = 90000;

        /* renamed from: b */
        public static long f34770b = 86400000;

        /* renamed from: c */
        public long f34771c;

        /* renamed from: d */
        public StatTracer f34772d;

        public ReportByInterval(StatTracer statTracer, long j) {
            this.f34772d = statTracer;
            m6614a(j);
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return z || System.currentTimeMillis() - UMEnvelopeBuild.m7097c(UMModuleRegister.m7073a()) >= this.f34771c;
        }

        /* renamed from: b */
        public long m6613b() {
            return this.f34771c;
        }

        /* renamed from: a */
        public void m6614a(long j) {
            if (j < f34769a || j > f34770b) {
                this.f34771c = f34769a;
            } else {
                this.f34771c = j;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportDaily extends ReportStrategy {

        /* renamed from: a */
        public long f34773a = 86400000;

        /* renamed from: b */
        public StatTracer f34774b;

        public ReportDaily(StatTracer statTracer) {
            this.f34774b = statTracer;
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return System.currentTimeMillis() - UMEnvelopeBuild.m7097c(UMModuleRegister.m7073a()) >= this.f34773a;
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportQuasiRealtime extends ReportStrategy {

        /* renamed from: a */
        public static long f34775a = 15000;

        /* renamed from: b */
        public static long f34776b = 90000;

        /* renamed from: c */
        public long f34777c;

        /* renamed from: a */
        public void m6612a(long j) {
            if (j < f34775a || j > f34776b) {
                this.f34777c = f34775a;
            } else {
                this.f34777c = j;
            }
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return true;
        }

        /* renamed from: b */
        public long m6611b() {
            return this.f34777c;
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportRealtime extends ReportStrategy {
        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportStrategy {
        /* renamed from: a */
        public boolean mo6610a() {
            return true;
        }

        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class ReportWifiOnly extends ReportStrategy {

        /* renamed from: a */
        public Context f34778a;

        public ReportWifiOnly(Context context) {
            this.f34778a = null;
            this.f34778a = context;
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return DeviceConfig.m6686C(this.f34778a);
        }
    }

    /* loaded from: classes2.dex */
    public static class SmartPolicy extends ReportStrategy {

        /* renamed from: a */
        public final long f34779a = 10800000;

        /* renamed from: b */
        public StatTracer f34780b;

        public SmartPolicy(StatTracer statTracer) {
            this.f34780b = statTracer;
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return System.currentTimeMillis() - UMEnvelopeBuild.m7097c(UMModuleRegister.m7073a()) >= 10800000;
        }
    }

    /* renamed from: a */
    public static boolean m6616a(int i) {
        if (!(i == 8 || i == 11)) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    /* loaded from: classes2.dex */
    public static class DefconPolicy extends ReportStrategy {

        /* renamed from: a */
        public Defcon f34765a;

        /* renamed from: b */
        public StatTracer f34766b;

        public DefconPolicy(StatTracer statTracer, Defcon defcon) {
            this.f34766b = statTracer;
            this.f34765a = defcon;
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6609a(boolean z) {
            return System.currentTimeMillis() - UMEnvelopeBuild.m7097c(UMModuleRegister.m7073a()) >= this.f34765a.m6481a();
        }

        /* renamed from: b */
        public boolean m6615b() {
            return System.currentTimeMillis() - UMEnvelopeBuild.m7098b(UMModuleRegister.m7073a()) >= this.f34765a.m6481a();
        }

        @Override // com.umeng.commonsdk.statistics.common.ReportPolicy.ReportStrategy
        /* renamed from: a */
        public boolean mo6610a() {
            return this.f34765a.m6478b();
        }
    }
}
