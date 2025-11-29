package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p451h.AbstractC7666f0;
import p475k.AbstractC8062h;

/* JADX INFO: Access modifiers changed from: package-private */
@IgnoreJRERequirement
/* renamed from: k.o */
/* loaded from: classes2.dex */
public final class C8088o extends AbstractC8062h.AbstractC8063a {

    /* renamed from: a */
    static final AbstractC8062h.AbstractC8063a f31365a = new C8088o();

    @IgnoreJRERequirement
    /* renamed from: k.o$a */
    /* loaded from: classes2.dex */
    static final class C8089a<T> implements AbstractC8062h<AbstractC7666f0, Optional<T>> {

        /* renamed from: a */
        final AbstractC8062h<AbstractC7666f0, T> f31366a;

        C8089a(AbstractC8062h<AbstractC7666f0, T> abstractC8062h) {
            this.f31366a = abstractC8062h;
        }

        @Override // p475k.AbstractC8062h
        /* renamed from: b */
        public Optional<T> mo350a(AbstractC7666f0 abstractC7666f0) {
            return Optional.ofNullable(this.f31366a.mo350a(abstractC7666f0));
        }
    }

    C8088o() {
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    @Nullable
    /* renamed from: d */
    public AbstractC8062h<AbstractC7666f0, ?> mo351d(Type type, Annotation[] annotationArr, C8116u c8116u) {
        if (AbstractC8062h.AbstractC8063a.m390b(type) != Optional.class) {
            return null;
        }
        return new C8089a(c8116u.m289h(AbstractC8062h.AbstractC8063a.m391a(0, (ParameterizedType) type), annotationArr));
    }
}
