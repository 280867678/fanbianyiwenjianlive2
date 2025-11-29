package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.media.MediaRecorder;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import java.io.File;

/* loaded from: classes14.dex */
class RecordAudioTest implements PermissionTest {
    private Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecordAudioTest(Context context) {
        this.mContext = context;
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        MediaRecorder mediaRecorder = new MediaRecorder();
        File file = null;
        try {
            try {
                file = File.createTempFile(XEditor.NODE_PREMISSION, "test");
                mediaRecorder.setAudioSource(1);
                mediaRecorder.setOutputFormat(3);
                mediaRecorder.setAudioEncoder(1);
                mediaRecorder.setOutputFile(file.getAbsolutePath());
                mediaRecorder.prepare();
                mediaRecorder.start();
                return true;
            } catch (Throwable unused) {
                boolean hasSystemFeature = true ^ this.mContext.getPackageManager().hasSystemFeature("android.hardware.microphone");
                try {
                    mediaRecorder.stop();
                } catch (Exception unused2) {
                }
                try {
                    mediaRecorder.release();
                } catch (Exception unused3) {
                }
                if (file != null && file.exists()) {
                    file.delete();
                }
                return hasSystemFeature;
            }
        } finally {
            try {
                mediaRecorder.stop();
            } catch (Exception unused4) {
            }
            try {
                mediaRecorder.release();
            } catch (Exception unused5) {
            }
            if (file != null && file.exists()) {
                file.delete();
            }
        }
    }
}
