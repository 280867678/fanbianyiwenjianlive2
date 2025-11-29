package com.mh.webappStart.util;

import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.listener.IWebFragmentController;
import java.io.File;

public class TempUtil {
    public static String getTempFilePathFromSimpleFileName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(WebApplication.getInstance().getTempRoot());
        stringBuilder.append(File.separator);
        stringBuilder.append("dm_");
        stringBuilder.append(TimeUtils.getCurrentTimeForMakeName());
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static String getTempFilePathFromAbsoluteFilePath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(WebApplication.getInstance().getTempRoot());
        stringBuilder.append(File.separator);
        stringBuilder.append("dm_");
        stringBuilder.append(TimeUtils.getCurrentTimeForMakeName());
        stringBuilder.append(new File(str).getName());
        return stringBuilder.toString();
    }

    public static String getWxTempPathFromLocalPath(IWebFragmentController iWebFragmentController, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tmp:///");
        stringBuilder.append(str.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
        return stringBuilder.toString();
    }
}
