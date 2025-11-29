package tencent.p529q9;

import java.util.Objects;
import tencent.p374l9.DevelopmentPlatformProvider;
import tencent.p529q9.StaticSessionData;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.x */
/* loaded from: classes.dex */
public final class AutoValue_StaticSessionData_AppData extends StaticSessionData.AbstractC4535a {

    /* renamed from: a */
    public final String f18043a;

    /* renamed from: b */
    public final String f18044b;

    /* renamed from: c */
    public final String f18045c;

    /* renamed from: d */
    public final String f18046d;

    /* renamed from: e */
    public final int f18047e;

    /* renamed from: f */
    public final DevelopmentPlatformProvider f18048f;

    public AutoValue_StaticSessionData_AppData(String str, String str2, String str3, String str4, int i, DevelopmentPlatformProvider eVar) {
        Objects.requireNonNull(str, "Null appIdentifier");
        this.f18043a = str;
        Objects.requireNonNull(str2, "Null versionCode");
        this.f18044b = str2;
        Objects.requireNonNull(str3, "Null versionName");
        this.f18045c = str3;
        Objects.requireNonNull(str4, "Null installUuid");
        this.f18046d = str4;
        this.f18047e = i;
        Objects.requireNonNull(eVar, "Null developmentPlatformProvider");
        this.f18048f = eVar;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4535a
    /* renamed from: a */
    public String mo4590a() {
        return this.f18043a;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4535a
    /* renamed from: b */
    public int mo4589b() {
        return this.f18047e;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4535a
    /* renamed from: c */
    public DevelopmentPlatformProvider mo4588c() {
        return this.f18048f;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4535a
    /* renamed from: d */
    public String mo4587d() {
        return this.f18046d;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4535a
    /* renamed from: e */
    public String mo4586e() {
        return this.f18044b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.AbstractC4535a)) {
            return false;
        }
        StaticSessionData.AbstractC4535a aVar = (StaticSessionData.AbstractC4535a) obj;
        return this.f18043a.equals(aVar.mo4590a()) && this.f18044b.equals(aVar.mo4586e()) && this.f18045c.equals(aVar.mo4585f()) && this.f18046d.equals(aVar.mo4587d()) && this.f18047e == aVar.mo4589b() && this.f18048f.equals(aVar.mo4588c());
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4535a
    /* renamed from: f */
    public String mo4585f() {
        return this.f18045c;
    }

    public int hashCode() {
        return ((((((((((this.f18043a.hashCode() ^ 1000003) * 1000003) ^ this.f18044b.hashCode()) * 1000003) ^ this.f18045c.hashCode()) * 1000003) ^ this.f18046d.hashCode()) * 1000003) ^ this.f18047e) * 1000003) ^ this.f18048f.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AppData{appIdentifier=");
        T.append(this.f18043a);
        T.append(", versionCode=");
        T.append(this.f18044b);
        T.append(", versionName=");
        T.append(this.f18045c);
        T.append(", installUuid=");
        T.append(this.f18046d);
        T.append(", deliveryMechanism=");
        T.append(this.f18047e);
        T.append(", developmentPlatformProvider=");
        T.append(this.f18048f);
        T.append("}");
        return T.toString();
    }
}
