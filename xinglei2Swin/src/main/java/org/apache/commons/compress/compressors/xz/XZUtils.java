package org.apache.commons.compress.compressors.xz;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.compress.compressors.FileNameUtil;

public class XZUtils {
    private static final FileNameUtil fileNameUtil;

    static {
        Map hashMap = new HashMap();
        hashMap.put(".txz", ".tar");
        String str = "";
        String str2 = ".xz";
        hashMap.put(str2, str);
        hashMap.put("-xz", str);
        fileNameUtil = new FileNameUtil(hashMap, str2);
    }

    private XZUtils() {
    }

    public static boolean isXZCompressionAvailable() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = 0;
        org.apache.commons.compress.compressors.xz.XZCompressorInputStream.matches(r0, r1);	 Catch:{ NoClassDefFoundError -> 0x0007 }
        r0 = 1;
        return r0;
    L_0x0007:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.compressors.xz.XZUtils.isXZCompressionAvailable():boolean");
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
