package p462j.p463a.p464a;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC7812a;

/* renamed from: j.a.a.c */
/* loaded from: classes2.dex */
public class C7617c {

    /* renamed from: a */
    private final AbstractC7812a f30339a;

    /* renamed from: b */
    private final Map<Class<?>, AbstractC7615a<?, ?>> f30340b = new HashMap();

    public C7617c(AbstractC7812a abstractC7812a) {
        this.f30339a = abstractC7812a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T> void m444a(Class<T> cls, AbstractC7615a<T, ?> abstractC7615a) {
        this.f30340b.put(cls, abstractC7615a);
    }
}
