package p063c.p219j.p220a.p224n.p226b.p227b;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: c.j.a.n.b.b.a */
/* loaded from: classes.dex */
public class C3104a {

    /* renamed from: a */
    public ArrayList<C3105b> f13080a = new ArrayList<>();

    /* renamed from: b */
    private LinkedHashMap<String, C3105b> f13081b = new LinkedHashMap<>();

    /* renamed from: a */
    private void m14729a(C3105b c3105b) {
        this.f13081b.put(c3105b.f13082a, c3105b);
        this.f13080a.add(c3105b);
    }

    /* renamed from: b */
    public void mo10525b(String str, String str2, String str3, Uri uri) {
        if (this.f13081b.get(str) == null) {
            m14729a(new C3105b(str, str2, str3, uri));
        }
    }

    /* renamed from: c */
    public void mo10526c() {
        this.f13080a.clear();
        this.f13081b.clear();
    }

    /* renamed from: d */
    public C3105b mo10527d(int i) {
        return this.f13080a.get(i);
    }

    /* renamed from: e */
    public C3105b mo10528e(String str) {
        return this.f13081b.get(str);
    }

    /* renamed from: f */
    public boolean mo10529f() {
        return this.f13080a.isEmpty();
    }
}
