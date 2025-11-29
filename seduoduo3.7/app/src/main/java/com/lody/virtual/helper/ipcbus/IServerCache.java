package com.lody.virtual.helper.ipcbus;

import android.os.IBinder;

/* loaded from: classes2.dex */
public interface IServerCache {
    void join(String str, IBinder iBinder);

    IBinder query(String str);
}
