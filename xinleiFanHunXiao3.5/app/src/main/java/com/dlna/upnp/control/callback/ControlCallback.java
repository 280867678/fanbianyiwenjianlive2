package com.dlna.upnp.control.callback;

import com.dlna.upnp.entity.IResponse;

/* loaded from: classes7.dex */
public interface ControlCallback<T> {
    void fail(IResponse<T> iResponse);

    void success(IResponse<T> iResponse);
}
