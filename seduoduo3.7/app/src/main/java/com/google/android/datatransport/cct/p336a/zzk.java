package com.google.android.datatransport.cct.p336a;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzr;
import java.util.List;

/* renamed from: com.google.android.datatransport.cct.a.zzk */
/* loaded from: classes.dex */
public final class zzk extends zzr {

    /* renamed from: a */
    public final long f13356a;

    /* renamed from: b */
    public final long f13357b;

    /* renamed from: c */
    public final zzp f13358c;

    /* renamed from: d */
    public final Integer f13359d;

    /* renamed from: e */
    public final String f13360e;

    /* renamed from: f */
    public final List<zzq> f13361f;

    /* renamed from: g */
    public final zzu f13362g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.datatransport.cct.a.zzk$zza */
    /* loaded from: classes.dex */
    public static final class zza extends zzr.zza {

        /* renamed from: a */
        public Long f13363a;

        /* renamed from: b */
        public Long f13364b;

        /* renamed from: c */
        public zzp f13365c;

        /* renamed from: d */
        public Integer f13366d;

        /* renamed from: e */
        public String f13367e;

        /* renamed from: f */
        public List<zzq> f13368f;

        /* renamed from: g */
        public zzu f13369g;

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr.zza mo31120a(long j) {
            this.f13363a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: b */
        public zzr.zza mo31114b(long j) {
            this.f13364b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr.zza mo31119a(@Nullable zzp zzpVar) {
            this.f13365c = zzpVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr.zza mo31117a(@Nullable Integer num) {
            this.f13366d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr.zza mo31116a(@Nullable String str) {
            this.f13367e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr.zza mo31115a(@Nullable List<zzq> list) {
            this.f13368f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr.zza mo31118a(@Nullable zzu zzuVar) {
            this.f13369g = zzuVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzr.zza
        /* renamed from: a */
        public zzr mo31122a() {
            String str = "";
            if (this.f13363a == null) {
                str = str + " requestTimeMs";
            }
            if (this.f13364b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new zzk(this.f13363a.longValue(), this.f13364b.longValue(), this.f13365c, this.f13366d, this.f13367e, this.f13368f, this.f13369g, null);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public /* synthetic */ zzk(long j, long j2, zzp zzpVar, Integer num, String str, List list, zzu zzuVar, zzj zzjVar) {
        this.f13356a = j;
        this.f13357b = j2;
        this.f13358c = zzpVar;
        this.f13359d = num;
        this.f13360e = str;
        this.f13361f = list;
        this.f13362g = zzuVar;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    @Nullable
    /* renamed from: b */
    public zzp mo31129b() {
        return this.f13358c;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    @Nullable
    /* renamed from: c */
    public List<zzq> mo31128c() {
        return this.f13361f;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    @Nullable
    /* renamed from: d */
    public Integer mo31127d() {
        return this.f13359d;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    @Nullable
    /* renamed from: e */
    public String mo31126e() {
        return this.f13360e;
    }

    public boolean equals(Object obj) {
        zzp zzpVar;
        Integer num;
        String str;
        List<zzq> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzr)) {
            return false;
        }
        zzr zzrVar = (zzr) obj;
        if (this.f13356a == zzrVar.mo31124g() && this.f13357b == zzrVar.mo31123h() && ((zzpVar = this.f13358c) != null ? zzpVar.equals(((zzk) zzrVar).f13358c) : ((zzk) zzrVar).f13358c == null) && ((num = this.f13359d) != null ? num.equals(((zzk) zzrVar).f13359d) : ((zzk) zzrVar).f13359d == null) && ((str = this.f13360e) != null ? str.equals(((zzk) zzrVar).f13360e) : ((zzk) zzrVar).f13360e == null) && ((list = this.f13361f) != null ? list.equals(((zzk) zzrVar).f13361f) : ((zzk) zzrVar).f13361f == null)) {
            zzu zzuVar = this.f13362g;
            if (zzuVar == null) {
                if (((zzk) zzrVar).f13362g == null) {
                    return true;
                }
            } else if (zzuVar.equals(((zzk) zzrVar).f13362g)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    @Nullable
    /* renamed from: f */
    public zzu mo31125f() {
        return this.f13362g;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    /* renamed from: g */
    public long mo31124g() {
        return this.f13356a;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzr
    /* renamed from: h */
    public long mo31123h() {
        return this.f13357b;
    }

    public int hashCode() {
        long j = this.f13356a;
        long j2 = this.f13357b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        zzp zzpVar = this.f13358c;
        int i2 = 0;
        int hashCode = (i ^ (zzpVar == null ? 0 : zzpVar.hashCode())) * 1000003;
        Integer num = this.f13359d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f13360e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<zzq> list = this.f13361f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        zzu zzuVar = this.f13362g;
        if (zzuVar != null) {
            i2 = zzuVar.hashCode();
        }
        return hashCode4 ^ i2;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f13356a + ", requestUptimeMs=" + this.f13357b + ", clientInfo=" + this.f13358c + ", logSource=" + this.f13359d + ", logSourceName=" + this.f13360e + ", logEvents=" + this.f13361f + ", qosTier=" + this.f13362g + "}";
    }
}
