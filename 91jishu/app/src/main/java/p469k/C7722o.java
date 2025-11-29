package p469k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p446h.AbstractC7323f0;
import p469k.AbstractC7696h;

/* JADX INFO: Access modifiers changed from: package-private */
@IgnoreJRERequirement
/* renamed from: k.o */
/* loaded from: classes2.dex */
public final class C7722o extends AbstractC7696h.AbstractC7697a {

    /* renamed from: a */
    static final AbstractC7696h.AbstractC7697a f30493a = new C7722o();

    @IgnoreJRERequirement
    /* renamed from: k.o$a */
    /* loaded from: classes2.dex */
    static final class C7723a<T> implements AbstractC7696h<AbstractC7323f0, Optional<T>> {

        /* renamed from: a */
        final AbstractC7696h<AbstractC7323f0, T> f30494a;

        C7723a(AbstractC7696h<AbstractC7323f0, T> abstractC7696h) {
            this.f30494a = abstractC7696h;
        }

        @Override // p469k.AbstractC7696h
        /* renamed from: b */
        public Optional<T> mo318a(AbstractC7323f0 abstractC7323f0) {
            return Optional.ofNullable(this.f30494a.mo318a(abstractC7323f0));
        }
    }

    C7722o() {
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    @Nullable
    /* renamed from: d */
    public AbstractC7696h<AbstractC7323f0, ?> mo319d(Type type, Annotation[] annotationArr, C7750u c7750u) {
        if (AbstractC7696h.AbstractC7697a.m358b(type) != Optional.class) {
            return null;
        }
        return new C7723a(c7750u.m257h(AbstractC7696h.AbstractC7697a.m359a(0, (ParameterizedType) type), annotationArr));
    }
}
