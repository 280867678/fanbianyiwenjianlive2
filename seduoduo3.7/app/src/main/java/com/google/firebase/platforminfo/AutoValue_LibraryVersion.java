package com.google.firebase.platforminfo;

/* loaded from: classes2.dex */
public final class AutoValue_LibraryVersion extends LibraryVersion {

    /* renamed from: a */
    public final String f27613a;

    /* renamed from: b */
    public final String f27614b;

    public AutoValue_LibraryVersion(String str, String str2) {
        if (str != null) {
            this.f27613a = str;
            if (str2 != null) {
                this.f27614b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    /* renamed from: a */
    public String mo15464a() {
        return this.f27613a;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    /* renamed from: b */
    public String mo15462b() {
        return this.f27614b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LibraryVersion)) {
            return false;
        }
        LibraryVersion libraryVersion = (LibraryVersion) obj;
        return this.f27613a.equals(libraryVersion.mo15464a()) && this.f27614b.equals(libraryVersion.mo15462b());
    }

    public int hashCode() {
        return ((this.f27613a.hashCode() ^ 1000003) * 1000003) ^ this.f27614b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f27613a + ", version=" + this.f27614b + "}";
    }
}
