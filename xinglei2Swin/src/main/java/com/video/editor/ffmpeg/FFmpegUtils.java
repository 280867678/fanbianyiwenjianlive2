package com.video.editor.ffmpeg;

import java.util.ArrayList;

public class FFmpegUtils {
    public static native void exit();

    public static native int run(String[] strArr);

    static {
        System.loadLibrary("ffmpeg-cmd");
    }

    public static String[] concatTsVideo(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ffmpeg");
        arrayList.add("-i");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("concat:");
        stringBuilder.append(str);
        arrayList.add(stringBuilder.toString());
        arrayList.add("-b");
        arrayList.add(String.valueOf(2097152));
        arrayList.add("-s");
        arrayList.add("720x1280");
        arrayList.add("-acodec");
        str = "copy";
        arrayList.add(str);
        arrayList.add("-vcodec");
        arrayList.add(str);
        arrayList.add(str2);
        str = new String[arrayList.size()];
        for (str2 = null; str2 < arrayList.size(); str2++) {
            str[str2] = (String) arrayList.get(str2);
        }
        return str;
    }

    public static String[] concatTs(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ffmpeg");
        arrayList.add("-f");
        arrayList.add("concat");
        arrayList.add("-i");
        arrayList.add(str);
        arrayList.add("-c");
        arrayList.add("copy");
        arrayList.add(str2);
        str = new String[arrayList.size()];
        for (str2 = null; str2 < arrayList.size(); str2++) {
            str[str2] = (String) arrayList.get(str2);
        }
        return str;
    }
}
