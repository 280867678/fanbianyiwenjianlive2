package com.seven.movie.lvideo.mvp.model.data;

import android.content.Context;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;

public class VideoUtils {
    public static boolean isVertical(UploadVideoInfo uploadVideoInfo) {
        return uploadVideoInfo.getHeight() - uploadVideoInfo.getWidth() >= 0 ? true : null;
    }

    public static int getScreenHeight(Context context) {
        return (int) ((DeviceUtils.getScreenHeight(context) - 80.0f) - 156.0f);
    }

    public static int getVideoHeight(Context context, UploadVideoInfo uploadVideoInfo) {
        return (int) ((((float) uploadVideoInfo.getHeight()) * DeviceUtils.getScreenWidth(context)) / ((float) uploadVideoInfo.getWidth()));
    }

    public static int getVideoWidth(Context context, UploadVideoInfo uploadVideoInfo) {
        return (uploadVideoInfo.getWidth() * getScreenHeight(context)) / uploadVideoInfo.getHeight();
    }
}
