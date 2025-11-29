package com.slzhibo.library.service;

import android.app.IntentService;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.slzhibo.library.utils.ConstantUtils;

public class TokenDialogService extends IntentService {
    public TokenDialogService() {
        super("TokenDialogService");
    }

    protected void onHandleIntent(@Nullable Intent intent) {
        try {
            Thread.sleep(500);
            sendBroadcast(new Intent(ConstantUtils.LIVE_TOKEN_INVALID_ACTION));
        } catch (Intent intent2) {
            intent2.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }
}
