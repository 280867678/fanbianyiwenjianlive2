package p472k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p448h.AbstractC7296f0;
import p472k.AbstractC7669h;

/* JADX INFO: Access modifiers changed from: package-private */
@IgnoreJRERequirement
/* renamed from: k.o */
/* loaded from: classes2.dex */
public final class C7695o extends AbstractC7669h.AbstractC7670a {

    /* renamed from: a */
    static final AbstractC7669h.AbstractC7670a f27644a = new C7695o();

    @IgnoreJRERequirement
    /* renamed from: k.o$a */
    /* loaded from: classes2.dex */
    static final class C7696a<T> implements AbstractC7669h<AbstractC7296f0, Optional<T>> {

        /* renamed from: a */
        final AbstractC7669h<AbstractC7296f0, T> f27645a;

        C7696a(AbstractC7669h<AbstractC7296f0, T> abstractC7669h) {
            this.f27645a = abstractC7669h;
        }

        @Override // p472k.AbstractC7669h
        /* renamed from: b */
        public Optional<T> mo21084a(AbstractC7296f0 abstractC7296f0) {
            return Optional.ofNullable(this.f27645a.mo21084a(abstractC7296f0));
        }
    }

    C7695o() {
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    @Nullable
    /* renamed from: d */
    public AbstractC7669h<AbstractC7296f0, ?> mo21083d(Type type, Annotation[] annotationArr, C7723u c7723u) {
        if (AbstractC7669h.AbstractC7670a.m32452b(type) != Optional.class) {
            return null;
        }
        return new C7696a(c7723u.mo26358h(AbstractC7669h.AbstractC7670a.m32451a(0, (ParameterizedType) type), annotationArr));
    }
}
