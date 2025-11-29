package com.lody.virtual.server.interfaces;

import android.os.RemoteException;
import com.lody.virtual.remote.VDeviceInfo;

/* loaded from: classes2.dex */
public interface IDeviceInfoManager {
    VDeviceInfo getDeviceInfo(int i) throws RemoteException;

    void updateDeviceInfo(int i, VDeviceInfo vDeviceInfo) throws RemoteException;
}
