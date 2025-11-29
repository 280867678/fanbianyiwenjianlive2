package io.agora.rtc.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

public class PowerConnectionReceiver extends BroadcastReceiver {
    private WeakReference<CommonUtility> mCommonUtility;

    public PowerConnectionReceiver(CommonUtility commonUtility) {
        this.mCommonUtility = new WeakReference(commonUtility);
    }

    public void onReceive(Context context, Intent intent) {
        CommonUtility commonUtility = (CommonUtility) this.mCommonUtility.get();
        if (commonUtility == null) {
            Logging.w("rtc engine is not ready");
            return;
        }
        if (intent != null) {
            int intExtra = intent.getIntExtra("level", -1);
            intent = intent.getIntExtra("scale", -1);
            if (intent != null) {
                commonUtility.onPowerChange((int) ((((float) intExtra) / ((float) intent)) * 100.0f));
            }
        }
    }
}
