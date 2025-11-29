package org.fourthline.cling.support.avtransport.impl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.support.avtransport.AVTransportErrorCode;
import org.fourthline.cling.support.avtransport.AVTransportException;
import org.fourthline.cling.support.avtransport.AbstractAVTransportService;
import org.fourthline.cling.support.avtransport.impl.state.AbstractState;
import org.fourthline.cling.support.lastchange.LastChange;
import org.fourthline.cling.support.model.AVTransport;
import org.fourthline.cling.support.model.DeviceCapabilities;
import org.fourthline.cling.support.model.MediaInfo;
import org.fourthline.cling.support.model.PositionInfo;
import org.fourthline.cling.support.model.StorageMedium;
import org.fourthline.cling.support.model.TransportInfo;
import org.fourthline.cling.support.model.TransportSettings;
import org.seamless.statemachine.StateMachineBuilder;

public class AVTransportService<T extends AVTransport> extends AbstractAVTransportService {
    private static final Logger log = Logger.getLogger(AVTransportService.class.getName());
    final Class<? extends AbstractState> initialState;
    final Class<? extends AVTransportStateMachine> stateMachineDefinition;
    private final Map<Long, AVTransportStateMachine> stateMachines;
    final Class<? extends AVTransport> transportClass;

    public AVTransportService(Class<? extends AVTransportStateMachine> cls, Class<? extends AbstractState> cls2) {
        this(cls, cls2, AVTransport.class);
    }

    public AVTransportService(Class<? extends AVTransportStateMachine> cls, Class<? extends AbstractState> cls2, Class<T> cls3) {
        this.stateMachines = new ConcurrentHashMap();
        this.stateMachineDefinition = cls;
        this.initialState = cls2;
        this.transportClass = cls3;
    }

