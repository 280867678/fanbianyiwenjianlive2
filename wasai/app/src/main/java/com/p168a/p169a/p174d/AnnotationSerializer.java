package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import sun.reflect.annotation.AnnotationType;

/* renamed from: com.a.a.d.d */
/* loaded from: classes.dex */
public class AnnotationSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static AnnotationSerializer f7746a = new AnnotationSerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        Class<?>[] interfaces = obj.getClass().getInterfaces();
        if (interfaces.length == 1 && interfaces[0].isAnnotation()) {
            Map members = AnnotationType.getInstance(interfaces[0]).members();
            JSONObject eVar = new JSONObject(members.size());
            Object obj3 = null;
            for (Map.Entry entry : members.entrySet()) {
                try {
                    obj3 = ((Method) entry.getValue()).invoke(obj, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
                eVar.put((String) entry.getKey(), JSON.m17435b(obj3));
            }
            agVar.m17073c(eVar);
        }
    }
}
