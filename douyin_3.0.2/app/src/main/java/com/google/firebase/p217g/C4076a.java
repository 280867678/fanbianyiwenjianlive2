package com.google.firebase.p217g;

import com.alipay.sdk.util.C1493g;
import javax.annotation.Nonnull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.g.a */
/* loaded from: classes.dex */
public final class C4076a extends AbstractC4080e {

    /* renamed from: a */
    private final String f23087a;

    /* renamed from: b */
    private final String f23088b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4076a(String str, String str2) {
        if (str != null) {
            this.f23087a = str;
            if (str2 != null) {
                this.f23088b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.p217g.AbstractC4080e
    @Nonnull
    /* renamed from: a */
    public String mo14097a() {
        return this.f23087a;
    }

    @Override // com.google.firebase.p217g.AbstractC4080e
    @Nonnull
    /* renamed from: b */
    public String mo14095b() {
        return this.f23088b;
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f23087a + ", version=" + this.f23088b + C1493g.f10008d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4080e)) {
            return false;
        }
        AbstractC4080e eVar = (AbstractC4080e) obj;
        return this.f23087a.equals(eVar.mo14097a()) && this.f23088b.equals(eVar.mo14095b());
    }

    public int hashCode() {
        return ((this.f23087a.hashCode() ^ 1000003) * 1000003) ^ this.f23088b.hashCode();
    }
}
