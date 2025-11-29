package tencent.p707w1;

import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p738x1.ITxtLine;

/* renamed from: tencent.w1.k */
/* loaded from: classes.dex */
public class TxtLine implements ITxtLine {

    /* renamed from: a */
    public int f23201a;

    /* renamed from: b */
    public List<TxtChar> f23202b = null;

    /* renamed from: c */
    public boolean f23203c = false;

    @Override // tencent.p738x1.ITxtLine
    /* renamed from: a */
    public TxtChar mo1636a() {
        int i = m1928i() - 1;
        this.f23201a = i;
        if (i < 0) {
            this.f23201a = 0;
        }
        return m1930g();
    }

    @Override // tencent.p738x1.ITxtLine
    /* renamed from: b */
    public TxtChar mo1635b() {
        this.f23201a = 0;
        return m1930g();
    }

    @Override // tencent.p738x1.ITxtLine
    /* renamed from: c */
    public List<TxtChar> mo1634c() {
        return this.f23202b;
    }

    @Override // tencent.p738x1.ITxtLine
    /* renamed from: d */
    public Boolean mo1633d() {
        return Boolean.valueOf(m1928i() != 0);
    }

    @Override // tencent.p738x1.ITxtLine
    /* renamed from: e */
    public String mo1632e() {
        String str = "";
        for (TxtChar iVar : this.f23202b) {
            StringBuilder T = outline.m3646T(str);
            T.append(iVar.f23188a);
            str = T.toString();
        }
        return str;
    }

    @Override // tencent.p738x1.ITxtLine
    /* renamed from: f */
    public boolean mo1631f() {
        return this.f23203c;
    }

    /* renamed from: g */
    public TxtChar m1930g() {
        if (this.f23201a == m1928i() - 1) {
        }
        int i = this.f23201a;
        if (i != 0) {
        }
        if (this.f23202b == null) {
            return null;
        }
        if (i < 0 || i >= m1928i()) {
            throw new ArrayIndexOutOfBoundsException(" moveToPosition index OutOfBoundsException");
        }
        List<TxtChar> list = this.f23202b;
        if (list == null) {
            return null;
        }
        return list.get(i);
    }

    /* renamed from: h */
    public void m1929h(TxtChar iVar) {
        if (this.f23202b == null) {
            this.f23202b = new ArrayList();
        }
        this.f23202b.add(iVar);
    }

    /* renamed from: i */
    public int m1928i() {
        List<TxtChar> list = this.f23202b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("");
        T.append(mo1632e());
        return T.toString();
    }
}
