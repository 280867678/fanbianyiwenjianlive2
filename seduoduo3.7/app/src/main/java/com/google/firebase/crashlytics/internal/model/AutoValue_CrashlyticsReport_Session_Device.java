package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Device extends CrashlyticsReport.Session.Device {

    /* renamed from: a */
    public final int f27168a;

    /* renamed from: b */
    public final String f27169b;

    /* renamed from: c */
    public final int f27170c;

    /* renamed from: d */
    public final long f27171d;

    /* renamed from: e */
    public final long f27172e;

    /* renamed from: f */
    public final boolean f27173f;

    /* renamed from: g */
    public final int f27174g;

    /* renamed from: h */
    public final String f27175h;

    /* renamed from: i */
    public final String f27176i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Device.Builder {

        /* renamed from: a */
        public Integer f27177a;

        /* renamed from: b */
        public String f27178b;

        /* renamed from: c */
        public Integer f27179c;

        /* renamed from: d */
        public Long f27180d;

        /* renamed from: e */
        public Long f27181e;

        /* renamed from: f */
        public Boolean f27182f;

        /* renamed from: g */
        public Integer f27183g;

        /* renamed from: h */
        public String f27184h;

        /* renamed from: i */
        public String f27185i;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Device.Builder mo16061a(int i) {
            this.f27177a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Device.Builder mo16055b(String str) {
            if (str != null) {
                this.f27178b = str;
                return this;
            }
            throw new NullPointerException("Null model");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: c */
        public CrashlyticsReport.Session.Device.Builder mo16054c(int i) {
            this.f27183g = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Device.Builder mo16060a(long j) {
            this.f27181e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: c */
        public CrashlyticsReport.Session.Device.Builder mo16053c(String str) {
            if (str != null) {
                this.f27185i = str;
                return this;
            }
            throw new NullPointerException("Null modelClass");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Device.Builder mo16058a(boolean z) {
            this.f27182f = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Device.Builder mo16057b(int i) {
            this.f27179c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Device.Builder mo16059a(String str) {
            if (str != null) {
                this.f27184h = str;
                return this;
            }
            throw new NullPointerException("Null manufacturer");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Device.Builder mo16056b(long j) {
            this.f27180d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Device mo16062a() {
            String str = "";
            if (this.f27177a == null) {
                str = str + " arch";
            }
            if (this.f27178b == null) {
                str = str + " model";
            }
            if (this.f27179c == null) {
                str = str + " cores";
            }
            if (this.f27180d == null) {
                str = str + " ram";
            }
            if (this.f27181e == null) {
                str = str + " diskSpace";
            }
            if (this.f27182f == null) {
                str = str + " simulator";
            }
            if (this.f27183g == null) {
                str = str + " state";
            }
            if (this.f27184h == null) {
                str = str + " manufacturer";
            }
            if (this.f27185i == null) {
                str = str + " modelClass";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Device(this.f27177a.intValue(), this.f27178b, this.f27179c.intValue(), this.f27180d.longValue(), this.f27181e.longValue(), this.f27182f.booleanValue(), this.f27183g.intValue(), this.f27184h, this.f27185i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    /* renamed from: b */
    public int mo16071b() {
        return this.f27168a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* renamed from: c */
    public int mo16070c() {
        return this.f27170c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* renamed from: d */
    public long mo16069d() {
        return this.f27172e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    /* renamed from: e */
    public String mo16068e() {
        return this.f27175h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Device device = (CrashlyticsReport.Session.Device) obj;
        return this.f27168a == device.mo16071b() && this.f27169b.equals(device.mo16067f()) && this.f27170c == device.mo16070c() && this.f27171d == device.mo16065h() && this.f27172e == device.mo16069d() && this.f27173f == device.mo16063j() && this.f27174g == device.mo16064i() && this.f27175h.equals(device.mo16068e()) && this.f27176i.equals(device.mo16066g());
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    /* renamed from: f */
    public String mo16067f() {
        return this.f27169b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    /* renamed from: g */
    public String mo16066g() {
        return this.f27176i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* renamed from: h */
    public long mo16065h() {
        return this.f27171d;
    }

    public int hashCode() {
        long j = this.f27171d;
        long j2 = this.f27172e;
        return ((((((((((((((((this.f27168a ^ 1000003) * 1000003) ^ this.f27169b.hashCode()) * 1000003) ^ this.f27170c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f27173f ? 1231 : 1237)) * 1000003) ^ this.f27174g) * 1000003) ^ this.f27175h.hashCode()) * 1000003) ^ this.f27176i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* renamed from: i */
    public int mo16064i() {
        return this.f27174g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    /* renamed from: j */
    public boolean mo16063j() {
        return this.f27173f;
    }

    public String toString() {
        return "Device{arch=" + this.f27168a + ", model=" + this.f27169b + ", cores=" + this.f27170c + ", ram=" + this.f27171d + ", diskSpace=" + this.f27172e + ", simulator=" + this.f27173f + ", state=" + this.f27174g + ", manufacturer=" + this.f27175h + ", modelClass=" + this.f27176i + "}";
    }

    public AutoValue_CrashlyticsReport_Session_Device(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f27168a = i;
        this.f27169b = str;
        this.f27170c = i2;
        this.f27171d = j;
        this.f27172e = j2;
        this.f27173f = z;
        this.f27174g = i3;
        this.f27175h = str2;
        this.f27176i = str3;
    }
}
