package kotlin.jvm.internal;

import com.amazonaws.services.p092s3.internal.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC19613k;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.internal.p510a.AbstractC19551b;
import kotlin.jvm.internal.p510a.AbstractC19552c;
import kotlin.jvm.internal.p510a.AbstractC19553d;
import kotlin.jvm.internal.p510a.AbstractC19554e;
import kotlin.jvm.internal.p510a.AbstractC19555f;
import kotlin.jvm.internal.p510a.AbstractC19556g;
import kotlin.jvm.internal.p510a.AbstractC19558h;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19519c;
import kotlin.jvm.p509a.AbstractC19520d;
import kotlin.jvm.p509a.AbstractC19521e;
import kotlin.jvm.p509a.AbstractC19522f;
import kotlin.jvm.p509a.AbstractC19523g;
import kotlin.jvm.p509a.AbstractC19524h;
import kotlin.jvm.p509a.AbstractC19525i;
import kotlin.jvm.p509a.AbstractC19526j;
import kotlin.jvm.p509a.AbstractC19527k;
import kotlin.jvm.p509a.AbstractC19528l;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19530n;
import kotlin.jvm.p509a.AbstractC19531o;
import kotlin.jvm.p509a.AbstractC19532p;
import kotlin.jvm.p509a.AbstractC19533q;
import kotlin.jvm.p509a.AbstractC19534r;
import kotlin.jvm.p509a.AbstractC19535s;
import kotlin.jvm.p509a.AbstractC19536t;
import kotlin.jvm.p509a.AbstractC19537u;
import kotlin.jvm.p509a.AbstractC19538v;
import kotlin.jvm.p509a.AbstractC19539w;

/* renamed from: kotlin.jvm.internal.ar */
/* loaded from: classes.dex */
public class C19576ar {
    /* renamed from: a */
    private static <T extends Throwable> T m10653a(T t) {
        return (T) C19563ae.m10751a((Throwable) t, C19576ar.class.getName());
    }

    /* renamed from: a */
    public static void m10655a(Object obj, String str) {
        String name = obj == null ? Constants.f8361n : obj.getClass().getName();
        m10654a(name + " cannot be cast to " + str);
    }

    /* renamed from: a */
    public static void m10654a(String str) {
        throw m10659a(new ClassCastException(str));
    }

    /* renamed from: a */
    public static ClassCastException m10659a(ClassCastException classCastException) {
        throw ((ClassCastException) m10653a(classCastException));
    }

