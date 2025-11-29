package org.apache.commons.compress.compressors;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public class FileNameUtil {
    private final Map<String, String> compressSuffix = new HashMap();
    private final String defaultExtension;
    private final int longestCompressedSuffix;
    private final int longestUncompressedSuffix;
    private final int shortestCompressedSuffix;
    private final int shortestUncompressedSuffix;
    private final Map<String, String> uncompressSuffix;

    public FileNameUtil(Map<String, String> map, String str) {
        this.uncompressSuffix = Collections.unmodifiableMap(map);
        map = map.entrySet().iterator();
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MAX_VALUE;
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            int length = ((String) entry.getKey()).length();
            if (length > i) {
                i = length;
            }
            if (length < i3) {
                i3 = length;
            }
            String str2 = (String) entry.getValue();
            int length2 = str2.length();
            if (length2 > 0) {
                if (!this.compressSuffix.containsKey(str2)) {
                    this.compressSuffix.put(str2, entry.getKey());
                }
                if (length2 > i2) {
                    i2 = length2;
                }
                if (length2 < i4) {
                    i4 = length2;
                }
            }
        }
        this.longestCompressedSuffix = i;
        this.longestUncompressedSuffix = i2;
        this.shortestCompressedSuffix = i3;
        this.shortestUncompressedSuffix = i4;
        this.defaultExtension = str;
    }

    public boolean isCompressedFilename(String str) {
        str = str.toLowerCase(Locale.ENGLISH);
        int length = str.length();
        int i = this.shortestCompressedSuffix;
        while (i <= this.longestCompressedSuffix && i < length) {
            if (this.uncompressSuffix.containsKey(str.substring(length - i))) {
                return true;
            }
            i++;
        }
        return null;
    }

    public String getUncompressedFilename(String str) {
        String toLowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = toLowerCase.length();
        int i = this.shortestCompressedSuffix;
        while (i <= this.longestCompressedSuffix && i < length) {
            int i2 = length - i;
            String str2 = (String) this.uncompressSuffix.get(toLowerCase.substring(i2));
            if (str2 != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str.substring(0, i2));
                stringBuilder.append(str2);
                return stringBuilder.toString();
            }
            i++;
        }
        return str;
    }

    public String getCompressedFilename(String str) {
        StringBuilder stringBuilder;
        String toLowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = toLowerCase.length();
        int i = this.shortestUncompressedSuffix;
        while (i <= this.longestUncompressedSuffix && i < length) {
            int i2 = length - i;
            String str2 = (String) this.compressSuffix.get(toLowerCase.substring(i2));
            if (str2 != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str.substring(0, i2));
                stringBuilder.append(str2);
                return stringBuilder.toString();
            }
            i++;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(this.defaultExtension);
        return stringBuilder.toString();
    }
}
