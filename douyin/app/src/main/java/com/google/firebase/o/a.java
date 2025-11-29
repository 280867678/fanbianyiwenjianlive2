package com.google.firebase.o;

import com.alipay.sdk.util.g;
import javax.annotation.Nonnull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: a  reason: collision with root package name */
    private final String f7171a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7172b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2) {
        if (str != null) {
            this.f7171a = str;
            if (str2 != null) {
                this.f7172b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.o.e
    @Nonnull
    public String a() {
        return this.f7171a;
    }

    @Override // com.google.firebase.o.e
    @Nonnull
    public String b() {
        return this.f7172b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f7171a.equals(eVar.a()) && this.f7172b.equals(eVar.b());
    }

    public int hashCode() {
        return ((this.f7171a.hashCode() ^ 1000003) * 1000003) ^ this.f7172b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f7171a + ", version=" + this.f7172b + g.f3195d;
    }
}
