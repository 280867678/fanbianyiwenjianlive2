package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.annotation.HttpResponse;
import org.xutils.http.app.InputStreamResponseParser;
import org.xutils.http.app.ResponseParser;
import org.xutils.http.request.UriRequest;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.xutils.http.loader.f */
/* loaded from: classes.dex */
public class C21604f extends Loader<Object> {

    /* renamed from: a */
    private String f66987a = "UTF-8";

    /* renamed from: b */
    private String f66988b = null;

    /* renamed from: c */
    private final Type f66989c;

    /* renamed from: d */
    private final Class<?> f66990d;

    /* renamed from: e */
    private final ResponseParser f66991e;

    public C21604f(Type type) {
        RuntimeException runtimeException;
        Class cls;
        this.f66989c = type;
        if (type instanceof ParameterizedType) {
            this.f66990d = (Class) ((ParameterizedType) type).getRawType();
        } else if (!(type instanceof TypeVariable)) {
            this.f66990d = (Class) type;
        } else {
            throw new IllegalArgumentException("not support callback type " + type.toString());
        }
        if (List.class.equals(this.f66990d)) {
            Type parameterizedType = ParameterizedTypeUtil.getParameterizedType(this.f66989c, List.class, 0);
            if (parameterizedType instanceof ParameterizedType) {
                cls = (Class) ((ParameterizedType) parameterizedType).getRawType();
            } else if (!(parameterizedType instanceof TypeVariable)) {
                cls = (Class) parameterizedType;
            } else {
                throw new IllegalArgumentException("not support callback type " + parameterizedType.toString());
            }
            HttpResponse httpResponse = (HttpResponse) cls.getAnnotation(HttpResponse.class);
            if (httpResponse != null) {
                try {
                    this.f66991e = httpResponse.parser().newInstance();
                } finally {
                }
            } else {
                throw new IllegalArgumentException("not found @HttpResponse from " + parameterizedType);
            }
        } else {
            HttpResponse httpResponse2 = (HttpResponse) this.f66990d.getAnnotation(HttpResponse.class);
            if (httpResponse2 != null) {
                try {
                    this.f66991e = httpResponse2.parser().newInstance();
                } finally {
                }
            } else {
                throw new IllegalArgumentException("not found @HttpResponse from " + this.f66989c);
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public Loader<Object> newInstance() {
        throw new IllegalAccessError("use constructor create ObjectLoader.");
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams requestParams) {
        if (requestParams != null) {
            String charset = requestParams.getCharset();
            if (!TextUtils.isEmpty(charset)) {
                this.f66987a = charset;
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public Object load(InputStream inputStream) throws Throwable {
        ResponseParser responseParser = this.f66991e;
        if (responseParser instanceof InputStreamResponseParser) {
            return ((InputStreamResponseParser) responseParser).parse(this.f66989c, this.f66990d, inputStream);
        }
        this.f66988b = IOUtil.readStr(inputStream, this.f66987a);
        return this.f66991e.parse(this.f66989c, this.f66990d, this.f66988b);
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.xutils.http.loader.Loader
    public Object load(UriRequest uriRequest) throws Throwable {
        try {
            uriRequest.sendRequest();
            this.f66991e.checkResponse(uriRequest);
            return load(uriRequest.getInputStream());
        } catch (Throwable th) {
            this.f66991e.checkResponse(uriRequest);
            throw th;
        }
    }

    @Override // org.xutils.http.loader.Loader
    public Object loadFromCache(DiskCacheEntity diskCacheEntity) throws Throwable {
        if (diskCacheEntity == null) {
            return null;
        }
        String textContent = diskCacheEntity.getTextContent();
        if (!TextUtils.isEmpty(textContent)) {
            return this.f66991e.parse(this.f66989c, this.f66990d, textContent);
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
        saveStringCache(uriRequest, this.f66988b);
    }
}
