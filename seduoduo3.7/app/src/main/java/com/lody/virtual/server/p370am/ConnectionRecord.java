package com.lody.virtual.server.p370am;

import android.app.IServiceConnection;

/* renamed from: com.lody.virtual.server.am.ConnectionRecord */
/* loaded from: classes2.dex */
public final class ConnectionRecord {
    public final AppBindRecord binding;
    public final IServiceConnection conn;
    public final int flags;
    public boolean serviceDead;

    public ConnectionRecord(AppBindRecord appBindRecord, IServiceConnection iServiceConnection, int i) {
        this.binding = appBindRecord;
        this.conn = iServiceConnection;
        this.flags = i;
    }
}
