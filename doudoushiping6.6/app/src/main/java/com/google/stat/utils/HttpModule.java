package com.google.stat.utils;

import com.alipay.sdk.p086g.C2773a;
import java.util.Map;

/* loaded from: classes7.dex */
public class HttpModule {
    private static int MAX_RETRY_COUNT = 3;

    static /* synthetic */ int access$000() {
        return MAX_RETRY_COUNT;
    }

    static /* synthetic */ String access$100(Map map) {
        return getUrlParamsByMap(map);
    }

    public static void sendGet(final String str, final int i, final Map<String, String> map) {
        new Thread(new Runnable() { // from class: com.google.stat.utils.HttpModule.1
            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x006f
                	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r7 = this;
                    int r0 = r1
                    int r1 = com.google.stat.utils.HttpModule.access$000()
                    if (r0 <= r1) goto L9
                    return
                L9:
                    r0 = 0
                    r1 = 0
                    r2 = 1
                    java.net.URL r3 = new java.net.URL     // Catch: java.lang.Throwable -> L77
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
                    r4.<init>()     // Catch: java.lang.Throwable -> L77
                    java.lang.String r5 = r2     // Catch: java.lang.Throwable -> L77
                    r4.append(r5)     // Catch: java.lang.Throwable -> L77
                    java.lang.String r5 = "?"
                    r4.append(r5)     // Catch: java.lang.Throwable -> L77
                    java.util.Map r5 = r3     // Catch: java.lang.Throwable -> L77
                    if (r5 != 0) goto L27
                    java.util.Hashtable r5 = new java.util.Hashtable     // Catch: java.lang.Throwable -> L77
                    r5.<init>()     // Catch: java.lang.Throwable -> L77
                    goto L29
                L27:
                    java.util.Map r5 = r3     // Catch: java.lang.Throwable -> L77
                L29:
                    java.lang.String r5 = com.google.stat.utils.HttpModule.access$100(r5)     // Catch: java.lang.Throwable -> L77
                    r4.append(r5)     // Catch: java.lang.Throwable -> L77
                    java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L77
                    r3.<init>(r4)     // Catch: java.lang.Throwable -> L77
                    java.net.URLConnection r3 = r3.openConnection()     // Catch: java.lang.Throwable -> L77
                    java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Throwable -> L77
                    r4 = 3000(0xbb8, float:4.204E-42)
                    r3.setConnectTimeout(r4)     // Catch: java.lang.Throwable -> L77
                    r3.setReadTimeout(r4)     // Catch: java.lang.Throwable -> L77
                    r3.connect()     // Catch: java.lang.Throwable -> L77
                    java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L77
                    java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L77
                    java.io.InputStream r3 = r3.getInputStream()     // Catch: java.lang.Throwable -> L77
                    java.lang.String r6 = "utf-8"
                    r5.<init>(r3, r6)     // Catch: java.lang.Throwable -> L77
                    r4.<init>(r5)     // Catch: java.lang.Throwable -> L77
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
                    r0.<init>()     // Catch: java.lang.Throwable -> L72
                L5d:
                    java.lang.String r3 = r4.readLine()     // Catch: java.lang.Throwable -> L72
                    if (r3 == 0) goto L67
                    r0.append(r3)     // Catch: java.lang.Throwable -> L72
                    goto L5d
                L67:
                    java.io.Closeable[] r0 = new java.io.Closeable[r2]
                    r0[r1] = r4
                    com.google.stat.utils.CloseUtils.close(r0)
                    goto L8c
                L6f:
                    r3 = move-exception
                    r0 = r4
                    goto L8d
                L72:
                    r3 = move-exception
                    r0 = r4
                    goto L78
                L75:
                    r3 = move-exception
                    goto L8d
                L77:
                    r3 = move-exception
                L78:
                    r3.printStackTrace()     // Catch: java.lang.Throwable -> L75
                    java.lang.String r3 = r2     // Catch: java.lang.Throwable -> L75
                    int r4 = r1     // Catch: java.lang.Throwable -> L75
                    int r4 = r4 + r2
                    java.util.Map r5 = r3     // Catch: java.lang.Throwable -> L75
                    com.google.stat.utils.HttpModule.sendGet(r3, r4, r5)     // Catch: java.lang.Throwable -> L75
                    java.io.Closeable[] r2 = new java.io.Closeable[r2]
                    r2[r1] = r0
                    com.google.stat.utils.CloseUtils.close(r2)
                L8c:
                    return
                L8d:
                    java.io.Closeable[] r2 = new java.io.Closeable[r2]
                    r2[r1] = r0
                    com.google.stat.utils.CloseUtils.close(r2)
                    throw r3
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.stat.utils.HttpModule.RunnableC69981.run():void");
            }
        }).start();
    }

    public static void sendPost(final String str, final int i, final Map<String, String> map) {
        new Thread(new Runnable() { // from class: com.google.stat.utils.HttpModule.2
            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:17:0x0073
                	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r9 = this;
                    int r0 = r1
                    int r1 = com.google.stat.utils.HttpModule.access$000()
                    if (r0 <= r1) goto L9
                    return
                L9:
                    r0 = 0
                    r1 = 0
                    r2 = 2
                    r3 = 1
                    java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L7e
                    java.lang.String r5 = r2     // Catch: java.lang.Throwable -> L7e
                    r4.<init>(r5)     // Catch: java.lang.Throwable -> L7e
                    java.net.URLConnection r4 = r4.openConnection()     // Catch: java.lang.Throwable -> L7e
                    java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: java.lang.Throwable -> L7e
                    r5 = 3000(0xbb8, float:4.204E-42)
                    r4.setConnectTimeout(r5)     // Catch: java.lang.Throwable -> L7e
                    r4.setReadTimeout(r5)     // Catch: java.lang.Throwable -> L7e
                    r4.setDoInput(r3)     // Catch: java.lang.Throwable -> L7e
                    r4.setDoOutput(r3)     // Catch: java.lang.Throwable -> L7e
                    r4.connect()     // Catch: java.lang.Throwable -> L7e
                    java.io.PrintWriter r5 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L7e
                    java.io.OutputStream r6 = r4.getOutputStream()     // Catch: java.lang.Throwable -> L7e
                    r5.<init>(r6)     // Catch: java.lang.Throwable -> L7e
                    java.util.Map r6 = r3     // Catch: java.lang.Throwable -> L79
                    if (r6 != 0) goto L3e
                    java.util.Hashtable r6 = new java.util.Hashtable     // Catch: java.lang.Throwable -> L79
                    r6.<init>()     // Catch: java.lang.Throwable -> L79
                    goto L40
                L3e:
                    java.util.Map r6 = r3     // Catch: java.lang.Throwable -> L79
                L40:
                    java.lang.String r6 = com.google.stat.utils.HttpModule.access$100(r6)     // Catch: java.lang.Throwable -> L79
                    r5.print(r6)     // Catch: java.lang.Throwable -> L79
                    r5.flush()     // Catch: java.lang.Throwable -> L79
                    java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L79
                    java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L79
                    java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L79
                    java.lang.String r8 = "utf-8"
                    r7.<init>(r4, r8)     // Catch: java.lang.Throwable -> L79
                    r6.<init>(r7)     // Catch: java.lang.Throwable -> L79
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
                    r0.<init>()     // Catch: java.lang.Throwable -> L76
                L5f:
                    java.lang.String r4 = r6.readLine()     // Catch: java.lang.Throwable -> L76
                    if (r4 == 0) goto L69
                    r0.append(r4)     // Catch: java.lang.Throwable -> L76
                    goto L5f
                L69:
                    java.io.Closeable[] r0 = new java.io.Closeable[r2]
                    r0[r1] = r6
                    r0[r3] = r5
                    com.google.stat.utils.CloseUtils.close(r0)
                    goto L96
                L73:
                    r4 = move-exception
                    r0 = r6
                    goto L98
                L76:
                    r4 = move-exception
                    r0 = r6
                    goto L80
                L79:
                    r4 = move-exception
                    goto L80
                L7b:
                    r4 = move-exception
                    r5 = r0
                    goto L98
                L7e:
                    r4 = move-exception
                    r5 = r0
                L80:
                    r4.printStackTrace()     // Catch: java.lang.Throwable -> L97
                    java.lang.String r4 = r2     // Catch: java.lang.Throwable -> L97
                    int r6 = r1     // Catch: java.lang.Throwable -> L97
                    int r6 = r6 + r3
                    java.util.Map r7 = r3     // Catch: java.lang.Throwable -> L97
                    com.google.stat.utils.HttpModule.sendPost(r4, r6, r7)     // Catch: java.lang.Throwable -> L97
                    java.io.Closeable[] r2 = new java.io.Closeable[r2]
                    r2[r1] = r0
                    r2[r3] = r5
                    com.google.stat.utils.CloseUtils.close(r2)
                L96:
                    return
                L97:
                    r4 = move-exception
                L98:
                    java.io.Closeable[] r2 = new java.io.Closeable[r2]
                    r2[r1] = r0
                    r2[r3] = r5
                    com.google.stat.utils.CloseUtils.close(r2)
                    throw r4
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.stat.utils.HttpModule.RunnableC69992.run():void");
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getUrlParamsByMap(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            stringBuffer.append(entry.getKey() + "=" + entry.getValue());
            stringBuffer.append(C2773a.f5664b);
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.endsWith(C2773a.f5664b) ? stringBuffer2.substring(0, stringBuffer2.length() - 1) : stringBuffer2;
    }
}
