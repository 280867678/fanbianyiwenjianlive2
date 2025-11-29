package com.lody.virtual.client.hook.proxies.window.session;

import android.view.WindowManager;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.hook.base.StaticMethodProxy;
import com.lody.virtual.helper.utils.ArrayUtils;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class BaseMethodProxy extends StaticMethodProxy {
    public BaseMethodProxy(String str) {
        super(str);
    }

    @Override // com.lody.virtual.client.hook.base.MethodProxy
    public Object call(Object obj, Method method, Object... objArr) throws Throwable {
        WindowManager.LayoutParams layoutParams;
        int indexOfFirst = ArrayUtils.indexOfFirst(objArr, WindowManager.LayoutParams.class);
        if (!(indexOfFirst == -1 || (layoutParams = (WindowManager.LayoutParams) objArr[indexOfFirst]) == null)) {
            layoutParams.packageName = MethodProxy.getHostPkg();
        }
        return method.invoke(obj, objArr);
    }
}
