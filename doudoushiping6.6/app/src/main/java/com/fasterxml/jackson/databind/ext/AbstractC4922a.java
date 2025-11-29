package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.util.C5105g;
import java.util.logging.Logger;

/* renamed from: com.fasterxml.jackson.databind.ext.a */
/* loaded from: classes2.dex */
public abstract class AbstractC4922a {

    /* renamed from: a */
    private static final AbstractC4922a f14697a;

    /* renamed from: a */
    public abstract PropertyName mo53567a(AnnotatedParameter annotatedParameter);

    /* renamed from: a */
    public abstract AbstractC4869d<?> mo53565a(Class<?> cls);

    /* renamed from: a */
    public abstract Boolean mo53566a(AbstractC4937a aVar);

    /* renamed from: b */
    public abstract AbstractC4926g<?> mo53562b(Class<?> cls);

    /* renamed from: b */
    public abstract Boolean mo53563b(AbstractC4937a aVar);

    /* renamed from: b */
    public abstract Class<?> mo53564b();

    static {
        AbstractC4922a aVar;
        try {
            aVar = (AbstractC4922a) C5105g.m52781b((Class<Object>) Class.forName("com.fasterxml.jackson.databind.ext.b"), false);
        } catch (Throwable unused) {
            Logger.getLogger(AbstractC4922a.class.getName()).warning("Unable to load JDK7 types (annotations, java.nio.file.Path): no Java7 support added");
            aVar = null;
        }
        f14697a = aVar;
    }

    /* renamed from: a */
    public static AbstractC4922a m53568a() {
        return f14697a;
    }
}
