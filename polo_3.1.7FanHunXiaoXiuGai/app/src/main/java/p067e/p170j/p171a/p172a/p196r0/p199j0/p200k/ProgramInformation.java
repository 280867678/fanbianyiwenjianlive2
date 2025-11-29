package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.j0.k.g */
/* loaded from: classes.dex */
public class ProgramInformation {

    /* renamed from: a */
    public final String f15231a;

    /* renamed from: b */
    public final String f15232b;

    /* renamed from: c */
    public final String f15233c;

    /* renamed from: d */
    public final String f15234d;

    /* renamed from: e */
    public final String f15235e;

    public ProgramInformation(String str, String str2, String str3, String str4, String str5) {
        this.f15231a = str;
        this.f15232b = str2;
        this.f15233c = str3;
        this.f15234d = str4;
        this.f15235e = str5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProgramInformation.class != obj.getClass()) {
            return false;
        }
        ProgramInformation gVar = (ProgramInformation) obj;
        return C4643i0.m6264a((Object) this.f15231a, (Object) gVar.f15231a) && C4643i0.m6264a((Object) this.f15232b, (Object) gVar.f15232b) && C4643i0.m6264a((Object) this.f15233c, (Object) gVar.f15233c) && C4643i0.m6264a((Object) this.f15234d, (Object) gVar.f15234d) && C4643i0.m6264a((Object) this.f15235e, (Object) gVar.f15235e);
    }

    public int hashCode() {
        String str = this.f15231a;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15232b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15233c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f15234d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f15235e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }
}
