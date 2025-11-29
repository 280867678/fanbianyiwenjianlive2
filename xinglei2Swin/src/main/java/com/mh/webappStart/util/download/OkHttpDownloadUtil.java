package com.mh.webappStart.util.download;

import com.mh.webappStart.util.NetWorkUtil;
import com.mh.webappStart.util.bean.NetworkType;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import okhttp3.Request$Builder;
import okhttp3.Response;

public class OkHttpDownloadUtil {
    private static final OkHttpDownloadUtil ourInstance = new OkHttpDownloadUtil();
    private Map<String, DownloadItem> downloadItemContainer = new HashMap();
    private long maxDownloadFileSize = 52428800;
    private final OkHttpClient okHttpClient = new Builder().connectTimeout(60, TimeUnit.SECONDS).readTimeout(600, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).build();
    private int progressUpdateStep = 20;

    class DownloadItem {
        Call call;
        String downloadId;
        DownloadListener downloadListener;
        String fileName;
        boolean isAbort = false;
        String parentPath;

        public DownloadItem(String str, String str2, String str3, Call call, DownloadListener downloadListener) {
            this.downloadId = str;
            this.parentPath = str2;
            this.fileName = str3;
            this.call = call;
            this.downloadListener = downloadListener;
            this.isAbort = false;
        }

