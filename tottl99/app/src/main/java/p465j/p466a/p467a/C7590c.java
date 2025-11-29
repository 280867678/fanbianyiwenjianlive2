package p465j.p466a.p467a;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC7784a;

/* renamed from: j.a.a.c */
/* loaded from: classes2.dex */
public class C7590c {

    /* renamed from: a */
    private final AbstractC7784a f27490a;

    /* renamed from: b */
    private final Map<Class<?>, AbstractC7588a<?, ?>> f27491b = new HashMap();

    public C7590c(AbstractC7784a abstractC7784a) {
        this.f27490a = abstractC7784a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T> void mo26153a(Class<T> cls, AbstractC7588a<T, ?> abstractC7588a) {
        this.f27491b.put(cls, abstractC7588a);
    }
}
