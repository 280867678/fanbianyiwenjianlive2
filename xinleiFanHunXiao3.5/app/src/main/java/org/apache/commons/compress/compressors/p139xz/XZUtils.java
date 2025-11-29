package org.apache.commons.compress.compressors.p139xz;

import java.util.HashMap;
import org.apache.commons.compress.compressors.FileNameUtil;

/* renamed from: org.apache.commons.compress.compressors.xz.XZUtils */
/* loaded from: classes12.dex */
public class XZUtils {
    private static final FileNameUtil fileNameUtil;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(".txz", ".tar");
        hashMap.put(".xz", "");
        hashMap.put("-xz", "");
        fileNameUtil = new FileNameUtil(hashMap, ".xz");
    }

    private XZUtils() {
    }

    public static boolean isXZCompressionAvailable() {
        try {
            XZCompressorInputStream.matches(null, 0);
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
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
