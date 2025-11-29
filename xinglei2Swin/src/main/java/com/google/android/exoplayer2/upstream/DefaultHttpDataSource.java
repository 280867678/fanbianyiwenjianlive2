package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Predicate;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;
import org.fourthline.cling.model.types.BytesRange;

public class DefaultHttpDataSource implements HttpDataSource {
    private static final Pattern CONTENT_RANGE_HEADER = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
    private static final long MAX_BYTES_TO_DRAIN = 2048;
    private static final int MAX_REDIRECTS = 20;
    private static final String TAG = "DefaultHttpDataSource";
    private static final AtomicReference<byte[]> skipBufferReference = new AtomicReference();
    private final boolean allowCrossProtocolRedirects;
    private long bytesRead;
    private long bytesSkipped;
    private long bytesToRead;
    private long bytesToSkip;
    private final int connectTimeoutMillis;
    private HttpURLConnection connection;
    private final Predicate<String> contentTypePredicate;
    private DataSpec dataSpec;
    private final HttpDataSource$RequestProperties defaultRequestProperties;
    private InputStream inputStream;
    private final TransferListener<? super DefaultHttpDataSource> listener;
    private boolean opened;
    private final int readTimeoutMillis;
    private final HttpDataSource$RequestProperties requestProperties;
    private final String userAgent;

    public DefaultHttpDataSource(String str, Predicate<String> predicate) {
        this(str, predicate, null);
    }

    public DefaultHttpDataSource(String str, Predicate<String> predicate, TransferListener<? super DefaultHttpDataSource> transferListener) {
        this(str, predicate, transferListener, 8000, 8000);
    }

    public DefaultHttpDataSource(String str, Predicate<String> predicate, TransferListener<? super DefaultHttpDataSource> transferListener, int i, int i2) {
        this(str, predicate, transferListener, i, i2, false, null);
    }

