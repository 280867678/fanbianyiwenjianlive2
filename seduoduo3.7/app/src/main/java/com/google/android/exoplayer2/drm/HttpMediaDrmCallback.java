package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class HttpMediaDrmCallback implements MediaDrmCallback {

    /* renamed from: a */
    public final HttpDataSource.Factory f14988a;
    @Nullable

    /* renamed from: b */
    public final String f14989b;

    /* renamed from: c */
    public final boolean f14990c;

    /* renamed from: d */
    public final Map<String, String> f14991d;

    public HttpMediaDrmCallback(@Nullable String str, boolean z, HttpDataSource.Factory factory) {
        Assertions.m25714a(!z || !TextUtils.isEmpty(str));
        this.f14988a = factory;
        this.f14989b = str;
        this.f14990c = z;
        this.f14991d = new HashMap();
    }

    /* renamed from: a */
    public void m29425a(String str, String str2) {
        Assertions.m25717a(str);
        Assertions.m25717a(str2);
        synchronized (this.f14991d) {
            this.f14991d.put(str, str2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo29423a(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) throws MediaDrmCallbackException {
        String b = provisionRequest.m29452b();
        String a = Util.m25320a(provisionRequest.m29453a());
        StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 15 + String.valueOf(a).length());
        sb.append(b);
        sb.append("&signedRequest=");
        sb.append(a);
        return m29427a(this.f14988a, sb.toString(), null, Collections.emptyMap());
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo29424a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException {
        String str;
        String b = keyRequest.m29456b();
        if (this.f14990c || TextUtils.isEmpty(b)) {
            b = this.f14989b;
        }
        if (!TextUtils.isEmpty(b)) {
            HashMap hashMap = new HashMap();
            if (C2980C.f13732e.equals(uuid)) {
                str = "text/xml";
            } else {
                str = C2980C.f13730c.equals(uuid) ? "application/json" : "application/octet-stream";
            }
            hashMap.put("Content-Type", str);
            if (C2980C.f13732e.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.f14991d) {
                hashMap.putAll(this.f14991d);
            }
            return m29427a(this.f14988a, b, keyRequest.m29457a(), hashMap);
        }
        throw new MediaDrmCallbackException(new DataSpec.Builder().m26005a(Uri.EMPTY).m26008a(), Uri.EMPTY, ImmutableMap.m18396j(), 0L, new IllegalStateException("No license URL"));
    }

    /* renamed from: a */
    public static byte[] m29427a(HttpDataSource.Factory factory, String str, @Nullable byte[] bArr, Map<String, String> map) throws MediaDrmCallbackException {
        StatsDataSource statsDataSource = new StatsDataSource(factory.createDataSource());
        DataSpec a = new DataSpec.Builder().m25999b(str).m26003a(map).m26001b(2).m26002a(bArr).m26007a(1).m26008a();
        DataSpec dataSpec = a;
        int i = 0;
        while (true) {
            try {
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(statsDataSource, dataSpec);
                try {
                    byte[] a2 = Util.m25337a((InputStream) dataSourceInputStream);
                    Util.m25338a((Closeable) dataSourceInputStream);
                    return a2;
                } catch (HttpDataSource.InvalidResponseCodeException e) {
                    String a3 = m29426a(e, i);
                    if (a3 != null) {
                        i++;
                        dataSpec = dataSpec.m26014a().m25999b(a3).m26008a();
                        Util.m25338a((Closeable) dataSourceInputStream);
                    } else {
                        throw e;
                    }
                }
            } catch (Exception e2) {
                Uri f = statsDataSource.m25908f();
                Assertions.m25717a(f);
                throw new MediaDrmCallbackException(a, f, statsDataSource.mo12515a(), statsDataSource.m25909e(), e2);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m29426a(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = invalidResponseCodeException.f19217c;
        if (((i2 == 307 || i2 == 308) && i < 5) && (map = invalidResponseCodeException.f19219e) != null && (list = map.get("Location")) != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }
}
