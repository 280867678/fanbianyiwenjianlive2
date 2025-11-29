package com.tencent.beacon.base.net.adapter;

import android.support.annotation.Nullable;
import com.tencent.beacon.base.net.BodyType;
import com.tencent.beacon.base.net.a.f;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.base.net.c.d;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class OkHttpAdapter extends com.tencent.beacon.base.net.adapter.c {

    /* renamed from: a  reason: collision with root package name */
    public OkHttpClient f6038a;

    /* loaded from: classes2.dex */
    public class a implements Callback {
        public a(OkHttpAdapter okHttpAdapter, com.tencent.beacon.base.net.a.b bVar, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Callback {
        public b(OkHttpAdapter okHttpAdapter, com.tencent.beacon.base.net.a.b bVar, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6039a = new int[BodyType.values().length];

        static {
            try {
                f6039a[BodyType.FORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6039a[BodyType.JSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6039a[BodyType.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public OkHttpAdapter(OkHttpClient okHttpClient) {
        this.f6038a = okHttpClient;
    }

    public static com.tencent.beacon.base.net.adapter.c create(@Nullable OkHttpClient okHttpClient) {
        if (okHttpClient != null) {
            return new OkHttpAdapter(okHttpClient);
        }
        return new OkHttpAdapter();
    }

    @Override // com.tencent.beacon.base.net.adapter.c
    public void a(k kVar, com.tencent.beacon.base.net.a.b<byte[]> bVar) {
        RequestBody create = RequestBody.create(MediaType.parse("jce"), kVar.b());
        Headers a2 = a(kVar.d());
        String name = kVar.g().name();
        this.f6038a.newCall(new Request.Builder().url(kVar.h()).tag(name).post(create).headers(a2).build()).enqueue(new a(this, bVar, name));
    }

    public OkHttpAdapter() {
        this.f6038a = new OkHttpClient.Builder().connectTimeout(30000L, TimeUnit.MILLISECONDS).readTimeout(10000L, TimeUnit.MILLISECONDS).build();
    }

    @Override // com.tencent.beacon.base.net.adapter.c
    public void a(f fVar, com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a> bVar) {
        String h2 = fVar.h();
        this.f6038a.newCall(new Request.Builder().url(fVar.i()).method(fVar.g().name(), a(fVar)).headers(a(fVar.e())).tag(h2 == null ? "beacon" : h2).build()).enqueue(new b(this, bVar, h2));
    }

    private RequestBody a(f fVar) {
        BodyType a2 = fVar.a();
        int i2 = c.f6039a[a2.ordinal()];
        if (i2 == 1) {
            return RequestBody.create(MediaType.parse(a2.httpType), d.b(fVar.d()));
        }
        if (i2 == 2) {
            return RequestBody.create(MediaType.parse(a2.httpType), fVar.f());
        }
        if (i2 != 3) {
            return null;
        }
        return RequestBody.create(MediaType.parse(HttpConstants.ContentType.MULTIPART_FORM_DATA), fVar.c());
    }

    private Headers a(Map<String, String> map) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        return builder.build();
    }
}
