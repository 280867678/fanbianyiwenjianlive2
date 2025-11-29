package kotlin.jvm.internal;

import java.util.Collection;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.markers.KMarkers;
import kotlin.jvm.internal.markers.KMutableCollection;

/* loaded from: classes.dex */
public class TypeIntrinsics {
    /* renamed from: a */
    public static <T extends Throwable> T m3881a(T t) {
        Intrinsics.m3928a((Throwable) t, TypeIntrinsics.class.getName());
        return t;
    }

    /* renamed from: b */
    public static Collection m3880b(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            m3886a(e);
            throw null;
        }
    }

    /* renamed from: c */
    public static int m3878c(Object obj) {
        if (obj instanceof FunctionBase) {
            return ((FunctionBase) obj).mo3917d();
        }
        if (obj instanceof Functions) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof Function3) {
            return 3;
        }
        if (obj instanceof Function4) {
            return 4;
        }
        if (obj instanceof Function5) {
            return 5;
        }
        if (obj instanceof Function6) {
            return 6;
        }
        if (obj instanceof Function7) {
            return 7;
        }
        if (obj instanceof Function8) {
            return 8;
        }
        if (obj instanceof Function9) {
            return 9;
        }
        if (obj instanceof Function10) {
            return 10;
        }
        if (obj instanceof Function11) {
            return 11;
        }
        if (obj instanceof Function12) {
            return 12;
        }
        if (obj instanceof Function13) {
            return 13;
        }
        if (obj instanceof Function14) {
            return 14;
        }
        if (obj instanceof Function15) {
            return 15;
        }
        if (obj instanceof Function16) {
            return 16;
        }
        if (obj instanceof Function17) {
            return 17;
        }
        if (obj instanceof Function18) {
            return 18;
        }
        if (obj instanceof Function19) {
            return 19;
        }
        if (obj instanceof Function20) {
            return 20;
        }
        if (obj instanceof Function21) {
            return 21;
        }
        return obj instanceof Function22 ? 22 : -1;
    }

    /* renamed from: a */
    public static void m3883a(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        m3882a(name + " cannot be cast to " + str);
        throw null;
    }

    /* renamed from: b */
    public static boolean m3879b(Object obj, int i) {
        return (obj instanceof Function) && m3878c(obj) == i;
    }

    /* renamed from: a */
    public static void m3882a(String str) {
        m3886a(new ClassCastException(str));
        throw null;
    }

    /* renamed from: a */
    public static ClassCastException m3886a(ClassCastException classCastException) {
        m3881a(classCastException);
        throw classCastException;
    }

    /* renamed from: a */
    public static Collection m3885a(Object obj) {
        if (!(obj instanceof KMarkers) || (obj instanceof KMutableCollection)) {
            return m3880b(obj);
        }
        m3883a(obj, "kotlin.collections.MutableCollection");
        throw null;
    }

    /* renamed from: a */
    public static Object m3884a(Object obj, int i) {
        if (obj == null || m3879b(obj, i)) {
            return obj;
        }
        m3883a(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }
}
