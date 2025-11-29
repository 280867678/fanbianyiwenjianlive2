package p468j.p469a.p470a;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC8188a;
import p468j.p469a.p470a.p472i.C7992a;

/* renamed from: j.a.a.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7982b {

    /* renamed from: a */
    protected final AbstractC8188a f31208a;

    /* renamed from: b */
    protected final int f31209b;

    /* renamed from: c */
    protected final Map<Class<? extends AbstractC7981a<?, ?>>, C7992a> f31210c = new HashMap();

    public AbstractC7982b(AbstractC8188a abstractC8188a, int i) {
        this.f31208a = abstractC8188a;
        this.f31209b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m477a(Class<? extends AbstractC7981a<?, ?>> cls) {
        this.f31210c.put(cls, new C7992a(this.f31208a, cls));
    }
}