    /* renamed from: a */
    public static boolean m10658a(Object obj) {
        return (obj instanceof Iterator) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19553d));
    }

    /* renamed from: b */
    public static Iterator m10652b(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19553d)) {
            m10655a(obj, "kotlin.collections.MutableIterator");
        }
        return m10649c(obj);
    }

    /* renamed from: b */
    public static Iterator m10650b(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19553d)) {
            m10654a(str);
        }
        return m10649c(obj);
    }

    /* renamed from: c */
    public static Iterator m10649c(Object obj) {
        try {
            return (Iterator) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: d */
    public static boolean m10647d(Object obj) {
        return (obj instanceof ListIterator) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19555f));
    }

    /* renamed from: e */
    public static ListIterator m10645e(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19555f)) {
            m10655a(obj, "kotlin.collections.MutableListIterator");
        }
        return m10643f(obj);
    }

    /* renamed from: c */
    public static ListIterator m10648c(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19555f)) {
            m10654a(str);
        }
        return m10643f(obj);
    }

    /* renamed from: f */
    public static ListIterator m10643f(Object obj) {
        try {
            return (ListIterator) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: g */
    public static boolean m10641g(Object obj) {
        return (obj instanceof Iterable) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19552c));
    }

    /* renamed from: h */
    public static Iterable m10639h(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19552c)) {
            m10655a(obj, "kotlin.collections.MutableIterable");
        }
        return m10637i(obj);
    }

    /* renamed from: d */
    public static Iterable m10646d(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19552c)) {
            m10654a(str);
        }
        return m10637i(obj);
    }

    /* renamed from: i */
    public static Iterable m10637i(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: j */
    public static boolean m10635j(Object obj) {
        return (obj instanceof Collection) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19551b));
    }

    /* renamed from: k */
    public static Collection m10634k(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19551b)) {
            m10655a(obj, "kotlin.collections.MutableCollection");
        }
        return m10633l(obj);
    }

    /* renamed from: e */
    public static Collection m10644e(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19551b)) {
            m10654a(str);
        }
        return m10633l(obj);
    }

    /* renamed from: l */
    public static Collection m10633l(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: m */
    public static boolean m10632m(Object obj) {
        return (obj instanceof List) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19554e));
    }

    /* renamed from: n */
    public static List m10631n(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19554e)) {
            m10655a(obj, "kotlin.collections.MutableList");
        }
        return m10630o(obj);
    }

    /* renamed from: f */
    public static List m10642f(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19554e)) {
            m10654a(str);
        }
        return m10630o(obj);
    }

    /* renamed from: o */
    public static List m10630o(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: p */
    public static boolean m10629p(Object obj) {
        return (obj instanceof Set) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19558h));
    }

    /* renamed from: q */
    public static Set m10628q(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19558h)) {
            m10655a(obj, "kotlin.collections.MutableSet");
        }
        return m10627r(obj);
    }

    /* renamed from: g */
    public static Set m10640g(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19558h)) {
            m10654a(str);
        }
        return m10627r(obj);
    }

    /* renamed from: r */
    public static Set m10627r(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: s */
    public static boolean m10626s(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19556g));
    }

    /* renamed from: t */
    public static Map m10625t(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19556g)) {
            m10655a(obj, "kotlin.collections.MutableMap");
        }
        return m10624u(obj);
    }

    /* renamed from: h */
    public static Map m10638h(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19556g)) {
            m10654a(str);
        }
        return m10624u(obj);
    }

    /* renamed from: u */
    public static Map m10624u(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: v */
    public static boolean m10623v(Object obj) {
        return (obj instanceof Map.Entry) && (!(obj instanceof AbstractC19550a) || (obj instanceof AbstractC19556g.AbstractC19557a));
    }

    /* renamed from: w */
    public static Map.Entry m10622w(Object obj) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19556g.AbstractC19557a)) {
            m10655a(obj, "kotlin.collections.MutableMap.MutableEntry");
        }
        return m10621x(obj);
    }

    /* renamed from: i */
    public static Map.Entry m10636i(Object obj, String str) {
        if ((obj instanceof AbstractC19550a) && !(obj instanceof AbstractC19556g.AbstractC19557a)) {
            m10654a(str);
        }
        return m10621x(obj);
    }

    /* renamed from: x */
    public static Map.Entry m10621x(Object obj) {
        try {
            return (Map.Entry) obj;
        } catch (ClassCastException e) {
            throw m10659a(e);
        }
    }

    /* renamed from: y */
    public static int m10620y(Object obj) {
        if (obj instanceof AbstractC19559aa) {
            return ((AbstractC19559aa) obj).getArity();
        }
        if (obj instanceof AbstractC19517a) {
            return 0;
        }
        if (obj instanceof AbstractC19518b) {
            return 1;
        }
        if (obj instanceof AbstractC19529m) {
            return 2;
        }
        if (obj instanceof AbstractC19533q) {
            return 3;
        }
        if (obj instanceof AbstractC19534r) {
            return 4;
        }
        if (obj instanceof AbstractC19535s) {
            return 5;
        }
        if (obj instanceof AbstractC19536t) {
            return 6;
        }
        if (obj instanceof AbstractC19537u) {
            return 7;
        }
        if (obj instanceof AbstractC19538v) {
            return 8;
        }
        if (obj instanceof AbstractC19539w) {
            return 9;
        }
        if (obj instanceof AbstractC19519c) {
            return 10;
        }
        if (obj instanceof AbstractC19520d) {
            return 11;
        }
        if (obj instanceof AbstractC19521e) {
            return 12;
        }
        if (obj instanceof AbstractC19522f) {
            return 13;
        }
        if (obj instanceof AbstractC19523g) {
            return 14;
        }
        if (obj instanceof AbstractC19524h) {
            return 15;
        }
        if (obj instanceof AbstractC19525i) {
            return 16;
        }
        if (obj instanceof AbstractC19526j) {
            return 17;
        }
        if (obj instanceof AbstractC19527k) {
            return 18;
        }
        if (obj instanceof AbstractC19528l) {
            return 19;
        }
        if (obj instanceof AbstractC19530n) {
            return 20;
        }
        if (obj instanceof AbstractC19531o) {
            return 21;
        }
        return obj instanceof AbstractC19532p ? 22 : -1;
    }

    /* renamed from: a */
    public static boolean m10657a(Object obj, int i) {
        return (obj instanceof AbstractC19613k) && m10620y(obj) == i;
    }

    /* renamed from: b */
    public static Object m10651b(Object obj, int i) {
        if (obj != null && !m10657a(obj, i)) {
            m10655a(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    /* renamed from: a */
    public static Object m10656a(Object obj, int i, String str) {
        if (obj != null && !m10657a(obj, i)) {
            m10654a(str);
        }
        return obj;
    }
}
