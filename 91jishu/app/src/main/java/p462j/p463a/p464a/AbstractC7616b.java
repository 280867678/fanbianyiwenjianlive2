package p462j.p463a.p464a;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC7812a;
import p462j.p463a.p464a.p466i.C7626a;

/* renamed from: j.a.a.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7616b {

    /* renamed from: a */
    protected final AbstractC7812a f30336a;

    /* renamed from: b */
    protected final int f30337b;

    /* renamed from: c */
    protected final Map<Class<? extends AbstractC7615a<?, ?>>, C7626a> f30338c = new HashMap();

    public AbstractC7616b(AbstractC7812a abstractC7812a, int i) {
        this.f30336a = abstractC7812a;
        this.f30337b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m445a(Class<? extends AbstractC7615a<?, ?>> cls) {
        this.f30338c.put(cls, new C7626a(this.f30336a, cls));
    }
}
