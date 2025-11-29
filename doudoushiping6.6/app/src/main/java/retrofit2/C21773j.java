package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.C19977ad;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.j */
/* loaded from: classes.dex */
public final class C21773j<ResponseT, ReturnT> extends AbstractC21810t<ReturnT> {

    /* renamed from: a */
    private final C21804q f67459a;

    /* renamed from: b */
    private final AbstractC19999e.AbstractC20000a f67460b;

    /* renamed from: c */
    private final AbstractC21753d<ResponseT, ReturnT> f67461c;

    /* renamed from: d */
    private final AbstractC21763g<AbstractC19979ae, ResponseT> f67462d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <ResponseT, ReturnT> C21773j<ResponseT, ReturnT> m362a(C21807s sVar, Method method, C21804q qVar) {
        AbstractC21753d b = m361b(sVar, method);
        Type a = b.mo368a();
        if (a == C21806r.class || a == C19977ad.class) {
            throw C21811u.m252a(method, "'" + C21811u.m249a(a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (!qVar.f67525a.equals("HEAD") || Void.class.equals(a)) {
            return new C21773j<>(qVar, sVar.f67563a, b, m363a(sVar, method, a));
        } else {
            throw C21811u.m252a(method, "HEAD method must use Void as response type.", new Object[0]);
        }
    }

    /* renamed from: b */
    private static <ResponseT, ReturnT> AbstractC21753d<ResponseT, ReturnT> m361b(C21807s sVar, Method method) {
        Type genericReturnType = method.getGenericReturnType();
        try {
            return (AbstractC21753d<ResponseT, ReturnT>) sVar.m283a(genericReturnType, method.getAnnotations());
        } catch (RuntimeException e) {
            throw C21811u.m250a(method, e, "Unable to create call adapter for %s", genericReturnType);
        }
    }

    /* renamed from: a */
    private static <ResponseT> AbstractC21763g<AbstractC19979ae, ResponseT> m363a(C21807s sVar, Method method, Type type) {
        try {
            return sVar.m276b(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw C21811u.m250a(method, e, "Unable to create converter for %s", type);
        }
    }

    private C21773j(C21804q qVar, AbstractC19999e.AbstractC20000a aVar, AbstractC21753d<ResponseT, ReturnT> dVar, AbstractC21763g<AbstractC19979ae, ResponseT> gVar) {
        this.f67459a = qVar;
        this.f67460b = aVar;
        this.f67461c = dVar;
        this.f67462d = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // retrofit2.AbstractC21810t
    /* renamed from: a */
    public ReturnT mo258a(Object[] objArr) {
        return this.f67461c.mo367a(new C21775l(this.f67459a, objArr, this.f67460b, this.f67462d));
    }
}
