package com.yalantis1.ucrop1.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.facebook.common.util.UriUtil;
import java.io.File;

public class MimeType {
    public static final String MIME_TYPE_PREFIX_IMAGE = "image";
    public static final String MIME_TYPE_PREFIX_VIDEO = "video";

    public static boolean isHasImage(String str) {
        return (str == null || str.startsWith(MIME_TYPE_PREFIX_IMAGE) == null) ? null : true;
    }

    public static boolean isGifForSuffix(String str) {
        return ((str == null || !str.startsWith(".gif")) && str.startsWith(".GIF") == null) ? null : true;
    }

    public static boolean isHasVideo(String str) {
        return (str == null || str.startsWith("video") == null) ? null : true;
    }

    public static String getLastImgType(String str) {
        String str2 = ".png";
        try {
            int lastIndexOf = str.lastIndexOf(".");
            if (lastIndexOf > 0) {
                str = str.substring(lastIndexOf);
                Object obj = -1;
                switch (str.hashCode()) {
                    case 1436279:
                        if (str.equals(".BMP")) {
                            obj = 7;
                            break;
                        }
                        break;
                    case 1440950:
                        if (str.equals(".GIF")) {
                            obj = 10;
                            break;
                        }
                        break;
                    case 1449755:
                        if (str.equals(".PNG")) {
                            obj = 1;
                            break;
                        }
                        break;
                    case 1468055:
                        if (str.equals(".bmp")) {
                            obj = 6;
                            break;
                        }
                        break;
                    case 1472726:
                        if (str.equals(".gif")) {
                            obj = 9;
                            break;
                        }
                        break;
                    case 1475827:
                        if (str.equals(".jpg")) {
                            obj = 2;
                            break;
                        }
                        break;
                    case 1481531:
                        if (str.equals(str2)) {
                            obj = null;
                            break;
                        }
                        break;
                    case 44765590:
                        if (str.equals(".JPEG")) {
                            obj = 4;
                            break;
                        }
                        break;
                    case 45142218:
                        if (str.equals(".WEBP")) {
                            obj = 5;
                            break;
                        }
                        break;
                    case 45750678:
                        if (str.equals(".jpeg")) {
                            obj = 3;
                            break;
                        }
                        break;
                    case 46127306:
                        if (str.equals(".webp")) {
                            obj = 8;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                switch (obj) {
                    case null:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return str;
                    default:
                        break;
                }
            }
            return str2;
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public static String getImageMimeType(String str) {
        String str2 = "image/jpeg";
        try {
            if (TextUtils.isEmpty(str)) {
                return str2;
            }
            str = new File(str).getName();
            str = str.substring(str.lastIndexOf(".") + 1);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("image/");
            stringBuilder.append(str);
            return stringBuilder.toString();
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public static boolean isHttp(String str) {
        return ((TextUtils.isEmpty(str) || !str.startsWith("http")) && str.startsWith("https") == null) ? null : true;
    }

    public static boolean isGif(String str) {
        return (str == null || (!str.equals("image/gif") && str.equals("image/GIF") == null)) ? null : true;
    }

    public static boolean isContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.startsWith("content://");
    }

    public static String getMimeTypeFromMediaContentUri(Context context, Uri uri) {
        if (uri.getScheme().equals(UriUtil.LOCAL_CONTENT_SCHEME)) {
            context = context.getContentResolver().getType(uri);
        } else {
            context = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase());
        }
        return TextUtils.isEmpty(context) != null ? "image/jpeg" : context;
    }
}
