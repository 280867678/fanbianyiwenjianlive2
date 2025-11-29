package tencent.p121d6;

import tencent.p774y6.C6958m0;

/* renamed from: tencent.d6.d */
/* loaded from: classes.dex */
public final class Descriptor {

    /* renamed from: a */
    public final String f7345a;

    /* renamed from: b */
    public final String f7346b;

    /* renamed from: c */
    public final String f7347c;

    public Descriptor(String str, String str2, String str3) {
        this.f7345a = str;
        this.f7346b = str2;
        this.f7347c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Descriptor.class != obj.getClass()) {
            return false;
        }
        Descriptor dVar = (Descriptor) obj;
        return C6958m0.m628a(this.f7345a, dVar.f7345a) && C6958m0.m628a(this.f7346b, dVar.f7346b) && C6958m0.m628a(this.f7347c, dVar.f7347c);
    }

    public int hashCode() {
        int hashCode = this.f7345a.hashCode() * 31;
        String str = this.f7346b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7347c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }
}
