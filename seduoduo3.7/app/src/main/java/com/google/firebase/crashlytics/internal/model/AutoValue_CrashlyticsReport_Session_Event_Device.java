package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Device extends CrashlyticsReport.Session.Event.Device {

    /* renamed from: a */
    public final Double f27252a;

    /* renamed from: b */
    public final int f27253b;

    /* renamed from: c */
    public final boolean f27254c;

    /* renamed from: d */
    public final int f27255d;

    /* renamed from: e */
    public final long f27256e;

    /* renamed from: f */
    public final long f27257f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Device.Builder {

        /* renamed from: a */
        public Double f27258a;

        /* renamed from: b */
        public Integer f27259b;

        /* renamed from: c */
        public Boolean f27260c;

        /* renamed from: d */
        public Integer f27261d;

        /* renamed from: e */
        public Long f27262e;

        /* renamed from: f */
        public Long f27263f;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Device.Builder mo15956a(Double d) {
            this.f27258a = d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Device.Builder mo15954b(int i) {
            this.f27261d = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Device.Builder mo15958a(int i) {
            this.f27259b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Device.Builder mo15953b(long j) {
            this.f27262e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Device.Builder mo15955a(boolean z) {
            this.f27260c = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Device.Builder mo15957a(long j) {
            this.f27263f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Device mo15959a() {
            String str = "";
            if (this.f27259b == null) {
                str = str + " batteryVelocity";
            }
            if (this.f27260c == null) {
                str = str + " proximityOn";
            }
            if (this.f27261d == null) {
                str = str + " orientation";
            }
            if (this.f27262e == null) {
                str = str + " ramUsed";
            }
            if (this.f27263f == null) {
                str = str + " diskUsed";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Device(this.f27258a, this.f27259b.intValue(), this.f27260c.booleanValue(), this.f27261d.intValue(), this.f27262e.longValue(), this.f27263f.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    @Nullable
    /* renamed from: b */
    public Double mo15965b() {
        return this.f27252a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* renamed from: c */
    public int mo15964c() {
        return this.f27253b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* renamed from: d */
    public long mo15963d() {
        return this.f27257f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* renamed from: e */
    public int mo15962e() {
        return this.f27255d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Device device = (CrashlyticsReport.Session.Event.Device) obj;
        Double d = this.f27252a;
        if (d != null ? d.equals(device.mo15965b()) : device.mo15965b() == null) {
            if (this.f27253b == device.mo15964c() && this.f27254c == device.mo15960g() && this.f27255d == device.mo15962e() && this.f27256e == device.mo15961f() && this.f27257f == device.mo15963d()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* renamed from: f */
    public long mo15961f() {
        return this.f27256e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    /* renamed from: g */
    public boolean mo15960g() {
        return this.f27254c;
    }

    public int hashCode() {
        Double d = this.f27252a;
        int hashCode = ((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.f27253b) * 1000003;
        int i = this.f27254c ? 1231 : 1237;
        long j = this.f27256e;
        long j2 = this.f27257f;
        return ((((((hashCode ^ i) * 1000003) ^ this.f27255d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f27252a + ", batteryVelocity=" + this.f27253b + ", proximityOn=" + this.f27254c + ", orientation=" + this.f27255d + ", ramUsed=" + this.f27256e + ", diskUsed=" + this.f27257f + "}";
    }

    public AutoValue_CrashlyticsReport_Session_Event_Device(@Nullable Double d, int i, boolean z, int i2, long j, long j2) {
        this.f27252a = d;
        this.f27253b = i;
        this.f27254c = z;
        this.f27255d = i2;
        this.f27256e = j;
        this.f27257f = j2;
    }
}
