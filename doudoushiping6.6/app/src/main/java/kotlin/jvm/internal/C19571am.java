package kotlin.jvm.internal;

import java.util.List;
import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19658c;
import kotlin.reflect.AbstractC19660d;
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

/* renamed from: kotlin.jvm.internal.am */
/* loaded from: classes.dex */
public class C19571am {

    /* renamed from: a */
    private static final String f60108a = "kotlin.jvm.functions.";

    /* renamed from: a */
    public AbstractC19662f m10679a(FunctionReference functionReference) {
        return functionReference;
    }

    /* renamed from: a */
    public AbstractC19666h m10677a(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* renamed from: a */
    public AbstractC19668i m10676a(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* renamed from: a */
    public AbstractC19670j m10675a(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    /* renamed from: a */
    public AbstractC19676l m10674a(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* renamed from: a */
    public AbstractC19678m m10673a(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    /* renamed from: a */
    public AbstractC19680n m10672a(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    /* renamed from: a */
    public AbstractC19658c m10681a(Class cls) {
        return new C19597s(cls);
    }

    /* renamed from: a */
    public AbstractC19658c m10680a(Class cls, String str) {
        return new C19597s(cls);
    }

    /* renamed from: b */
    public AbstractC19661e m10668b(Class cls, String str) {
        return new C19568aj(cls, str);
    }

    /* renamed from: b */
    public AbstractC19658c m10669b(Class cls) {
        return new C19597s(cls);
    }

    /* renamed from: c */
    public AbstractC19658c m10667c(Class cls, String str) {
        return new C19597s(cls);
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public String m10678a(Lambda lambda) {
        return m10671a((AbstractC19559aa) lambda);
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public String m10671a(AbstractC19559aa aaVar) {
        String obj = aaVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith(f60108a) ? obj.substring(21) : obj;
    }

    @AbstractC19148ah(m14484a = "1.4")
    /* renamed from: a */
    public AbstractC19682o m10670a(AbstractC19660d dVar, List<C19685q> list, boolean z) {
        return new C19577as(dVar, list, z);
    }
}
