package org.apache.commons.compress.compressors.bzip2;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.compress.compressors.FileNameUtil;

public abstract class BZip2Utils {
    private static final FileNameUtil fileNameUtil;

    static {
        Map linkedHashMap = new LinkedHashMap();
        String str = ".tar";
        linkedHashMap.put(".tar.bz2", str);
        linkedHashMap.put(".tbz2", str);
        linkedHashMap.put(".tbz", str);
        str = "";
        String str2 = ".bz2";
        linkedHashMap.put(str2, str);
        linkedHashMap.put(".bz", str);
        fileNameUtil = new FileNameUtil(linkedHashMap, str2);
    }

    private BZip2Utils() {
    }

    public static boolean isCompressedFilename(String str) {
        return fileNameUtil.isCompressedFilename(str);
    }

    public static String getUncompressedFilename(String str) {
        return fileNameUtil.getUncompressedFilename(str);
    }

    public static String getCompressedFilename(String str) {
        return fileNameUtil.getCompressedFilename(str);
    }
}
