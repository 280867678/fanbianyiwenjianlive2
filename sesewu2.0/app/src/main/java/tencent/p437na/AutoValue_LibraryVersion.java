package tencent.p437na;

import java.util.Objects;
import javax.annotation.Nonnull;
import tencent.p583s1.outline;

/* renamed from: tencent.na.c */
/* loaded from: classes.dex */
public final class AutoValue_LibraryVersion extends LibraryVersion {

    /* renamed from: a */
    public final String f14748a;

    /* renamed from: b */
    public final String f14749b;

    public AutoValue_LibraryVersion(String str, String str2) {
        Objects.requireNonNull(str, "Null libraryName");
        this.f14748a = str;
        Objects.requireNonNull(str2, "Null version");
        this.f14749b = str2;
    }

    @Override // tencent.p437na.LibraryVersion
    @Nonnull
    /* renamed from: a */
    public String mo6789a() {
        return this.f14748a;
    }

    @Override // tencent.p437na.LibraryVersion
    @Nonnull
    /* renamed from: b */
    public String mo6788b() {
        return this.f14749b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LibraryVersion)) {
            return false;
        }
        LibraryVersion fVar = (LibraryVersion) obj;
        return this.f14748a.equals(fVar.mo6789a()) && this.f14749b.equals(fVar.mo6788b());
    }

    public int hashCode() {
        return ((this.f14748a.hashCode() ^ 1000003) * 1000003) ^ this.f14749b.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LibraryVersion{libraryName=");
        T.append(this.f14748a);
        T.append(", version=");
        return outline.m3653M(T, this.f14749b, "}");
    }
}
