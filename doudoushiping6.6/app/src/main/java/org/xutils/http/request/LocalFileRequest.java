package org.xutils.http.request;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import org.xutils.common.util.IOUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.loader.FileLoader;

/* loaded from: classes.dex */
public class LocalFileRequest extends UriRequest {

    /* renamed from: a */
    private InputStream f67002a;

    @Override // org.xutils.http.request.UriRequest
    public void clearCacheHeader() {
    }

    @Override // org.xutils.http.request.UriRequest
    public String getCacheKey() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getETag() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getExpiration() {
        return -1L;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getHeaderFieldDate(String str, long j) {
        return j;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getResponseHeader(String str) {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public Map<String, List<String>> getResponseHeaders() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getResponseMessage() throws IOException {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public boolean isLoading() {
        return true;
    }

    @Override // org.xutils.http.request.UriRequest
    public Object loadResultFromCache() throws Throwable {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public void save2Cache() {
    }

    @Override // org.xutils.http.request.UriRequest
    public void sendRequest() throws Throwable {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocalFileRequest(RequestParams requestParams, Type type) throws Throwable {
        super(requestParams, type);
    }

    @Override // org.xutils.http.request.UriRequest
    public Object loadResult() throws Throwable {
        if (this.loader instanceof FileLoader) {
            return m898a();
        }
        return this.loader.load(this);
    }

    /* renamed from: a */
    private File m898a() {
        String str;
        if (this.queryUrl.startsWith("file:")) {
            str = this.queryUrl.substring(5);
        } else {
            str = this.queryUrl;
        }
        return new File(str);
    }

    @Override // org.xutils.http.request.UriRequest
    public InputStream getInputStream() throws IOException {
        if (this.f67002a == null) {
            this.f67002a = new FileInputStream(m898a());
        }
        return this.f67002a;
    }

    @Override // org.xutils.http.request.UriRequest, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOUtil.closeQuietly(this.f67002a);
        this.f67002a = null;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getContentLength() {
        return m898a().length();
    }

    @Override // org.xutils.http.request.UriRequest
    public int getResponseCode() throws IOException {
        return m898a().exists() ? 200 : 404;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getLastModified() {
        return m898a().lastModified();
    }
}
