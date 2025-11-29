package com.google.firebase.p237g;

import com.alipay.sdk.util.C1705g;
import javax.annotation.Nonnull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.g.a */
/* loaded from: classes2.dex */
public final class C4439a extends AbstractC4443e {

    /* renamed from: a */
    private final String f25113a;

    /* renamed from: b */
    private final String f25114b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4439a(String str, String str2) {
        if (str != null) {
            this.f25113a = str;
            if (str2 != null) {
                this.f25114b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.p237g.AbstractC4443e
    @Nonnull
    /* renamed from: a */
    public String mo16682a() {
        return this.f25113a;
    }

    @Override // com.google.firebase.p237g.AbstractC4443e
    @Nonnull
    /* renamed from: b */
    public String mo16680b() {
        return this.f25114b;
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f25113a + ", version=" + this.f25114b + C1705g.f11538d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4443e)) {
            return false;
        }
        AbstractC4443e eVar = (AbstractC4443e) obj;
        return this.f25113a.equals(eVar.mo16682a()) && this.f25114b.equals(eVar.mo16680b());
    }

    public int hashCode() {
        return ((this.f25113a.hashCode() ^ 1000003) * 1000003) ^ this.f25114b.hashCode();
    }
}
