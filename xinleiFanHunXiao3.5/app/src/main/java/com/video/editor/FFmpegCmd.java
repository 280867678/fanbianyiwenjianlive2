package com.video.editor;

/* loaded from: classes9.dex */
public class FFmpegCmd {
    private static long sDuration;
    private static OnCmdExecListener sOnCmdExecListener;

    /* loaded from: classes9.dex */
    public interface OnCmdExecListener {
        void onFailure();

        void onProgress(int i);

        void onSuccess();
    }

    public static native int exec(int i, String[] strArr);

    public static native void exit();

    static {
        System.loadLibrary("ffmpeg");
        System.loadLibrary("ffmpeg-cmd");
    }

    public static void exec(String[] strArr, long j, OnCmdExecListener onCmdExecListener) {
        sOnCmdExecListener = onCmdExecListener;
        sDuration = j;
        exec(strArr.length, strArr);
    }

    public static void onExecuted(int i) {
        OnCmdExecListener onCmdExecListener = sOnCmdExecListener;
        if (onCmdExecListener == null) {
            return;
        }
        if (i == 0) {
            onCmdExecListener.onProgress(100);
            sOnCmdExecListener.onSuccess();
            return;
        }
        onCmdExecListener.onFailure();
    }

    public static void onProgress(float f) {
        if (sOnCmdExecListener != null) {
            long j = sDuration;
            if (j != 0) {
                int i = (int) ((f * 100.0f) / ((float) j));
                if (i <= 0) {
                    i = 0;
                } else if (i >= 100) {
                    i = 99;
                }
                sOnCmdExecListener.onProgress(i);
            }
        }
    }
}
