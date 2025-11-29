package p465j.p466a.p467a.p469i;

import org.greenrobot.greendao.database.AbstractC7784a;
import org.greenrobot.greendao.database.AbstractC7786c;

/* renamed from: j.a.a.i.e */
/* loaded from: classes2.dex */
public class C7604e {

    /* renamed from: a */
    private final AbstractC7784a f27523a;

    /* renamed from: b */
    private final String f27524b;

    /* renamed from: c */
    private final String[] f27525c;

    /* renamed from: d */
    private final String[] f27526d;

    /* renamed from: e */
    private AbstractC7786c f27527e;

    public C7604e(AbstractC7784a abstractC7784a, String str, String[] strArr, String[] strArr2) {
        this.f27523a = abstractC7784a;
        this.f27524b = str;
        this.f27525c = strArr;
        this.f27526d = strArr2;
    }

    /* renamed from: a */
    public AbstractC7786c mo26221a() {
        if (this.f27527e == null) {
            AbstractC7786c mo26467c = this.f27523a.mo26467c(C7603d.m32364h("INSERT INTO ", this.f27524b, this.f27525c));
            synchronized (this) {
                if (this.f27527e == null) {
                    this.f27527e = mo26467c;
                }
            }
            if (this.f27527e != mo26467c) {
                mo26467c.close();
            }
        }
        return this.f27527e;
    }
}
