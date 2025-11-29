package org.fourthline.cling.controlpoint;

import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;

public abstract class ActionCallback implements Runnable {
    protected final ActionInvocation actionInvocation;
    protected ControlPoint controlPoint;

    public static final class Default extends ActionCallback {
        public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        }

        public void success(ActionInvocation actionInvocation) {
        }

        public Default(ActionInvocation actionInvocation, ControlPoint controlPoint) {
            super(actionInvocation, controlPoint);
        }
    }

    public abstract void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str);

    public abstract void success(ActionInvocation actionInvocation);

    protected ActionCallback(ActionInvocation actionInvocation, ControlPoint controlPoint) {
        this.actionInvocation = actionInvocation;
        this.controlPoint = controlPoint;
    }

    protected ActionCallback(ActionInvocation actionInvocation) {
        this.actionInvocation = actionInvocation;
    }

    public ActionInvocation getActionInvocation() {
        return this.actionInvocation;
    }

    public synchronized ControlPoint getControlPoint() {
        return this.controlPoint;
    }

    public synchronized ActionCallback setControlPoint(ControlPoint controlPoint) {
        this.controlPoint = controlPoint;
        return this;
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.actionInvocation;
        r0 = r0.getAction();
        r0 = r0.getService();
        r1 = r0 instanceof org.fourthline.cling.model.meta.LocalService;
        r2 = 0;
        if (r1 == 0) goto L_0x0036;
    L_0x000f:
        r0 = (org.fourthline.cling.model.meta.LocalService) r0;
        r1 = r5.actionInvocation;
        r1 = r1.getAction();
        r0 = r0.getExecutor(r1);
        r1 = r5.actionInvocation;
        r0.execute(r1);
        r0 = r5.actionInvocation;
        r0 = r0.getFailure();
        if (r0 == 0) goto L_0x002f;
    L_0x0028:
        r0 = r5.actionInvocation;
        r5.failure(r0, r2);
        goto L_0x00b0;
    L_0x002f:
        r0 = r5.actionInvocation;
        r5.success(r0);
        goto L_0x00b0;
    L_0x0036:
        r1 = r0 instanceof org.fourthline.cling.model.meta.RemoteService;
        if (r1 == 0) goto L_0x00b0;
    L_0x003a:
        r1 = r5.getControlPoint();
        if (r1 == 0) goto L_0x00a8;
    L_0x0040:
        r0 = (org.fourthline.cling.model.meta.RemoteService) r0;
        r1 = r0.getDevice();	 Catch:{ IllegalArgumentException -> 0x008d }
        r1 = (org.fourthline.cling.model.meta.RemoteDevice) r1;	 Catch:{ IllegalArgumentException -> 0x008d }
        r3 = r0.getControlURI();	 Catch:{ IllegalArgumentException -> 0x008d }
        r0 = r1.normalizeURI(r3);	 Catch:{ IllegalArgumentException -> 0x008d }
        r1 = r5.getControlPoint();
        r1 = r1.getProtocolFactory();
        r3 = r5.actionInvocation;
        r0 = r1.createSendingAction(r3, r0);
        r0.run();
        r0 = r0.getOutputMessage();
        r0 = (org.fourthline.cling.model.message.control.IncomingActionResponseMessage) r0;
        if (r0 != 0) goto L_0x006f;
    L_0x0069:
        r0 = r5.actionInvocation;
        r5.failure(r0, r2);
        goto L_0x00b0;
    L_0x006f:
        r1 = r0.getOperation();
        r1 = (org.fourthline.cling.model.message.UpnpResponse) r1;
        r1 = r1.isFailed();
        if (r1 == 0) goto L_0x0087;
    L_0x007b:
        r1 = r5.actionInvocation;
        r0 = r0.getOperation();
        r0 = (org.fourthline.cling.model.message.UpnpResponse) r0;
        r5.failure(r1, r0);
        goto L_0x00b0;
    L_0x0087:
        r0 = r5.actionInvocation;
        r5.success(r0);
        goto L_0x00b0;
    L_0x008d:
        r1 = r5.actionInvocation;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "bad control URL: ";
        r3.append(r4);
        r0 = r0.getControlURI();
        r3.append(r0);
        r0 = r3.toString();
        r5.failure(r1, r2, r0);
        return;
    L_0x00a8:
        r0 = new java.lang.IllegalStateException;
        r1 = "Callback must be executed through ControlPoint";
        r0.<init>(r1);
        throw r0;
    L_0x00b0:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.controlpoint.ActionCallback.run():void");
    }

    protected String createDefaultFailureMessage(ActionInvocation actionInvocation, UpnpResponse upnpResponse) {
        actionInvocation = actionInvocation.getFailure();
        String str = "Error: ";
        if (actionInvocation != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(actionInvocation.getMessage());
            str = stringBuilder.toString();
        }
        if (upnpResponse == null) {
            return str;
        }
        actionInvocation = new StringBuilder();
        actionInvocation.append(str);
        actionInvocation.append(" (HTTP response was: ");
        actionInvocation.append(upnpResponse.getResponseDetails());
        actionInvocation.append(")");
        return actionInvocation.toString();
    }

    protected void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse) {
        failure(actionInvocation, upnpResponse, createDefaultFailureMessage(actionInvocation, upnpResponse));
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(ActionCallback) ");
        stringBuilder.append(this.actionInvocation);
        return stringBuilder.toString();
    }
}