    public DefaultHttpDataSource(String str, Predicate<String> predicate, TransferListener<? super DefaultHttpDataSource> transferListener, int i, int i2, boolean z, HttpDataSource$RequestProperties httpDataSource$RequestProperties) {
        this.userAgent = Assertions.checkNotEmpty(str);
        this.contentTypePredicate = predicate;
        this.listener = transferListener;
        this.requestProperties = new HttpDataSource$RequestProperties();
        this.connectTimeoutMillis = i;
        this.readTimeoutMillis = i2;
        this.allowCrossProtocolRedirects = z;
        this.defaultRequestProperties = httpDataSource$RequestProperties;
    }

    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.connection;
        return httpURLConnection == null ? null : Uri.parse(httpURLConnection.getURL().toString());
    }

    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.connection;
        return httpURLConnection == null ? null : httpURLConnection.getHeaderFields();
    }

    public void setRequestProperty(String str, String str2) {
        Assertions.checkNotNull(str);
        Assertions.checkNotNull(str2);
        this.requestProperties.set(str, str2);
    }

    public void clearRequestProperty(String str) {
        Assertions.checkNotNull(str);
        this.requestProperties.remove(str);
    }

    public void clearAllRequestProperties() {
        this.requestProperties.clear();
    }

    public long open(DataSpec dataSpec) throws HttpDataSource$HttpDataSourceException {
        StringBuilder stringBuilder;
        String str = "Unable to connect to ";
        this.dataSpec = dataSpec;
        long j = 0;
        this.bytesRead = 0;
        this.bytesSkipped = 0;
        try {
            this.connection = makeConnection(dataSpec);
            try {
                str = this.connection.getResponseCode();
                if (str >= 200) {
                    if (str <= 299) {
                        long j2;
                        String contentType = this.connection.getContentType();
                        Predicate predicate = this.contentTypePredicate;
                        if (predicate != null) {
                            if (!predicate.evaluate(contentType)) {
                                closeConnectionQuietly();
                                throw new InvalidContentTypeException(contentType, dataSpec);
                            }
                        }
                        if (str == 200) {
                            j2 = dataSpec.position;
                            if (j2 != 0) {
                                j = j2;
                            }
                        }
                        this.bytesToSkip = j;
                        if (dataSpec.isFlagSet(1)) {
                            this.bytesToRead = dataSpec.length;
                        } else {
                            long j3 = dataSpec.length;
                            j2 = -1;
                            if (j3 != -1) {
                                this.bytesToRead = j3;
                            } else {
                                j3 = getContentLength(this.connection);
                                if (j3 != -1) {
                                    j2 = j3 - this.bytesToSkip;
                                }
                                this.bytesToRead = j2;
                            }
                        }
                        try {
                            this.inputStream = this.connection.getInputStream();
                            this.opened = true;
                            TransferListener transferListener = this.listener;
                            if (transferListener != null) {
                                transferListener.onTransferStart(this, dataSpec);
                            }
                            return this.bytesToRead;
                        } catch (IOException e) {
                            closeConnectionQuietly();
                            throw new HttpDataSource$HttpDataSourceException(e, dataSpec, 1);
                        }
                    }
                }
                Map headerFields = this.connection.getHeaderFields();
                closeConnectionQuietly();
                IOException invalidResponseCodeException = new InvalidResponseCodeException(str, headerFields, dataSpec);
                if (str == 416) {
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                }
                throw invalidResponseCodeException;
            } catch (IOException e2) {
                closeConnectionQuietly();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(dataSpec.uri.toString());
                throw new HttpDataSource$HttpDataSourceException(stringBuilder.toString(), e2, dataSpec, 1);
            }
        } catch (IOException e22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(dataSpec.uri.toString());
            throw new HttpDataSource$HttpDataSourceException(stringBuilder.toString(), e22, dataSpec, 1);
        }
    }

    public int read(byte[] bArr, int i, int i2) throws HttpDataSource$HttpDataSourceException {
        try {
            skipInternal();
            return readInternal(bArr, i, i2);
        } catch (byte[] bArr2) {
            throw new HttpDataSource$HttpDataSourceException(bArr2, this.dataSpec, 2);
        }
    }

    public void close() throws HttpDataSource$HttpDataSourceException {
        TransferListener transferListener;
        try {
            if (this.inputStream != null) {
                maybeTerminateInputStream(this.connection, bytesRemaining());
                this.inputStream.close();
            }
            this.inputStream = null;
            closeConnectionQuietly();
            if (this.opened) {
                this.opened = false;
                transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferEnd(this);
                }
            }
        } catch (IOException e) {
            throw new HttpDataSource$HttpDataSourceException(e, this.dataSpec, 3);
        } catch (Throwable th) {
            this.inputStream = null;
            closeConnectionQuietly();
            if (this.opened) {
                this.opened = false;
                transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferEnd(this);
                }
            }
        }
    }

    protected final HttpURLConnection getConnection() {
        return this.connection;
    }

    protected final long bytesSkipped() {
        return this.bytesSkipped;
    }

    protected final long bytesRead() {
        return this.bytesRead;
    }

    protected final long bytesRemaining() {
        long j = this.bytesToRead;
        return j == -1 ? j : j - this.bytesRead;
    }

    private HttpURLConnection makeConnection(DataSpec dataSpec) throws IOException {
        DataSpec dataSpec2 = dataSpec;
        URL url = new URL(dataSpec2.uri.toString());
        byte[] bArr = dataSpec2.postBody;
        long j = dataSpec2.position;
        long j2 = dataSpec2.length;
        boolean isFlagSet = dataSpec2.isFlagSet(1);
        if (!this.allowCrossProtocolRedirects) {
            return makeConnection(url, bArr, j, j2, isFlagSet, true);
        }
        HttpURLConnection makeConnection;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            int i3;
            if (i <= 20) {
                long j3 = j;
                i3 = i2;
                makeConnection = makeConnection(url, bArr, j, j2, isFlagSet, false);
                int responseCode = makeConnection.getResponseCode();
                if (!(responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303)) {
                    if (bArr == null) {
                        if (responseCode != 307) {
                            if (responseCode != 308) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        break;
                    }
                }
                bArr = null;
                String headerField = makeConnection.getHeaderField("Location");
                makeConnection.disconnect();
                url = handleRedirect(url, headerField);
                DefaultHttpDataSource defaultHttpDataSource = this;
                i = i3;
                j = j3;
            } else {
                i3 = i2;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Too many redirects: ");
                stringBuilder.append(i3);
                throw new NoRouteToHostException(stringBuilder.toString());
            }
        }
        return makeConnection;
    }

    private HttpURLConnection makeConnection(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.connectTimeoutMillis);
        httpURLConnection.setReadTimeout(this.readTimeoutMillis);
        HttpDataSource$RequestProperties httpDataSource$RequestProperties = this.defaultRequestProperties;
        if (httpDataSource$RequestProperties != null) {
            for (Entry entry : httpDataSource$RequestProperties.getSnapshot().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        for (Entry entry2 : this.requestProperties.getSnapshot().entrySet()) {
            httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(BytesRange.PREFIX);
            stringBuilder.append(j);
            stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
            String stringBuilder2 = stringBuilder.toString();
            if (j2 != -1) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append((j + j2) - 1);
                stringBuilder2 = stringBuilder3.toString();
            }
            httpURLConnection.setRequestProperty("Range", stringBuilder2);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.userAgent);
        if (!z) {
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null ? 1 : null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod(HttpMethods.POST);
            if (bArr.length == null) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                j = httpURLConnection.getOutputStream();
                j.write(bArr);
                j.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    private static URL handleRedirect(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            url = url2.getProtocol();
            if ("https".equals(url) == null) {
                if ("http".equals(url) == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsupported protocol redirect: ");
                    stringBuilder.append(url);
                    throw new ProtocolException(stringBuilder.toString());
                }
            }
            return url2;
        }
        throw new ProtocolException("Null location redirect");
    }

    private static long getContentLength(java.net.HttpURLConnection r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "Content-Length";
        r0 = r10.getHeaderField(r0);
        r1 = android.text.TextUtils.isEmpty(r0);
        r2 = "]";
        r3 = "DefaultHttpDataSource";
        if (r1 != 0) goto L_0x002c;
    L_0x0010:
        r4 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x0015 }
        goto L_0x002e;
    L_0x0015:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r4 = "Unexpected Content-Length [";
        r1.append(r4);
        r1.append(r0);
        r1.append(r2);
        r1 = r1.toString();
        android.util.Log.e(r3, r1);
    L_0x002c:
        r4 = -1;
    L_0x002e:
        r1 = "Content-Range";
        r10 = r10.getHeaderField(r1);
        r1 = android.text.TextUtils.isEmpty(r10);
        if (r1 != 0) goto L_0x00a4;
    L_0x003a:
        r1 = CONTENT_RANGE_HEADER;
        r1 = r1.matcher(r10);
        r6 = r1.find();
        if (r6 == 0) goto L_0x00a4;
    L_0x0046:
        r6 = 2;
        r6 = r1.group(r6);	 Catch:{ NumberFormatException -> 0x008d }
        r6 = java.lang.Long.parseLong(r6);	 Catch:{ NumberFormatException -> 0x008d }
        r8 = 1;	 Catch:{ NumberFormatException -> 0x008d }
        r1 = r1.group(r8);	 Catch:{ NumberFormatException -> 0x008d }
        r8 = java.lang.Long.parseLong(r1);	 Catch:{ NumberFormatException -> 0x008d }
        r6 = r6 - r8;	 Catch:{ NumberFormatException -> 0x008d }
        r8 = 1;	 Catch:{ NumberFormatException -> 0x008d }
        r6 = r6 + r8;	 Catch:{ NumberFormatException -> 0x008d }
        r8 = 0;	 Catch:{ NumberFormatException -> 0x008d }
        r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x008d }
        if (r1 >= 0) goto L_0x0064;	 Catch:{ NumberFormatException -> 0x008d }
    L_0x0062:
        r4 = r6;	 Catch:{ NumberFormatException -> 0x008d }
        goto L_0x00a4;	 Catch:{ NumberFormatException -> 0x008d }
    L_0x0064:
        r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));	 Catch:{ NumberFormatException -> 0x008d }
        if (r1 == 0) goto L_0x00a4;	 Catch:{ NumberFormatException -> 0x008d }
    L_0x0068:
        r1 = new java.lang.StringBuilder;	 Catch:{ NumberFormatException -> 0x008d }
        r1.<init>();	 Catch:{ NumberFormatException -> 0x008d }
        r8 = "Inconsistent headers [";	 Catch:{ NumberFormatException -> 0x008d }
        r1.append(r8);	 Catch:{ NumberFormatException -> 0x008d }
        r1.append(r0);	 Catch:{ NumberFormatException -> 0x008d }
        r0 = "] [";	 Catch:{ NumberFormatException -> 0x008d }
        r1.append(r0);	 Catch:{ NumberFormatException -> 0x008d }
        r1.append(r10);	 Catch:{ NumberFormatException -> 0x008d }
        r1.append(r2);	 Catch:{ NumberFormatException -> 0x008d }
        r0 = r1.toString();	 Catch:{ NumberFormatException -> 0x008d }
        android.util.Log.w(r3, r0);	 Catch:{ NumberFormatException -> 0x008d }
        r0 = java.lang.Math.max(r4, r6);	 Catch:{ NumberFormatException -> 0x008d }
        r4 = r0;
        goto L_0x00a4;
    L_0x008d:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Unexpected Content-Range [";
        r0.append(r1);
        r0.append(r10);
        r0.append(r2);
        r10 = r0.toString();
        android.util.Log.e(r3, r10);
    L_0x00a4:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.DefaultHttpDataSource.getContentLength(java.net.HttpURLConnection):long");
    }

    private void skipInternal() throws IOException {
        if (this.bytesSkipped != this.bytesToSkip) {
            Object obj = (byte[]) skipBufferReference.getAndSet(null);
            if (obj == null) {
                obj = new byte[4096];
            }
            while (true) {
                long j = this.bytesSkipped;
                long j2 = this.bytesToSkip;
                if (j != j2) {
                    int read = this.inputStream.read(obj, 0, (int) Math.min(j2 - j, (long) obj.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.bytesSkipped += (long) read;
                        TransferListener transferListener = this.listener;
                        if (transferListener != null) {
                            transferListener.onBytesTransferred(this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
                skipBufferReference.set(obj);
                return;
            }
        }
    }

    private int readInternal(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return null;
        }
        long j = this.bytesToRead;
        if (j != -1) {
            j -= this.bytesRead;
            if (j == 0) {
                return -1;
            }
            i2 = (int) Math.min((long) i2, j);
        }
        bArr = this.inputStream.read(bArr, i, i2);
        if (bArr != -1) {
            this.bytesRead += (long) bArr;
            i = this.listener;
            if (i != 0) {
                i.onBytesTransferred(this, bArr);
            }
            return bArr;
        } else if (this.bytesToRead == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    private static void maybeTerminateInputStream(java.net.HttpURLConnection r3, long r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 19;
        if (r0 == r1) goto L_0x000b;
    L_0x0006:
        r1 = 20;
        if (r0 == r1) goto L_0x000b;
    L_0x000a:
        return;
    L_0x000b:
        r3 = r3.getInputStream();	 Catch:{ Exception -> 0x0056 }
        r0 = -1;	 Catch:{ Exception -> 0x0056 }
        r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1));	 Catch:{ Exception -> 0x0056 }
        if (r2 != 0) goto L_0x001d;	 Catch:{ Exception -> 0x0056 }
    L_0x0015:
        r4 = r3.read();	 Catch:{ Exception -> 0x0056 }
        r5 = -1;	 Catch:{ Exception -> 0x0056 }
        if (r4 != r5) goto L_0x0024;	 Catch:{ Exception -> 0x0056 }
    L_0x001c:
        return;	 Catch:{ Exception -> 0x0056 }
    L_0x001d:
        r0 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;	 Catch:{ Exception -> 0x0056 }
        r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1));	 Catch:{ Exception -> 0x0056 }
        if (r2 > 0) goto L_0x0024;	 Catch:{ Exception -> 0x0056 }
    L_0x0023:
        return;	 Catch:{ Exception -> 0x0056 }
    L_0x0024:
        r4 = r3.getClass();	 Catch:{ Exception -> 0x0056 }
        r4 = r4.getName();	 Catch:{ Exception -> 0x0056 }
        r5 = "com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream";	 Catch:{ Exception -> 0x0056 }
        r5 = r5.equals(r4);	 Catch:{ Exception -> 0x0056 }
        if (r5 != 0) goto L_0x003c;	 Catch:{ Exception -> 0x0056 }
    L_0x0034:
        r5 = "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream";	 Catch:{ Exception -> 0x0056 }
        r4 = r5.equals(r4);	 Catch:{ Exception -> 0x0056 }
        if (r4 == 0) goto L_0x0056;	 Catch:{ Exception -> 0x0056 }
    L_0x003c:
        r4 = r3.getClass();	 Catch:{ Exception -> 0x0056 }
        r4 = r4.getSuperclass();	 Catch:{ Exception -> 0x0056 }
        r5 = "unexpectedEndOfInput";	 Catch:{ Exception -> 0x0056 }
        r0 = 0;	 Catch:{ Exception -> 0x0056 }
        r1 = new java.lang.Class[r0];	 Catch:{ Exception -> 0x0056 }
        r4 = r4.getDeclaredMethod(r5, r1);	 Catch:{ Exception -> 0x0056 }
        r5 = 1;	 Catch:{ Exception -> 0x0056 }
        r4.setAccessible(r5);	 Catch:{ Exception -> 0x0056 }
        r5 = new java.lang.Object[r0];	 Catch:{ Exception -> 0x0056 }
        r4.invoke(r3, r5);	 Catch:{ Exception -> 0x0056 }
    L_0x0056:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.DefaultHttpDataSource.maybeTerminateInputStream(java.net.HttpURLConnection, long):void");
    }

    private void closeConnectionQuietly() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable e) {
                Log.e(TAG, "Unexpected error while disconnecting", e);
            }
            this.connection = null;
        }
    }
}
