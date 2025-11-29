package com.danikula.videocache.net;

import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.Preconditions;
import com.danikula.videocache.ProxyCacheException;
import com.danikula.videocache.ProxyCacheUtils;
import com.danikula.videocache.Source;
import com.danikula.videocache.SourceInfo;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import okhttp3.Call;
import okhttp3.Response;
import timber.log.Timber;

public class OkHttpUrlSource implements Source {
    private InputStream inputStream;
    private boolean isGzip;
    private Call requestCall;
    private SourceInfo sourceInfo;
    public final SourceInfoStorage sourceInfoStorage;

    public OkHttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.newEmptySourceInfoStorage());
    }

    public OkHttpUrlSource(String str, SourceInfoStorage sourceInfoStorage2) {
        this.requestCall = null;
        Preconditions.checkNotNull(sourceInfoStorage2);
        this.sourceInfoStorage = sourceInfoStorage2;
        SourceInfo sourceInfo2 = sourceInfoStorage2.get(str);
        this.sourceInfo = sourceInfo2 == null ? new SourceInfo(str, -2147483648L, System.currentTimeMillis(), ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo2;
    }

    public OkHttpUrlSource(String str, SourceInfoStorage sourceInfoStorage2, HeaderInjector headerInjector) {
        this.requestCall = null;
        Preconditions.checkNotNull(sourceInfoStorage2);
        this.sourceInfoStorage = sourceInfoStorage2;
        Preconditions.checkNotNull(headerInjector);
        SourceInfo sourceInfo2 = sourceInfoStorage2.get(str);
        this.sourceInfo = sourceInfo2 == null ? new SourceInfo(str, -2147483648L, System.currentTimeMillis(), ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo2;
    }

    public OkHttpUrlSource(OkHttpUrlSource okHttpUrlSource) {
        this.requestCall = null;
        this.sourceInfo = okHttpUrlSource.sourceInfo;
        this.sourceInfoStorage = okHttpUrlSource.sourceInfoStorage;
    }

    @Override // com.danikula.videocache.Source
    public synchronized long length() throws ProxyCacheException {
        if (this.sourceInfo.length == -2147483648L) {
            fetchContentInfo();
        }
        return this.sourceInfo.length;
    }

    @Override // com.danikula.videocache.Source
    public void open(long j) throws ProxyCacheException {
        try {
            Timber.Tree tag = Timber.tag("TTT");
            tag.mo60913i("OkHttpUrlSource==>> open : offset = " + j + ", url = " + getUrl(), new Object[0]);
            Response openConnection = openConnection(j, -1);
            String header = openConnection.header("Content-Type");
            this.inputStream = new BufferedInputStream(openConnection.body().byteStream(), 102400);
            long readSourceAvailableBytes = readSourceAvailableBytes(openConnection, j, openConnection.code()) + j;
            Timber.Tree tag2 = Timber.tag("TTT");
            tag2.mo60913i("OkHttpUrlSource==>> open : contentLength = " + readSourceAvailableBytes, new Object[0]);
            this.sourceInfo = new SourceInfo(this.sourceInfo.url, readSourceAvailableBytes, System.currentTimeMillis(), header);
            this.sourceInfoStorage.put(this.sourceInfo.url, this.sourceInfo);
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error opening okHttpClient for " + this.sourceInfo.url + " with offset " + j, e);
        }
    }

    private long readSourceAvailableBytes(Response response, long j, int i) throws IOException {
        return getContentLength(response);
    }

    private long getContentLength(Response response) {
        String header = response.header("Content-Length");
        response.header("Content-Encoding");
        if (header == null) {
            this.isGzip = true;
        }
        if (header == null) {
            return -1;
        }
        return Long.parseLong(header);
    }

    @Override // com.danikula.videocache.Source
    public void close() throws ProxyCacheException {
        Call call = this.requestCall;
        if (call != null) {
            try {
                call.cancel();
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        InputStream inputStream2 = this.inputStream;
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
                throw new RuntimeException(e2.getMessage(), e2);
            }
        }
    }

    @Override // com.danikula.videocache.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream2 = this.inputStream;
        if (inputStream2 != null) {
            try {
                return inputStream2.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException("Reading source " + this.sourceInfo.url + " is interrupted", e);
            } catch (IOException e2) {
                throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url + ": okHttpClient is absent!");
        }
    }

    private void fetchContentInfo() throws ProxyCacheException {
        Throwable th;
        Response response;
        Call call;
        Call call2;
        IOException e;
        try {
            Timber.tag("TTT").mo60913i("OkHttpUrlSource==>> fetchContentInfo : url = " + getUrl(), new Object[0]);
            response = openConnectionForHeader(20000);
            if (response != null) {
                try {
                    if (response.isSuccessful()) {
                        long contentLength = getContentLength(response);
                        String header = response.header("Content-Type", "application/mp4");
                        InputStream byteStream = response.body().byteStream();
                        this.sourceInfo = new SourceInfo(this.sourceInfo.url, contentLength, System.currentTimeMillis(), header);
                        this.sourceInfoStorage.put(this.sourceInfo.url, this.sourceInfo);
                        ProxyCacheUtils.close(byteStream);
                        if (response == null || (call2 = this.requestCall) == null) {
                            return;
                        }
                        call2.cancel();
                        return;
                    }
                } catch (IOException e2) {
                    e = e2;
                    try {
                        e.printStackTrace();
                        ProxyCacheUtils.close(null);
                        if (response == null || (call2 = this.requestCall) == null) {
                            return;
                        }
                        call2.cancel();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        ProxyCacheUtils.close(null);
                        if (!(response == null || (call = this.requestCall) == null)) {
                            call.cancel();
                        }
                        throw th;
                    }
                }
            }
            throw new ProxyCacheException("Fail to fetchContentInfo: " + this.sourceInfo.url);
        } catch (IOException e3) {
            e = e3;
            response = null;
            e.printStackTrace();
            ProxyCacheUtils.close(null);
        } catch (Throwable th3) {
            th = th3;
            response = null;
            ProxyCacheUtils.close(null);
            call.cancel();
            throw th;
        }
    }

    private Response openConnectionForHeader(int i) throws IOException, ProxyCacheException {
        return OkHttpManager.getInstance().requestHeader(this.sourceInfo.url);
    }

    private Response openConnection(long j, int i) throws IOException, ProxyCacheException {
        this.requestCall = OkHttpManager.getInstance().initRequest(this.sourceInfo.url, j);
        return this.requestCall.execute();
    }

    public String getUrl() {
        return this.sourceInfo.url;
    }

    public String toString() {
        return "OkHttpUrlSource{sourceInfo='" + this.sourceInfo + "}";
    }

    public boolean isGzip() {
        return this.isGzip;
    }
}
