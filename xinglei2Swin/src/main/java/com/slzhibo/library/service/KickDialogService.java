package com.slzhibo.library.service;

import android.app.IntentService;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.slzhibo.library.utils.ConstantUtils;

public class KickDialogService extends IntentService {
    public KickDialogService() {
        super("KickDialogService");
    }

    protected void onHandleIntent(@Nullable Intent intent) {
        String str = ConstantUtils.RESULT_ITEM;
        try {
            Thread.sleep(500);
            Intent intent2 = new Intent(ConstantUtils.LIVE_KICK_OUT_ACTION);
            intent2.putExtra(str, intent.getStringExtra(str));
            sendBroadcast(intent2);
        } catch (Intent intent3) {
            intent3.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }
}
