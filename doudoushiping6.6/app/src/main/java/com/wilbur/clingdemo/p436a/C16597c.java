package com.wilbur.clingdemo.p436a;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.annotation.AbstractC0213ak;
import com.umeng.socialize.net.dplus.C16398a;
import com.wilbur.clingdemo.p437b.C16609c;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import org.fourthline.cling.model.meta.Device;

/* renamed from: com.wilbur.clingdemo.a.c */
/* loaded from: classes5.dex */
public class C16597c {

    /* renamed from: a */
    public static final String f52142a = "wlan0";

    /* renamed from: a */
    public static boolean m22290a(Object obj) {
        return obj == null;
    }

    /* renamed from: b */
    public static boolean m22285b(Object obj) {
        return !m22290a(obj);
    }

    /* renamed from: a */
    public static String m22287a(boolean z) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        boolean z2 = inetAddress instanceof Inet4Address;
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int indexOf = upperCase.indexOf(37);
                            return indexOf < 0 ? upperCase : upperCase.substring(0, indexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m22289a(String str) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < hardwareAddress.length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: b */
    public static String m22284b(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        String substring = str.substring(str.lastIndexOf("/") + 1);
        return substring.substring(0, substring.lastIndexOf("."));
    }

    @AbstractC0213ak(m72228b = 19)
    /* renamed from: a */
    public static String m22293a(Context context, Uri uri) {
        String a;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            if (m22291a(uri)) {
                a = m22292a(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{documentId.split(C16737c.f52579I)[1]});
            } else if (!m22286b(uri)) {
                return null;
            } else {
                a = m22292a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
            }
            return a;
        } else if (C16398a.f51310e.equalsIgnoreCase(uri.getScheme())) {
            return m22292a(context, uri, null, null);
        } else {
            if ("file".equals(uri.getScheme())) {
                return uri.getPath();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m22291a(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: b */
    private static boolean m22286b(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: a */
    private static String m22292a(Context context, Uri uri, String str, String[] strArr) {
        String[] strArr2 = {"_data"};
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(uri, strArr2, str, strArr, null);
            if (query == null) {
                return null;
            }
            try {
                if (query.moveToFirst()) {
                    return query.getString(query.getColumnIndexOrThrow(strArr2[0]));
                }
                return null;
            } catch (Exception unused) {
                if (0 == 0) {
                    return null;
                }
                cursor.close();
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public static C16609c m22288a(Device device) {
        C16609c cVar = new C16609c();
        if (device.getIcons().length > 0) {
            cVar.m22228a(device.getIcons()[0].getData());
        }
        cVar.m22229a(device.getDetails().getFriendlyName());
        if (device.getDetails().getBaseURL() != null) {
            cVar.m22226b(device.getDetails().getBaseURL().toString());
        } else {
            cVar.m22226b(device.getDetails().getFriendlyName());
        }
        return cVar;
    }
}
