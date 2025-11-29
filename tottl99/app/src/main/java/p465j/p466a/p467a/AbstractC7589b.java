package p465j.p466a.p467a;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC7784a;
import p465j.p466a.p467a.p469i.C7599a;

/* renamed from: j.a.a.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7589b {

    /* renamed from: a */
    protected final AbstractC7784a f27487a;

    /* renamed from: b */
    protected final int f27488b;

    /* renamed from: c */
    protected final Map<Class<? extends AbstractC7588a<?, ?>>, C7599a> f27489c = new HashMap();

    public AbstractC7589b(AbstractC7784a abstractC7784a, int i) {
        this.f27487a = abstractC7784a;
        this.f27488b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo26152a(Class<? extends AbstractC7588a<?, ?>> cls) {
        this.f27489c.put(cls, new C7599a(this.f27487a, cls));
    }
}
