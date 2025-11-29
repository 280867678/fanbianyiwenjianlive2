package com.google.android.datatransport.cct.p336a;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzq;
import java.util.Arrays;

/* renamed from: com.google.android.datatransport.cct.a.zzi */
/* loaded from: classes.dex */
public final class zzi extends zzq {

    /* renamed from: a */
    public final long f13342a;

    /* renamed from: b */
    public final Integer f13343b;

    /* renamed from: c */
    public final long f13344c;

    /* renamed from: d */
    public final byte[] f13345d;

    /* renamed from: e */
    public final String f13346e;

    /* renamed from: f */
    public final long f13347f;

    /* renamed from: g */
    public final zzt f13348g;

    /* renamed from: com.google.android.datatransport.cct.a.zzi$zza */
    /* loaded from: classes.dex */
    static final class zza extends zzq.zza {

        /* renamed from: a */
        public Long f13349a;

        /* renamed from: b */
        public Integer f13350b;

        /* renamed from: c */
        public Long f13351c;

        /* renamed from: d */
        public byte[] f13352d;

        /* renamed from: e */
        public String f13353e;

        /* renamed from: f */
        public Long f13354f;

        /* renamed from: g */
        public zzt f13355g;

        @Override // com.google.android.datatransport.cct.p336a.zzq.zza
        /* renamed from: a */
        public zzq.zza mo31135a(long j) {
            this.f13349a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzq.zza
        /* renamed from: b */
        public zzq.zza mo31132b(long j) {
            this.f13351c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzq.zza
        /* renamed from: c */
        public zzq.zza mo31131c(long j) {
            this.f13354f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzq.zza
        /* renamed from: a */
        public zzq.zza mo31133a(@Nullable Integer num) {
            this.f13350b = num;
            return this;
        }

        /* renamed from: a */
        public zzq.zza m31154a(@Nullable byte[] bArr) {
            this.f13352d = bArr;
            return this;
        }

        /* renamed from: a */
        public zzq.zza m31155a(@Nullable String str) {
            this.f13353e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzq.zza
        /* renamed from: a */
        public zzq.zza mo31134a(@Nullable zzt zztVar) {
            this.f13355g = zztVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzq.zza
        /* renamed from: a */
        public zzq mo31136a() {
            String str = "";
            if (this.f13349a == null) {
                str = str + " eventTimeMs";
            }
            if (this.f13351c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f13354f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new zzi(this.f13349a.longValue(), this.f13350b, this.f13351c.longValue(), this.f13352d, this.f13353e, this.f13354f.longValue(), this.f13355g, null);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public /* synthetic */ zzi(long j, Integer num, long j2, byte[] bArr, String str, long j3, zzt zztVar, zzh zzhVar) {
        this.f13342a = j;
        this.f13343b = num;
        this.f13344c = j2;
        this.f13345d = bArr;
        this.f13346e = str;
        this.f13347f = j3;
        this.f13348g = zztVar;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    @Nullable
    /* renamed from: a */
    public Integer mo31145a() {
        return this.f13343b;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    /* renamed from: b */
    public long mo31142b() {
        return this.f13342a;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    /* renamed from: c */
    public long mo31141c() {
        return this.f13344c;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    @Nullable
    /* renamed from: d */
    public zzt mo31140d() {
        return this.f13348g;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    @Nullable
    /* renamed from: e */
    public byte[] mo31139e() {
        return this.f13345d;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        if (this.f13342a == zzqVar.mo31142b() && ((num = this.f13343b) != null ? num.equals(((zzi) zzqVar).f13343b) : ((zzi) zzqVar).f13343b == null) && this.f13344c == zzqVar.mo31141c()) {
            if (Arrays.equals(this.f13345d, zzqVar instanceof zzi ? ((zzi) zzqVar).f13345d : zzqVar.mo31139e()) && ((str = this.f13346e) != null ? str.equals(((zzi) zzqVar).f13346e) : ((zzi) zzqVar).f13346e == null) && this.f13347f == zzqVar.mo31137g()) {
                zzt zztVar = this.f13348g;
                if (zztVar == null) {
                    if (((zzi) zzqVar).f13348g == null) {
                        return true;
                    }
                } else if (zztVar.equals(((zzi) zzqVar).f13348g)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    @Nullable
    /* renamed from: f */
    public String mo31138f() {
        return this.f13346e;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzq
    /* renamed from: g */
    public long mo31137g() {
        return this.f13347f;
    }

    public int hashCode() {
        long j = this.f13342a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f13343b;
        int i2 = 0;
        int hashCode = num == null ? 0 : num.hashCode();
        long j2 = this.f13344c;
        int hashCode2 = (((((i ^ hashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f13345d)) * 1000003;
        String str = this.f13346e;
        int hashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f13347f;
        int i3 = (((hashCode2 ^ hashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        zzt zztVar = this.f13348g;
        if (zztVar != null) {
            i2 = zztVar.hashCode();
        }
        return i3 ^ i2;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f13342a + ", eventCode=" + this.f13343b + ", eventUptimeMs=" + this.f13344c + ", sourceExtension=" + Arrays.toString(this.f13345d) + ", sourceExtensionJsonProto3=" + this.f13346e + ", timezoneOffsetSeconds=" + this.f13347f + ", networkConnectionInfo=" + this.f13348g + "}";
    }
}