        void run() {
            this.call.enqueue(new OkHttpDownloadUtil$DownloadItem$1(this));
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void writeFile(okhttp3.Response r18) throws java.io.IOException {
            /*
            r17 = this;
            r7 = r17;
            r0 = r18.body();
            r8 = r0.contentLength();
            r0 = "Content-Type";
            r1 = r18;
            r1.header(r0);
            r0 = com.mh.webappStart.util.download.OkHttpDownloadUtil.this;
            r2 = r0.maxDownloadFileSize;
            r10 = 0;
            r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1));
            if (r0 <= 0) goto L_0x004b;
        L_0x001d:
            r0 = com.mh.webappStart.util.download.OkHttpDownloadUtil.this;
            r2 = r0.maxDownloadFileSize;
            r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1));
            if (r0 >= 0) goto L_0x004b;
        L_0x0027:
            r0 = r7.downloadListener;
            if (r0 == 0) goto L_0x004a;
        L_0x002b:
            r1 = new java.lang.Exception;
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r3 = "文件过大，超过最大上限";
            r2.append(r3);
            r3 = com.mh.webappStart.util.download.OkHttpDownloadUtil.this;
            r3 = r3.maxDownloadFileSize;
            r2.append(r3);
            r2 = r2.toString();
            r1.<init>(r2);
            r0.onFailure(r1);
        L_0x004a:
            return;
        L_0x004b:
            r2 = 0;
            r0 = r18.body();
            r12 = r0.byteStream();
            r0 = new java.io.File;
            r1 = r7.parentPath;
            r3 = r7.fileName;
            r0.<init>(r1, r3);
            r13 = new java.io.FileOutputStream;	 Catch:{ all -> 0x00cf }
            r13.<init>(r0);	 Catch:{ all -> 0x00cf }
            r1 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
            r14 = new byte[r1];	 Catch:{ all -> 0x00cc }
            r1 = r10;
        L_0x0067:
            r3 = r12.read(r14);	 Catch:{ all -> 0x00cc }
            r4 = -1;
            if (r3 == r4) goto L_0x00a8;
        L_0x006e:
            r4 = r7.isAbort;	 Catch:{ all -> 0x00cc }
            if (r4 == 0) goto L_0x007d;
        L_0x0072:
            r1 = "OkHttpDownloadUtil";
            r2 = "abort";
            com.gen.mh.webapps.utils.Logger.i(r1, r2);	 Catch:{ all -> 0x00cc }
            r0.delete();	 Catch:{ all -> 0x00cc }
            goto L_0x00a8;
        L_0x007d:
            r4 = 0;
            r13.write(r14, r4, r3);	 Catch:{ all -> 0x00cc }
            r3 = (long) r3;	 Catch:{ all -> 0x00cc }
            r15 = r1 + r3;
            r1 = com.mh.webappStart.util.download.OkHttpDownloadUtil.this;	 Catch:{ all -> 0x00cc }
            r1 = r1.progressUpdateStep;	 Catch:{ all -> 0x00cc }
            r1 = (long) r1;	 Catch:{ all -> 0x00cc }
            r1 = r15 % r1;
            r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1));
            if (r3 != 0) goto L_0x00a4;
        L_0x0091:
            r5 = com.mh.webappStart.util.MainHandler.getInstance();	 Catch:{ all -> 0x00cc }
            r6 = new com.mh.webappStart.util.download.OkHttpDownloadUtil$DownloadItem$2;	 Catch:{ all -> 0x00cc }
            r1 = r6;
            r2 = r17;
            r3 = r15;
            r10 = r5;
            r11 = r6;
            r5 = r8;
            r1.<init>(r3, r5);	 Catch:{ all -> 0x00cc }
            r10.post(r11);	 Catch:{ all -> 0x00cc }
        L_0x00a4:
            r1 = r15;
            r10 = 0;
            goto L_0x0067;
        L_0x00a8:
            r1 = r7.downloadListener;	 Catch:{ all -> 0x00cc }
            if (r1 == 0) goto L_0x00b1;
        L_0x00ac:
            r1 = r7.downloadListener;	 Catch:{ all -> 0x00cc }
            r1.onSuccess(r0);	 Catch:{ all -> 0x00cc }
        L_0x00b1:
            r0 = com.mh.webappStart.util.download.OkHttpDownloadUtil.this;	 Catch:{ all -> 0x00cc }
            r0 = r0.downloadItemContainer;	 Catch:{ all -> 0x00cc }
            r1 = r7.downloadId;	 Catch:{ all -> 0x00cc }
            r0.remove(r1);	 Catch:{ all -> 0x00cc }
            if (r12 == 0) goto L_0x00c4;
        L_0x00be:
            r12.close();	 Catch:{ IOException -> 0x00c2 }
            goto L_0x00c4;
        L_0x00c2:
            r0 = move-exception;
            goto L_0x00c8;
        L_0x00c4:
            r13.close();	 Catch:{ IOException -> 0x00c2 }
            goto L_0x00cb;
        L_0x00c8:
            r0.printStackTrace();
        L_0x00cb:
            return;
        L_0x00cc:
            r0 = move-exception;
            r1 = r0;
            goto L_0x00d2;
        L_0x00cf:
            r0 = move-exception;
            r1 = r0;
            r13 = r2;
        L_0x00d2:
            if (r12 == 0) goto L_0x00da;
        L_0x00d4:
            r12.close();	 Catch:{ IOException -> 0x00d8 }
            goto L_0x00da;
        L_0x00d8:
            r0 = move-exception;
            goto L_0x00e0;
        L_0x00da:
            if (r13 == 0) goto L_0x00e3;
        L_0x00dc:
            r13.close();	 Catch:{ IOException -> 0x00d8 }
            goto L_0x00e3;
        L_0x00e0:
            r0.printStackTrace();
        L_0x00e3:
            goto L_0x00e5;
        L_0x00e4:
            throw r1;
        L_0x00e5:
            goto L_0x00e4;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mh.webappStart.util.download.OkHttpDownloadUtil.DownloadItem.writeFile(okhttp3.Response):void");
        }

        public void abort() {
            this.isAbort = true;
            this.call.cancel();
        }
    }

    public interface DownloadListener {
        void onFailure(Exception exception);

        void onProgress(long j, long j2);

        void onResponse(Response response);

        void onSuccess(File file);
    }

    public static OkHttpDownloadUtil getInstance() {
        return ourInstance;
    }

    private OkHttpDownloadUtil() {
    }

    public void downloadFile(String str, String str2, Map<String, String> map, String str3, String str4, DownloadListener downloadListener) {
        if (NetworkType.NETWORK_NO == NetWorkUtil.getCurrentNetworkType()) {
            if (downloadListener != null) {
                downloadListener.onFailure(new Exception("无网络"));
            }
            return;
        }
        Request$Builder request$Builder = new Request$Builder();
        if (map != null) {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                request$Builder.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String str5 = str;
        String str6 = str3;
        String str7 = str4;
        String downloadItem = new DownloadItem(str5, str6, str7, this.okHttpClient.newCall(request$Builder.url(str2).build()), downloadListener);
        this.downloadItemContainer.put(str, downloadItem);
        downloadItem.run();
    }

    public void abort(String str) {
        DownloadItem downloadItem = (DownloadItem) this.downloadItemContainer.get(str);
        if (downloadItem != null) {
            downloadItem.abort();
        }
    }
}
