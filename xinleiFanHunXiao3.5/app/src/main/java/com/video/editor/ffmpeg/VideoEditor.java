package com.video.editor.ffmpeg;

import android.os.Environment;
import android.util.Log;
import com.alipay.sdk.util.C1047i;
import com.slzhibo.library.utils.ConstantUtils;
import com.video.editor.FFmpegCmd;
import com.video.editor.entity.Video;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public class VideoEditor {
    private static final String TAG = "VideoEditor";

    /* loaded from: classes9.dex */
    public interface OnEditListener {
        void onFailure();

        void onProgress(int i);

        void onSuccess();
    }

    public static void cropVideo(String str, long j, long j2, OnEditListener onEditListener) {
        cropVideo(str, getSavePath(), j, j2, onEditListener);
    }

    public static void cropVideo(String str, String str2, long j, long j2, OnEditListener onEditListener) {
        long j3 = j2 - j;
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        cmdList.append("-i").append(str);
        cmdList.append("-ss").append((float) j).append("-t").append((float) j3).append("-accurate_seek");
        cmdList.append("-codec").append("copy").append(str2);
        execCmd(cmdList, j3, onEditListener);
    }

    public static void cropVideo2(String str, String str2, long j, long j2, OnEditListener onEditListener) {
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        cmdList.append("-i").append(str);
        cmdList.append("-ss").append((float) j).append("-t").append((float) (j2 - j));
        cmdList.append("-codec").append("copy");
        cmdList.append("-map").append("0");
        cmdList.append("-movflags").append("+faststart");
        cmdList.append(str2);
        execCmd(cmdList, 100L, onEditListener);
    }

    public static void codecMp4(String str, String str2, OnEditListener onEditListener) {
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        cmdList.append("-i").append(str);
        cmdList.append("-codec").append("copy");
        cmdList.append(str2);
        execCmd(cmdList, 0L, onEditListener);
    }

    public static void mergeVideo(List<Video> list, String str, OnEditListener onEditListener) {
        StringBuilder sb = new StringBuilder();
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        for (int i = 0; i < list.size(); i++) {
            sb.append("[");
            sb.append(i);
            sb.append(":v]");
            sb.append("scale=");
            sb.append(720);
            sb.append(":");
            sb.append(1080);
            sb.append(",setdar=");
            sb.append("720/1080");
            sb.append("[outv");
            sb.append(i);
            sb.append("];");
        }
        long j = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Video video = list.get(i2);
            sb.append("[outv");
            sb.append(i2);
            sb.append("]");
            cmdList.append("-i").append(video.getVideoPath());
            j += video.getDuration();
        }
        sb.append("concat=n=");
        sb.append(list.size());
        sb.append(":v=1:a=0[outv]");
        sb.append(C1047i.f649b);
        for (int i3 = 0; i3 < list.size(); i3++) {
            sb.append("[");
            sb.append(i3);
            sb.append(":a]");
        }
        sb.append("concat=n=");
        sb.append(list.size());
        sb.append(":v=0:a=1[outa]");
        cmdList.append("-filter_complex");
        cmdList.append(sb.toString());
        cmdList.append("-map").append("[outv]");
        cmdList.append("-map").append("[outa]");
        cmdList.append(str);
        execCmd(cmdList, j, onEditListener);
    }

    public static void mergeVideo2(String str, String str2, long j, OnEditListener onEditListener) {
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-f");
        cmdList.append("concat");
        cmdList.append("-i");
        cmdList.append(str);
        cmdList.append("-c").append("copy");
        cmdList.append(str2);
        execCmd(cmdList, j, onEditListener);
    }

    public static void mergeVideo3(String str, String str2, long j, OnEditListener onEditListener) {
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-protocol_whitelist");
        cmdList.append("file,crypto,http,https,tcp,tls");
        cmdList.append("-i");
        cmdList.append(str);
        cmdList.append("-codec").append("copy");
        cmdList.append("-absf");
        cmdList.append("aac_adtstoasc");
        cmdList.append(str2);
        execCmd(cmdList, j, onEditListener);
    }

    public static void addPictureWatermark(String str, long j, String str2, OnEditListener onEditListener) {
        StringBuilder sb = new StringBuilder();
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-i").append(str);
        cmdList.append("-vf");
        sb.append("movie=");
        sb.append(str2);
        sb.append(",scale=");
        sb.append(256);
        sb.append(":");
        sb.append(144);
        sb.append("[watermark];");
        sb.append("[in][watermark] ");
        sb.append("overlay=");
        sb.append("main_w-overlay_w-");
        sb.append(25);
        sb.append(":");
        sb.append(25);
        sb.append("[out]");
        cmdList.append(sb.toString());
        cmdList.append(getSavePath());
        execCmd(cmdList, j, onEditListener);
    }

    public static void addTextWatermark(String str, long j, String str2, OnEditListener onEditListener) {
        StringBuilder sb = new StringBuilder();
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-i").append(str);
        cmdList.append("-vf");
        sb.append("drawtext=");
        sb.append("text=");
        sb.append(str2);
        sb.append(":");
        sb.append("fontsize=");
        sb.append(24);
        sb.append(":");
        sb.append("fontcolor=");
        sb.append("white");
        sb.append(":");
        sb.append("x=");
        sb.append(10);
        sb.append(":");
        sb.append("y=");
        sb.append(10);
        sb.append(":");
        sb.append("shadowy=");
        sb.append(2);
        cmdList.append(sb.toString());
        cmdList.append(getSavePath());
        execCmd(cmdList, j, onEditListener);
    }

    public static void execCmd(CmdList cmdList, long j, final OnEditListener onEditListener) {
        String[] strArr = (String[]) cmdList.toArray(new String[cmdList.size()]);
        String str = "";
        for (String str2 : strArr) {
            str = str + ConstantUtils.PLACEHOLDER_STR_ONE + str2;
        }
        Log.i(TAG, "cmd:" + str + ",duration:" + j);
        FFmpegCmd.exec(strArr, j, new FFmpegCmd.OnCmdExecListener() { // from class: com.video.editor.ffmpeg.VideoEditor.1
            @Override // com.video.editor.FFmpegCmd.OnCmdExecListener
            public void onSuccess() {
                OnEditListener.this.onSuccess();
            }

            @Override // com.video.editor.FFmpegCmd.OnCmdExecListener
            public void onFailure() {
                OnEditListener.this.onFailure();
            }

            @Override // com.video.editor.FFmpegCmd.OnCmdExecListener
            public void onProgress(int i) {
                OnEditListener.this.onProgress(i);
            }
        });
    }

    public static String getSavePath() {
        String str = Environment.getExternalStorageDirectory().getPath() + "/VideoEditor/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str + "out.mp4";
    }
}
