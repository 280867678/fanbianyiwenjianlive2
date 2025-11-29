package com.seven.movie.uploadfilm.mvp.model.data;

import android.text.TextUtils;
import com.common.use.util.EncryptUtils;
import com.seven.movie.commonres.utils.data.UploadCommunityUtils;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonres.utils.data.UploadTokenInfoUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.File;

/* loaded from: classes5.dex */
public class UploadDataUtils {
    public static String getUploadPath(String str, int i) {
        File file = new File(str);
        if (i == 3 || i == 6) {
            return getUploadCommunityPath(str);
        }
        if (i == 4) {
            return getUploadAvatarPath(str);
        }
        if (i == 5) {
            return getUploadFeedBackPath(str);
        }
        return UploadTokenInfoUtils.getUploadConfig().getUploadVideoAddrPrefix(i) + getVideoOrImageName(str) + "." + getNamePreFix(file.getName());
    }

    public static String getUploadFeedBackPath(String str) {
        File file = new File(str);
        if (str.endsWith(".zip")) {
            return UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getUploadFeedAddrPrefix() + file.getName();
        }
        return UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getUploadFeedAddrPrefix() + getVideoOrImageName(str) + "." + getNamePreFix(file.getName());
    }

    public static String getUploadCommunityPath(String str) {
        File file = new File(str);
        return UploadCommunityUtils.INSTANCE.getUploadConfig().getUploadPostsAddrPrefix() + getVideoOrImageName(str) + "." + getNamePreFix(file.getName());
    }

    public static String getUploadAvatarPath(String str) {
        File file = new File(str);
        return UploadCommunityUtils.INSTANCE.getUploadConfig().getUploadAvatarAddrPrefix() + getVideoOrImageName(str) + "." + getNamePreFix(file.getName());
    }

    public static String getNamePreFix(String str) {
        String[] split = str.split("\\.");
        if (split.length > 1) {
            return split[split.length - 1].toLowerCase();
        }
        return str.endsWith("mp4") ? "mp4" : (str.endsWith("jpg") || str.endsWith("jpeg")) ? "jpg" : str.endsWith("png") ? "png" : "";
    }

    public static String getAppUploadPath(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        File file = new File(str);
        return "/" + UploadTokenInfoUtils.getUploadConfig().getBucket() + "/" + UploadTokenInfoUtils.getUploadConfig().getUploadVideoAddrPrefix(i) + file.getName();
    }

    public static String getVideoOrImageName(String str) {
        return EncryptUtils.encryptMD5ToString("" + SessionManager.getDefault().getSessionUser().getUserId() + "" + System.currentTimeMillis() + str);
    }

    public static String getHost() {
        return UploadTokenInfoUtils.getUploadConfig().getEndpoint().replace("http://", "").replace("https://", "");
    }
}
