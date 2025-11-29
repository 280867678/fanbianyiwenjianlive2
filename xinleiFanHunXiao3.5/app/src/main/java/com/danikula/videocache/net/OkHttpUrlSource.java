package com.danikula.videocache.net;

import android.text.TextUtils;
import com.alipay.sdk.util.C1047i;
import com.danikula.videocache.file.FileNameUtil;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.log.LogUtil;
import com.danikula.videocache.proxy.MatchDomain;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.danikula.videocache.server.CacheListener;
import com.danikula.videocache.server.InterruptedProxyCacheException;
import com.danikula.videocache.server.Preconditions;
import com.danikula.videocache.server.ProxyCacheException;
import com.danikula.videocache.server.ProxyCacheUtils;
import com.danikula.videocache.server.Source;
import com.danikula.videocache.server.SourceInfo;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.seven.movie.commonres.utils.CommonUtils;
import com.video.ipfs.IPFSManager;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import okhttp3.Call;
import okhttp3.Response;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class OkHttpUrlSource implements Source {
    private static final String TAG = "OkHttpUrlSource";
    private HeaderInjector headerInjector;
    private InputStream inputStream;
    private boolean isGzip;
    private CacheListener listener;
    private Call requestCall;
    private SourceInfo sourceInfo;
    public final SourceInfoStorage sourceInfoStorage;

    public OkHttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.newEmptySourceInfoStorage());
    }

    public OkHttpUrlSource(String str, SourceInfoStorage sourceInfoStorage) {
        this.requestCall = null;
        this.sourceInfoStorage = (SourceInfoStorage) Preconditions.checkNotNull(sourceInfoStorage);
        SourceInfo sourceInfo = sourceInfoStorage.get(str);
        this.sourceInfo = sourceInfo == null ? new SourceInfo(str, -2147483648L, System.currentTimeMillis(), ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo;
    }

    public OkHttpUrlSource(String str, SourceInfoStorage sourceInfoStorage, HeaderInjector headerInjector) {
        this.requestCall = null;
        this.sourceInfoStorage = (SourceInfoStorage) Preconditions.checkNotNull(sourceInfoStorage);
        this.headerInjector = (HeaderInjector) Preconditions.checkNotNull(headerInjector);
        SourceInfo sourceInfo = sourceInfoStorage.get(str);
        this.sourceInfo = sourceInfo == null ? new SourceInfo(str, -2147483648L, System.currentTimeMillis(), ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo;
    }

    public OkHttpUrlSource(OkHttpUrlSource okHttpUrlSource) {
        this.requestCall = null;
        this.sourceInfo = okHttpUrlSource.sourceInfo;
        this.sourceInfoStorage = okHttpUrlSource.sourceInfoStorage;
    }

    public void registerCacheListener(CacheListener cacheListener) {
        this.listener = cacheListener;
    }

    @Override // com.danikula.videocache.server.Source
    public synchronized long length() throws ProxyCacheException {
        if (this.sourceInfo.length == -2147483648L) {
            fetchContent();
        }
        return this.sourceInfo.length;
    }

    @Override // com.danikula.videocache.server.Source
    public void open(long j) throws ProxyCacheException {
        try {
            Timber.tag("TTT").mo18i("offset:" + j + " url:" + getUrl(), new Object[0]);
            Response openConnection = openConnection(this.sourceInfo.url, j, -1);
            if (openConnection != null) {
                int code = openConnection.code();
                if (code == 200 || code == 206) {
                    String header = openConnection.header("Content-Type");
                    this.inputStream = new BufferedInputStream(openConnection.body().byteStream(), CacheDataSink.DEFAULT_BUFFER_SIZE);
                    this.sourceInfo = new SourceInfo(this.sourceInfo.url, readSourceAvailableBytes(openConnection, j, openConnection.code()), System.currentTimeMillis(), header);
                    this.sourceInfoStorage.put(this.sourceInfo.url, this.sourceInfo);
                    return;
                }
                String message = openConnection.message();
                String str = "http code :" + code + CommonUtils.COMMA_STR + message;
                if (this.listener != null) {
                    this.listener.onFileLoadIsWrong(code, message);
                }
                if (code != 403) {
                    throw new ProxyCacheException("Error opening okHttpClient for " + this.sourceInfo.url + " with offset " + j, new IOException(str));
                }
                return;
            }
            throw new ProxyCacheException("Error opening okHttpClient for " + this.sourceInfo.url + " with offset " + j, new ProxyCacheException("response is null !"));
        } catch (IOException e) {
            e.printStackTrace();
            CacheListener cacheListener = this.listener;
            if (cacheListener != null) {
                cacheListener.onFileLoadIsWrong(101, CacheListener.ERROR_MSG_CONNECT_FAIL);
            }
            throw new ProxyCacheException("Error opening okHttpClient for " + this.sourceInfo.url + " with offset " + j, e);
        } catch (Exception e2) {
            e2.printStackTrace();
            CacheListener cacheListener2 = this.listener;
            if (cacheListener2 != null) {
                cacheListener2.onFileLoadIsWrong(101, CacheListener.ERROR_MSG_CONNECT_FAIL);
            }
            throw new ProxyCacheException("Error opening okHttpClient for " + this.sourceInfo.url + " with offset " + j, e2);
        }
    }

    private long readSourceAvailableBytes(Response response, long j, int i) throws IOException {
        long contentLength = getContentLength(response);
        return i == 200 ? contentLength : i == 206 ? contentLength + j : this.sourceInfo.length;
    }

    private long getContentLength(Response response) {
        try {
            String header = response.header("Content-Length");
            response.header("Content-Encoding");
            if (header == null) {
                this.isGzip = true;
            }
            if (header == null) {
                return -1L;
            }
            return Long.parseLong(header);
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // com.danikula.videocache.server.Source
    public void close() throws ProxyCacheException {
        Call call = this.requestCall;
        if (call != null) {
            try {
                call.cancel();
            } catch (Exception e) {
                e.printStackTrace();
                throw new ProxyCacheException(e.getMessage(), e);
            }
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
                throw new ProxyCacheException(e2.getMessage(), e2);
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
                String message = e.getMessage();
                CacheListener cacheListener = this.listener;
                if (cacheListener != null) {
                    cacheListener.onFileLoadIsWrong(102, message);
                }
                if (!TextUtils.isEmpty(message)) {
                    LogUtil.m1668i("Video", "Error reading data, " + e.getMessage() + CommonUtils.COMMA_STR + this.sourceInfo.url);
                }
                throw new InterruptedProxyCacheException("Reading source " + this.sourceInfo.url + " is interrupted", e);
            } catch (IOException e2) {
                String message2 = e2.getMessage();
                CacheListener cacheListener2 = this.listener;
                if (cacheListener2 != null) {
                    cacheListener2.onFileLoadIsWrong(102, message2);
                }
                if (!TextUtils.isEmpty(message2)) {
                    LogUtil.m1668i("Video", "Error reading data, " + e2.getMessage() + CommonUtils.COMMA_STR + this.sourceInfo.url);
                }
                throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url + ": okHttpClient is absent!");
        }
    }

    private void fetchContent() {
        this.sourceInfo = new SourceInfo(this.sourceInfo.url, -1L, System.currentTimeMillis(), "application/mp2t");
        SourceInfoStorage sourceInfoStorage = this.sourceInfoStorage;
        SourceInfo sourceInfo = this.sourceInfo;
        sourceInfoStorage.put(sourceInfo.url, sourceInfo);
    }

    private Response openConnection(String str, long j, int i) throws IOException, ProxyCacheException {
        String sourceUrl = getSourceUrl(str);
        Timber.Tree tag = Timber.tag("AAA");
        tag.mo18i("getSourceUrl:" + sourceUrl, new Object[0]);
        String fetchSourceUrl = MatchDomain.getInstance().fetchSourceUrl(sourceUrl);
        Timber.Tree tag2 = Timber.tag("AAA");
        tag2.mo18i("request fetchSourceUrl url:" + fetchSourceUrl, new Object[0]);
        return requestResource(fetchSourceUrl, j, i);
    }

    private Response requestResource(String str, long j, int i) {
        try {
            if (!str.endsWith("ping")) {
                str = ProxyCacheDefaultManager.getInstance().getProxyCacheStrategy().getVideoUrl(str);
                Timber.Tree tag = Timber.tag("AAA");
                tag.mo18i("request url author:" + str, new Object[0]);
            }
            this.requestCall = OkHttpManager.getInstance().initRequest(str, j);
            Response execute = this.requestCall.execute();
            if (execute.isSuccessful()) {
                return execute;
            }
            String changeSourceUrl = MatchDomain.getInstance().changeSourceUrl(str);
            Timber.Tree tag2 = Timber.tag("AAA");
            tag2.mo18i("change url new url:" + changeSourceUrl + ", old url:" + str + ", error code:" + execute.code() + ",error msg:" + execute.message(), new Object[0]);
            return TextUtils.isEmpty(changeSourceUrl) ? execute : requestResource(changeSourceUrl, j, i);
        } catch (Exception e) {
            e.printStackTrace();
            String changeSourceUrl2 = MatchDomain.getInstance().changeSourceUrl(str);
            Timber.Tree tag3 = Timber.tag("AAA");
            tag3.mo18i("change url new url:" + changeSourceUrl2 + ", old url:" + str + ", error code:1000,error msg:" + e.getMessage(), new Object[0]);
            if (TextUtils.isEmpty(changeSourceUrl2)) {
                return null;
            }
            return requestResource(changeSourceUrl2, j, i);
        }
    }

    private String getSourceUrl(String str) {
        Timber.Tree tag = Timber.tag("AAA");
        tag.mo18i("source Url:" + str, new Object[0]);
        if (IPFSManager.getInstance().isCDN()) {
            return str;
        }
        if (FileNameUtil.isM3U8(str)) {
            return IPFSManager.getInstance().getM3u8Url(str);
        }
        return (str.endsWith(".ts") || str.endsWith(".TS")) ? IPFSManager.getInstance().getTsUrl(str) : str;
    }

    public synchronized String getMime() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.sourceInfo.mime)) {
            fetchContent();
        }
        return this.sourceInfo.mime;
    }

    public String getUrl() {
        return this.sourceInfo.url;
    }

    public String toString() {
        return "OkHttpUrlSource{sourceInfo='" + this.sourceInfo + C1047i.f651d;
    }

    public boolean isGzip() {
        return this.isGzip;
    }

    public void setGzip(boolean z) {
        this.isGzip = z;
    }
}
