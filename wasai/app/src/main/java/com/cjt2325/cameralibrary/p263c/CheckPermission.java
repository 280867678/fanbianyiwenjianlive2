package com.cjt2325.cameralibrary.p263c;

import android.hardware.Camera;
import android.media.AudioRecord;
import android.util.Log;

/* renamed from: com.cjt2325.cameralibrary.c.c */
/* loaded from: classes.dex */
public class CheckPermission {
    /* renamed from: a */
    public static int m10277a() {
        int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
        AudioRecord audioRecord = new AudioRecord(0, 44100, 16, 2, minBufferSize * 100);
        short[] sArr = new short[minBufferSize];
        try {
            audioRecord.startRecording();
            if (audioRecord.getRecordingState() != 3) {
                audioRecord.stop();
                audioRecord.release();
                Log.d("CheckAudioPermission", "录音机被占用");
                return -1;
            } else if (audioRecord.read(sArr, 0, sArr.length) <= 0) {
                audioRecord.stop();
                audioRecord.release();
                Log.d("CheckAudioPermission", "录音的结果为空");
                return -2;
            } else {
                audioRecord.stop();
                audioRecord.release();
                return 1;
            }
        } catch (Exception unused) {
            audioRecord.release();
            return -2;
        }
    }

    /* renamed from: a */
    public static synchronized boolean m10276a(int i) {
        boolean z;
        synchronized (CheckPermission.class) {
            Camera camera = null;
            z = false;
            try {
                try {
                    camera = Camera.open(i);
                    camera.setParameters(camera.getParameters());
                    if (camera != null) {
                        camera.release();
                        z = true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (camera != null) {
                        camera.release();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
