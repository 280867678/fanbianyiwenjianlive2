package org.fourthline.cling.model.gena;

import java.beans.PropertyChangeListener;
import java.net.URL;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.StateVariable;
import org.fourthline.cling.model.state.StateVariableValue;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.seamless.util.Exceptions;

public abstract class LocalGENASubscription extends GENASubscription<LocalService> implements PropertyChangeListener {
    private static Logger log = Logger.getLogger(LocalGENASubscription.class.getName());
    final List<URL> callbackURLs;
    final Map<String, Long> lastSentNumericValue = new HashMap();
    final Map<String, Long> lastSentTimestamp = new HashMap();

    public abstract void ended(CancelReason cancelReason);

    protected LocalGENASubscription(LocalService localService, List<URL> list) throws Exception {
        super(localService);
        this.callbackURLs = list;
    }

    public LocalGENASubscription(LocalService localService, Integer num, List<URL> list) throws Exception {
        super(localService);
        setSubscriptionDuration(num);
        log.fine("Reading initial state of local service at subscription time");
        localService = new Date().getTime();
        this.currentValues.clear();
        Collection<StateVariableValue> currentState = ((LocalService) getService()).getManager().getCurrentState();
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Got evented state variable values: ");
        stringBuilder.append(currentState.size());
        logger.finer(stringBuilder.toString());
        for (StateVariableValue stateVariableValue : currentState) {
            this.currentValues.put(stateVariableValue.getStateVariable().getName(), stateVariableValue);
            if (log.isLoggable(Level.FINEST)) {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Read state variable value '");
                stringBuilder2.append(stateVariableValue.getStateVariable().getName());
                stringBuilder2.append("': ");
                stringBuilder2.append(stateVariableValue.toString());
                logger2.finer(stringBuilder2.toString());
            }
            this.lastSentTimestamp.put(stateVariableValue.getStateVariable().getName(), Long.valueOf(localService));
            if (stateVariableValue.getStateVariable().isModeratedNumericType()) {
                this.lastSentNumericValue.put(stateVariableValue.getStateVariable().getName(), Long.valueOf(stateVariableValue.toString()));
            }
        }
        localService = new StringBuilder();
        localService.append("uuid:");
        localService.append(UUID.randomUUID());
        this.subscriptionId = localService.toString();
        this.currentSequence = new UnsignedIntegerFourBytes(0);
        this.callbackURLs = list;
    }

    public synchronized List<URL> getCallbackURLs() {
        return this.callbackURLs;
    }

    public synchronized void registerOnService() {
        ((LocalService) getService()).getManager().getPropertyChangeSupport().addPropertyChangeListener(this);
    }

    public synchronized void establish() {
        established();
    }

