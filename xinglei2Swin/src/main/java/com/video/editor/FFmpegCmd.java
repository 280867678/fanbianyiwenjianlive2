package com.video.editor;

public class FFmpegCmd {
    private static long sDuration;
    private static OnCmdExecListener sOnCmdExecListener;

    public interface OnCmdExecListener {
        void onFailure();

        void onProgress(int i);

        void onSuccess();
    }

    public static native int exec(int i, String[] strArr);

    public static native void exit();

    static {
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
                f = (int) ((f * 100.0f) / ((float) j));
                if (f <= null) {
                    f = 0.0f;
                } else if (f >= 100) {
                    f = 1.39E-43f;
                }
                sOnCmdExecListener.onProgress(f);
            }
        }
    }
}
