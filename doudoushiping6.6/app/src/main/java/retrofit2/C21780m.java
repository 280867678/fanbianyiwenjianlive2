package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.AbstractC19979ae;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.AbstractC21763g;

@IgnoreJRERequirement
/* renamed from: retrofit2.m */
/* loaded from: classes3.dex */
final class C21780m extends AbstractC21763g.AbstractC21764a {

    /* renamed from: a */
    static final AbstractC21763g.AbstractC21764a f67480a = new C21780m();

    C21780m() {
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    @Nullable
    public AbstractC21763g<AbstractC19979ae, ?> responseBodyConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
        if (getRawType(type) != Optional.class) {
            return null;
        }
        return new C21781a(sVar.m276b(getParameterUpperBound(0, (ParameterizedType) type), annotationArr));
    }

    @IgnoreJRERequirement
    /* renamed from: retrofit2.m$a */
    /* loaded from: classes.dex */
    static final class C21781a<T> implements AbstractC21763g<AbstractC19979ae, Optional<T>> {

        /* renamed from: a */
        final AbstractC21763g<AbstractC19979ae, T> f67481a;

        C21781a(AbstractC21763g<AbstractC19979ae, T> gVar) {
            this.f67481a = gVar;
        }

        /* renamed from: a */
        public Optional<T> convert(AbstractC19979ae aeVar) throws IOException {
            return Optional.ofNullable(this.f67481a.convert(aeVar));
        }
    }
}
