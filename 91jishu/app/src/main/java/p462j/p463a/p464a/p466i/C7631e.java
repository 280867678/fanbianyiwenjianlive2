package p462j.p463a.p464a.p466i;

import org.greenrobot.greendao.database.AbstractC7812a;
import org.greenrobot.greendao.database.AbstractC7814c;

/* renamed from: j.a.a.i.e */
/* loaded from: classes2.dex */
public class C7631e {

    /* renamed from: a */
    private final AbstractC7812a f30372a;

    /* renamed from: b */
    private final String f30373b;

    /* renamed from: c */
    private final String[] f30374c;

    /* renamed from: d */
    private final String[] f30375d;

    /* renamed from: e */
    private AbstractC7814c f30376e;

    public C7631e(AbstractC7812a abstractC7812a, String str, String[] strArr, String[] strArr2) {
        this.f30372a = abstractC7812a;
        this.f30373b = str;
        this.f30374c = strArr;
        this.f30375d = strArr2;
    }

    /* renamed from: a */
    public AbstractC7814c m408a() {
        if (this.f30376e == null) {
            AbstractC7814c mo117c = this.f30372a.mo117c(C7630d.m410h("INSERT INTO ", this.f30373b, this.f30374c));
            synchronized (this) {
                if (this.f30376e == null) {
                    this.f30376e = mo117c;
                }
            }
            if (this.f30376e != mo117c) {
                mo117c.close();
            }
        }
        return this.f30376e;
    }
}