    public void setAVTransportURI(org.fourthline.cling.model.types.UnsignedIntegerFourBytes r2, java.lang.String r3, java.lang.String r4) throws org.fourthline.cling.support.avtransport.AVTransportException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = new java.net.URI;	 Catch:{ Exception -> 0x001b }
        r0.<init>(r3);	 Catch:{ Exception -> 0x001b }
        r3 = 1;
        r2 = r1.findStateMachine(r2, r3);	 Catch:{ TransitionException -> 0x000e }
        r2.setTransportURI(r0, r4);	 Catch:{ TransitionException -> 0x000e }
        return;
    L_0x000e:
        r2 = move-exception;
        r3 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r4 = org.fourthline.cling.support.avtransport.AVTransportErrorCode.TRANSITION_NOT_AVAILABLE;
        r2 = r2.getMessage();
        r3.<init>(r4, r2);
        throw r3;
    L_0x001b:
        r2 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r3 = org.fourthline.cling.model.types.ErrorCode.INVALID_ARGS;
        r4 = "CurrentURI can not be null or malformed";
        r2.<init>(r3, r4);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.avtransport.impl.AVTransportService.setAVTransportURI(org.fourthline.cling.model.types.UnsignedIntegerFourBytes, java.lang.String, java.lang.String):void");
    }

    public void setNextAVTransportURI(org.fourthline.cling.model.types.UnsignedIntegerFourBytes r2, java.lang.String r3, java.lang.String r4) throws org.fourthline.cling.support.avtransport.AVTransportException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = new java.net.URI;	 Catch:{ Exception -> 0x001b }
        r0.<init>(r3);	 Catch:{ Exception -> 0x001b }
        r3 = 1;
        r2 = r1.findStateMachine(r2, r3);	 Catch:{ TransitionException -> 0x000e }
        r2.setNextTransportURI(r0, r4);	 Catch:{ TransitionException -> 0x000e }
        return;
    L_0x000e:
        r2 = move-exception;
        r3 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r4 = org.fourthline.cling.support.avtransport.AVTransportErrorCode.TRANSITION_NOT_AVAILABLE;
        r2 = r2.getMessage();
        r3.<init>(r4, r2);
        throw r3;
    L_0x001b:
        r2 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r3 = org.fourthline.cling.model.types.ErrorCode.INVALID_ARGS;
        r4 = "NextURI can not be null or malformed";
        r2.<init>(r3, r4);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.avtransport.impl.AVTransportService.setNextAVTransportURI(org.fourthline.cling.model.types.UnsignedIntegerFourBytes, java.lang.String, java.lang.String):void");
    }

    public void setPlayMode(org.fourthline.cling.model.types.UnsignedIntegerFourBytes r4, java.lang.String r5) throws org.fourthline.cling.support.avtransport.AVTransportException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r4 = r3.findStateMachine(r4);
        r4 = r4.getCurrentState();
        r4 = (org.fourthline.cling.support.avtransport.impl.state.AbstractState) r4;
        r4 = r4.getTransport();
        r0 = new org.fourthline.cling.support.model.TransportSettings;	 Catch:{ IllegalArgumentException -> 0x0023 }
        r1 = org.fourthline.cling.support.model.PlayMode.valueOf(r5);	 Catch:{ IllegalArgumentException -> 0x0023 }
        r2 = r4.getTransportSettings();	 Catch:{ IllegalArgumentException -> 0x0023 }
        r2 = r2.getRecQualityMode();	 Catch:{ IllegalArgumentException -> 0x0023 }
        r0.<init>(r1, r2);	 Catch:{ IllegalArgumentException -> 0x0023 }
        r4.setTransportSettings(r0);	 Catch:{ IllegalArgumentException -> 0x0023 }
        return;
    L_0x0023:
        r4 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r0 = org.fourthline.cling.support.avtransport.AVTransportErrorCode.PLAYMODE_NOT_SUPPORTED;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Unsupported play mode: ";
        r1.append(r2);
        r1.append(r5);
        r5 = r1.toString();
        r4.<init>(r0, r5);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.avtransport.impl.AVTransportService.setPlayMode(org.fourthline.cling.model.types.UnsignedIntegerFourBytes, java.lang.String):void");
    }

    public void setRecordQualityMode(org.fourthline.cling.model.types.UnsignedIntegerFourBytes r4, java.lang.String r5) throws org.fourthline.cling.support.avtransport.AVTransportException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r4 = r3.findStateMachine(r4);
        r4 = r4.getCurrentState();
        r4 = (org.fourthline.cling.support.avtransport.impl.state.AbstractState) r4;
        r4 = r4.getTransport();
        r0 = new org.fourthline.cling.support.model.TransportSettings;	 Catch:{ IllegalArgumentException -> 0x0023 }
        r1 = r4.getTransportSettings();	 Catch:{ IllegalArgumentException -> 0x0023 }
        r1 = r1.getPlayMode();	 Catch:{ IllegalArgumentException -> 0x0023 }
        r2 = org.fourthline.cling.support.model.RecordQualityMode.valueOrExceptionOf(r5);	 Catch:{ IllegalArgumentException -> 0x0023 }
        r0.<init>(r1, r2);	 Catch:{ IllegalArgumentException -> 0x0023 }
        r4.setTransportSettings(r0);	 Catch:{ IllegalArgumentException -> 0x0023 }
        return;
    L_0x0023:
        r4 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r0 = org.fourthline.cling.support.avtransport.AVTransportErrorCode.RECORDQUALITYMODE_NOT_SUPPORTED;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Unsupported record quality mode: ";
        r1.append(r2);
        r1.append(r5);
        r5 = r1.toString();
        r4.<init>(r0, r5);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.avtransport.impl.AVTransportService.setRecordQualityMode(org.fourthline.cling.model.types.UnsignedIntegerFourBytes, java.lang.String):void");
    }

    public MediaInfo getMediaInfo(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        return ((AbstractState) findStateMachine(unsignedIntegerFourBytes).getCurrentState()).getTransport().getMediaInfo();
    }

    public TransportInfo getTransportInfo(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        return ((AbstractState) findStateMachine(unsignedIntegerFourBytes).getCurrentState()).getTransport().getTransportInfo();
    }

    public PositionInfo getPositionInfo(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        return ((AbstractState) findStateMachine(unsignedIntegerFourBytes).getCurrentState()).getTransport().getPositionInfo();
    }

    public DeviceCapabilities getDeviceCapabilities(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        return ((AbstractState) findStateMachine(unsignedIntegerFourBytes).getCurrentState()).getTransport().getDeviceCapabilities();
    }

    public TransportSettings getTransportSettings(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        return ((AbstractState) findStateMachine(unsignedIntegerFourBytes).getCurrentState()).getTransport().getTransportSettings();
    }

    public void stop(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        try {
            findStateMachine(unsignedIntegerFourBytes).stop();
        } catch (UnsignedIntegerFourBytes unsignedIntegerFourBytes2) {
            throw new AVTransportException(AVTransportErrorCode.TRANSITION_NOT_AVAILABLE, unsignedIntegerFourBytes2.getMessage());
        }
    }

    public void play(UnsignedIntegerFourBytes unsignedIntegerFourBytes, String str) throws AVTransportException {
        try {
            findStateMachine(unsignedIntegerFourBytes).play(str);
        } catch (UnsignedIntegerFourBytes unsignedIntegerFourBytes2) {
            throw new AVTransportException(AVTransportErrorCode.TRANSITION_NOT_AVAILABLE, unsignedIntegerFourBytes2.getMessage());
        }
    }

    public void pause(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        try {
            findStateMachine(unsignedIntegerFourBytes).pause();
        } catch (UnsignedIntegerFourBytes unsignedIntegerFourBytes2) {
            throw new AVTransportException(AVTransportErrorCode.TRANSITION_NOT_AVAILABLE, unsignedIntegerFourBytes2.getMessage());
        }
    }

    public void record(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        try {
            findStateMachine(unsignedIntegerFourBytes).record();
        } catch (UnsignedIntegerFourBytes unsignedIntegerFourBytes2) {
            throw new AVTransportException(AVTransportErrorCode.TRANSITION_NOT_AVAILABLE, unsignedIntegerFourBytes2.getMessage());
        }
    }

    public void seek(org.fourthline.cling.model.types.UnsignedIntegerFourBytes r3, java.lang.String r4, java.lang.String r5) throws org.fourthline.cling.support.avtransport.AVTransportException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r4 = org.fourthline.cling.support.model.SeekMode.valueOrExceptionOf(r4);	 Catch:{ IllegalArgumentException -> 0x0019 }
        r3 = r2.findStateMachine(r3);	 Catch:{ TransitionException -> 0x000c }
        r3.seek(r4, r5);	 Catch:{ TransitionException -> 0x000c }
        return;
    L_0x000c:
        r3 = move-exception;
        r4 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r5 = org.fourthline.cling.support.avtransport.AVTransportErrorCode.TRANSITION_NOT_AVAILABLE;
        r3 = r3.getMessage();
        r4.<init>(r5, r3);
        throw r4;
    L_0x0019:
        r3 = new org.fourthline.cling.support.avtransport.AVTransportException;
        r5 = org.fourthline.cling.support.avtransport.AVTransportErrorCode.SEEKMODE_NOT_SUPPORTED;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Unsupported seek mode: ";
        r0.append(r1);
        r0.append(r4);
        r4 = r0.toString();
        r3.<init>(r5, r4);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.avtransport.impl.AVTransportService.seek(org.fourthline.cling.model.types.UnsignedIntegerFourBytes, java.lang.String, java.lang.String):void");
    }

    public void next(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        try {
            findStateMachine(unsignedIntegerFourBytes).next();
        } catch (UnsignedIntegerFourBytes unsignedIntegerFourBytes2) {
            throw new AVTransportException(AVTransportErrorCode.TRANSITION_NOT_AVAILABLE, unsignedIntegerFourBytes2.getMessage());
        }
    }

    public void previous(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        try {
            findStateMachine(unsignedIntegerFourBytes).previous();
        } catch (UnsignedIntegerFourBytes unsignedIntegerFourBytes2) {
            throw new AVTransportException(AVTransportErrorCode.TRANSITION_NOT_AVAILABLE, unsignedIntegerFourBytes2.getMessage());
        }
    }

    protected org.fourthline.cling.support.model.TransportAction[] getCurrentTransportActions(org.fourthline.cling.model.types.UnsignedIntegerFourBytes r1) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r0.findStateMachine(r1);
        r1 = r1.getCurrentState();	 Catch:{ TransitionException -> 0x000f }
        r1 = (org.fourthline.cling.support.avtransport.impl.state.AbstractState) r1;	 Catch:{ TransitionException -> 0x000f }
        r1 = r1.getCurrentTransportActions();	 Catch:{ TransitionException -> 0x000f }
        return r1;
    L_0x000f:
        r1 = 0;
        r1 = new org.fourthline.cling.support.model.TransportAction[r1];
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.avtransport.impl.AVTransportService.getCurrentTransportActions(org.fourthline.cling.model.types.UnsignedIntegerFourBytes):org.fourthline.cling.support.model.TransportAction[]");
    }

    public UnsignedIntegerFourBytes[] getCurrentInstanceIds() {
        UnsignedIntegerFourBytes[] unsignedIntegerFourBytesArr;
        synchronized (this.stateMachines) {
            unsignedIntegerFourBytesArr = new UnsignedIntegerFourBytes[this.stateMachines.size()];
            int i = 0;
            for (Long longValue : this.stateMachines.keySet()) {
                unsignedIntegerFourBytesArr[i] = new UnsignedIntegerFourBytes(longValue.longValue());
                i++;
            }
        }
        return unsignedIntegerFourBytesArr;
    }

    protected AVTransportStateMachine findStateMachine(UnsignedIntegerFourBytes unsignedIntegerFourBytes) throws AVTransportException {
        return findStateMachine(unsignedIntegerFourBytes, true);
    }

    protected AVTransportStateMachine findStateMachine(UnsignedIntegerFourBytes unsignedIntegerFourBytes, boolean z) throws AVTransportException {
        AVTransportStateMachine aVTransportStateMachine;
        synchronized (this.stateMachines) {
            long longValue = unsignedIntegerFourBytes.getValue().longValue();
            aVTransportStateMachine = (AVTransportStateMachine) this.stateMachines.get(Long.valueOf(longValue));
            if (aVTransportStateMachine == null && longValue == 0 && z) {
                log.fine("Creating default transport instance with ID '0'");
                aVTransportStateMachine = createStateMachine(unsignedIntegerFourBytes);
                this.stateMachines.put(Long.valueOf(longValue), aVTransportStateMachine);
            } else if (aVTransportStateMachine == null) {
                throw new AVTransportException(AVTransportErrorCode.INVALID_INSTANCE_ID);
            }
            unsignedIntegerFourBytes = log;
            z = new StringBuilder();
            z.append("Found transport control with ID '");
            z.append(longValue);
            z.append("'");
            unsignedIntegerFourBytes.fine(z.toString());
        }
        return aVTransportStateMachine;
    }

    protected AVTransportStateMachine createStateMachine(UnsignedIntegerFourBytes unsignedIntegerFourBytes) {
        return (AVTransportStateMachine) StateMachineBuilder.build(this.stateMachineDefinition, this.initialState, new Class[]{this.transportClass}, new Object[]{createTransport(unsignedIntegerFourBytes, getLastChange())});
    }

    protected AVTransport createTransport(UnsignedIntegerFourBytes unsignedIntegerFourBytes, LastChange lastChange) {
        return new AVTransport(unsignedIntegerFourBytes, lastChange, StorageMedium.NETWORK);
    }
}
