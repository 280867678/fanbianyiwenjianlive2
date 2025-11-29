package com.yalantis.ucrop.util;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public class FileUtils {
    static final String TAG = "FileUtils";

    private FileUtils() {
    }

    public static void copyFile(@g0 String str, @g0 String str2) throws IOException {
        FileChannel fileChannel;
        Throwable th;
        FileChannel channel;
        if (!str.equalsIgnoreCase(str2)) {
            FileChannel fileChannel2 = null;
            try {
                channel = new FileInputStream(new File(str)).getChannel();
                try {
                    fileChannel = new FileOutputStream(new File(str2)).getChannel();
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel2 = channel;
                    fileChannel = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileChannel = null;
            }
            try {
                channel.transferTo(0L, channel.size(), fileChannel);
                channel.close();
                if (channel != null) {
                    channel.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
            } catch (Throwable th4) {
                th = th4;
                fileChannel2 = channel;
                if (fileChannel2 != null) {
                    fileChannel2.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r10 != null) goto L_0x0037;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
        if (r10 == null) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getDataColumn(android.content.Context r10, android.net.Uri r11, java.lang.String r12, java.lang.String[] r13) {
        /*
            r0 = 1
            java.lang.String[] r3 = new java.lang.String[r0]
            java.lang.String r7 = "喝裀皳ﾋ行"
            java.lang.String r7 = m5304(r7)
            java.lang.String r7 = r7.intern()
            r8 = 0
            r3[r8] = r7
            r9 = 0
            android.content.ContentResolver r1 = r10.getContentResolver()     // Catch: all -> 0x003b, IllegalArgumentException -> 0x003e
            r6 = 0
            r2 = r11
            r4 = r12
            r5 = r13
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x003b, IllegalArgumentException -> 0x003e
            if (r10 == 0) goto L_0x0035
            boolean r11 = r10.moveToFirst()     // Catch: IllegalArgumentException -> 0x0033, all -> 0x006b
            if (r11 == 0) goto L_0x0035
            int r11 = r10.getColumnIndexOrThrow(r7)     // Catch: IllegalArgumentException -> 0x0033, all -> 0x006b
            java.lang.String r11 = r10.getString(r11)     // Catch: IllegalArgumentException -> 0x0033, all -> 0x006b
            if (r10 == 0) goto L_0x0032
            r10.close()
        L_0x0032:
            return r11
        L_0x0033:
            r11 = move-exception
            goto L_0x0040
        L_0x0035:
            if (r10 == 0) goto L_0x006a
        L_0x0037:
            r10.close()
            goto L_0x006a
        L_0x003b:
            r11 = move-exception
            r10 = r9
            goto L_0x006c
        L_0x003e:
            r11 = move-exception
            r10 = r9
        L_0x0040:
            java.lang.String r12 = "隷裍皾ﾚ屮裐皻ﾓ祥"
            java.lang.String r12 = m5304(r12)     // Catch: all -> 0x006b
            java.lang.String r12 = r12.intern()     // Catch: all -> 0x006b
            java.util.Locale r13 = java.util.Locale.getDefault()     // Catch: all -> 0x006b
            java.lang.String r1 = "﨎裁皦ﾻ行裐皳ﾼ暴裈皧ﾒ輻袞盲ﾠ嗀装皦ﾞ爫袉盲ﾤ社裗皏"
            java.lang.String r1 = m5304(r1)     // Catch: all -> 0x006b
            java.lang.String r1 = r1.intern()     // Catch: all -> 0x006b
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: all -> 0x006b
            java.lang.String r11 = r11.getMessage()     // Catch: all -> 0x006b
            r0[r8] = r11     // Catch: all -> 0x006b
            java.lang.String r11 = java.lang.String.format(r13, r1, r0)     // Catch: all -> 0x006b
            android.util.Log.i(r12, r11)     // Catch: all -> 0x006b
            if (r10 == 0) goto L_0x006a
            goto L_0x0037
        L_0x006a:
            return r9
        L_0x006b:
            r11 = move-exception
        L_0x006c:
            if (r10 == 0) goto L_0x0071
            r10.close()
        L_0x0071:
            goto L_0x0073
        L_0x0072:
            throw r11
        L_0x0073:
            goto L_0x0072
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.util.FileUtils.getDataColumn(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    @SuppressLint({"NewApi"})
    public static String getPath(Context context, Uri uri) {
        Uri uri2 = null;
        if ((Build.VERSION.SDK_INT >= 19) && DocumentsContract.isDocumentUri(context, uri)) {
            boolean isExternalStorageDocument = isExternalStorageDocument(uri);
            String intern = m5304("禎").intern();
            if (isExternalStorageDocument) {
                String[] split = DocumentsContract.getDocumentId(uri).split(intern);
                if (m5304("神裖皻ﾒ行裖皫").intern().equalsIgnoreCase(split[0])) {
                    return Environment.getExternalStorageDirectory() + m5304("渚").intern() + split[1];
                }
            } else if (isDownloadsDocument(uri)) {
                return getDataColumn(context, ContentUris.withAppendedId(Uri.parse(m5304("見裋皼ﾋ兀裊皦ￅ渚袋皶ﾐ羽裊皾ﾐ行裀皡\uffd0神裑皰ﾓ切裇皍ﾛ暴裓皼ﾓ暴装皶ﾌ").intern()), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
            } else {
                if (isMediaDocument(uri)) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(intern);
                    String str = split2[0];
                    if (m5304("切裉皳ﾘ兀").intern().equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if (m5304("﨟裍皶ﾚ暴").intern().equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if (m5304("行裑皶ﾖ暴").intern().equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return getDataColumn(context, uri2, m5304("喝裍皶ￂ節").intern(), new String[]{split2[1]});
                }
            }
        } else if (m5304("見裋皼ﾋ兀裊皦").intern().equalsIgnoreCase(uri.getScheme())) {
            if (isGooglePhotosUri(uri)) {
                return uri.getLastPathSegment();
            }
            return getDataColumn(context, uri, null, null);
        } else if (m5304("﨏裍皾ﾚ").intern().equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return m5304("見裋皿\uffd1行裊皶ﾍ暴裍皶\uffd1神裖皽ﾉ切裀皷ﾍ祥袊皶ﾐ羽裊皾ﾐ行裀皡\uffd1嗀裋皱ﾊ宅裁皼ﾋ祥").intern().equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return m5304("見裋皿\uffd1行裊皶ﾍ暴裍皶\uffd1兀補皦ﾚ福裊皳ﾓ祥裐皽ﾍ行裃皷\uffd1嗀裋皱ﾊ宅裁皼ﾋ祥").intern().equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return m5304("見裋皿\uffd1﨎裋皽ﾘ洞裁盼ﾞ輻裀皠ﾐ切裀盼ﾞ神裔皡\uffd1神裌皽ﾋ暴裗盼ﾜ暴裊皦ﾚ輻裐").intern().equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return m5304("見裋皿\uffd1行裊皶ﾍ暴裍皶\uffd1神裖皽ﾉ切裀皷ﾍ祥袊皿ﾚ嗀裍皳\uffd1嗀裋皱ﾊ宅裁皼ﾋ祥").intern().equals(uri.getAuthority());
    }

    /* renamed from: ًًٌٍََُّّّّْٕٜٕٖٖٖٟٜٕٛٚ٘ٓٝٙٚٗ٘ٙٞٝٛٚٝٚ٘ٝٝ  reason: not valid java name and contains not printable characters */
    private static String m5304(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64105));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34980));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30418));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍَََََُُُُِِّّْٟٜٟٖٜٕٙٛٔٓٙ٘ٚٚٞٞٚٝٝٔٓ  reason: not valid java name and contains not printable characters */
    private static int m5305(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 462983314;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
