package e.j.a.a.r0.j0.k;

import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;

/* compiled from: ProgramInformation.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public final String f10090a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10091b;

    /* renamed from: c  reason: collision with root package name */
    public final String f10092c;

    /* renamed from: d  reason: collision with root package name */
    public final String f10093d;

    /* renamed from: e  reason: collision with root package name */
    public final String f10094e;

    public g(String str, String str2, String str3, String str4, String str5) {
        this.f10090a = str;
        this.f10091b = str2;
        this.f10092c = str3;
        this.f10093d = str4;
        this.f10094e = str5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return i0.a((Object) this.f10090a, (Object) gVar.f10090a) && i0.a((Object) this.f10091b, (Object) gVar.f10091b) && i0.a((Object) this.f10092c, (Object) gVar.f10092c) && i0.a((Object) this.f10093d, (Object) gVar.f10093d) && i0.a((Object) this.f10094e, (Object) gVar.f10094e);
    }

    public int hashCode() {
        String str = this.f10090a;
        int i2 = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10091b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10092c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f10093d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f10094e;
        if (str5 != null) {
            i2 = str5.hashCode();
        }
        return hashCode4 + i2;
    }
}
