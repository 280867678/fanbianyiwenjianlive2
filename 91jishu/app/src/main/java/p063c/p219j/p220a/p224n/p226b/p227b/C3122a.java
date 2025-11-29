package p063c.p219j.p220a.p224n.p226b.p227b;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: c.j.a.n.b.b.a */
/* loaded from: classes.dex */
public class C3122a {

    /* renamed from: a */
    public ArrayList<C3123b> f13086a = new ArrayList<>();

    /* renamed from: b */
    private LinkedHashMap<String, C3123b> f13087b = new LinkedHashMap<>();

    /* renamed from: a */
    private void m15032a(C3123b c3123b) {
        this.f13087b.put(c3123b.f13088a, c3123b);
        this.f13086a.add(c3123b);
    }

    /* renamed from: b */
    public void m15031b(String str, String str2, String str3, Uri uri) {
        if (this.f13087b.get(str) == null) {
            m15032a(new C3123b(str, str2, str3, uri));
        }
    }

    /* renamed from: c */
    public void m15030c() {
        this.f13086a.clear();
        this.f13087b.clear();
    }

    /* renamed from: d */
    public C3123b m15029d(int i) {
        return this.f13086a.get(i);
    }

    /* renamed from: e */
    public C3123b m15028e(String str) {
        return this.f13087b.get(str);
    }

    /* renamed from: f */
    public boolean m15027f() {
        return this.f13086a.isEmpty();
    }
}
