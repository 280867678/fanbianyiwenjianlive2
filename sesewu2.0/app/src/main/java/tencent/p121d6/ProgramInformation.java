package tencent.p121d6;

import tencent.p774y6.C6958m0;

/* renamed from: tencent.d6.g */
/* loaded from: classes.dex */
public final class ProgramInformation {

    /* renamed from: a */
    public final String f7356a;

    /* renamed from: b */
    public final String f7357b;

    /* renamed from: c */
    public final String f7358c;

    /* renamed from: d */
    public final String f7359d;

    /* renamed from: e */
    public final String f7360e;

    public ProgramInformation(String str, String str2, String str3, String str4, String str5) {
        this.f7356a = str;
        this.f7357b = str2;
        this.f7358c = str3;
        this.f7359d = str4;
        this.f7360e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramInformation)) {
            return false;
        }
        ProgramInformation gVar = (ProgramInformation) obj;
        return C6958m0.m628a(this.f7356a, gVar.f7356a) && C6958m0.m628a(this.f7357b, gVar.f7357b) && C6958m0.m628a(this.f7358c, gVar.f7358c) && C6958m0.m628a(this.f7359d, gVar.f7359d) && C6958m0.m628a(this.f7360e, gVar.f7360e);
    }

    public int hashCode() {
        String str = this.f7356a;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7357b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f7358c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f7359d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f7360e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }
}
