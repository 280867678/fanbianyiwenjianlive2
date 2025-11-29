package cn.jiguang.p102bh;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.jiguang.bh.h */
/* loaded from: classes.dex */
public class C1089h implements Serializable {

    /* renamed from: a */
    private List f5777a;

    /* renamed from: b */
    private short f5778b;

    /* renamed from: c */
    private short f5779c;

    public C1089h() {
        this.f5777a = new ArrayList(1);
        this.f5778b = (short) 0;
        this.f5779c = (short) 0;
    }

    public C1089h(AbstractC1090i iVar) {
        this();
        m20054b(iVar);
    }

    /* renamed from: a */
    private String m20057a(Iterator it2) {
        StringBuffer stringBuffer = new StringBuffer();
        while (it2.hasNext()) {
            stringBuffer.append("[");
            stringBuffer.append(((AbstractC1090i) it2.next()).m20038c());
            stringBuffer.append("]");
            if (it2.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private synchronized Iterator m20056a(boolean z, boolean z2) {
        int i;
        List subList;
        int size = this.f5777a.size();
        int i2 = z ? size - this.f5778b : this.f5778b;
        if (i2 == 0) {
            return Collections.EMPTY_LIST.iterator();
        }
        if (!z) {
            i = size - this.f5778b;
        } else if (!z2) {
            i = 0;
        } else {
            if (this.f5779c >= i2) {
                this.f5779c = (short) 0;
            }
            i = this.f5779c;
            this.f5779c = (short) (i + 1);
        }
        ArrayList arrayList = new ArrayList(i2);
        if (z) {
            arrayList.addAll(this.f5777a.subList(i, i2));
            if (i != 0) {
                subList = this.f5777a.subList(0, i);
            }
            return arrayList.iterator();
        }
        subList = this.f5777a.subList(i, size);
        arrayList.addAll(subList);
        return arrayList.iterator();
    }

    /* renamed from: b */
    private void m20054b(AbstractC1090i iVar) {
        if (this.f5778b == 0) {
            this.f5777a.add(iVar);
            return;
        }
        List list = this.f5777a;
        list.add(list.size() - this.f5778b, iVar);
    }

    /* renamed from: a */
    public synchronized Iterator m20059a() {
        return m20056a(true, true);
    }

    /* renamed from: a */
    public synchronized void m20058a(AbstractC1090i iVar) {
        if (this.f5777a.size() == 0) {
            m20054b(iVar);
            return;
        }
        AbstractC1090i f = m20050f();
        if (iVar.m20040a(f)) {
            if (iVar.m20033h() != f.m20033h()) {
                if (iVar.m20033h() > f.m20033h()) {
                    iVar = iVar.m20032i();
                    iVar.m20048a(f.m20033h());
                } else {
                    for (int i = 0; i < this.f5777a.size(); i++) {
                        AbstractC1090i i2 = ((AbstractC1090i) this.f5777a.get(i)).m20032i();
                        i2.m20048a(iVar.m20033h());
                        this.f5777a.set(i, i2);
                    }
                }
            }
            if (!this.f5777a.contains(iVar)) {
                m20054b(iVar);
            }
            return;
        }
        throw new IllegalArgumentException("record does not match rrset");
    }

    /* renamed from: b */
    public C1088g m20055b() {
        return m20050f().m20037d();
    }

    /* renamed from: c */
    public int m20053c() {
        return m20050f().m20035f();
    }

    /* renamed from: d */
    public int m20052d() {
        return m20050f().m20034g();
    }

    /* renamed from: e */
    public synchronized long m20051e() {
        return m20050f().m20033h();
    }

    /* renamed from: f */
    public synchronized AbstractC1090i m20050f() {
        if (this.f5777a.size() != 0) {
        } else {
            throw new IllegalStateException("rrset is empty");
        }
        return (AbstractC1090i) this.f5777a.get(0);
    }

    public String toString() {
        if (this.f5777a.size() == 0) {
            return "{empty}";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{ ");
        stringBuffer.append(m20055b() + " ");
        stringBuffer.append(m20051e() + " ");
        stringBuffer.append(m20057a(m20056a(true, false)));
        if (this.f5778b > 0) {
            stringBuffer.append(" sigs: ");
            stringBuffer.append(m20057a(m20056a(false, false)));
        }
        stringBuffer.append(" }");
        return stringBuffer.toString();
    }
}
