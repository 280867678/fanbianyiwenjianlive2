package com.tencent.beacon.base.net.adapter;

import android.support.annotation.Nullable;
import com.tencent.beacon.base.net.BResponse;
import com.tencent.beacon.base.net.BodyType;
import com.tencent.beacon.base.net.p031a.HttpRequestEntity;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p033c.NetUtils;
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
public class OkHttpAdapter extends NetAdapter {

    /* renamed from: a */
    public OkHttpClient f9948a;

    /* renamed from: com.tencent.beacon.base.net.adapter.OkHttpAdapter$a */
    /* loaded from: classes2.dex */
    public class C3282a implements Callback {
        public C3282a(OkHttpAdapter okHttpAdapter, com.tencent.beacon.base.net.p031a.Callback bVar, String str) {
        }
    }

    /* renamed from: com.tencent.beacon.base.net.adapter.OkHttpAdapter$b */
    /* loaded from: classes2.dex */
    public class C3283b implements Callback {
        public C3283b(OkHttpAdapter okHttpAdapter, com.tencent.beacon.base.net.p031a.Callback bVar, String str) {
        }
    }

    /* renamed from: com.tencent.beacon.base.net.adapter.OkHttpAdapter$c */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3284c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9949a = new int[BodyType.values().length];

        static {
            try {
                f9949a[BodyType.FORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9949a[BodyType.JSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9949a[BodyType.DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public OkHttpAdapter(OkHttpClient okHttpClient) {
        this.f9948a = okHttpClient;
    }

    public static NetAdapter create(@Nullable OkHttpClient okHttpClient) {
        if (okHttpClient != null) {
            return new OkHttpAdapter(okHttpClient);
        }
        return new OkHttpAdapter();
    }

    @Override // com.tencent.beacon.base.net.adapter.NetAdapter
    /* renamed from: a */
    public void mo12826a(JceRequestEntity kVar, com.tencent.beacon.base.net.p031a.Callback<byte[]> bVar) {
        RequestBody create = RequestBody.create(MediaType.parse("jce"), kVar.m12853b());
        Headers a = m12834a(kVar.m12851d());
        String name = kVar.m12848g().name();
        this.f9948a.newCall(new Request.Builder().url(kVar.m12847h()).tag(name).post(create).headers(a).build()).enqueue(new C3282a(this, bVar, name));
    }

    public OkHttpAdapter() {
        this.f9948a = new OkHttpClient.Builder().connectTimeout(30000L, TimeUnit.MILLISECONDS).readTimeout(10000L, TimeUnit.MILLISECONDS).build();
    }

    @Override // com.tencent.beacon.base.net.adapter.NetAdapter
    /* renamed from: a */
    public void mo12827a(HttpRequestEntity fVar, com.tencent.beacon.base.net.p031a.Callback<BResponse> bVar) {
        String h = fVar.m12866h();
        this.f9948a.newCall(new Request.Builder().url(fVar.m12865i()).method(fVar.m12867g().name(), m12835a(fVar)).headers(m12834a(fVar.m12869e())).tag(h == null ? "beacon" : h).build()).enqueue(new C3283b(this, bVar, h));
    }

    /* renamed from: a */
    private RequestBody m12835a(HttpRequestEntity fVar) {
        BodyType a = fVar.m12873a();
        int i = C3284c.f9949a[a.ordinal()];
        if (i == 1) {
            return RequestBody.create(MediaType.parse(a.httpType), NetUtils.m12775b(fVar.m12870d()));
        }
        if (i == 2) {
            return RequestBody.create(MediaType.parse(a.httpType), fVar.m12868f());
        }
        if (i != 3) {
            return null;
        }
        return RequestBody.create(MediaType.parse(HttpConstants.ContentType.MULTIPART_FORM_DATA), fVar.m12871c());
    }

    /* renamed from: a */
    private Headers m12834a(Map<String, String> map) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        return builder.build();
    }
}
