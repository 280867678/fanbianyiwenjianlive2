package org.seamless.statemachine;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* renamed from: org.seamless.statemachine.c */
/* loaded from: classes.dex */
public class C21456c implements InvocationHandler {

    /* renamed from: a */
    public static final String f66284a = "onEntry";

    /* renamed from: b */
    public static final String f66285b = "onExit";

    /* renamed from: f */
    private static Logger f66286f = Logger.getLogger(C21456c.class.getName());

    /* renamed from: c */
    final Class f66287c;

    /* renamed from: d */
    final Map<Class, Object> f66288d = new ConcurrentHashMap();

    /* renamed from: e */
    Object f66289e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21456c(List<Class<?>> list, Class<?> cls, Class[] clsArr, Object[] objArr) {
        Object newInstance;
        Logger logger = f66286f;
        logger.fine("Creating state machine with initial state: " + cls);
        this.f66287c = cls;
        for (Class<?> cls2 : list) {
            if (clsArr != null) {
                try {
                    newInstance = cls2.getConstructor(clsArr).newInstance(objArr);
                    continue;
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException("State " + cls2.getName() + " has the wrong constructor: " + e, e);
                } catch (Exception e2) {
                    throw new RuntimeException("State " + cls2.getName() + " can't be instantiated: " + e2, e2);
                }
            } else {
                newInstance = cls2.newInstance();
                continue;
            }
            Logger logger2 = f66286f;
            logger2.fine("Adding state instance: " + newInstance.getClass().getName());
            this.f66288d.put(cls2, newInstance);
        }
        if (this.f66288d.containsKey(cls)) {
            this.f66289e = this.f66288d.get(cls);
            synchronized (this) {
                m1442a(this.f66289e);
            }
            return;
        }
        throw new RuntimeException("Initial state not in list of states: " + cls);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        synchronized (this) {
            if (AbstractC21454a.f66282a.equals(method.getName()) && method.getParameterTypes().length == 0) {
                return this.f66289e;
            } else if (!AbstractC21454a.f66283b.equals(method.getName()) || method.getParameterTypes().length != 1 || objArr.length != 1 || objArr[0] == null || !(objArr[0] instanceof Class)) {
                Method a = m1441a(method);
                Logger logger = f66286f;
                logger.fine("Invoking signal method of current state: " + a.toString());
                Object invoke = a.invoke(this.f66289e, objArr);
                if (invoke != null && (invoke instanceof Class)) {
                    Class cls = (Class) invoke;
                    if (this.f66288d.containsKey(cls)) {
                        Logger logger2 = f66286f;
                        logger2.fine("Executing transition to next state: " + cls.getName());
                        m1440b(this.f66289e);
                        this.f66289e = this.f66288d.get(cls);
                        m1442a(this.f66289e);
                    }
                }
                return invoke;
            } else {
                Object obj2 = this.f66288d.get((Class) objArr[0]);
                if (obj2 != null) {
                    Logger logger3 = f66286f;
                    logger3.finer("Forcing state machine into state: " + obj2.getClass().getName());
                    m1440b(this.f66289e);
                    this.f66289e = obj2;
                    m1442a(obj2);
                    return null;
                }
                throw new TransitionException("Can't force to invalid state: " + objArr[0]);
            }
        }
    }

    /* renamed from: a */
    private Method m1441a(Method method) {
        try {
            return this.f66289e.getClass().getMethod(method.getName(), method.getParameterTypes());
        } catch (NoSuchMethodException unused) {
            throw new TransitionException("State '" + this.f66289e.getClass().getName() + "' doesn't support signal '" + method.getName() + "'");
        }
    }

    /* renamed from: a */
    private void m1442a(Object obj) {
        Logger logger = f66286f;
        logger.fine("Trying to invoke entry method of state: " + obj.getClass().getName());
        try {
            obj.getClass().getMethod(f66284a, new Class[0]).invoke(obj, new Object[0]);
        } catch (NoSuchMethodException unused) {
            Logger logger2 = f66286f;
            logger2.finer("No entry method found on state: " + obj.getClass().getName());
        } catch (Exception e) {
            throw new TransitionException("State '" + obj.getClass().getName() + "' entry method threw exception: " + e, e);
        }
    }

    /* renamed from: b */
    private void m1440b(Object obj) {
        Logger logger = f66286f;
        logger.finer("Trying to invoking exit method of state: " + obj.getClass().getName());
        try {
            obj.getClass().getMethod("onExit", new Class[0]).invoke(obj, new Object[0]);
        } catch (NoSuchMethodException unused) {
            Logger logger2 = f66286f;
            logger2.finer("No exit method found on state: " + obj.getClass().getName());
        } catch (Exception e) {
            throw new TransitionException("State '" + obj.getClass().getName() + "' exit method threw exception: " + e, e);
        }
    }
}
