package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.InputStream;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;

/* renamed from: org.xutils.http.loader.g */
/* loaded from: classes.dex */
class C21605g extends Loader<String> {

    /* renamed from: a */
    private String f66992a = "UTF-8";

    /* renamed from: b */
    private String f66993b = null;

    @Override // org.xutils.http.loader.Loader
    public Loader<String> newInstance() {
        return new C21605g();
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams requestParams) {
        if (requestParams != null) {
            String charset = requestParams.getCharset();
            if (!TextUtils.isEmpty(charset)) {
                this.f66992a = charset;
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public String load(InputStream inputStream) throws Throwable {
        this.f66993b = IOUtil.readStr(inputStream, this.f66992a);
        return this.f66993b;
    }

    @Override // org.xutils.http.loader.Loader
    public String load(UriRequest uriRequest) throws Throwable {
        uriRequest.sendRequest();
        return load(uriRequest.getInputStream());
    }

    @Override // org.xutils.http.loader.Loader
    public String loadFromCache(DiskCacheEntity diskCacheEntity) throws Throwable {
        if (diskCacheEntity != null) {
            return diskCacheEntity.getTextContent();
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
        saveStringCache(uriRequest, this.f66993b);
    }
}
