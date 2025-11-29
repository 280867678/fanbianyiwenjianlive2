package com.google.common.eventbus;

import com.google.common.annotations.Beta;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

@Beta
/* loaded from: classes2.dex */
public class EventBus {

    /* renamed from: a */
    public static final Logger f25707a = Logger.getLogger(EventBus.class.getName());

    /* renamed from: b */
    public final String f25708b;

    /* renamed from: c */
    public final Executor f25709c;

    /* renamed from: d */
    public final SubscriberExceptionHandler f25710d;

    /* renamed from: e */
    public final SubscriberRegistry f25711e;

    /* renamed from: f */
    public final Dispatcher f25712f;

    public EventBus() {
        this("default");
    }

    /* renamed from: a */
    public final String m17498a() {
        return this.f25708b;
    }

    public String toString() {
        return MoreObjects.m19062a(this).m19054b(this.f25708b).toString();
    }

    public EventBus(String str) {
        this(str, MoreExecutors.m16777a(), Dispatcher.m17499a(), LoggingHandler.f25713a);
    }

    /* renamed from: a */
    public void m17497a(Throwable th, SubscriberExceptionContext subscriberExceptionContext) {
        Preconditions.m19035a(th);
        Preconditions.m19035a(subscriberExceptionContext);
        try {
            this.f25710d.mo17486a(th, subscriberExceptionContext);
        } catch (Throwable th2) {
            f25707a.log(Level.SEVERE, String.format(Locale.ROOT, "Exception %s thrown while handling exception: %s", th2, th), th2);
        }
    }

    /* loaded from: classes2.dex */
    static final class LoggingHandler implements SubscriberExceptionHandler {

        /* renamed from: a */
        public static final LoggingHandler f25713a = new LoggingHandler();

        /* renamed from: b */
        public static String m17495b(SubscriberExceptionContext subscriberExceptionContext) {
            Method d = subscriberExceptionContext.m17487d();
            return "Exception thrown by subscriber method " + d.getName() + '(' + d.getParameterTypes()[0].getName() + ") on subscriber " + subscriberExceptionContext.m17488c() + " when dispatching event: " + subscriberExceptionContext.m17490a();
        }

        @Override // com.google.common.eventbus.SubscriberExceptionHandler
        /* renamed from: a */
        public void mo17486a(Throwable th, SubscriberExceptionContext subscriberExceptionContext) {
            Logger a = m17496a(subscriberExceptionContext);
            if (a.isLoggable(Level.SEVERE)) {
                a.log(Level.SEVERE, m17495b(subscriberExceptionContext), th);
            }
        }

        /* renamed from: a */
        public static Logger m17496a(SubscriberExceptionContext subscriberExceptionContext) {
            return Logger.getLogger(EventBus.class.getName() + "." + subscriberExceptionContext.m17489b().m17498a());
        }
    }

    public EventBus(String str, Executor executor, Dispatcher dispatcher, SubscriberExceptionHandler subscriberExceptionHandler) {
        this.f25711e = new SubscriberRegistry(this);
        Preconditions.m19035a(str);
        this.f25708b = str;
        Preconditions.m19035a(executor);
        this.f25709c = executor;
        Preconditions.m19035a(dispatcher);
        this.f25712f = dispatcher;
        Preconditions.m19035a(subscriberExceptionHandler);
        this.f25710d = subscriberExceptionHandler;
    }
}
