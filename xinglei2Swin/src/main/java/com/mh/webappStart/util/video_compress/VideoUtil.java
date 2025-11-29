package com.mh.webappStart.util.video_compress;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import java.io.File;

public class VideoUtil {
    public static VideoInfo getVideoInfo(Context context, String str) {
        context = new StringBuilder();
        context.append("getVideoInfo: ");
        context.append(str);
        Log.e("czxx", context.toString());
        context = new MediaMetadataRetriever();
        context.setDataSource(str);
        String extractMetadata = context.extractMetadata(19);
        String extractMetadata2 = context.extractMetadata(18);
        String extractMetadata3 = context.extractMetadata(9);
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDuration((int) (Float.parseFloat(extractMetadata3) / 1000.0f));
        videoInfo.setWidth(Integer.parseInt(extractMetadata2));
        videoInfo.setHeight(Integer.parseInt(extractMetadata));
        videoInfo.setSize(new File(str).length());
        context.release();
        return videoInfo;
    }
}
