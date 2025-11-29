package com.danikula.videocache.p153e;

import android.util.Log;
import com.danikula.videocache.C4479q;
import com.danikula.videocache.p149b.C4403c;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* renamed from: com.danikula.videocache.e.a */
/* loaded from: classes2.dex */
public class C4443a {

    /* renamed from: com.danikula.videocache.e.a$a */
    /* loaded from: classes2.dex */
    public static class C4444a {

        /* renamed from: a */
        public String f12953a;

        /* renamed from: b */
        public int f12954b;
    }

    /* renamed from: a */
    public static void m55776a(StringBuffer stringBuffer, String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            stringBuffer.append(readLine);
            stringBuffer.append("\t\n");
        }
        bufferedReader.close();
        fileInputStream.close();
    }

    /* renamed from: b */
    public static void m55770b(StringBuffer stringBuffer, String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            if (readLine != null && readLine.trim().startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                stringBuffer.append(new String("#EXT-X-KEY:METHOD=AES-128,URI=\"gfyj.key\",IV=0xfcce9282d88edb580c6c27f0a856ea30".getBytes("UTF-8"), "UTF-8"));
                stringBuffer.append(System.getProperty("line.separator"));
                Log.i("TTT", "add Key");
            } else if (readLine != null && !readLine.trim().startsWith("#EXT-X-DISCONTINUITY")) {
                if (readLine == null || !readLine.trim().startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                    stringBuffer.append(readLine);
                    stringBuffer.append(System.getProperty("line.separator"));
                } else {
                    stringBuffer.append(new String("#EXT-X-MEDIA-SEQUENCE:1".getBytes("UTF-8"), "UTF-8"));
                    stringBuffer.append(System.getProperty("line.separator"));
                    Log.i("TTT", "addKey line");
                }
            }
        }
        bufferedReader.close();
        fileInputStream.close();
    }

    /* renamed from: a */
    public static C4444a m55775a(StringBuffer stringBuffer, String str, String str2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        String str3 = "";
        int i = -1;
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            if (readLine == null || !readLine.trim().toLowerCase().endsWith(".ts")) {
                if (readLine.startsWith("#EXT-SECRET-KEY:")) {
                    str3 = readLine.substring(16);
                } else if (readLine.startsWith("#EXT-SECRET-KEY-INDEX:")) {
                    i = Integer.parseInt(readLine.substring(22));
                }
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            } else {
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            }
        }
        bufferedReader.close();
        fileInputStream.close();
        if (i < 0) {
            return null;
        }
        C4444a aVar = new C4444a();
        aVar.f12953a = str3;
        aVar.f12954b = i;
        return aVar;
    }

    /* renamed from: c */
    public static void m55767c(StringBuffer stringBuffer, String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        m55779a(bufferedReader, stringBuffer, str);
        bufferedReader.close();
        fileInputStream.close();
    }

    /* renamed from: a */
    public static void m55773a(StringBuffer stringBuffer, byte[] bArr, String str) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr)));
        m55779a(bufferedReader, stringBuffer, str);
        bufferedReader.close();
    }

    /* renamed from: a */
    public static void m55779a(BufferedReader bufferedReader, StringBuffer stringBuffer, String str) throws IOException {
        if (str.endsWith(IjkMediaMeta.IJKM_KEY_M3U8)) {
            str = str.substring(0, str.lastIndexOf("/"));
        }
        String readLine = bufferedReader.readLine();
        while (readLine != null) {
            if (readLine != null && readLine.trim().toLowerCase().endsWith(".ts")) {
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            } else if (readLine == null || !readLine.trim().toUpperCase().startsWith("#EXTINF")) {
                if (readLine.startsWith("#EXT-SECRET-KEY:")) {
                    C4403c.m55933a(str, readLine.substring(16));
                } else if (readLine.startsWith("#EXT-SECRET-KEY-INDEX:")) {
                    C4403c.m55926b(str, Integer.parseInt(readLine.substring(22)));
                }
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            } else {
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            }
            readLine = bufferedReader.readLine();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.lang.Object> m55778a(java.lang.String r8) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = -98912399(0xfffffffffa1ab771, float:-2.0083359E35)
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: java.io.IOException -> L60
            r3.<init>(r8)     // Catch: java.io.IOException -> L60
            java.io.FileReader r8 = new java.io.FileReader     // Catch: java.io.IOException -> L60
            r8.<init>(r3)     // Catch: java.io.IOException -> L60
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.io.IOException -> L60
            r3.<init>(r8)     // Catch: java.io.IOException -> L60
            r4 = -98912399(0xfffffffffa1ab771, float:-2.0083359E35)
        L1b:
            java.lang.String r5 = r3.readLine()     // Catch: java.io.IOException -> L5e
            if (r5 == 0) goto L57
            java.lang.String r6 = r5.trim()     // Catch: java.io.IOException -> L5e
            java.lang.String r6 = r6.toLowerCase()     // Catch: java.io.IOException -> L5e
            java.lang.String r7 = ".ts"
            boolean r6 = r6.endsWith(r7)     // Catch: java.io.IOException -> L5e
            if (r6 == 0) goto L35
            r0.add(r5)     // Catch: java.io.IOException -> L5e
            goto L1b
        L35:
            java.lang.String r6 = "#EXT-SECRET-KEY:"
            java.lang.String r7 = "#EXT-SECRET-KEY-INDEX:"
            boolean r6 = r5.startsWith(r6)     // Catch: java.io.IOException -> L5e
            if (r6 == 0) goto L46
            r6 = 16
            java.lang.String r2 = r5.substring(r6)     // Catch: java.io.IOException -> L5e
            goto L1b
        L46:
            boolean r6 = r5.startsWith(r7)     // Catch: java.io.IOException -> L5e
            if (r6 == 0) goto L1b
            r6 = 22
            java.lang.String r5 = r5.substring(r6)     // Catch: java.io.IOException -> L5e
            int r4 = java.lang.Integer.parseInt(r5)     // Catch: java.io.IOException -> L5e
            goto L1b
        L57:
            r3.close()     // Catch: java.io.IOException -> L5e
            r8.close()     // Catch: java.io.IOException -> L5e
            goto L67
        L5e:
            r8 = move-exception
            goto L64
        L60:
            r8 = move-exception
            r4 = -98912399(0xfffffffffa1ab771, float:-2.0083359E35)
        L64:
            r8.printStackTrace()
        L67:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r3 = "ts_list"
            r8.put(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L7c
            java.lang.String r0 = "key"
            r8.put(r0, r2)
        L7c:
            if (r4 == r1) goto L87
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r1 = "index"
            r8.put(r1, r0)
        L87:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.p153e.C4443a.m55778a(java.lang.String):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.lang.Object> m55771b(java.lang.String r14) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = -98912399(0xfffffffffa1ab771, float:-2.0083359E35)
            r3 = 0
            java.io.File r4 = new java.io.File     // Catch: java.io.IOException -> L9e
            r4.<init>(r14)     // Catch: java.io.IOException -> L9e
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.io.IOException -> L9e
            r5.<init>(r4)     // Catch: java.io.IOException -> L9e
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.io.IOException -> L9e
            r4.<init>(r5)     // Catch: java.io.IOException -> L9e
            java.lang.String r6 = "#EXTINF:"
            java.lang.String r7 = "#EXT-SECRET-KEY:"
            java.lang.String r8 = "#EXT-SECRET-KEY-INDEX:"
            r9 = 0
            java.lang.String r10 = "/"
            int r10 = r14.lastIndexOf(r10)     // Catch: java.io.IOException -> L9e
            java.lang.String r14 = r14.substring(r9, r10)     // Catch: java.io.IOException -> L9e
            r9 = r3
            r10 = r9
            r3 = -98912399(0xfffffffffa1ab771, float:-2.0083359E35)
        L33:
            java.lang.String r11 = r4.readLine()     // Catch: java.io.IOException -> L9c
            if (r11 == 0) goto L95
            java.lang.String r12 = r11.trim()     // Catch: java.io.IOException -> L9c
            int r12 = r12.length()     // Catch: java.io.IOException -> L9c
            if (r12 != 0) goto L44
            goto L33
        L44:
            java.lang.String r12 = r11.trim()     // Catch: java.io.IOException -> L9c
            boolean r12 = r12.startsWith(r6)     // Catch: java.io.IOException -> L9c
            if (r12 == 0) goto L5a
            int r10 = r11.length()     // Catch: java.io.IOException -> L9c
            int r10 = r10 + (-1)
            r12 = 8
            java.lang.String r10 = r11.substring(r12, r10)     // Catch: java.io.IOException -> L9c
        L5a:
            java.lang.String r12 = r11.trim()     // Catch: java.io.IOException -> L9c
            java.lang.String r12 = r12.toLowerCase()     // Catch: java.io.IOException -> L9c
            java.lang.String r13 = ".ts"
            boolean r12 = r12.endsWith(r13)     // Catch: java.io.IOException -> L9c
            if (r12 == 0) goto L71
            r1.put(r11, r10)     // Catch: java.io.IOException -> L9c
            r0.add(r11)     // Catch: java.io.IOException -> L9c
            goto L33
        L71:
            boolean r12 = r11.startsWith(r7)     // Catch: java.io.IOException -> L9c
            if (r12 == 0) goto L81
            r12 = 16
            java.lang.String r9 = r11.substring(r12)     // Catch: java.io.IOException -> L9c
            com.danikula.videocache.p149b.C4403c.m55933a(r14, r9)     // Catch: java.io.IOException -> L9c
            goto L33
        L81:
            boolean r12 = r11.startsWith(r8)     // Catch: java.io.IOException -> L9c
            if (r12 == 0) goto L33
            r12 = 22
            java.lang.String r11 = r11.substring(r12)     // Catch: java.io.IOException -> L9c
            int r3 = java.lang.Integer.parseInt(r11)     // Catch: java.io.IOException -> L9c
            com.danikula.videocache.p149b.C4403c.m55926b(r14, r3)     // Catch: java.io.IOException -> L9c
            goto L33
        L95:
            r4.close()     // Catch: java.io.IOException -> L9c
            r5.close()     // Catch: java.io.IOException -> L9c
            goto La6
        L9c:
            r14 = move-exception
            goto La3
        L9e:
            r14 = move-exception
            r9 = r3
            r3 = -98912399(0xfffffffffa1ab771, float:-2.0083359E35)
        La3:
            r14.printStackTrace()
        La6:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            java.lang.String r0 = "ts_list"
            r14.put(r0, r1)
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto Lbb
            java.lang.String r0 = "key"
            r14.put(r0, r9)
        Lbb:
            if (r3 == r2) goto Lc6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.String r1 = "index"
            r14.put(r1, r0)
        Lc6:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.p153e.C4443a.m55771b(java.lang.String):java.util.Map");
    }

    /* renamed from: a */
    public static String m55780a(int i) {
        return String.format("%09d", Integer.valueOf(i));
    }

    /* renamed from: b */
    public static void m55769b(StringBuffer stringBuffer, String str, String str2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            if (readLine.toLowerCase().endsWith("ts")) {
                stringBuffer.append(str2 + "/" + readLine);
            } else {
                stringBuffer.append(readLine);
            }
            stringBuffer.append("\n");
        }
        bufferedReader.close();
        fileInputStream.close();
    }

    /* renamed from: a */
    public static void m55772a(byte[] bArr) throws IOException {
        File file = new File("/storage/emulated/0/Android/data/com.example.gsyvideoplayer/cache/video-cache/xxx.m3u8");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file.getAbsoluteFile());
        fileOutputStream.write(bArr, 0, bArr.length);
        fileOutputStream.flush();
    }

    /* renamed from: a */
    public static void m55774a(StringBuffer stringBuffer, String str, String str2, String str3, int i) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            if (readLine.toLowerCase().endsWith("ts")) {
                stringBuffer.append(m55777a(str2 + "/" + readLine, str3, i));
            } else {
                stringBuffer.append(readLine);
            }
            stringBuffer.append("\n");
        }
        bufferedReader.close();
        fileInputStream.close();
    }

    /* renamed from: a */
    private static String m55777a(String str, String str2, int i) {
        return String.format(Locale.US, "http://%s:%d/%s", str2, Integer.valueOf(i), C4479q.m55591b(str));
    }

    /* renamed from: c */
    public static String m55768c(String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        m55776a(stringBuffer, str);
        return stringBuffer.toString();
    }
}
