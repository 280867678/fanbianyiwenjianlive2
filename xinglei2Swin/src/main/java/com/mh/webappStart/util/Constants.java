package com.mh.webappStart.util;

import android.os.Environment;
import java.io.File;

public class Constants {
    public static final String GALLERY_PATH;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(File.separator);
        stringBuilder.append(Environment.DIRECTORY_DCIM);
        stringBuilder.append(File.separator);
        stringBuilder.append("Camera");
        GALLERY_PATH = stringBuilder.toString();
    }
}
