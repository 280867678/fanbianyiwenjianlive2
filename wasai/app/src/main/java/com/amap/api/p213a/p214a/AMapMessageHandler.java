package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import io.agora.rtc.Constants;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

/* renamed from: com.amap.api.a.a.ef */
/* loaded from: classes.dex */
public final class AMapMessageHandler implements Handler.Callback {

    /* renamed from: d */
    private AMapDelegateImp f9435d;

    /* renamed from: e */
    private boolean f9436e;

    /* renamed from: a */
    private Map<Integer, MsgCell> f9432a = new Hashtable();

    /* renamed from: c */
    private HandlerThread f9434c = new HandlerThread("AMapMessageHandler");

    /* renamed from: b */
    private Handler f9433b = new Handler(this.f9434c.getLooper(), this);

    public AMapMessageHandler(Context context, AMapDelegateImp abVar, IGLSurfaceView lnVar) {
        this.f9436e = false;
        this.f9435d = abVar;
        this.f9434c.start();
        this.f9436e = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.f9436e || message == null) {
            return false;
        }
        MsgCell cVar = (MsgCell) message.obj;
        int i = message.what;
        if (i == 1) {
            this.f9435d.m16229t(((Integer) cVar.f8852b).intValue());
        } else if (i == 153) {
            synchronized (this.f9432a) {
                Set<Integer> keySet = this.f9432a.keySet();
                if (keySet.size() > 0) {
                    for (Integer num : keySet) {
                        MsgCell remove = this.f9432a.remove(num);
                        this.f9433b.obtainMessage(remove.f8851a, remove).sendToTarget();
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m15472a(MsgCell cVar) {
        try {
            if (!this.f9436e && cVar != null) {
                int i = cVar.f8851a;
                if (cVar.f8851a != 153) {
                    synchronized (this.f9432a) {
                        if (i < 33) {
                            this.f9432a.put(Integer.valueOf(i), cVar);
                        }
                    }
                } else if (this.f9432a != null && this.f9432a.size() > 0) {
                    this.f9433b.obtainMessage(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED).sendToTarget();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15473a() {
        this.f9436e = true;
        HandlerThread handlerThread = this.f9434c;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        Handler handler = this.f9433b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
