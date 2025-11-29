package com.nesp.android.cling.entity;

import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;

/* loaded from: classes6.dex */
public class BaseClingResponse<T> implements IResponse<T> {
    protected String defaultMsg;
    protected T info;
    protected ActionInvocation mActionInvocation;
    protected UpnpResponse operation;

    public BaseClingResponse(ActionInvocation actionInvocation) {
        this.mActionInvocation = actionInvocation;
    }

    public BaseClingResponse(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        this.mActionInvocation = actionInvocation;
        this.operation = upnpResponse;
        this.defaultMsg = str;
    }

    public BaseClingResponse(ActionInvocation actionInvocation, T t) {
        this.mActionInvocation = actionInvocation;
        this.info = t;
    }

    @Override // com.nesp.android.cling.entity.IResponse
    public T getResponse() {
        return this.info;
    }

    @Override // com.nesp.android.cling.entity.IResponse
    public void setResponse(T t) {
        this.info = t;
    }
}
