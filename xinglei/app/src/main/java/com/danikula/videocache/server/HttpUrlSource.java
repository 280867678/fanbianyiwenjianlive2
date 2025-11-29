package com.danikula.videocache.server;

import android.text.TextUtils;
import com.alipay.sdk.util.i;
import com.danikula.videocache.headers.EmptyHeadersInjector;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.apache.commons.cli.HelpFormatter;
import org.fourthline.cling.model.types.BytesRange;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import timber.log.Timber;

/* loaded from: classes6.dex */
public class HttpUrlSource implements Source {
    private static final Logger LOG = LoggerFactory.getLogger("HttpUrlSource");
    private static final int MAX_REDIRECTS = 5;
    private HttpURLConnection connection;
    private final HeaderInjector headerInjector;
    private InputStream inputStream;
    private SourceInfo sourceInfo;
    private final SourceInfoStorage sourceInfoStorage;

    public HttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.newEmptySourceInfoStorage());
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage) {
        this(str, sourceInfoStorage, new EmptyHeadersInjector());
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage, HeaderInjector headerInjector) {
        this.sourceInfoStorage = (SourceInfoStorage) Preconditions.checkNotNull(sourceInfoStorage);
        this.headerInjector = (HeaderInjector) Preconditions.checkNotNull(headerInjector);
        SourceInfo sourceInfo = sourceInfoStorage.get(str);
        this.sourceInfo = sourceInfo == null ? new SourceInfo(str, -2147483648L, System.currentTimeMillis(), ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo;
    }

    public HttpUrlSource(HttpUrlSource httpUrlSource) {
        this.sourceInfo = httpUrlSource.sourceInfo;
        this.sourceInfoStorage = httpUrlSource.sourceInfoStorage;
        this.headerInjector = httpUrlSource.headerInjector;
    }

    @Override // com.danikula.videocache.server.Source
    public synchronized long length() throws ProxyCacheException {
        if (this.sourceInfo.length == -2147483648L) {
            fetchContentInfo();
        }
        return this.sourceInfo.length;
    }

    @Override // com.danikula.videocache.server.Source
    public void open(long j) throws ProxyCacheException {
        try {
            this.connection = openConnection(j, -1);
            String contentType = this.connection.getContentType();
            this.inputStream = new BufferedInputStream(this.connection.getInputStream(), 8192);
            this.sourceInfo = new SourceInfo(this.sourceInfo.url, readSourceAvailableBytes(this.connection, j, this.connection.getResponseCode()), System.currentTimeMillis(), contentType);
            this.sourceInfoStorage.put(this.sourceInfo.url, this.sourceInfo);
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error opening connection for " + this.sourceInfo.url + " with offset " + j, e);
        }
    }

    private long readSourceAvailableBytes(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long contentLength = getContentLength(httpURLConnection);
        return i == 200 ? contentLength : i == 206 ? contentLength + j : this.sourceInfo.length;
    }

    private long getContentLength(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.danikula.videocache.server.Source
    public void close() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                LOG.error("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", (Throwable) e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // com.danikula.videocache.server.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                e.printStackTrace();
                throw new InterruptedProxyCacheException("Reading source " + this.sourceInfo.url + " is interrupted", e);
            } catch (IOException e2) {
                e2.printStackTrace();
                throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url + ": connection is absent!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fetchContentInfo() throws com.danikula.videocache.server.ProxyCacheException {
        /*
            r11 = this;
            org.slf4j.Logger r0 = com.danikula.videocache.server.HttpUrlSource.LOG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Read content info from "
            r1.append(r2)
            com.danikula.videocache.server.SourceInfo r2 = r11.sourceInfo
            java.lang.String r2 = r2.url
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r11.openConnection(r0, r2)     // Catch: all -> 0x006c, IOException -> 0x006f
            long r6 = r11.getContentLength(r0)     // Catch: all -> 0x0068, IOException -> 0x006a
            java.lang.String r10 = r0.getContentType()     // Catch: all -> 0x0068, IOException -> 0x006a
            java.io.InputStream r3 = r0.getInputStream()     // Catch: all -> 0x0068, IOException -> 0x006a
            long r8 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.server.SourceInfo r1 = new com.danikula.videocache.server.SourceInfo     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.server.SourceInfo r2 = r11.sourceInfo     // Catch: all -> 0x0068, IOException -> 0x006a
            java.lang.String r5 = r2.url     // Catch: all -> 0x0068, IOException -> 0x006a
            r4 = r1
            r4.<init>(r5, r6, r8, r10)     // Catch: all -> 0x0068, IOException -> 0x006a
            r11.sourceInfo = r1     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.sourcestorage.SourceInfoStorage r1 = r11.sourceInfoStorage     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.server.SourceInfo r2 = r11.sourceInfo     // Catch: all -> 0x0068, IOException -> 0x006a
            java.lang.String r2 = r2.url     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.server.SourceInfo r4 = r11.sourceInfo     // Catch: all -> 0x0068, IOException -> 0x006a
            r1.put(r2, r4)     // Catch: all -> 0x0068, IOException -> 0x006a
            org.slf4j.Logger r1 = com.danikula.videocache.server.HttpUrlSource.LOG     // Catch: all -> 0x0068, IOException -> 0x006a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0068, IOException -> 0x006a
            r2.<init>()     // Catch: all -> 0x0068, IOException -> 0x006a
            java.lang.String r4 = "Source info fetched: "
            r2.append(r4)     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.server.SourceInfo r4 = r11.sourceInfo     // Catch: all -> 0x0068, IOException -> 0x006a
            r2.append(r4)     // Catch: all -> 0x0068, IOException -> 0x006a
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0068, IOException -> 0x006a
            r1.debug(r2)     // Catch: all -> 0x0068, IOException -> 0x006a
            com.danikula.videocache.server.ProxyCacheUtils.close(r3)
            if (r0 == 0) goto L_0x0096
            goto L_0x0093
        L_0x0068:
            r1 = move-exception
            goto L_0x0097
        L_0x006a:
            r1 = move-exception
            goto L_0x0071
        L_0x006c:
            r1 = move-exception
            r0 = r3
            goto L_0x0097
        L_0x006f:
            r1 = move-exception
            r0 = r3
        L_0x0071:
            r1.printStackTrace()     // Catch: all -> 0x0068
            org.slf4j.Logger r2 = com.danikula.videocache.server.HttpUrlSource.LOG     // Catch: all -> 0x0068
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0068
            r4.<init>()     // Catch: all -> 0x0068
            java.lang.String r5 = "Error fetching info from "
            r4.append(r5)     // Catch: all -> 0x0068
            com.danikula.videocache.server.SourceInfo r5 = r11.sourceInfo     // Catch: all -> 0x0068
            java.lang.String r5 = r5.url     // Catch: all -> 0x0068
            r4.append(r5)     // Catch: all -> 0x0068
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0068
            r2.error(r4, r1)     // Catch: all -> 0x0068
            com.danikula.videocache.server.ProxyCacheUtils.close(r3)
            if (r0 == 0) goto L_0x0096
        L_0x0093:
            r0.disconnect()
        L_0x0096:
            return
        L_0x0097:
            com.danikula.videocache.server.ProxyCacheUtils.close(r3)
            if (r0 == 0) goto L_0x009f
            r0.disconnect()
        L_0x009f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.server.HttpUrlSource.fetchContentInfo():void");
    }

    private HttpURLConnection openConnection(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str;
        String str2 = this.sourceInfo.url;
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            injectCustomHeaders(httpURLConnection, str2);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", BytesRange.PREFIX + j + HelpFormatter.DEFAULT_OPT_PREFIX);
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            Timber.Tree tag = Timber.tag("TTT");
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            sb.append(" code:");
            sb.append(responseCode);
            objArr[0] = sb.toString();
            tag.i("TTT", objArr);
            if (z) {
                str2 = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    private void injectCustomHeaders(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.headerInjector.addHeaders(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public synchronized String getMime() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.sourceInfo.mime)) {
            fetchContentInfo();
        }
        return this.sourceInfo.mime;
    }

    public String getUrl() {
        return this.sourceInfo.url;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.sourceInfo + i.d;
    }
}
