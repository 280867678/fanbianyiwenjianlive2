package com.amap.api.p213a.p214a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

/* renamed from: com.amap.api.a.a.kk */
/* loaded from: classes.dex */
public final class MapLocationManagerActionHandler extends Handler {

    /* renamed from: a */
    MapLocationManager f10430a;

    public MapLocationManagerActionHandler() {
        this.f10430a = null;
    }

    public MapLocationManagerActionHandler(Looper looper, MapLocationManager kjVar) {
        super(looper);
        this.f10430a = null;
        this.f10430a = kjVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String str;
        String str2;
        switch (message.what) {
            case 1001:
                try {
                    this.f10430a.m14284a((Inner_3dMap_locationOption) message.obj);
                    return;
                } catch (Throwable th) {
                    th = th;
                    str = "ClientActionHandler";
                    str2 = "ACTION_SET_OPTION";
                    break;
                }
            case 1002:
                try {
                    this.f10430a.m14285a((Inner_3dMap_locationListener) message.obj);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    str = "ClientActionHandler";
                    str2 = "ACTION_SET_LISTENER";
                    break;
                }
            case 1003:
                try {
                    this.f10430a.m14282b((Inner_3dMap_locationListener) message.obj);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    str = "ClientActionHandler";
                    str2 = "ACTION_REMOVE_LISTENER";
                    break;
                }
            case 1004:
                try {
                    this.f10430a.m14290a();
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    str = "ClientActionHandler";
                    str2 = "ACTION_START_LOCATION";
                    break;
                }
            case 1005:
                try {
                    this.f10430a.m14283b();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    str = "ClientActionHandler";
                    str2 = "ACTION_GET_LOCATION";
                    break;
                }
            case 1006:
                try {
                    this.f10430a.m14281c();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    str = "ClientActionHandler";
                    str2 = "ACTION_STOP_LOCATION";
                    break;
                }
            case 1007:
                try {
                    this.f10430a.m14280d();
                    return;
                } catch (Throwable th7) {
                    C2184lb.m14130a(th7, "ClientActionHandler", "ACTION_DESTROY");
                    return;
                }
            default:
                return;
        }
        C2184lb.m14130a(th, str, str2);
    }
}
