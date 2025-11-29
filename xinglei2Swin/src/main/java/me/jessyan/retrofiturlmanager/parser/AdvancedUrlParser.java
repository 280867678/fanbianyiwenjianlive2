package me.jessyan.retrofiturlmanager.parser;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import me.jessyan.retrofiturlmanager.cache.Cache;
import me.jessyan.retrofiturlmanager.cache.LruCache;
import okhttp3.HttpUrl;
import okhttp3.HttpUrl$Builder;

public class AdvancedUrlParser implements UrlParser {
    private Cache<String, String> mCache;
    private RetrofitUrlManager mRetrofitUrlManager;

    public void init(RetrofitUrlManager retrofitUrlManager) {
        this.mRetrofitUrlManager = retrofitUrlManager;
        this.mCache = new LruCache(100);
    }

    public HttpUrl parseUrl(HttpUrl httpUrl, HttpUrl httpUrl2) {
        if (httpUrl == null) {
            return httpUrl2;
        }
        HttpUrl$Builder newBuilder = httpUrl2.newBuilder();
        if (TextUtils.isEmpty((CharSequence) this.mCache.get(getKey(httpUrl, httpUrl2)))) {
            for (int i = 0; i < httpUrl2.pathSize(); i++) {
                newBuilder.removePathSegment(0);
            }
            List<String> arrayList = new ArrayList();
            arrayList.addAll(httpUrl.encodedPathSegments());
            if (httpUrl2.pathSize() > this.mRetrofitUrlManager.getPathSize()) {
                List encodedPathSegments = httpUrl2.encodedPathSegments();
                for (int pathSize = this.mRetrofitUrlManager.getPathSize(); pathSize < encodedPathSegments.size(); pathSize++) {
                    arrayList.add(encodedPathSegments.get(pathSize));
                }
            } else if (httpUrl2.pathSize() < this.mRetrofitUrlManager.getPathSize()) {
                Object[] objArr = new Object[2];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(httpUrl2.scheme());
                String str = "://";
                stringBuilder.append(str);
                stringBuilder.append(httpUrl2.host());
                stringBuilder.append(httpUrl2.encodedPath());
                objArr[0] = stringBuilder.toString();
                httpUrl2 = new StringBuilder();
                httpUrl2.append(this.mRetrofitUrlManager.getBaseUrl().scheme());
                httpUrl2.append(str);
                httpUrl2.append(this.mRetrofitUrlManager.getBaseUrl().host());
                httpUrl2.append(this.mRetrofitUrlManager.getBaseUrl().encodedPath());
                objArr[1] = httpUrl2.toString();
                throw new IllegalArgumentException(String.format("Your final path is %s, but the baseUrl of your RetrofitUrlManager#startAdvancedModel is %s", objArr));
            }
            for (String addEncodedPathSegment : arrayList) {
                newBuilder.addEncodedPathSegment(addEncodedPathSegment);
            }
        } else {
            newBuilder.encodedPath((String) this.mCache.get(getKey(httpUrl, httpUrl2)));
        }
        HttpUrl build = newBuilder.scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build();
        if (TextUtils.isEmpty((CharSequence) this.mCache.get(getKey(httpUrl, httpUrl2)))) {
            this.mCache.put(getKey(httpUrl, httpUrl2), build.encodedPath());
        }
        return build;
    }

    private String getKey(HttpUrl httpUrl, HttpUrl httpUrl2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(httpUrl.encodedPath());
        stringBuilder.append(httpUrl2.encodedPath());
        stringBuilder.append(this.mRetrofitUrlManager.getPathSize());
        return stringBuilder.toString();
    }
}
