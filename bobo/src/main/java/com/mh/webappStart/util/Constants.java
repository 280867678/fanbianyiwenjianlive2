package com.mh.webappStart.util;

import android.os.Environment;
import java.io.File;

public class Constants {
    public static final String GALLERY_PATH = (Environment.getExternalStorageDirectory() + File.separator + Environment.DIRECTORY_DCIM + File.separator + "Camera");
}
