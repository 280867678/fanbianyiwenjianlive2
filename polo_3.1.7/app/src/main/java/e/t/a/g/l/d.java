package e.t.a.g.l;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.slzhibo.library.http.utils.EncryptUtil;
import e.t.a.i.y;
import java.io.IOException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* compiled from: SignRequestInterceptor.java */
/* loaded from: classes2.dex */
public class d implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String method = request.method();
        if (TextUtils.equals(method, "GET") || TextUtils.equals(method, "PUT")) {
            HttpUrl url = request.url();
            Set<String> queryParameterNames = url.queryParameterNames();
            TreeMap treeMap = new TreeMap();
            for (String str : queryParameterNames) {
                treeMap.put(str, url.queryParameter(str));
            }
            return chain.proceed(request.newBuilder().url(url.newBuilder().addQueryParameter("sign", y.a(request, treeMap, EncryptUtil.CHARSET)).build()).build());
        } else if (!TextUtils.equals(method, "POST")) {
            return chain.proceed(request);
        } else {
            RequestBody body = request.body();
            if (body instanceof MultipartBody) {
                return chain.proceed(request);
            }
            Gson gson = new Gson();
            Buffer buffer = new Buffer();
            ((RequestBody) Objects.requireNonNull(body)).writeTo(buffer);
            return chain.proceed(request.newBuilder().header("sign", y.a(request, (TreeMap) gson.fromJson(buffer.readUtf8(), (Class<Object>) TreeMap.class), EncryptUtil.CHARSET)).build());
        }
    }
}
