package org.fourthline.cling.model;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.state.StateVariableAccessor;
import org.fourthline.cling.model.state.StateVariableValue;
import org.seamless.util.Exceptions;
import org.seamless.util.Reflections;

public class DefaultServiceManager<T> implements ServiceManager<T> {
    private static Logger log = Logger.getLogger(DefaultServiceManager.class.getName());
    protected final ReentrantLock lock;
    protected PropertyChangeSupport propertyChangeSupport;
    protected final LocalService<T> service;
    protected final Class<T> serviceClass;
    protected T serviceImpl;

    protected class DefaultPropertyChangeListener implements PropertyChangeListener {
        protected DefaultPropertyChangeListener() {
        }

        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            Logger access$000 = DefaultServiceManager.log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Property change event on local service: ");
            stringBuilder.append(propertyChangeEvent.getPropertyName());
            access$000.finer(stringBuilder.toString());
            String propertyName = propertyChangeEvent.getPropertyName();
            String str = ServiceManager.EVENTED_STATE_VARIABLES;
            if (!propertyName.equals(str)) {
                propertyChangeEvent = ModelUtil.fromCommaSeparatedList(propertyChangeEvent.getPropertyName());
                access$000 = DefaultServiceManager.log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Changed variable names: ");
                stringBuilder2.append(Arrays.toString(propertyChangeEvent));
                access$000.fine(stringBuilder2.toString());
                try {
                    propertyChangeEvent = DefaultServiceManager.this.getCurrentState(propertyChangeEvent);
                    if (!propertyChangeEvent.isEmpty()) {
                        DefaultServiceManager.this.getPropertyChangeSupport().firePropertyChange(str, null, propertyChangeEvent);
                    }
                } catch (PropertyChangeEvent propertyChangeEvent2) {
                    access$000 = DefaultServiceManager.log;
                    Level level = Level.SEVERE;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Error reading state of service after state variable update event: ");
                    stringBuilder2.append(Exceptions.unwrap(propertyChangeEvent2));
                    access$000.log(level, stringBuilder2.toString(), propertyChangeEvent2);
                }
            }
        }
    }

    protected int getLockTimeoutMillis() {
        return 500;
    }

    protected Collection<StateVariableValue> readInitialEventedStateVariableValues() throws Exception {
        return null;
    }

    protected DefaultServiceManager(LocalService<T> localService) {
        this(localService, null);
    }

    public DefaultServiceManager(LocalService<T> localService, Class<T> cls) {
        this.lock = new ReentrantLock(true);
        this.service = localService;
        this.serviceClass = cls;
    }

    protected void lock() {
        try {
            if (!this.lock.tryLock((long) getLockTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to acquire lock in milliseconds: ");
                stringBuilder.append(getLockTimeoutMillis());
                throw new RuntimeException(stringBuilder.toString());
            } else if (log.isLoggable(Level.FINEST)) {
                log.finest("Acquired lock");
            }
        } catch (InterruptedException e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Failed to acquire lock:");
            stringBuilder2.append(e);
            throw new RuntimeException(stringBuilder2.toString());
        }
    }

    protected void unlock() {
        if (log.isLoggable(Level.FINEST)) {
            log.finest("Releasing lock");
        }
        this.lock.unlock();
    }

    public LocalService<T> getService() {
        return this.service;
    }

    public T getImplementation() {
        lock();
        try {
            if (this.serviceImpl == null) {
                init();
            }
            T t = this.serviceImpl;
            return t;
        } finally {
            unlock();
        }
    }

    public PropertyChangeSupport getPropertyChangeSupport() {
        lock();
        try {
            if (this.propertyChangeSupport == null) {
                init();
            }
            PropertyChangeSupport propertyChangeSupport = this.propertyChangeSupport;
            return propertyChangeSupport;
        } finally {
            unlock();
        }
    }

    public void execute(Command<T> command) throws Exception {
        lock();
        try {
            command.execute(this);
        } finally {
            unlock();
        }
    }

    public Collection<StateVariableValue> getCurrentState() throws Exception {
        lock();
        try {
            Collection<StateVariableValue> readInitialEventedStateVariableValues = readInitialEventedStateVariableValues();
            if (readInitialEventedStateVariableValues != null) {
                log.fine("Obtained initial state variable values for event, skipping individual state variable accessors");
                return readInitialEventedStateVariableValues;
            }
            readInitialEventedStateVariableValues = new ArrayList();
            for (StateVariable stateVariable : getService().getStateVariables()) {
                if (stateVariable.getEventDetails().isSendEvents()) {
                    StateVariableAccessor accessor = getService().getAccessor(stateVariable);
                    if (accessor != null) {
                        readInitialEventedStateVariableValues.add(accessor.read(stateVariable, getImplementation()));
                    } else {
                        throw new IllegalStateException("No accessor for evented state variable");
                    }
                }
            }
            unlock();
            return readInitialEventedStateVariableValues;
        } finally {
            unlock();
        }
    }

    protected Collection<StateVariableValue> getCurrentState(String[] strArr) throws Exception {
        lock();
        try {
            Collection<StateVariableValue> arrayList = new ArrayList();
            for (String trim : strArr) {
                Logger logger;
                StringBuilder stringBuilder;
                String trim2 = trim2.trim();
                StateVariable stateVariable = getService().getStateVariable(trim2);
                if (stateVariable != null) {
                    if (stateVariable.getEventDetails().isSendEvents()) {
                        StateVariableAccessor accessor = getService().getAccessor(stateVariable);
                        if (accessor == null) {
                            logger = log;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Ignoring evented state variable without accessor: ");
                            stringBuilder.append(trim2);
                            logger.warning(stringBuilder.toString());
                        } else {
                            arrayList.add(accessor.read(stateVariable, getImplementation()));
                        }
                    }
                }
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring unknown or non-evented state variable: ");
                stringBuilder.append(trim2);
                logger.fine(stringBuilder.toString());
            }
            return arrayList;
        } finally {
            unlock();
        }
    }

    protected void init() {
        log.fine("No service implementation instance available, initializing...");
        try {
            this.serviceImpl = createServiceInstance();
            this.propertyChangeSupport = createPropertyChangeSupport(this.serviceImpl);
            this.propertyChangeSupport.addPropertyChangeListener(createPropertyChangeListener(this.serviceImpl));
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not initialize implementation: ");
            stringBuilder.append(e);
            throw new RuntimeException(stringBuilder.toString(), e);
        }
    }

    protected T createServiceInstance() throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.serviceClass;
        if (r0 == 0) goto L_0x0040;
    L_0x0004:
        r1 = 1;
        r2 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x001d }
        r3 = org.fourthline.cling.model.meta.LocalService.class;	 Catch:{ NoSuchMethodException -> 0x001d }
        r4 = 0;	 Catch:{ NoSuchMethodException -> 0x001d }
        r2[r4] = r3;	 Catch:{ NoSuchMethodException -> 0x001d }
        r0 = r0.getConstructor(r2);	 Catch:{ NoSuchMethodException -> 0x001d }
        r1 = new java.lang.Object[r1];	 Catch:{ NoSuchMethodException -> 0x001d }
        r2 = r5.getService();	 Catch:{ NoSuchMethodException -> 0x001d }
        r1[r4] = r2;	 Catch:{ NoSuchMethodException -> 0x001d }
        r0 = r0.newInstance(r1);	 Catch:{ NoSuchMethodException -> 0x001d }
        return r0;
    L_0x001d:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Creating new service implementation instance with no-arg constructor: ";
        r1.append(r2);
        r2 = r5.serviceClass;
        r2 = r2.getName();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
        r0 = r5.serviceClass;
        r0 = r0.newInstance();
        return r0;
    L_0x0040:
        r0 = new java.lang.IllegalStateException;
        r1 = "Subclass has to provide service class or override createServiceInstance()";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.DefaultServiceManager.createServiceInstance():T");
    }

    protected PropertyChangeSupport createPropertyChangeSupport(T t) throws Exception {
        Method getterMethod = Reflections.getGetterMethod(t.getClass(), "propertyChangeSupport");
        if (getterMethod == null || !PropertyChangeSupport.class.isAssignableFrom(getterMethod.getReturnType())) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Creating new PropertyChangeSupport for service implementation: ");
            stringBuilder.append(t.getClass().getName());
            logger.fine(stringBuilder.toString());
            return new PropertyChangeSupport(t);
        }
        Logger logger2 = log;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Service implementation instance offers PropertyChangeSupport, using that: ");
        stringBuilder2.append(t.getClass().getName());
        logger2.fine(stringBuilder2.toString());
        return (PropertyChangeSupport) getterMethod.invoke(t, new Object[0]);
    }

    protected PropertyChangeListener createPropertyChangeListener(T t) throws Exception {
        return new DefaultPropertyChangeListener();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(") Implementation: ");
        stringBuilder.append(this.serviceImpl);
        return stringBuilder.toString();
    }
}
