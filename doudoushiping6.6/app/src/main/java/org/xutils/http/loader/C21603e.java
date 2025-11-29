package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.InputStream;
import org.json.JSONObject;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;

/* renamed from: org.xutils.http.loader.e */
/* loaded from: classes.dex */
class C21603e extends Loader<JSONObject> {

    /* renamed from: a */
    private String f66985a = "UTF-8";

    /* renamed from: b */
    private String f66986b = null;

    @Override // org.xutils.http.loader.Loader
    public Loader<JSONObject> newInstance() {
        return new C21603e();
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams requestParams) {
        if (requestParams != null) {
            String charset = requestParams.getCharset();
            if (!TextUtils.isEmpty(charset)) {
                this.f66985a = charset;
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public JSONObject load(InputStream inputStream) throws Throwable {
        this.f66986b = IOUtil.readStr(inputStream, this.f66985a);
        return new JSONObject(this.f66986b);
    }

    @Override // org.xutils.http.loader.Loader
    public JSONObject load(UriRequest uriRequest) throws Throwable {
        uriRequest.sendRequest();
        return load(uriRequest.getInputStream());
    }

    @Override // org.xutils.http.loader.Loader
    public JSONObject loadFromCache(DiskCacheEntity diskCacheEntity) throws Throwable {
        if (diskCacheEntity == null) {
            return null;
        }
        String textContent = diskCacheEntity.getTextContent();
        if (!TextUtils.isEmpty(textContent)) {
            return new JSONObject(textContent);
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
        saveStringCache(uriRequest, this.f66986b);
    }
}
