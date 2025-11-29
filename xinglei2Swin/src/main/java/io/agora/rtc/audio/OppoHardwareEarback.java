package io.agora.rtc.audio;

import android.content.Context;
import com.coloros.ocs.base.common.api.OnConnectionSucceedListener;
import com.coloros.ocs.mediaunit.MediaUnit;
import com.coloros.ocs.mediaunit.MediaUnitClient;
import io.agora.rtc.internal.Logging;

public class OppoHardwareEarback implements IHardwareEarback {
    private static String TAG = "AG-OPPO";
    private boolean isConnected = false;
    private Context mContext = null;

    public int setHardwareEarbackVolume(int i) {
        return 0;
    }

    public OppoHardwareEarback(Context context) {
        this.mContext = context;
        initialize();
    }

    public void initialize() {
        try {
            if (this.mContext != null) {
                MediaUnit.getMediaClient(this.mContext).addOnConnectionSucceedListener(new OnConnectionSucceedListener() {
                    public void onConnectionSucceed() {
                        OppoHardwareEarback.this.isConnected = true;
                    }
                });
            }
        } catch (Exception e) {
            Logging.e(e.getMessage());
        }
    }

    public boolean isHardwareEarbackSupported() {
        return this.isConnected;
    }

    public int enableEarbackFeature(boolean z) {
        try {
            if (this.mContext != null && this.isConnected) {
                if (z) {
                    MediaUnit.getMediaClient(this.mContext).addOnConnectionSucceedListener(new OnConnectionSucceedListener() {
                        public void onConnectionSucceed() {
                            if (OppoHardwareEarback.this.mContext != null) {
                                MediaUnit.getMediaClient(OppoHardwareEarback.this.mContext).requestAudioLoopback();
                            }
                        }
                    });
                } else {
                    MediaUnit.getMediaClient(this.mContext).addOnConnectionSucceedListener(new OnConnectionSucceedListener() {
                        public void onConnectionSucceed() {
                            if (OppoHardwareEarback.this.mContext != null) {
                                MediaUnit.getMediaClient(OppoHardwareEarback.this.mContext).abandonAudioLoopback();
                            }
                        }
                    });
                }
                return false;
            }
        } catch (boolean z2) {
            Logging.e(z2.getMessage());
        }
        return true;
    }

    public void destroy() {
        try {
            if (this.mContext != null) {
                MediaUnit.getMediaClient(this.mContext);
                MediaUnitClient.release();
            }
        } catch (Exception e) {
            Logging.e(e.getMessage());
        }
    }
}
