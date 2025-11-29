package com.lody.virtual.client.hook.proxies.content;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.lody.virtual.client.VClientImpl;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.helper.utils.OSUtils;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class MethodProxies {

    /* loaded from: classes2.dex */
    static class NotifyChange extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean beforeCall(Object obj, Method method, Object... objArr) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.beforeCall(obj, method, objArr);
            }
            ApplicationInfo currentApplicationInfo = VClientImpl.get().getCurrentApplicationInfo();
            if (currentApplicationInfo == null) {
                return super.beforeCall(obj, method, objArr);
            }
            int i = currentApplicationInfo.targetSdkVersion;
            int length = objArr.length;
            int i2 = -1;
            for (int i3 = 0; i3 < length; i3++) {
                Object obj2 = objArr[length - 1];
                if (obj2 != null && obj2.getClass() == Integer.class && ((Integer) obj2).intValue() == i) {
                    i2 = i3;
                }
            }
            if (i2 != -1) {
                objArr[i2] = 25;
            }
            return super.beforeCall(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            try {
                return super.call(obj, method, objArr);
            } catch (Throwable th) {
                if (!(th.getCause() instanceof SecurityException) || !OSUtils.getInstance().isAndroidQ()) {
                    throw th;
                }
                th.printStackTrace();
                return null;
            }
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "notifyChange";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* loaded from: classes2.dex */
    static class RegisterContentObserver extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            try {
                return super.call(obj, method, objArr);
            } catch (Throwable th) {
                if (th.getCause() instanceof SecurityException) {
                    th.printStackTrace();
                    return null;
                }
                throw th;
            }
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "registerContentObserver";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() && OSUtils.getInstance().isAndroidQ();
        }
    }
}
