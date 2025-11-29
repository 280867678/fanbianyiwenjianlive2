package com.tencent.beacon.event.open;

import com.tencent.beacon.base.net.adapter.NetAdapter;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public class BeaconConfig {

    /* renamed from: a */
    public final int f10106a;

    /* renamed from: b */
    public final boolean f10107b;

    /* renamed from: c */
    public final boolean f10108c;

    /* renamed from: d */
    public final boolean f10109d;

    /* renamed from: e */
    public final boolean f10110e;

    /* renamed from: f */
    public final boolean f10111f;

    /* renamed from: g */
    public final boolean f10112g;

    /* renamed from: h */
    public final boolean f10113h;

    /* renamed from: i */
    public final long f10114i;

    /* renamed from: j */
    public final long f10115j;

    /* renamed from: k */
    public final NetAdapter f10116k;

    /* renamed from: l */
    public String f10117l;

    /* renamed from: m */
    public String f10118m;

    /* renamed from: n */
    public boolean f10119n;

    /* renamed from: o */
    public boolean f10120o;

    /* renamed from: p */
    public boolean f10121p;

    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: i */
        public ScheduledExecutorService f10130i;

        /* renamed from: j */
        public NetAdapter f10131j;

        /* renamed from: k */
        public long f10132k;

        /* renamed from: l */
        public long f10133l;

        /* renamed from: m */
        public String f10134m;

        /* renamed from: n */
        public String f10135n;

        /* renamed from: a */
        public int f10122a = 10000;

        /* renamed from: b */
        public boolean f10123b = true;

        /* renamed from: c */
        public boolean f10124c = true;

        /* renamed from: d */
        public boolean f10125d = true;

        /* renamed from: e */
        public boolean f10126e = true;

        /* renamed from: f */
        public boolean f10127f = true;

        /* renamed from: g */
        public boolean f10128g = true;

        /* renamed from: h */
        public boolean f10129h = true;

        /* renamed from: o */
        public boolean f10136o = false;

        /* renamed from: p */
        public boolean f10137p = true;

        /* renamed from: q */
        public boolean f10138q = true;

        public Builder auditEnable(boolean z) {
            this.f10124c = z;
            return this;
        }

        public Builder bidEnable(boolean z) {
            this.f10125d = z;
            return this;
        }

        public BeaconConfig build() {
            ScheduledExecutorService scheduledExecutorService = this.f10130i;
            if (scheduledExecutorService != null) {
                AbsAsyncTask.m13062a(scheduledExecutorService);
            }
            return new BeaconConfig(this.f10122a, this.f10123b, this.f10124c, this.f10125d, this.f10126e, this.f10127f, this.f10128g, this.f10129h, this.f10132k, this.f10133l, this.f10131j, this.f10134m, this.f10135n, this.f10136o, this.f10137p, this.f10138q);
        }

        public Builder collectAndroidIdEnable(boolean z) {
            this.f10128g = z;
            return this;
        }

        public Builder collectIMEIEnable(boolean z) {
            this.f10127f = z;
            return this;
        }

        public Builder collectMACEnable(boolean z) {
            this.f10126e = z;
            return this;
        }

        public Builder collectProcessInfoEnable(boolean z) {
            this.f10129h = z;
            return this;
        }

        public Builder eventReportEnable(boolean z) {
            this.f10123b = z;
            return this;
        }

        public Builder maxDBCount(int i) {
            this.f10122a = i;
            return this;
        }

        public Builder pagePathEnable(boolean z) {
            this.f10138q = z;
            return this;
        }

        public Builder qmspEnable(boolean z) {
            this.f10137p = z;
            return this;
        }

        public Builder setConfigHost(String str) {
            this.f10135n = str;
            return this;
        }

        public Builder setExecutorService(ScheduledExecutorService scheduledExecutorService) {
            this.f10130i = scheduledExecutorService;
            return this;
        }

        public Builder setForceEnableAtta(boolean z) {
            this.f10136o = z;
            return this;
        }

        public Builder setHttpAdapter(NetAdapter cVar) {
            this.f10131j = cVar;
            return this;
        }

        public Builder setNormalPollingTime(long j) {
            this.f10133l = j;
            return this;
        }

        public Builder setRealtimePollingTime(long j) {
            this.f10132k = j;
            return this;
        }

        public Builder setUploadHost(String str) {
            this.f10134m = str;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getConfigHost() {
        return this.f10118m;
    }

    public NetAdapter getHttpAdapter() {
        return this.f10116k;
    }

    public int getMaxDBCount() {
        return this.f10106a;
    }

    public long getNormalPollingTIme() {
        return this.f10115j;
    }

    public long getRealtimePollingTime() {
        return this.f10114i;
    }

    public String getUploadHost() {
        return this.f10117l;
    }

    public boolean isAuditEnable() {
        return this.f10108c;
    }

    public boolean isBidEnable() {
        return this.f10109d;
    }

    public boolean isCollectAndroidIdEnable() {
        return this.f10112g;
    }

    public boolean isCollectIMEIEnable() {
        return this.f10111f;
    }

    public boolean isCollectMACEnable() {
        return this.f10110e;
    }

    public boolean isCollectProcessInfoEnable() {
        return this.f10113h;
    }

    public boolean isEnableQmsp() {
        return this.f10120o;
    }

    public boolean isEventReportEnable() {
        return this.f10107b;
    }

    public boolean isForceEnableAtta() {
        return this.f10119n;
    }

    public boolean isPagePathEnable() {
        return this.f10121p;
    }

    public String toString() {
        return "BeaconConfig{maxDBCount=" + this.f10106a + ", eventReportEnable=" + this.f10107b + ", auditEnable=" + this.f10108c + ", bidEnable=" + this.f10109d + ", collectMACEnable=" + this.f10110e + ", collectIMEIEnable=" + this.f10111f + ", collectAndroidIdEnable=" + this.f10112g + ", collectProcessInfoEnable=" + this.f10113h + ", realtimePollingTime=" + this.f10114i + ", normalPollingTIme=" + this.f10115j + ", httpAdapter=" + this.f10116k + ", enableQmsp=" + this.f10120o + ", forceEnableAtta=" + this.f10119n + ", configHost=" + this.f10119n + ", uploadHost=" + this.f10119n + '}';
    }

    public BeaconConfig(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, long j, long j2, NetAdapter cVar, String str, String str2, boolean z8, boolean z9, boolean z10) {
        this.f10106a = i;
        this.f10107b = z;
        this.f10108c = z2;
        this.f10109d = z3;
        this.f10110e = z4;
        this.f10111f = z5;
        this.f10112g = z6;
        this.f10113h = z7;
        this.f10114i = j;
        this.f10115j = j2;
        this.f10116k = cVar;
        this.f10117l = str;
        this.f10118m = str2;
        this.f10119n = z8;
        this.f10120o = z9;
        this.f10121p = z10;
    }
}
