package io.agora.rtc.audio;

import android.content.Context;
import io.agora.rtc.internal.Logging;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4284f;
import p067e.p119e.p120a.p129b.MediaUnit;
import p067e.p119e.p120a.p129b.MediaUnitClient;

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
                MediaUnit.m9262a(this.mContext);
                MediaUnitClient.m9249h();
            }
        } catch (Exception e) {
            Logging.m132e(e.getMessage());
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public int enableEarbackFeature(boolean z) {
        try {
            if (this.mContext == null || !this.isConnected) {
                return -1;
            }
            if (z) {
                MediaUnit.m9262a(this.mContext).m9296a(new AbstractC4284f() { // from class: io.agora.rtc.audio.OppoHardwareEarback.2
                    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4284f
                    public void onConnectionSucceed() {
                        if (OppoHardwareEarback.this.mContext != null) {
                            MediaUnit.m9262a(OppoHardwareEarback.this.mContext).m9250g();
                        }
                    }
                });
                return 0;
            }
            MediaUnit.m9262a(this.mContext).m9296a(new AbstractC4284f() { // from class: io.agora.rtc.audio.OppoHardwareEarback.3
                @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4284f
                public void onConnectionSucceed() {
                    if (OppoHardwareEarback.this.mContext != null) {
                        MediaUnit.m9262a(OppoHardwareEarback.this.mContext).m9256c();
                    }
                }
            });
            return 0;
        } catch (Exception e) {
            Logging.m132e(e.getMessage());
            return -1;
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        try {
            if (this.mContext != null) {
                MediaUnit.m9262a(this.mContext).m9296a(new AbstractC4284f() { // from class: io.agora.rtc.audio.OppoHardwareEarback.1
                    @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4284f
                    public void onConnectionSucceed() {
                        OppoHardwareEarback.this.isConnected = true;
                    }
                });
            }
        } catch (Exception e) {
            Logging.m132e(e.getMessage());
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public boolean isHardwareEarbackSupported() {
        return this.isConnected;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public int setHardwareEarbackVolume(int i) {
        return 0;
    }
}
