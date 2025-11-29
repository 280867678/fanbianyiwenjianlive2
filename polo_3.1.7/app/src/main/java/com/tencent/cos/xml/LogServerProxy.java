package com.tencent.cos.xml;

import android.content.Context;
import com.tencent.qcloud.core.logger.FileLogAdapter;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes2.dex */
public class LogServerProxy {
    public static final String TAG = "LogServerProxy";
    public static LogServerProxy instance;
    public Context applicationContext;
    public Method destroyResourceMethod;
    public FileLogAdapter fileLogAdapter;
    public Object logServer;
    public Method setOnLogListenerMethod;
    public final String className = "com.tencent.qcloud.logutils.LogServer";
    public final String interfaceName = "com.tencent.qcloud.logutils.OnLogListener";
    public final String interfaceMethodName = "onLoad";

    /* loaded from: classes2.dex */
    public class a implements InvocationHandler {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ FileLogAdapter f6269b;

        public a(LogServerProxy logServerProxy, FileLogAdapter fileLogAdapter) {
            this.f6269b = fileLogAdapter;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if ("onLoad".equals(method.getName())) {
                return this.f6269b.getLogFilesDesc(30);
            }
            return null;
        }
    }

    public LogServerProxy(Context context, FileLogAdapter fileLogAdapter) {
        this.applicationContext = context;
        this.fileLogAdapter = fileLogAdapter;
        try {
            Class<?> cls = Class.forName("com.tencent.qcloud.logutils.LogServer");
            Constructor<?> constructor = cls.getConstructor(Context.class);
            if (constructor != null) {
                this.logServer = constructor.newInstance(this.applicationContext);
            }
            this.destroyResourceMethod = cls.getDeclaredMethod("destroy", new Class[0]);
            if (this.destroyResourceMethod != null) {
                this.destroyResourceMethod.setAccessible(true);
            }
            Class<?> cls2 = Class.forName("com.tencent.qcloud.logutils.OnLogListener");
            Object newProxyInstance = Proxy.newProxyInstance(LogServerProxy.class.getClassLoader(), new Class[]{cls2}, new a(this, fileLogAdapter));
            this.setOnLogListenerMethod = cls.getDeclaredMethod("setOnLogListener", cls2);
            if (this.setOnLogListenerMethod != null) {
                this.setOnLogListenerMethod.setAccessible(true);
                this.setOnLogListenerMethod.invoke(this.logServer, newProxyInstance);
            }
        } catch (ClassNotFoundException unused) {
            QCloudLogger.d(TAG, "com.tencent.qcloud.logutils.LogServer : not found", new Object[0]);
        } catch (IllegalAccessException e2) {
            QCloudLogger.d(TAG, e2.getMessage() + " : not found", new Object[0]);
        } catch (InstantiationException e3) {
            QCloudLogger.d(TAG, e3.getMessage() + " : not found", new Object[0]);
        } catch (NoSuchMethodException e4) {
            QCloudLogger.d(TAG, e4.getMessage() + " : not found", new Object[0]);
        } catch (InvocationTargetException e5) {
            QCloudLogger.d(TAG, e5.getMessage() + " : not found", new Object[0]);
        }
    }

    public static LogServerProxy getInstance() {
        return instance;
    }

    public static void init(Context context, FileLogAdapter fileLogAdapter) {
        synchronized (LogServerProxy.class) {
            if (instance == null) {
                instance = new LogServerProxy(context, fileLogAdapter);
            }
        }
    }

    public void destroy() {
        Method method;
        Object obj = this.logServer;
        if (obj != null && (method = this.destroyResourceMethod) != null) {
            try {
                method.invoke(obj, new Object[0]);
            } catch (IllegalAccessException e2) {
                QCloudLogger.d(TAG, e2.getMessage(), new Object[0]);
            } catch (InvocationTargetException e3) {
                QCloudLogger.d(TAG, e3.getMessage(), new Object[0]);
            }
        }
    }

    public FileLogAdapter getFileLogAdapter() {
        return this.fileLogAdapter;
    }
}
