package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.InputStream;
import org.json.JSONArray;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;

/* renamed from: org.xutils.http.loader.d */
/* loaded from: classes.dex */
class C21602d extends Loader<JSONArray> {

    /* renamed from: a */
    private String f66983a = "UTF-8";

    /* renamed from: b */
    private String f66984b = null;

    @Override // org.xutils.http.loader.Loader
    public Loader<JSONArray> newInstance() {
        return new C21602d();
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams requestParams) {
        if (requestParams != null) {
            String charset = requestParams.getCharset();
            if (!TextUtils.isEmpty(charset)) {
                this.f66983a = charset;
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public JSONArray load(InputStream inputStream) throws Throwable {
        this.f66984b = IOUtil.readStr(inputStream, this.f66983a);
        return new JSONArray(this.f66984b);
    }

    @Override // org.xutils.http.loader.Loader
    public JSONArray load(UriRequest uriRequest) throws Throwable {
        uriRequest.sendRequest();
        return load(uriRequest.getInputStream());
    }

    @Override // org.xutils.http.loader.Loader
    public JSONArray loadFromCache(DiskCacheEntity diskCacheEntity) throws Throwable {
        if (diskCacheEntity == null) {
            return null;
        }
        String textContent = diskCacheEntity.getTextContent();
        if (!TextUtils.isEmpty(textContent)) {
            return new JSONArray(textContent);
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
        saveStringCache(uriRequest, this.f66984b);
    }
}
