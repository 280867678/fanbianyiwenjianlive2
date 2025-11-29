package tencent.p276i4;

import tencent.p276i4.ClientInfo;
import tencent.p583s1.outline;

/* renamed from: tencent.i4.j */
/* loaded from: classes.dex */
public final class AutoValue_ClientInfo extends ClientInfo {

    /* renamed from: a */
    public final ClientInfo.EnumC2367a f10561a;

    /* renamed from: b */
    public final AndroidClientInfo f10562b;

    public AutoValue_ClientInfo(ClientInfo.EnumC2367a aVar, AndroidClientInfo aVar2, C2362a aVar3) {
        this.f10561a = aVar;
        this.f10562b = aVar2;
    }

    @Override // tencent.p276i4.ClientInfo
    /* renamed from: a */
    public AndroidClientInfo mo8186a() {
        return this.f10562b;
    }

    @Override // tencent.p276i4.ClientInfo
    /* renamed from: b */
    public ClientInfo.EnumC2367a mo8185b() {
        return this.f10561a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientInfo)) {
            return false;
        }
        ClientInfo pVar = (ClientInfo) obj;
        ClientInfo.EnumC2367a aVar = this.f10561a;
        if (aVar != null ? aVar.equals(pVar.mo8185b()) : pVar.mo8185b() == null) {
            AndroidClientInfo aVar2 = this.f10562b;
            if (aVar2 == null) {
                if (pVar.mo8186a() == null) {
                    return true;
                }
            } else if (aVar2.equals(pVar.mo8186a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ClientInfo.EnumC2367a aVar = this.f10561a;
        int i = 0;
        int hashCode = ((aVar == null ? 0 : aVar.hashCode()) ^ 1000003) * 1000003;
        AndroidClientInfo aVar2 = this.f10562b;
        if (aVar2 != null) {
            i = aVar2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ClientInfo{clientType=");
        T.append(this.f10561a);
        T.append(", androidClientInfo=");
        T.append(this.f10562b);
        T.append("}");
        return T.toString();
    }
}
