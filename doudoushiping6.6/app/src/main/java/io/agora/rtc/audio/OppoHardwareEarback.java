package io.agora.rtc.audio;

import android.content.Context;
import com.coloros.ocs.base.common.p130a.AbstractC4082g;
import com.coloros.ocs.p127a.C4002e;
import com.coloros.ocs.p127a.C4003f;
import io.agora.rtc.internal.Logging;

/* loaded from: classes5.dex */
public class OppoHardwareEarback implements IHardwareEarback {
    private static String TAG = "AG-OPPO";
    private boolean isConnected = false;
    private Context mContext;

    @Override // io.agora.rtc.audio.IHardwareEarback
    public int setHardwareEarbackVolume(int i) {
        return 0;
    }

    public OppoHardwareEarback(Context context) {
        this.mContext = null;
        this.mContext = context;
        initialize();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        try {
            if (this.mContext != null) {
                C4002e.m57152a(this.mContext).m56976a(new AbstractC4082g() { // from class: io.agora.rtc.audio.OppoHardwareEarback.1
                    @Override // com.coloros.ocs.base.common.p130a.AbstractC4082g
                    public void onConnectionSucceed() {
                        OppoHardwareEarback.this.isConnected = true;
                    }
                });
            }
        } catch (Exception e) {
            Logging.m18104e(e.getMessage());
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public boolean isHardwareEarbackSupported() {
        return this.isConnected;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public int enableEarbackFeature(boolean z) {
        try {
            if (this.mContext == null || !this.isConnected) {
                return -1;
            }
            if (z) {
                C4002e.m57152a(this.mContext).m56976a(new AbstractC4082g() { // from class: io.agora.rtc.audio.OppoHardwareEarback.2
                    @Override // com.coloros.ocs.base.common.p130a.AbstractC4082g
                    public void onConnectionSucceed() {
                        if (OppoHardwareEarback.this.mContext != null) {
                            C4002e.m57152a(OppoHardwareEarback.this.mContext).m57144l();
                        }
                    }
                });
                return 0;
            }
            C4002e.m57152a(this.mContext).m56976a(new AbstractC4082g() { // from class: io.agora.rtc.audio.OppoHardwareEarback.3
                @Override // com.coloros.ocs.base.common.p130a.AbstractC4082g
                public void onConnectionSucceed() {
                    if (OppoHardwareEarback.this.mContext != null) {
                        C4002e.m57152a(OppoHardwareEarback.this.mContext).m57143m();
                    }
                }
            });
            return 0;
        } catch (Exception e) {
            Logging.m18104e(e.getMessage());
            return -1;
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void destroy() {
        try {
            if (this.mContext != null) {
                C4002e.m57152a(this.mContext);
                C4003f.m57142n();
            }
        } catch (Exception e) {
            Logging.m18104e(e.getMessage());
        }
    }
}
