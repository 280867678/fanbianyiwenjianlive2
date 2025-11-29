package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.media.AudioRecord;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes10.dex */
class RecordAudioTest implements PermissionTest {
    private static final int[] RATES = {8000, 11025, 22050, 44100};
    private Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecordAudioTest(Context context) {
        this.mContext = context;
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        AudioRecord audioRecord;
        File file;
        FileOutputStream fileOutputStream = null;
        try {
            int[] findAudioParameters = findAudioParameters();
            if (findAudioParameters == null) {
                return !existMicrophone(this.mContext);
            }
            audioRecord = new AudioRecord(1, findAudioParameters[0], findAudioParameters[1], findAudioParameters[2], findAudioParameters[3]);
            try {
                if (audioRecord.getState() != 1) {
                    boolean z = !existMicrophone(this.mContext);
                    audioRecord.release();
                    return z;
                } else if (audioRecord.getRecordingState() != 1) {
                    audioRecord.release();
                    return true;
                } else {
                    audioRecord.startRecording();
                    if (audioRecord.getRecordingState() != 3) {
                        audioRecord.release();
                        return true;
                    }
                    File file2 = new File(this.mContext.getCacheDir(), "_andpermission_audio_record_test_");
                    file2.mkdirs();
                    file = new File(file2, Long.toString(System.currentTimeMillis()));
                    try {
                        if (file.exists()) {
                            file.createNewFile();
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[findAudioParameters[3]];
                            fileOutputStream2.write(bArr, 0, audioRecord.read(bArr, 0, findAudioParameters[3]));
                            fileOutputStream2.flush();
                            try {
                                fileOutputStream2.close();
                            } catch (IOException unused) {
                            }
                            if (file.exists()) {
                                file.delete();
                            }
                            audioRecord.release();
                            return true;
                        } catch (Throwable unused2) {
                            fileOutputStream = fileOutputStream2;
                            try {
                                return true ^ existMicrophone(this.mContext);
                            } finally {
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (file != null && file.exists()) {
                                    file.delete();
                                }
                                if (audioRecord != null) {
                                    audioRecord.release();
                                }
                            }
                        }
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Throwable unused5) {
                file = null;
            }
        } catch (Throwable unused6) {
            file = null;
            audioRecord = null;
        }
    }

    public static boolean existMicrophone(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.microphone");
    }

    public static int[] findAudioParameters() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        for (int i : RATES) {
            for (int i2 : new int[]{16, 12}) {
                for (int i3 : new int[]{3, 2}) {
                    int minBufferSize = AudioRecord.getMinBufferSize(i, i2, i3);
                    if (minBufferSize != -2) {
                        return new int[]{i, i2, i3, minBufferSize};
                    }
                }
            }
        }
        return null;
    }
}
