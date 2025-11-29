package me.jessyan.retrofiturlmanager.parser;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import me.jessyan.retrofiturlmanager.cache.Cache;
import me.jessyan.retrofiturlmanager.cache.LruCache;
import okhttp3.HttpUrl;
import okhttp3.HttpUrl$Builder;

public class SuperUrlParser implements UrlParser {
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
        int resolvePathSize = resolvePathSize(httpUrl2, newBuilder);
        if (TextUtils.isEmpty((CharSequence) this.mCache.get(getKey(httpUrl, httpUrl2, resolvePathSize)))) {
            for (int i = 0; i < httpUrl2.pathSize(); i++) {
                newBuilder.removePathSegment(0);
            }
            List<String> arrayList = new ArrayList();
            arrayList.addAll(httpUrl.encodedPathSegments());
            if (httpUrl2.pathSize() > resolvePathSize) {
                List encodedPathSegments = httpUrl2.encodedPathSegments();
                for (int i2 = resolvePathSize; i2 < encodedPathSegments.size(); i2++) {
                    arrayList.add(encodedPathSegments.get(i2));
                }
            } else if (httpUrl2.pathSize() < resolvePathSize) {
                Object[] objArr = new Object[3];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(httpUrl2.scheme());
                stringBuilder.append("://");
                stringBuilder.append(httpUrl2.host());
                stringBuilder.append(httpUrl2.encodedPath());
                objArr[0] = stringBuilder.toString();
                objArr[1] = Integer.valueOf(httpUrl2.pathSize());
                objArr[2] = Integer.valueOf(resolvePathSize);
                throw new IllegalArgumentException(String.format("Your final path is %s, the pathSize = %d, but the #baseurl_path_size = %d, #baseurl_path_size must be less than or equal to pathSize of the final path", objArr));
            }
            for (String addEncodedPathSegment : arrayList) {
                newBuilder.addEncodedPathSegment(addEncodedPathSegment);
            }
        } else {
            newBuilder.encodedPath((String) this.mCache.get(getKey(httpUrl, httpUrl2, resolvePathSize)));
        }
        HttpUrl build = newBuilder.scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build();
        if (TextUtils.isEmpty((CharSequence) this.mCache.get(getKey(httpUrl, httpUrl2, resolvePathSize)))) {
            this.mCache.put(getKey(httpUrl, httpUrl2, resolvePathSize), build.encodedPath());
        }
        return build;
    }

    private String getKey(HttpUrl httpUrl, HttpUrl httpUrl2, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(httpUrl.encodedPath());
        stringBuilder.append(httpUrl2.encodedPath());
        stringBuilder.append(i);
        return stringBuilder.toString();
    }

    private int resolvePathSize(HttpUrl httpUrl, HttpUrl$Builder httpUrl$Builder) {
        httpUrl = httpUrl.fragment();
        StringBuffer stringBuffer = new StringBuffer();
        String str = "#";
        String str2 = "=";
        int i = 0;
        if (httpUrl.indexOf(str) == -1) {
            httpUrl = httpUrl.split(str2);
            if (httpUrl.length > 1) {
                i = Integer.parseInt(httpUrl[1]);
            }
        } else {
            String str3 = RetrofitUrlManager.IDENTIFICATION_PATH_SIZE;
            int indexOf;
            if (httpUrl.indexOf(str3) == -1) {
                indexOf = httpUrl.indexOf(str);
                stringBuffer.append(httpUrl.substring(indexOf + 1, httpUrl.length()));
                httpUrl = httpUrl.substring(0, indexOf).split(str2);
                if (httpUrl.length > 1) {
                    i = Integer.parseInt(httpUrl[1]);
                }
            } else {
                httpUrl = httpUrl.split(str3);
                stringBuffer.append(httpUrl[0]);
                if (httpUrl.length > 1) {
                    indexOf = httpUrl[1].indexOf(str);
                    if (indexOf != -1) {
                        stringBuffer.append(httpUrl[1].substring(indexOf, httpUrl[1].length()));
                        httpUrl = httpUrl[1].substring(0, indexOf);
                        if (!TextUtils.isEmpty(httpUrl)) {
                            i = Integer.parseInt(httpUrl);
                        }
                    } else {
                        i = Integer.parseInt(httpUrl[1]);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(stringBuffer.toString()) != null) {
            httpUrl$Builder.fragment(null);
        } else {
            httpUrl$Builder.fragment(stringBuffer.toString());
        }
        return i;
    }
}
