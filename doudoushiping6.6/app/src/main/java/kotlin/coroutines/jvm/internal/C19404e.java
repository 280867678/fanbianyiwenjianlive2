package kotlin.coroutines.jvm.internal;

import com.fasterxml.jackson.core.C4781d;
import com.one.cucumber.p292ui.search.SearchItemFragment;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\bH\u0002\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\bH\u0002\u001a\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b*\u00020\bH\u0001¢\u0006\u0002\u0010\r\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\bH\u0001¢\u0006\u0002\b\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m10020e = {"COROUTINES_DEBUG_METADATA_VERSION", "", "checkDebugMetadataVersion", "", "expected", "actual", "getDebugMetadataAnnotation", "Lkotlin/coroutines/jvm/internal/DebugMetadata;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "getLabel", "getSpilledVariableFieldMapping", "", "", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)[Ljava/lang/String;", "getStackTraceElementImpl", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "kotlin-stdlib"})
/* renamed from: kotlin.coroutines.jvm.internal.e */
/* loaded from: classes.dex */
public final class C19404e {

    /* renamed from: a */
    private static final int f59960a = 1;

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19544e(m10785a = "getStackTraceElement")
    /* renamed from: a */
    public static final StackTraceElement m11365a(@AbstractC21186d BaseContinuationImpl getStackTraceElementImpl) {
        String str;
        C19563ae.m10736f(getStackTraceElementImpl, "$this$getStackTraceElementImpl");
        AbstractC19403d c = m11363c(getStackTraceElementImpl);
        if (c == null) {
            return null;
        }
        m11366a(1, c.m11374a());
        int d = m11362d(getStackTraceElementImpl);
        int i = d < 0 ? -1 : c.m11372c()[d];
        String a = C19406g.f59962b.m11358a(getStackTraceElementImpl);
        if (a == null) {
            str = c.m11367h();
        } else {
            str = a + C4781d.f14060a + c.m11367h();
        }
        return new StackTraceElement(str, c.m11368g(), c.m11373b(), i);
    }

    /* renamed from: c */
    private static final AbstractC19403d m11363c(@AbstractC21186d BaseContinuationImpl baseContinuationImpl) {
        return (AbstractC19403d) baseContinuationImpl.getClass().getAnnotation(AbstractC19403d.class);
    }

    /* renamed from: d */
    private static final int m11362d(@AbstractC21186d BaseContinuationImpl baseContinuationImpl) {
        try {
            Field field = baseContinuationImpl.getClass().getDeclaredField(SearchItemFragment.f33956c);
            C19563ae.m10749b(field, "field");
            field.setAccessible(true);
            Object obj = field.get(baseContinuationImpl);
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private static final void m11366a(int i, int i2) {
        if (i2 > i) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21187e
    @AbstractC19544e(m10785a = "getSpilledVariableFieldMapping")
    /* renamed from: b */
    public static final String[] m11364b(@AbstractC21186d BaseContinuationImpl getSpilledVariableFieldMapping) {
        C19563ae.m10736f(getSpilledVariableFieldMapping, "$this$getSpilledVariableFieldMapping");
        AbstractC19403d c = m11363c(getSpilledVariableFieldMapping);
        if (c == null) {
            return null;
        }
        m11366a(1, c.m11374a());
        ArrayList arrayList = new ArrayList();
        int d = m11362d(getSpilledVariableFieldMapping);
        int[] f = c.m11369f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            if (f[i] == d) {
                arrayList.add(c.m11370e()[i]);
                arrayList.add(c.m11371d()[i]);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
