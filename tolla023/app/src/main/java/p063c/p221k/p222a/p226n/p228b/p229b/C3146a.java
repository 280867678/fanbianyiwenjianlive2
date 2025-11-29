package p063c.p221k.p222a.p226n.p228b.p229b;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: c.k.a.n.b.b.a */
/* loaded from: classes.dex */
public class C3146a {

    /* renamed from: a */
    public ArrayList<C3147b> f13114a = new ArrayList<>();

    /* renamed from: b */
    private LinkedHashMap<String, C3147b> f13115b = new LinkedHashMap<>();

    /* renamed from: a */
    private void m16033a(C3147b c3147b) {
        this.f13115b.put(c3147b.f13116a, c3147b);
        this.f13114a.add(c3147b);
    }

    /* renamed from: b */
    public void m16032b(String str, String str2, String str3, Uri uri) {
        if (this.f13115b.get(str) == null) {
            m16033a(new C3147b(str, str2, str3, uri));
        }
    }

    /* renamed from: c */
    public void m16031c() {
        this.f13114a.clear();
        this.f13115b.clear();
    }

    /* renamed from: d */
    public C3147b m16030d(int i) {
        return this.f13114a.get(i);
    }

    /* renamed from: e */
    public C3147b m16029e(String str) {
        return this.f13115b.get(str);
    }

    /* renamed from: f */
    public boolean m16028f() {
        return this.f13114a.isEmpty();
    }
}
