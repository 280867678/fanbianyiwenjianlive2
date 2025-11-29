package org.eclipse.jetty.util.p572a;

import com.umeng.commonsdk.proguard.C16041ao;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.eclipse.jetty.util.p572a.C20859a;

/* renamed from: org.eclipse.jetty.util.a.e */
/* loaded from: classes.dex */
public class C20873e implements C20859a.AbstractC20863c {

    /* renamed from: a */
    private boolean f65034a;

    /* renamed from: b */
    private Set f65035b;

    public C20873e() {
        this.f65035b = null;
        this.f65034a = false;
    }

    public C20873e(boolean z) {
        this.f65035b = null;
        this.f65034a = z;
    }

    public C20873e(boolean z, String[] strArr) {
        this.f65035b = null;
        this.f65034a = z;
        if (strArr != null) {
            this.f65035b = new HashSet(Arrays.asList(strArr));
        }
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public Object mo3500a(Map map) {
        if (!this.f65034a) {
            return map;
        }
        throw new UnsupportedOperationException();
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public void mo3501a(Object obj, C20859a.AbstractC20866f fVar) {
        Method[] methods;
        String str;
        try {
            obj.getClass();
            if (this.f65034a) {
                fVar.mo3534a((Class) obj.getClass());
            }
            for (Method method : obj.getClass().getMethods()) {
                if (!Modifier.isStatic(method.getModifiers()) && method.getParameterTypes().length == 0 && method.getReturnType() != null && method.getDeclaringClass() != Object.class) {
                    String name = method.getName();
                    if (name.startsWith(C16041ao.f49850ac)) {
                        str = name.substring(2, 3).toLowerCase(Locale.ENGLISH) + name.substring(3);
                    } else if (name.startsWith("get")) {
                        str = name.substring(3, 4).toLowerCase(Locale.ENGLISH) + name.substring(4);
                    }
                    if (m3522a(str, obj, method)) {
                        fVar.mo3530a(str, method.invoke(obj, null));
                    }
                }
            }
        } catch (Throwable th) {
            throw new IllegalArgumentException(th);
        }
    }

    /* renamed from: a */
    protected boolean m3522a(String str, Object obj, Method method) {
        Set set = this.f65035b;
        return set == null || !set.contains(str);
    }
}
