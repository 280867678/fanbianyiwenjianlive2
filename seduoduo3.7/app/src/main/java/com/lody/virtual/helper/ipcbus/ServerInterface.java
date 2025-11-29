package com.lody.virtual.helper.ipcbus;

import com.lody.virtual.helper.collection.SparseArray;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ServerInterface {
    public final SparseArray<IPCMethod> codeToInterfaceMethod;
    public Class<?> interfaceClass;
    public final Map<Method, IPCMethod> methodToIPCMethodMap;

    public ServerInterface(Class<?> cls) {
        this.interfaceClass = cls;
        Method[] methods = cls.getMethods();
        this.codeToInterfaceMethod = new SparseArray<>(methods.length);
        this.methodToIPCMethodMap = new HashMap(methods.length);
        int i = 0;
        while (i < methods.length) {
            int i2 = i + 1;
            IPCMethod iPCMethod = new IPCMethod(i2, methods[i], cls.getName());
            this.codeToInterfaceMethod.put(i2, iPCMethod);
            this.methodToIPCMethodMap.put(methods[i], iPCMethod);
            i = i2;
        }
    }

    public IPCMethod getIPCMethod(int i) {
        return this.codeToInterfaceMethod.get(i);
    }

    public Class<?> getInterfaceClass() {
        return this.interfaceClass;
    }

    public String getInterfaceName() {
        return this.interfaceClass.getName();
    }

    public IPCMethod getIPCMethod(Method method) {
        return this.methodToIPCMethodMap.get(method);
    }
}
