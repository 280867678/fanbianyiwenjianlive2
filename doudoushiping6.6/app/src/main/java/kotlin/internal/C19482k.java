package kotlin.internal;

import java.lang.reflect.Method;
import java.util.regex.MatchResult;
import kotlin.AbstractC19741t;
import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.internal.C19563ae;
import kotlin.random.AbstractC19648e;
import kotlin.random.C19644b;
import kotlin.text.C19758h;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0011"}, m10020e = {"Lkotlin/internal/PlatformImplementations;", "", "()V", "addSuppressed", "", "cause", "", "exception", "defaultPlatformRandom", "Lkotlin/random/Random;", "getMatchResultNamedGroup", "Lkotlin/text/MatchGroup;", "matchResult", "Ljava/util/regex/MatchResult;", "name", "", "ReflectAddSuppressedMethod", "kotlin-stdlib"})
/* renamed from: kotlin.internal.k */
/* loaded from: classes.dex */
public class C19482k {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m10020e = {"Lkotlin/internal/PlatformImplementations$ReflectAddSuppressedMethod;", "", "()V", "method", "Ljava/lang/reflect/Method;", "kotlin-stdlib"})
    /* renamed from: kotlin.internal.k$a */
    /* loaded from: classes.dex */
    private static final class C19483a {
        @AbstractC19542c
        @AbstractC21187e

        /* renamed from: a */
        public static final Method f60041a;

        /* renamed from: b */
        public static final C19483a f60042b = new C19483a();

        /* JADX WARN: Removed duplicated region for block: B:11:0x0045 A[LOOP:0: B:3:0x0015->B:11:0x0045, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[EDGE_INSN: B:15:0x0049->B:13:0x0049 ?: BREAK  , SYNTHETIC] */
        static {
            /*
                kotlin.internal.k$a r0 = new kotlin.internal.k$a
                r0.<init>()
                kotlin.internal.C19482k.C19483a.f60042b = r0
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableClass.methods"
                kotlin.jvm.internal.C19563ae.m10749b(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L15:
                if (r4 >= r2) goto L48
                r5 = r1[r4]
                java.lang.String r6 = "it"
                kotlin.jvm.internal.C19563ae.m10749b(r5, r6)
                java.lang.String r6 = r5.getName()
                java.lang.String r7 = "addSuppressed"
                boolean r6 = kotlin.jvm.internal.C19563ae.m10758a(r6, r7)
                if (r6 == 0) goto L41
                java.lang.Class[] r6 = r5.getParameterTypes()
                java.lang.String r7 = "it.parameterTypes"
                kotlin.jvm.internal.C19563ae.m10749b(r6, r7)
                java.lang.Object r6 = kotlin.collections.C19273l.m12356k(r6)
                java.lang.Class r6 = (java.lang.Class) r6
                boolean r6 = kotlin.jvm.internal.C19563ae.m10758a(r6, r0)
                if (r6 == 0) goto L41
                r6 = 1
                goto L42
            L41:
                r6 = 0
            L42:
                if (r6 == 0) goto L45
                goto L49
            L45:
                int r4 = r4 + 1
                goto L15
            L48:
                r5 = 0
            L49:
                kotlin.internal.C19482k.C19483a.f60041a = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.C19482k.C19483a.<clinit>():void");
        }

        private C19483a() {
        }
    }

    /* renamed from: a */
    public void mo10989a(@AbstractC21186d Throwable cause, @AbstractC21186d Throwable exception) {
        C19563ae.m10736f(cause, "cause");
        C19563ae.m10736f(exception, "exception");
        Method method = C19483a.f60041a;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    @AbstractC21187e
    /* renamed from: a */
    public C19758h m10988a(@AbstractC21186d MatchResult matchResult, @AbstractC21186d String name) {
        C19563ae.m10736f(matchResult, "matchResult");
        C19563ae.m10736f(name, "name");
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }

    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19648e m10990a() {
        return new C19644b();
    }
}
