package org.apache.commons.compress.compressors.gzip;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.compress.compressors.FileNameUtil;

public class GzipUtils {
    private static final FileNameUtil fileNameUtil;

    static {
        Map linkedHashMap = new LinkedHashMap();
        String str = ".tar";
        linkedHashMap.put(".tgz", str);
        linkedHashMap.put(".taz", str);
        linkedHashMap.put(".svgz", ".svg");
        linkedHashMap.put(".cpgz", ".cpio");
        linkedHashMap.put(".wmz", ".wmf");
        linkedHashMap.put(".emz", ".emf");
        str = ".gz";
        String str2 = "";
        linkedHashMap.put(str, str2);
        linkedHashMap.put(".z", str2);
        linkedHashMap.put("-gz", str2);
        linkedHashMap.put("-z", str2);
        linkedHashMap.put("_z", str2);
        fileNameUtil = new FileNameUtil(linkedHashMap, str);
    }

    private GzipUtils() {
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
