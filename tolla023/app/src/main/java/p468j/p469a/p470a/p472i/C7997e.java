package p468j.p469a.p470a.p472i;

import org.greenrobot.greendao.database.AbstractC8188a;
import org.greenrobot.greendao.database.AbstractC8190c;

/* renamed from: j.a.a.i.e */
/* loaded from: classes2.dex */
public class C7997e {

    /* renamed from: a */
    private final AbstractC8188a f31244a;

    /* renamed from: b */
    private final String f31245b;

    /* renamed from: c */
    private final String[] f31246c;

    /* renamed from: d */
    private final String[] f31247d;

    /* renamed from: e */
    private AbstractC8190c f31248e;

    public C7997e(AbstractC8188a abstractC8188a, String str, String[] strArr, String[] strArr2) {
        this.f31244a = abstractC8188a;
        this.f31245b = str;
        this.f31246c = strArr;
        this.f31247d = strArr2;
    }

    /* renamed from: a */
    public AbstractC8190c m440a() {
        if (this.f31248e == null) {
            AbstractC8190c mo117c = this.f31244a.mo117c(C7996d.m442h("INSERT INTO ", this.f31245b, this.f31246c));
            synchronized (this) {
                if (this.f31248e == null) {
                    this.f31248e = mo117c;
                }
            }
            if (this.f31248e != mo117c) {
                mo117c.close();
            }
        }
        return this.f31248e;
    }
}
