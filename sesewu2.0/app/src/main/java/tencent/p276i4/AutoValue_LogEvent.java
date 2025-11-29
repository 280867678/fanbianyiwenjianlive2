package tencent.p276i4;

import java.util.Arrays;
import tencent.p276i4.LogEvent;
import tencent.p583s1.outline;

/* renamed from: tencent.i4.k */
/* loaded from: classes.dex */
public final class AutoValue_LogEvent extends LogEvent {

    /* renamed from: a */
    public final long f10563a;

    /* renamed from: b */
    public final Integer f10564b;

    /* renamed from: c */
    public final long f10565c;

    /* renamed from: d */
    public final byte[] f10566d;

    /* renamed from: e */
    public final String f10567e;

    /* renamed from: f */
    public final long f10568f;

    /* renamed from: g */
    public final NetworkConnectionInfo f10569g;

    /* compiled from: AutoValue_LogEvent.java */
    /* renamed from: tencent.i4.k$b */
    /* loaded from: classes.dex */
    public static final class C2364b extends LogEvent.AbstractC2368a {

        /* renamed from: a */
        public Long f10570a;

        /* renamed from: b */
        public Integer f10571b;

        /* renamed from: c */
        public Long f10572c;

        /* renamed from: d */
        public byte[] f10573d;

        /* renamed from: e */
        public String f10574e;

        /* renamed from: f */
        public Long f10575f;

        /* renamed from: g */
        public NetworkConnectionInfo f10576g;
    }

    public AutoValue_LogEvent(long j, Integer num, long j2, byte[] bArr, String str, long j3, NetworkConnectionInfo tVar, C2363a aVar) {
        this.f10563a = j;
        this.f10564b = num;
        this.f10565c = j2;
        this.f10566d = bArr;
        this.f10567e = str;
        this.f10568f = j3;
        this.f10569g = tVar;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: a */
    public Integer mo8184a() {
        return this.f10564b;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: b */
    public long mo8183b() {
        return this.f10563a;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: c */
    public long mo8182c() {
        return this.f10565c;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: d */
    public NetworkConnectionInfo mo8181d() {
        return this.f10569g;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: e */
    public byte[] mo8180e() {
        return this.f10566d;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogEvent)) {
            return false;
        }
        LogEvent qVar = (LogEvent) obj;
        if (this.f10563a == qVar.mo8183b() && ((num = this.f10564b) != null ? num.equals(qVar.mo8184a()) : qVar.mo8184a() == null) && this.f10565c == qVar.mo8182c()) {
            if (Arrays.equals(this.f10566d, qVar instanceof AutoValue_LogEvent ? ((AutoValue_LogEvent) qVar).f10566d : qVar.mo8180e()) && ((str = this.f10567e) != null ? str.equals(qVar.mo8179f()) : qVar.mo8179f() == null) && this.f10568f == qVar.mo8178g()) {
                NetworkConnectionInfo tVar = this.f10569g;
                if (tVar == null) {
                    if (qVar.mo8181d() == null) {
                        return true;
                    }
                } else if (tVar.equals(qVar.mo8181d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: f */
    public String mo8179f() {
        return this.f10567e;
    }

    @Override // tencent.p276i4.LogEvent
    /* renamed from: g */
    public long mo8178g() {
        return this.f10568f;
    }

    public int hashCode() {
        long j = this.f10563a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f10564b;
        int i2 = 0;
        int hashCode = num == null ? 0 : num.hashCode();
        long j2 = this.f10565c;
        int hashCode2 = (((((i ^ hashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f10566d)) * 1000003;
        String str = this.f10567e;
        int hashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f10568f;
        int i3 = (((hashCode2 ^ hashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        NetworkConnectionInfo tVar = this.f10569g;
        if (tVar != null) {
            i2 = tVar.hashCode();
        }
        return i3 ^ i2;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LogEvent{eventTimeMs=");
        T.append(this.f10563a);
        T.append(", eventCode=");
        T.append(this.f10564b);
        T.append(", eventUptimeMs=");
        T.append(this.f10565c);
        T.append(", sourceExtension=");
        T.append(Arrays.toString(this.f10566d));
        T.append(", sourceExtensionJsonProto3=");
        T.append(this.f10567e);
        T.append(", timezoneOffsetSeconds=");
        T.append(this.f10568f);
        T.append(", networkConnectionInfo=");
        T.append(this.f10569g);
        T.append("}");
        return T.toString();
    }
}
