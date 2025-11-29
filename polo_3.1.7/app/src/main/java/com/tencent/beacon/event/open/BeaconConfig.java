package com.tencent.beacon.event.open;

import com.tencent.beacon.base.net.adapter.c;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public class BeaconConfig {

    /* renamed from: a  reason: collision with root package name */
    public final int f6169a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6170b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6171c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6172d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6173e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f6174f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f6175g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f6176h;

    /* renamed from: i  reason: collision with root package name */
    public final long f6177i;
    public final long j;
    public final c k;
    public String l;
    public String m;
    public boolean n;
    public boolean o;
    public boolean p;

    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: i  reason: collision with root package name */
        public ScheduledExecutorService f6186i;
        public c j;
        public long k;
        public long l;
        public String m;
        public String n;

        /* renamed from: a  reason: collision with root package name */
        public int f6178a = 10000;

        /* renamed from: b  reason: collision with root package name */
        public boolean f6179b = true;

        /* renamed from: c  reason: collision with root package name */
        public boolean f6180c = true;

        /* renamed from: d  reason: collision with root package name */
        public boolean f6181d = true;

        /* renamed from: e  reason: collision with root package name */
        public boolean f6182e = true;

        /* renamed from: f  reason: collision with root package name */
        public boolean f6183f = true;

        /* renamed from: g  reason: collision with root package name */
        public boolean f6184g = true;

        /* renamed from: h  reason: collision with root package name */
        public boolean f6185h = true;
        public boolean o = false;
        public boolean p = true;
        public boolean q = true;

        public Builder auditEnable(boolean z) {
            this.f6180c = z;
            return this;
        }

        public Builder bidEnable(boolean z) {
            this.f6181d = z;
            return this;
        }

        public BeaconConfig build() {
            ScheduledExecutorService scheduledExecutorService = this.f6186i;
            if (scheduledExecutorService != null) {
                com.tencent.beacon.a.b.a.a(scheduledExecutorService);
            }
            return new BeaconConfig(this.f6178a, this.f6179b, this.f6180c, this.f6181d, this.f6182e, this.f6183f, this.f6184g, this.f6185h, this.k, this.l, this.j, this.m, this.n, this.o, this.p, this.q);
        }

        public Builder collectAndroidIdEnable(boolean z) {
            this.f6184g = z;
            return this;
        }

        public Builder collectIMEIEnable(boolean z) {
            this.f6183f = z;
            return this;
        }

        public Builder collectMACEnable(boolean z) {
            this.f6182e = z;
            return this;
        }

        public Builder collectProcessInfoEnable(boolean z) {
            this.f6185h = z;
            return this;
        }

        public Builder eventReportEnable(boolean z) {
            this.f6179b = z;
            return this;
        }

        public Builder maxDBCount(int i2) {
            this.f6178a = i2;
            return this;
        }

        public Builder pagePathEnable(boolean z) {
            this.q = z;
            return this;
        }

        public Builder qmspEnable(boolean z) {
            this.p = z;
            return this;
        }

        public Builder setConfigHost(String str) {
            this.n = str;
            return this;
        }

        public Builder setExecutorService(ScheduledExecutorService scheduledExecutorService) {
            this.f6186i = scheduledExecutorService;
            return this;
        }

        public Builder setForceEnableAtta(boolean z) {
            this.o = z;
            return this;
        }

        public Builder setHttpAdapter(c cVar) {
            this.j = cVar;
            return this;
        }

        public Builder setNormalPollingTime(long j) {
            this.l = j;
            return this;
        }

        public Builder setRealtimePollingTime(long j) {
            this.k = j;
            return this;
        }

        public Builder setUploadHost(String str) {
            this.m = str;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getConfigHost() {
        return this.m;
    }

    public c getHttpAdapter() {
        return this.k;
    }

    public int getMaxDBCount() {
        return this.f6169a;
    }

    public long getNormalPollingTIme() {
        return this.j;
    }

    public long getRealtimePollingTime() {
        return this.f6177i;
    }

    public String getUploadHost() {
        return this.l;
    }

    public boolean isAuditEnable() {
        return this.f6171c;
    }

    public boolean isBidEnable() {
        return this.f6172d;
    }

    public boolean isCollectAndroidIdEnable() {
        return this.f6175g;
    }

    public boolean isCollectIMEIEnable() {
        return this.f6174f;
    }

    public boolean isCollectMACEnable() {
        return this.f6173e;
    }

    public boolean isCollectProcessInfoEnable() {
        return this.f6176h;
    }

    public boolean isEnableQmsp() {
        return this.o;
    }

    public boolean isEventReportEnable() {
        return this.f6170b;
    }

    public boolean isForceEnableAtta() {
        return this.n;
    }

    public boolean isPagePathEnable() {
        return this.p;
    }

    public String toString() {
        return "BeaconConfig{maxDBCount=" + this.f6169a + ", eventReportEnable=" + this.f6170b + ", auditEnable=" + this.f6171c + ", bidEnable=" + this.f6172d + ", collectMACEnable=" + this.f6173e + ", collectIMEIEnable=" + this.f6174f + ", collectAndroidIdEnable=" + this.f6175g + ", collectProcessInfoEnable=" + this.f6176h + ", realtimePollingTime=" + this.f6177i + ", normalPollingTIme=" + this.j + ", httpAdapter=" + this.k + ", enableQmsp=" + this.o + ", forceEnableAtta=" + this.n + ", configHost=" + this.n + ", uploadHost=" + this.n + '}';
    }

    public BeaconConfig(int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, long j, long j2, c cVar, String str, String str2, boolean z8, boolean z9, boolean z10) {
        this.f6169a = i2;
        this.f6170b = z;
        this.f6171c = z2;
        this.f6172d = z3;
        this.f6173e = z4;
        this.f6174f = z5;
        this.f6175g = z6;
        this.f6176h = z7;
        this.f6177i = j;
        this.j = j2;
        this.k = cVar;
        this.l = str;
        this.m = str2;
        this.n = z8;
        this.o = z9;
        this.p = z10;
    }
}
