package tencent.p529q9;

import java.util.Objects;
import tencent.p529q9.StaticSessionData;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.z */
/* loaded from: classes.dex */
public final class AutoValue_StaticSessionData_OsData extends StaticSessionData.AbstractC4537c {

    /* renamed from: a */
    public final String f18058a;

    /* renamed from: b */
    public final String f18059b;

    /* renamed from: c */
    public final boolean f18060c;

    public AutoValue_StaticSessionData_OsData(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "Null osRelease");
        this.f18058a = str;
        Objects.requireNonNull(str2, "Null osCodeName");
        this.f18059b = str2;
        this.f18060c = z;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4537c
    /* renamed from: a */
    public boolean mo4575a() {
        return this.f18060c;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4537c
    /* renamed from: b */
    public String mo4574b() {
        return this.f18059b;
    }

    @Override // tencent.p529q9.StaticSessionData.AbstractC4537c
    /* renamed from: c */
    public String mo4573c() {
        return this.f18058a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.AbstractC4537c)) {
            return false;
        }
        StaticSessionData.AbstractC4537c cVar = (StaticSessionData.AbstractC4537c) obj;
        return this.f18058a.equals(cVar.mo4573c()) && this.f18059b.equals(cVar.mo4574b()) && this.f18060c == cVar.mo4575a();
    }

    public int hashCode() {
        return ((((this.f18058a.hashCode() ^ 1000003) * 1000003) ^ this.f18059b.hashCode()) * 1000003) ^ (this.f18060c ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("OsData{osRelease=");
        T.append(this.f18058a);
        T.append(", osCodeName=");
        T.append(this.f18059b);
        T.append(", isRooted=");
        T.append(this.f18060c);
        T.append("}");
        return T.toString();
    }
}
