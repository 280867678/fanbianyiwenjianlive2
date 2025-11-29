package com;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: ۢۖۢۖۢۖۢۖۖۖۖۢۖۢۢۖۢۖۢۢۢۖۖۢۖۢۢۢۖۖ */
/* renamed from: com.je */
/* loaded from: classes6.dex */
public class C7955je implements InvocationHandler {

    /* renamed from: a */
    public final List<String> f25998a;

    /* renamed from: b */
    public boolean f25999b;

    /* renamed from: c */
    public String f26000c;

    public C7955je(List<String> list) {
        this.f25998a = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2;
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = C8600oh.f27720b;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return true;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.f25999b = true;
            return null;
        } else if (name.equals("protocols") && objArr.length == 0) {
            return this.f25998a;
        } else {
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                List list = (List) objArr[0];
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        obj2 = this.f25998a.get(0);
                        break;
                    } else if (this.f25998a.contains(list.get(i))) {
                        obj2 = list.get(i);
                        break;
                    } else {
                        i++;
                    }
                }
                String str = (String) obj2;
                this.f26000c = str;
                return str;
            } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            } else {
                this.f26000c = (String) objArr[0];
                return null;
            }
        }
    }
}
