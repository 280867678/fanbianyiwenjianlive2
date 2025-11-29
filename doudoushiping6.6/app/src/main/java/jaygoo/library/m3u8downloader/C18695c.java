package jaygoo.library.m3u8downloader;

import java.util.ArrayList;
import java.util.List;
import jaygoo.library.m3u8downloader.bean.C18692a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jaygoo.library.m3u8downloader.c */
/* loaded from: classes.dex */
public class C18695c {

    /* renamed from: a */
    private List<C18692a> f59458a = new ArrayList();

    /* renamed from: a */
    public void m14816a(C18692a aVar) {
        this.f59458a.add(aVar);
    }

    /* renamed from: a */
    public C18692a m14818a() {
        try {
            if (this.f59458a.size() >= 2) {
                this.f59458a.remove(0);
                return this.f59458a.get(0);
            } else if (this.f59458a.size() != 1) {
                return null;
            } else {
                this.f59458a.remove(0);
                return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public C18692a m14815b() {
        try {
            if (this.f59458a.size() >= 1) {
                return this.f59458a.get(0);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public boolean m14813b(C18692a aVar) {
        if (m14811c(aVar)) {
            return this.f59458a.remove(aVar);
        }
        return false;
    }

    /* renamed from: c */
    public boolean m14811c(C18692a aVar) {
        return this.f59458a.contains(aVar);
    }

    /* renamed from: a */
    public C18692a m14817a(String str) {
        for (int i = 0; i < this.f59458a.size(); i++) {
            try {
                if (this.f59458a.get(i).m14833e().equals(str)) {
                    return this.f59458a.get(i);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: c */
    public boolean m14812c() {
        return m14810d() == 0;
    }

    /* renamed from: d */
    public int m14810d() {
        return this.f59458a.size();
    }

    /* renamed from: b */
    public boolean m14814b(String str) {
        return m14809d(new C18692a(str));
    }

    /* renamed from: d */
    public boolean m14809d(C18692a aVar) {
        return aVar.equals(m14815b());
    }
}
