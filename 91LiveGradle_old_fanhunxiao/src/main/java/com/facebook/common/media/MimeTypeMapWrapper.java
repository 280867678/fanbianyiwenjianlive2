package com.facebook.common.media;

import android.webkit.MimeTypeMap;
import com.facebook.common.internal.ImmutableMap;
import java.util.Map;

public class MimeTypeMapWrapper {
    private static final Map<String, String> sExtensionToMimeTypeMap = ImmutableMap.m1651of("heif", "image/heif", "heic", "image/heic");
    private static final MimeTypeMap sMimeTypeMap = MimeTypeMap.getSingleton();

    static {
        ImmutableMap.m1651of("image/heif", "heif", "image/heic", "heic");
    }

    public static String getMimeTypeFromExtension(String str) {
        String str2 = sExtensionToMimeTypeMap.get(str);
        if (str2 != null) {
            return str2;
        }
        return sMimeTypeMap.getMimeTypeFromExtension(str);
    }
}
