package org.xutils.http.loader;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;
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

/* access modifiers changed from: package-private */
public class ObjectLoader extends Loader<Object> {
    private String charset = Key.STRING_CHARSET_NAME;
    private final Class<?> objectClass;
    private final Type objectType;
    private final ResponseParser parser;
    private String resultStr = null;

    public ObjectLoader(Type type) {
        Class cls;
        this.objectType = type;
        if (type instanceof ParameterizedType) {
            this.objectClass = (Class) ((ParameterizedType) type).getRawType();
        } else if (!(type instanceof TypeVariable)) {
            this.objectClass = (Class) type;
        } else {
            throw new IllegalArgumentException("not support callback type " + type.toString());
        }
        if (List.class.equals(this.objectClass)) {
            Type parameterizedType = ParameterizedTypeUtil.getParameterizedType(this.objectType, List.class, 0);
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
                    this.parser = (ResponseParser) httpResponse.parser().newInstance();
                } catch (Throwable th) {
                    throw new RuntimeException("create parser error", th);
                }
            } else {
                throw new IllegalArgumentException("not found @HttpResponse from " + parameterizedType);
            }
        } else {
            HttpResponse httpResponse2 = (HttpResponse) this.objectClass.getAnnotation(HttpResponse.class);
            if (httpResponse2 != null) {
                try {
                    this.parser = (ResponseParser) httpResponse2.parser().newInstance();
                } catch (Throwable th2) {
                    throw new RuntimeException("create parser error", th2);
                }
            } else {
                throw new IllegalArgumentException("not found @HttpResponse from " + this.objectType);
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
            String charset2 = requestParams.getCharset();
            if (!TextUtils.isEmpty(charset2)) {
                this.charset = charset2;
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public Object load(InputStream inputStream) throws Throwable {
        ResponseParser responseParser = this.parser;
        if (responseParser instanceof InputStreamResponseParser) {
            return ((InputStreamResponseParser) responseParser).parse(this.objectType, this.objectClass, inputStream);
        }
        this.resultStr = IOUtil.readStr(inputStream, this.charset);
        return this.parser.parse(this.objectType, this.objectClass, this.resultStr);
    }

    /* JADX INFO: finally extract failed */
    @Override // org.xutils.http.loader.Loader
    public Object load(UriRequest uriRequest) throws Throwable {
        try {
            uriRequest.sendRequest();
            this.parser.checkResponse(uriRequest);
            return load(uriRequest.getInputStream());
        } catch (Throwable th) {
            this.parser.checkResponse(uriRequest);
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
            return this.parser.parse(this.objectType, this.objectClass, textContent);
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
        saveStringCache(uriRequest, this.resultStr);
    }
}
