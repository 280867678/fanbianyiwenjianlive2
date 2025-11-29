package io.fabric.sdk.android.services.common;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.common.b */
/* loaded from: classes.dex */
public class C17608b {

    /* renamed from: a */
    public final String f55919a;

    /* renamed from: b */
    public final boolean f55920b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17608b(String str, boolean z) {
        this.f55919a = str;
        this.f55920b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C17608b bVar = (C17608b) obj;
        if (this.f55920b != bVar.f55920b) {
            return false;
        }
        String str = this.f55919a;
        return str == null ? bVar.f55919a == null : str.equals(bVar.f55919a);
    }

    public int hashCode() {
        String str = this.f55919a;
        return ((str != null ? str.hashCode() : 0) * 31) + (this.f55920b ? 1 : 0);
    }
}
