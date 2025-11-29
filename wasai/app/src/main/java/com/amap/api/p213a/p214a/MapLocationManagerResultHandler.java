package com.amap.api.p213a.p214a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore.Inner_3dMap_location;

/* renamed from: com.amap.api.a.a.km */
/* loaded from: classes.dex */
public final class MapLocationManagerResultHandler extends Handler {

    /* renamed from: a */
    MapLocationManager f10431a;

    public MapLocationManagerResultHandler(Looper looper, MapLocationManager kjVar) {
        super(looper);
        this.f10431a = null;
        this.f10431a = kjVar;
    }

    public MapLocationManagerResultHandler(MapLocationManager kjVar) {
        this.f10431a = null;
        this.f10431a = kjVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 1) {
            try {
                if (this.f10431a != null) {
                    this.f10431a.m14286a((Inner_3dMap_location) message.obj);
                }
            } catch (Throwable th) {
                C2184lb.m14130a(th, "ClientResultHandler", "RESULT_LOCATION_FINISH");
            }
        }
    }
}
