package f.e;

import a.b.a.g0;
import f.c.d.d;
import f.c.f.a;
import java.util.HashMap;

/* compiled from: AbstractSignImpl.java */
/* loaded from: classes.dex */
public abstract class b implements a {

    /* renamed from: a  reason: collision with root package name */
    a f11684a = null;

    /* renamed from: b  reason: collision with root package name */
    private d f11685b = null;

    @Override // f.e.a
    public String a(String str, String str2, int i2) {
        return null;
    }

    @Override // f.e.a
    public String a(String str, String str2, String str3, HashMap<String, String> hashMap, int i2) {
        return null;
    }

    @Override // f.e.a
    public String a(HashMap<String, String> hashMap, String str) {
        return null;
    }

    @Override // f.e.a
    public String a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) {
        return null;
    }

    @Override // f.e.a
    public HashMap<String, String> a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2, String str, String str2, boolean z) {
        return null;
    }

    @Override // f.e.a
    public void a(@g0 a aVar) {
        this.f11684a = aVar;
        a aVar2 = this.f11684a;
        if (aVar2 != null) {
            this.f11685b = aVar2.f11556c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String b() {
        a aVar = this.f11684a;
        return aVar != null ? aVar.f11561h : "";
    }

    @Override // f.e.a
    public String b(HashMap<String, String> hashMap, String str) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String c() {
        a aVar = this.f11684a;
        return aVar != null ? aVar.f11554a : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a() {
        int i2;
        d dVar = this.f11685b;
        if (dVar == null || (i2 = c.f11686a[dVar.ordinal()]) == 1) {
            return 0;
        }
        if (i2 != 2) {
            return (i2 == 3 || i2 == 4) ? 2 : 0;
        }
        return 1;
    }
}
