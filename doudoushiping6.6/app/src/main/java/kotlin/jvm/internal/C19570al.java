package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.AbstractC19148ah;
import kotlin.collections.C19273l;
import kotlin.reflect.AbstractC19658c;
import kotlin.reflect.AbstractC19661e;
import kotlin.reflect.AbstractC19662f;
import kotlin.reflect.AbstractC19666h;
import kotlin.reflect.AbstractC19668i;
import kotlin.reflect.AbstractC19670j;
import kotlin.reflect.AbstractC19676l;
import kotlin.reflect.AbstractC19678m;
import kotlin.reflect.AbstractC19680n;
import kotlin.reflect.AbstractC19682o;
import kotlin.reflect.C19685q;

/* renamed from: kotlin.jvm.internal.al */
/* loaded from: classes.dex */
public class C19570al {

    /* renamed from: a */
    static final String f60105a = " (Kotlin reflection is not available)";

    /* renamed from: b */
    private static final C19571am f60106b;

    /* renamed from: c */
    private static final AbstractC19658c[] f60107c;

    static {
        C19571am amVar = null;
        try {
            amVar = (C19571am) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (amVar == null) {
            amVar = new C19571am();
        }
        f60106b = amVar;
        f60107c = new AbstractC19658c[0];
    }

    /* renamed from: a */
    public static AbstractC19658c m10704a(Class cls) {
        return f60106b.m10681a(cls);
    }

    /* renamed from: a */
    public static AbstractC19658c m10703a(Class cls, String str) {
        return f60106b.m10680a(cls, str);
    }

    /* renamed from: b */
    public static AbstractC19661e m10688b(Class cls, String str) {
        return f60106b.m10668b(cls, str);
    }

    /* renamed from: b */
    public static AbstractC19658c m10689b(Class cls) {
        return f60106b.m10669b(cls);
    }

    /* renamed from: c */
    public static AbstractC19658c m10683c(Class cls, String str) {
        return f60106b.m10667c(cls, str);
    }

    /* renamed from: a */
    public static AbstractC19658c[] m10690a(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return f60107c;
        }
        AbstractC19658c[] cVarArr = new AbstractC19658c[length];
        for (int i = 0; i < length; i++) {
            cVarArr[i] = m10689b(clsArr[i]);
        }
        return cVarArr;
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static String m10698a(Lambda lambda) {
        return f60106b.m10678a(lambda);
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static String m10691a(AbstractC19559aa aaVar) {
        return f60106b.m10671a(aaVar);
    }

    /* renamed from: a */
    public static AbstractC19662f m10699a(FunctionReference functionReference) {
        return f60106b.m10679a(functionReference);
    }

    /* renamed from: a */
    public static AbstractC19676l m10694a(PropertyReference0 propertyReference0) {
        return f60106b.m10674a(propertyReference0);
    }

    /* renamed from: a */
    public static AbstractC19666h m10697a(MutablePropertyReference0 mutablePropertyReference0) {
        return f60106b.m10677a(mutablePropertyReference0);
    }

    /* renamed from: a */
    public static AbstractC19678m m10693a(PropertyReference1 propertyReference1) {
        return f60106b.m10673a(propertyReference1);
    }

    /* renamed from: a */
    public static AbstractC19668i m10696a(MutablePropertyReference1 mutablePropertyReference1) {
        return f60106b.m10676a(mutablePropertyReference1);
    }

    /* renamed from: a */
    public static AbstractC19680n m10692a(PropertyReference2 propertyReference2) {
        return f60106b.m10672a(propertyReference2);
    }

    /* renamed from: a */
    public static AbstractC19670j m10695a(MutablePropertyReference2 mutablePropertyReference2) {
        return f60106b.m10675a(mutablePropertyReference2);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: c */
    public static AbstractC19682o m10684c(Class cls) {
        return f60106b.m10670a(m10689b(cls), Collections.emptyList(), false);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: a */
    public static AbstractC19682o m10702a(Class cls, C19685q qVar) {
        return f60106b.m10670a(m10689b(cls), Collections.singletonList(qVar), false);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: a */
    public static AbstractC19682o m10701a(Class cls, C19685q qVar, C19685q qVar2) {
        return f60106b.m10670a(m10689b(cls), Arrays.asList(qVar, qVar2), false);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: a */
    public static AbstractC19682o m10700a(Class cls, C19685q... qVarArr) {
        return f60106b.m10670a(m10689b(cls), C19273l.m12194t(qVarArr), false);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: d */
    public static AbstractC19682o m10682d(Class cls) {
        return f60106b.m10670a(m10689b(cls), Collections.emptyList(), true);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: b */
    public static AbstractC19682o m10687b(Class cls, C19685q qVar) {
        return f60106b.m10670a(m10689b(cls), Collections.singletonList(qVar), true);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: b */
    public static AbstractC19682o m10686b(Class cls, C19685q qVar, C19685q qVar2) {
        return f60106b.m10670a(m10689b(cls), Arrays.asList(qVar, qVar2), true);
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: b */
    public static AbstractC19682o m10685b(Class cls, C19685q... qVarArr) {
        return f60106b.m10670a(m10689b(cls), C19273l.m12194t(qVarArr), true);
    }
}
