package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.AbstractC21753d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.h */
/* loaded from: classes3.dex */
public final class C21765h extends AbstractC21753d.AbstractC21754a {

    /* renamed from: a */
    static final AbstractC21753d.AbstractC21754a f67445a = new C21765h();

    C21765h() {
    }

    @Override // retrofit2.AbstractC21753d.AbstractC21754a
    @Nullable
    /* renamed from: a */
    public AbstractC21753d<?, ?> mo369a(Type type, Annotation[] annotationArr, C21807s sVar) {
        if (m373a(type) != AbstractC21751c.class) {
            return null;
        }
        final Type e = C21811u.m236e(type);
        return new AbstractC21753d<Object, AbstractC21751c<?>>() { // from class: retrofit2.h.1
            /* renamed from: b */
            public AbstractC21751c<Object> mo367a(AbstractC21751c<Object> cVar) {
                return cVar;
            }

            @Override // retrofit2.AbstractC21753d
            /* renamed from: a */
            public Type mo368a() {
                return e;
            }
        };
    }
}
