package com.ksad.download;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.alibaba.android.arouter.utils.Consts;
import com.google.common.net.HttpHeaders;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.o;
import com.kwai.filedownloader.e.c;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;

/* loaded from: classes6.dex */
public final class h implements com.kwai.filedownloader.kwai.b {

    /* renamed from: a  reason: collision with root package name */
    private final OkHttpClient f1343a;

    /* renamed from: b  reason: collision with root package name */
    private final Request.Builder f1344b;
    private Request c;
    private Response d;

    /* loaded from: classes6.dex */
    public static class a implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private OkHttpClient f1345a;

        /* renamed from: b  reason: collision with root package name */
        private OkHttpClient.Builder f1346b;

        public a() {
        }

        public a(boolean z) {
            this.f1346b = z ? h.j() : h.i();
        }

        @Override // com.kwai.filedownloader.e.c.b
        public final com.kwai.filedownloader.kwai.b a(String str) {
            if (this.f1345a == null) {
                synchronized (a.class) {
                    if (this.f1345a == null) {
                        OkHttpClient.Builder builder = this.f1346b;
                        this.f1345a = builder != null ? builder.build() : new OkHttpClient();
                        this.f1346b = null;
                    }
                }
            }
            return new h(str, this.f1345a, (byte) 0);
        }
    }

    private h(String str, OkHttpClient okHttpClient) {
        this(new Request.Builder().url(str), okHttpClient);
    }

    /* synthetic */ h(String str, OkHttpClient okHttpClient, byte b2) {
        this(str, okHttpClient);
    }

    private h(Request.Builder builder, OkHttpClient okHttpClient) {
        this.f1344b = builder;
        this.f1343a = okHttpClient;
    }

    private String b(String str) {
        String a2 = a("Content-Type");
        String e = o.e(str);
        String str2 = ".apk";
        if (TextUtils.isEmpty(a2) || !TextUtils.isEmpty(e)) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return System.currentTimeMillis() + str2;
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(a2);
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        if (!TextUtils.isEmpty(extensionFromMimeType)) {
            str2 = Consts.DOT + extensionFromMimeType;
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OkHttpClient.Builder i() {
        return new OkHttpClient.Builder().connectTimeout(10000L, TimeUnit.MILLISECONDS).addInterceptor(new com.ksad.download.a.a()).readTimeout(0L, TimeUnit.MILLISECONDS).connectionPool(new ConnectionPool(6, 60000L, TimeUnit.MILLISECONDS)).retryOnConnectionFailure(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OkHttpClient.Builder j() {
        return new OkHttpClient.Builder().connectTimeout(10000L, TimeUnit.MILLISECONDS).addInterceptor(new com.ksad.download.a.a()).protocols(Util.immutableList(Protocol.HTTP_1_1)).readTimeout(0L, TimeUnit.MILLISECONDS).connectionPool(new ConnectionPool(6, 60000L, TimeUnit.MILLISECONDS)).retryOnConnectionFailure(true);
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final InputStream a() {
        Response response = this.d;
        if (response != null) {
            return ((com.kwad.sdk.service.kwai.h) ServiceProvider.a(com.kwad.sdk.service.kwai.h.class)).a(response.body().byteStream());
        }
        throw new IllegalStateException("Please invoke #execute first!");
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final String a(String str) {
        String str2;
        if (!HttpHeaders.CONTENT_DISPOSITION.equals(str)) {
            Response response = this.d;
            if (response != null) {
                return response.header(str);
            }
            return null;
        }
        try {
        } catch (Exception unused) {
            str2 = "";
        }
        if (!TextUtils.isEmpty(com.kwai.filedownloader.e.f.d(this.d.header(str)))) {
            return this.d.header(str);
        }
        List<String> pathSegments = this.d.request().url().pathSegments();
        str2 = pathSegments.get(pathSegments.size() - 1);
        return "attachment; filename=\"" + b(str2) + "\"";
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final void a(String str, String str2) {
        this.f1344b.addHeader(str, str2);
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final Map<String, List<String>> b() {
        if (this.c == null) {
            this.c = this.f1344b.build();
        }
        return this.c.headers().toMultimap();
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final Map<String, List<String>> c() {
        Response response = this.d;
        if (response == null) {
            return null;
        }
        return response.headers().toMultimap();
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final void d() {
        if (this.c == null) {
            this.c = this.f1344b.build();
        }
        this.d = this.f1343a.newCall(this.c).execute();
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final int e() {
        Response response = this.d;
        if (response != null) {
            return response.code();
        }
        throw new IllegalStateException("Please invoke #execute first!");
    }

    @Override // com.kwai.filedownloader.kwai.b
    public final void f() {
        this.c = null;
        Response response = this.d;
        if (response != null && response.body() != null) {
            com.kwad.sdk.crash.utils.b.a(this.d.body());
        }
        this.d = null;
    }
}
