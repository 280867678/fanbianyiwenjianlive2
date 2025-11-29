package com.tencent.qcloud.tim.uikit.component.video.util;

import android.content.Context;
import android.media.AudioManager;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;

/* loaded from: classes.dex */
public class AudioUtil {
    public static void setAudioManage(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(ImCustomMessage.Call_Type_Audio);
        audioManager.setStreamMute(1, true);
        audioManager.setStreamMute(3, true);
        audioManager.setStreamVolume(4, 0, 0);
        audioManager.setStreamVolume(8, 0, 0);
        audioManager.setStreamVolume(5, 0, 0);
        audioManager.setStreamVolume(2, 0, 0);
    }
}
