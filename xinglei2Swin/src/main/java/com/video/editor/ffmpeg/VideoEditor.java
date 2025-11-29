package com.video.editor.ffmpeg;

import android.os.Environment;
import android.util.Log;
import com.alipay.sdk.util.i;
import com.slzhibo.library.utils.ConstantUtils;
import com.video.editor.FFmpegCmd;
import com.video.editor.FFmpegCmd.OnCmdExecListener;
import com.video.editor.entity.Video;
import java.io.File;
import java.util.List;

public class VideoEditor {
    private static final String TAG = "VideoEditor";

    public interface OnEditListener {
        void onFailure();

        void onProgress(int i);

        void onSuccess();
    }

    public static void cropVideo(String str, long j, long j2, OnEditListener onEditListener) {
        cropVideo(str, getSavePath(), j, j2, onEditListener);
    }

    public static void cropVideo(String str, String str2, long j, long j2, OnEditListener onEditListener) {
        j2 -= j;
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        cmdList.append("-i").append(str);
        cmdList.append("-ss").append((float) j).append("-t").append((float) j2).append("-accurate_seek");
        cmdList.append("-codec").append("copy").append(str2);
        execCmd(cmdList, j2, onEditListener);
    }

    public static void cropVideo2(String str, String str2, long j, long j2, OnEditListener onEditListener) {
        j2 -= j;
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        cmdList.append("-i").append(str);
        cmdList.append("-ss").append((float) j).append("-t").append((float) j2);
        cmdList.append("-codec").append("copy");
        cmdList.append("-map").append("0");
        cmdList.append("-movflags").append("+faststart");
        cmdList.append(str2);
        execCmd(cmdList, 100, onEditListener);
    }

    public static void codecMp4(String str, String str2, OnEditListener onEditListener) {
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        cmdList.append("-i").append(str);
        cmdList.append("-codec").append("copy");
        cmdList.append(str2);
        execCmd(cmdList, null, onEditListener);
    }

    public static void mergeVideo(List<Video> list, String str, OnEditListener onEditListener) {
        StringBuilder stringBuilder = new StringBuilder();
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-y");
        int i = 0;
        while (true) {
            String str2 = "[outv";
            String str3 = "[";
            if (i >= list.size()) {
                break;
            }
            stringBuilder.append(str3);
            stringBuilder.append(i);
            stringBuilder.append(":v]");
            stringBuilder.append("scale=");
            stringBuilder.append(720);
            stringBuilder.append(":");
            stringBuilder.append(1080);
            stringBuilder.append(",setdar=");
            stringBuilder.append("720/1080");
            stringBuilder.append(str2);
            stringBuilder.append(i);
            stringBuilder.append("];");
            i++;
        }
        long j = 0;
        for (i = 0; i < list.size(); i++) {
            Video video = (Video) list.get(i);
            stringBuilder.append(str2);
            stringBuilder.append(i);
            stringBuilder.append("]");
            cmdList.append("-i").append(video.getVideoPath());
            j += video.getDuration();
        }
        String str4 = "concat=n=";
        stringBuilder.append(str4);
        stringBuilder.append(list.size());
        stringBuilder.append(":v=1:a=0[outv]");
        stringBuilder.append(i.b);
        for (int i2 = 0; i2 < list.size(); i2++) {
            stringBuilder.append(str3);
            stringBuilder.append(i2);
            stringBuilder.append(":a]");
        }
        stringBuilder.append(str4);
        stringBuilder.append(list.size());
        stringBuilder.append(":v=0:a=1[outa]");
        cmdList.append("-filter_complex");
        cmdList.append(stringBuilder.toString());
        String str5 = "-map";
        cmdList.append(str5).append("[outv]");
        cmdList.append(str5).append("[outa]");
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
        StringBuilder stringBuilder = new StringBuilder();
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-i").append(str);
        cmdList.append("-vf");
        stringBuilder.append("movie=");
        stringBuilder.append(str2);
        stringBuilder.append(",scale=");
        stringBuilder.append(256);
        str = ":";
        stringBuilder.append(str);
        stringBuilder.append(144);
        stringBuilder.append("[watermark];");
        stringBuilder.append("[in][watermark] ");
        stringBuilder.append("overlay=");
        stringBuilder.append("main_w-overlay_w-");
        stringBuilder.append(25);
        stringBuilder.append(str);
        stringBuilder.append(25);
        stringBuilder.append("[out]");
        cmdList.append(stringBuilder.toString());
        cmdList.append(getSavePath());
        execCmd(cmdList, j, onEditListener);
    }

    public static void addTextWatermark(String str, long j, String str2, OnEditListener onEditListener) {
        StringBuilder stringBuilder = new StringBuilder();
        CmdList cmdList = new CmdList();
        cmdList.append("ffmpeg");
        cmdList.append("-i").append(str);
        cmdList.append("-vf");
        stringBuilder.append("drawtext=");
        stringBuilder.append("text=");
        stringBuilder.append(str2);
        str = ":";
        stringBuilder.append(str);
        stringBuilder.append("fontsize=");
        stringBuilder.append(24);
        stringBuilder.append(str);
        stringBuilder.append("fontcolor=");
        stringBuilder.append("white");
        stringBuilder.append(str);
        stringBuilder.append("x=");
        stringBuilder.append(10);
        stringBuilder.append(str);
        stringBuilder.append("y=");
        stringBuilder.append(10);
        stringBuilder.append(str);
        stringBuilder.append("shadowy=");
        stringBuilder.append(2);
        cmdList.append(stringBuilder.toString());
        cmdList.append(getSavePath());
        execCmd(cmdList, j, onEditListener);
    }

    public static void execCmd(CmdList cmdList, long j, final OnEditListener onEditListener) {
        String[] strArr = (String[]) cmdList.toArray(new String[cmdList.size()]);
        String str = "";
        for (String str2 : strArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("cmd:");
        stringBuilder2.append(str);
        stringBuilder2.append(",duration:");
        stringBuilder2.append(j);
        Log.i(TAG, stringBuilder2.toString());
        FFmpegCmd.exec(strArr, j, new OnCmdExecListener() {
            public void onSuccess() {
                onEditListener.onSuccess();
            }

            public void onFailure() {
                onEditListener.onFailure();
            }

            public void onProgress(int i) {
                onEditListener.onProgress(i);
            }
        });
    }

    public static String getSavePath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getPath());
        stringBuilder.append("/VideoEditor/");
        String stringBuilder2 = stringBuilder.toString();
        File file = new File(stringBuilder2);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append("out.mp4");
        return stringBuilder3.toString();
    }
}
