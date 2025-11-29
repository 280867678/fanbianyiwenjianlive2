package tencent.p276i4;

import tencent.p276i4.NetworkConnectionInfo;
import tencent.p583s1.outline;

/* renamed from: tencent.i4.n */
/* loaded from: classes.dex */
public final class AutoValue_NetworkConnectionInfo extends NetworkConnectionInfo {

    /* renamed from: a */
    public final NetworkConnectionInfo.EnumC2370b f10585a;

    /* renamed from: b */
    public final NetworkConnectionInfo.EnumC2369a f10586b;

    public AutoValue_NetworkConnectionInfo(NetworkConnectionInfo.EnumC2370b bVar, NetworkConnectionInfo.EnumC2369a aVar, C2366a aVar2) {
        this.f10585a = bVar;
        this.f10586b = aVar;
    }

    @Override // tencent.p276i4.NetworkConnectionInfo
    /* renamed from: a */
    public NetworkConnectionInfo.EnumC2369a mo8168a() {
        return this.f10586b;
    }

    @Override // tencent.p276i4.NetworkConnectionInfo
    /* renamed from: b */
    public NetworkConnectionInfo.EnumC2370b mo8167b() {
        return this.f10585a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NetworkConnectionInfo)) {
            return false;
        }
        NetworkConnectionInfo tVar = (NetworkConnectionInfo) obj;
        NetworkConnectionInfo.EnumC2370b bVar = this.f10585a;
        if (bVar != null ? bVar.equals(tVar.mo8167b()) : tVar.mo8167b() == null) {
            NetworkConnectionInfo.EnumC2369a aVar = this.f10586b;
            if (aVar == null) {
                if (tVar.mo8168a() == null) {
                    return true;
                }
            } else if (aVar.equals(tVar.mo8168a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        NetworkConnectionInfo.EnumC2370b bVar = this.f10585a;
        int i = 0;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        NetworkConnectionInfo.EnumC2369a aVar = this.f10586b;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NetworkConnectionInfo{networkType=");
        T.append(this.f10585a);
        T.append(", mobileSubtype=");
        T.append(this.f10586b);
        T.append("}");
        return T.toString();
    }
}
