package tencent.p707w1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p738x1.ITxtLine;

/* renamed from: tencent.w1.g */
/* loaded from: classes.dex */
public class Page {

    /* renamed from: a */
    public int f23180a;

    /* renamed from: b */
    public List<ITxtLine> f23181b = null;

    /* renamed from: c */
    public boolean f23182c = false;

    /* renamed from: a */
    public ITxtLine m1942a() {
        int i = this.f23180a;
        int d = m1939d() - 1;
        int i2 = this.f23180a;
        if (this.f23181b == null) {
            return null;
        }
        return m1936g(this.f23180a);
    }

    /* renamed from: b */
    public Boolean m1941b() {
        return Boolean.valueOf(m1939d() > 0);
    }

    /* renamed from: c */
    public void m1940c(ITxtLine jVar) {
        Objects.requireNonNull(jVar, "line == null on addLine form Page");
        if (this.f23181b == null) {
            this.f23181b = new ArrayList();
        }
        this.f23181b.add(jVar);
    }

    /* renamed from: d */
    public int m1939d() {
        List<ITxtLine> list = this.f23181b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: e */
    public TxtChar m1938e() {
        m1935h(0);
        ITxtLine a = m1942a();
        if (!a.mo1633d().booleanValue()) {
            return null;
        }
        return a.mo1635b();
    }

    /* renamed from: f */
    public TxtChar m1937f() {
        int d = m1939d() - 1;
        this.f23180a = d;
        if (d < 0) {
            this.f23180a = 0;
        }
        m1935h(this.f23180a);
        ITxtLine a = m1942a();
        if (!a.mo1633d().booleanValue()) {
            return null;
        }
        return a.mo1636a();
    }

    /* renamed from: g */
    public ITxtLine m1936g(int i) {
        List<ITxtLine> list = this.f23181b;
        if (list == null) {
            return null;
        }
        return list.get(i);
    }

    /* renamed from: h */
    public void m1935h(int i) {
        if (!m1941b().booleanValue()) {
            return;
        }
        if (i < 0 || i >= m1939d()) {
            throw new ArrayIndexOutOfBoundsException(" moveToPosition index OutOfBoundsException from page");
        }
        this.f23180a = i;
        m1942a();
    }

    public String toString() {
        String str = "";
        if (m1941b().booleanValue()) {
            for (ITxtLine jVar : this.f23181b) {
                StringBuilder T = outline.m3646T(str);
                T.append(jVar.mo1632e());
                T.append("\r\n");
                str = T.toString();
            }
        }
        return str;
    }
}
