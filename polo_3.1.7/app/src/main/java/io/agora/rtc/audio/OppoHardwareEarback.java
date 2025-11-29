package io.agora.rtc.audio;

import android.content.Context;
import e.e.a.a.d.c.f;
import e.e.a.b.d;
import e.e.a.b.e;
import io.agora.rtc.internal.Logging;

/* loaded from: classes2.dex */
public class OppoHardwareEarback implements IHardwareEarback {
    public static String TAG = "AG-OPPO";
    public boolean isConnected = false;
    public Context mContext;

    public OppoHardwareEarback(Context context) {
        this.mContext = null;
        this.mContext = context;
        initialize();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void destroy() {
        try {
            if (this.mContext != null) {
                d.a(this.mContext);
                e.h();
            }
        } catch (Exception e2) {
            Logging.e(e2.getMessage());
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public int enableEarbackFeature(boolean z) {
        try {
            if (this.mContext == null || !this.isConnected) {
                return -1;
            }
            if (z) {
                d.a(this.mContext).a(new f() { // from class: io.agora.rtc.audio.OppoHardwareEarback.2
                    @Override // e.e.a.a.d.c.f
                    public void onConnectionSucceed() {
                        if (OppoHardwareEarback.this.mContext != null) {
                            d.a(OppoHardwareEarback.this.mContext).g();
                        }
                    }
                });
                return 0;
            }
            d.a(this.mContext).a(new f() { // from class: io.agora.rtc.audio.OppoHardwareEarback.3
                @Override // e.e.a.a.d.c.f
                public void onConnectionSucceed() {
                    if (OppoHardwareEarback.this.mContext != null) {
                        d.a(OppoHardwareEarback.this.mContext).c();
                    }
                }
            });
            return 0;
        } catch (Exception e2) {
            Logging.e(e2.getMessage());
            return -1;
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        try {
            if (this.mContext != null) {
                d.a(this.mContext).a(new f() { // from class: io.agora.rtc.audio.OppoHardwareEarback.1
                    @Override // e.e.a.a.d.c.f
                    public void onConnectionSucceed() {
                        OppoHardwareEarback.this.isConnected = true;
                    }
                });
            }
        } catch (Exception e2) {
            Logging.e(e2.getMessage());
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public boolean isHardwareEarbackSupported() {
        return this.isConnected;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public int setHardwareEarbackVolume(int i2) {
        return 0;
    }
}
