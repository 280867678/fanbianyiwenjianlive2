package p468j.p469a.p470a;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC8188a;

/* renamed from: j.a.a.c */
/* loaded from: classes2.dex */
public class C7983c {

    /* renamed from: a */
    private final AbstractC8188a f31211a;

    /* renamed from: b */
    private final Map<Class<?>, AbstractC7981a<?, ?>> f31212b = new HashMap();

    public C7983c(AbstractC8188a abstractC8188a) {
        this.f31211a = abstractC8188a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T> void m476a(Class<T> cls, AbstractC7981a<T, ?> abstractC7981a) {
        this.f31212b.put(cls, abstractC7981a);
    }
}
