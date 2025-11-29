package tencent.p276i4;

import java.util.List;
import tencent.p583s1.outline;

/* renamed from: tencent.i4.l */
/* loaded from: classes.dex */
public final class AutoValue_LogRequest extends LogRequest {

    /* renamed from: a */
    public final long f10577a;

    /* renamed from: b */
    public final long f10578b;

    /* renamed from: c */
    public final ClientInfo f10579c;

    /* renamed from: d */
    public final Integer f10580d;

    /* renamed from: e */
    public final String f10581e;

    /* renamed from: f */
    public final List<LogEvent> f10582f;

    /* renamed from: g */
    public final QosTier f10583g;

    public AutoValue_LogRequest(long j, long j2, ClientInfo pVar, Integer num, String str, List list, QosTier uVar, C2365a aVar) {
        this.f10577a = j;
        this.f10578b = j2;
        this.f10579c = pVar;
        this.f10580d = num;
        this.f10581e = str;
        this.f10582f = list;
        this.f10583g = uVar;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: a */
    public ClientInfo mo8177a() {
        return this.f10579c;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: b */
    public List<LogEvent> mo8176b() {
        return this.f10582f;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: c */
    public Integer mo8175c() {
        return this.f10580d;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: d */
    public String mo8174d() {
        return this.f10581e;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: e */
    public QosTier mo8173e() {
        return this.f10583g;
    }

    public boolean equals(Object obj) {
        ClientInfo pVar;
        Integer num;
        String str;
        List<LogEvent> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogRequest)) {
            return false;
        }
        LogRequest rVar = (LogRequest) obj;
        if (this.f10577a == rVar.mo8172f() && this.f10578b == rVar.mo8171g() && ((pVar = this.f10579c) != null ? pVar.equals(rVar.mo8177a()) : rVar.mo8177a() == null) && ((num = this.f10580d) != null ? num.equals(rVar.mo8175c()) : rVar.mo8175c() == null) && ((str = this.f10581e) != null ? str.equals(rVar.mo8174d()) : rVar.mo8174d() == null) && ((list = this.f10582f) != null ? list.equals(rVar.mo8176b()) : rVar.mo8176b() == null)) {
            QosTier uVar = this.f10583g;
            if (uVar == null) {
                if (rVar.mo8173e() == null) {
                    return true;
                }
            } else if (uVar.equals(rVar.mo8173e())) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: f */
    public long mo8172f() {
        return this.f10577a;
    }

    @Override // tencent.p276i4.LogRequest
    /* renamed from: g */
    public long mo8171g() {
        return this.f10578b;
    }

    public int hashCode() {
        long j = this.f10577a;
        long j2 = this.f10578b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        ClientInfo pVar = this.f10579c;
        int i2 = 0;
        int hashCode = (i ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        Integer num = this.f10580d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f10581e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<LogEvent> list = this.f10582f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier uVar = this.f10583g;
        if (uVar != null) {
            i2 = uVar.hashCode();
        }
        return hashCode4 ^ i2;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LogRequest{requestTimeMs=");
        T.append(this.f10577a);
        T.append(", requestUptimeMs=");
        T.append(this.f10578b);
        T.append(", clientInfo=");
        T.append(this.f10579c);
        T.append(", logSource=");
        T.append(this.f10580d);
        T.append(", logSourceName=");
        T.append(this.f10581e);
        T.append(", logEvents=");
        T.append(this.f10582f);
        T.append(", qosTier=");
        T.append(this.f10583g);
        T.append("}");
        return T.toString();
    }
}