    public synchronized void end(CancelReason cancelReason) {
        try {
            ((LocalService) getService()).getManager().getPropertyChangeSupport().removePropertyChangeListener(this);
        } catch (Throwable e) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Removal of local service property change listener failed: ");
            stringBuilder.append(Exceptions.unwrap(e));
            logger.warning(stringBuilder.toString());
        }
        ended(cancelReason);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void propertyChange(java.beans.PropertyChangeEvent r9) {
        /*
        r8 = this;
        monitor-enter(r8);
        r0 = r9.getPropertyName();	 Catch:{ all -> 0x00da }
        r1 = "_EventedStateVariables";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x00da }
        if (r0 != 0) goto L_0x000f;
    L_0x000d:
        monitor-exit(r8);
        return;
    L_0x000f:
        r0 = log;	 Catch:{ all -> 0x00da }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00da }
        r1.<init>();	 Catch:{ all -> 0x00da }
        r2 = "Eventing triggered, getting state for subscription: ";
        r1.append(r2);	 Catch:{ all -> 0x00da }
        r2 = r8.getSubscriptionId();	 Catch:{ all -> 0x00da }
        r1.append(r2);	 Catch:{ all -> 0x00da }
        r1 = r1.toString();	 Catch:{ all -> 0x00da }
        r0.fine(r1);	 Catch:{ all -> 0x00da }
        r0 = new java.util.Date;	 Catch:{ all -> 0x00da }
        r0.<init>();	 Catch:{ all -> 0x00da }
        r0 = r0.getTime();	 Catch:{ all -> 0x00da }
        r9 = r9.getNewValue();	 Catch:{ all -> 0x00da }
        r9 = (java.util.Collection) r9;	 Catch:{ all -> 0x00da }
        r2 = r8.moderateStateVariables(r0, r9);	 Catch:{ all -> 0x00da }
        r3 = r8.currentValues;	 Catch:{ all -> 0x00da }
        r3.clear();	 Catch:{ all -> 0x00da }
        r9 = r9.iterator();	 Catch:{ all -> 0x00da }
    L_0x0045:
        r3 = r9.hasNext();	 Catch:{ all -> 0x00da }
        if (r3 == 0) goto L_0x00af;
    L_0x004b:
        r3 = r9.next();	 Catch:{ all -> 0x00da }
        r3 = (org.fourthline.cling.model.state.StateVariableValue) r3;	 Catch:{ all -> 0x00da }
        r4 = r3.getStateVariable();	 Catch:{ all -> 0x00da }
        r4 = r4.getName();	 Catch:{ all -> 0x00da }
        r5 = r2.contains(r4);	 Catch:{ all -> 0x00da }
        if (r5 != 0) goto L_0x0045;
    L_0x005f:
        r5 = log;	 Catch:{ all -> 0x00da }
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00da }
        r6.<init>();	 Catch:{ all -> 0x00da }
        r7 = "Adding state variable value to current values of event: ";
        r6.append(r7);	 Catch:{ all -> 0x00da }
        r7 = r3.getStateVariable();	 Catch:{ all -> 0x00da }
        r6.append(r7);	 Catch:{ all -> 0x00da }
        r7 = " = ";
        r6.append(r7);	 Catch:{ all -> 0x00da }
        r6.append(r3);	 Catch:{ all -> 0x00da }
        r6 = r6.toString();	 Catch:{ all -> 0x00da }
        r5.fine(r6);	 Catch:{ all -> 0x00da }
        r5 = r8.currentValues;	 Catch:{ all -> 0x00da }
        r6 = r3.getStateVariable();	 Catch:{ all -> 0x00da }
        r6 = r6.getName();	 Catch:{ all -> 0x00da }
        r5.put(r6, r3);	 Catch:{ all -> 0x00da }
        r5 = r8.lastSentTimestamp;	 Catch:{ all -> 0x00da }
        r6 = java.lang.Long.valueOf(r0);	 Catch:{ all -> 0x00da }
        r5.put(r4, r6);	 Catch:{ all -> 0x00da }
        r5 = r3.getStateVariable();	 Catch:{ all -> 0x00da }
        r5 = r5.isModeratedNumericType();	 Catch:{ all -> 0x00da }
        if (r5 == 0) goto L_0x0045;
    L_0x00a1:
        r5 = r8.lastSentNumericValue;	 Catch:{ all -> 0x00da }
        r3 = r3.toString();	 Catch:{ all -> 0x00da }
        r3 = java.lang.Long.valueOf(r3);	 Catch:{ all -> 0x00da }
        r5.put(r4, r3);	 Catch:{ all -> 0x00da }
        goto L_0x0045;
    L_0x00af:
        r9 = r8.currentValues;	 Catch:{ all -> 0x00da }
        r9 = r9.size();	 Catch:{ all -> 0x00da }
        if (r9 <= 0) goto L_0x00d1;
    L_0x00b7:
        r9 = log;	 Catch:{ all -> 0x00da }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00da }
        r0.<init>();	 Catch:{ all -> 0x00da }
        r1 = "Propagating new state variable values to subscription: ";
        r0.append(r1);	 Catch:{ all -> 0x00da }
        r0.append(r8);	 Catch:{ all -> 0x00da }
        r0 = r0.toString();	 Catch:{ all -> 0x00da }
        r9.fine(r0);	 Catch:{ all -> 0x00da }
        r8.eventReceived();	 Catch:{ all -> 0x00da }
        goto L_0x00d8;
    L_0x00d1:
        r9 = log;	 Catch:{ all -> 0x00da }
        r0 = "No state variable values for event (all moderated out?), not triggering event";
        r9.fine(r0);	 Catch:{ all -> 0x00da }
    L_0x00d8:
        monitor-exit(r8);
        return;
    L_0x00da:
        r9 = move-exception;
        monitor-exit(r8);
        goto L_0x00de;
    L_0x00dd:
        throw r9;
    L_0x00de:
        goto L_0x00dd;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.gena.LocalGENASubscription.propertyChange(java.beans.PropertyChangeEvent):void");
    }

    protected synchronized Set<String> moderateStateVariables(long j, Collection<StateVariableValue> collection) {
        Set<String> hashSet;
        hashSet = new HashSet();
        for (StateVariableValue stateVariableValue : collection) {
            StateVariable stateVariable = stateVariableValue.getStateVariable();
            String name = stateVariableValue.getStateVariable().getName();
            Logger logger;
            StringBuilder stringBuilder;
            if (stateVariable.getEventDetails().getEventMaximumRateMilliseconds() == 0 && stateVariable.getEventDetails().getEventMinimumDelta() == 0) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Variable is not moderated: ");
                stringBuilder.append(stateVariable);
                logger.finer(stringBuilder.toString());
            } else if (!this.lastSentTimestamp.containsKey(name)) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Variable is moderated but was never sent before: ");
                stringBuilder.append(stateVariable);
                logger.finer(stringBuilder.toString());
            } else if (stateVariable.getEventDetails().getEventMaximumRateMilliseconds() > 0 && j <= ((Long) this.lastSentTimestamp.get(name)).longValue() + ((long) stateVariable.getEventDetails().getEventMaximumRateMilliseconds())) {
                logger = log;
                r4 = new StringBuilder();
                r4.append("Excluding state variable with maximum rate: ");
                r4.append(stateVariable);
                logger.finer(r4.toString());
                hashSet.add(name);
            } else if (stateVariable.isModeratedNumericType() && this.lastSentNumericValue.get(name) != null) {
                long longValue = Long.valueOf(((Long) this.lastSentNumericValue.get(name)).longValue()).longValue();
                long longValue2 = Long.valueOf(stateVariableValue.toString()).longValue();
                long eventMinimumDelta = (long) stateVariable.getEventDetails().getEventMinimumDelta();
                if (longValue2 > longValue && longValue2 - longValue < eventMinimumDelta) {
                    logger = log;
                    r4 = new StringBuilder();
                    r4.append("Excluding state variable with minimum delta: ");
                    r4.append(stateVariable);
                    logger.finer(r4.toString());
                    hashSet.add(name);
                } else if (longValue2 < longValue && longValue - longValue2 < eventMinimumDelta) {
                    logger = log;
                    r4 = new StringBuilder();
                    r4.append("Excluding state variable with minimum delta: ");
                    r4.append(stateVariable);
                    logger.finer(r4.toString());
                    hashSet.add(name);
                }
            }
        }
        return hashSet;
    }

    public synchronized void incrementSequence() {
        this.currentSequence.increment(true);
    }

    public synchronized void setSubscriptionDuration(Integer num) {
        this.requestedDurationSeconds = num == null ? 1800 : num.intValue();
        setActualSubscriptionDurationSeconds(this.requestedDurationSeconds);
    }
}
