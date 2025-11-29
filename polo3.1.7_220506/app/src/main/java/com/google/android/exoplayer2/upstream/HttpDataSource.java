package com.google.android.exoplayer2.upstream;

import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.C4618b;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* loaded from: classes.dex */
public interface HttpDataSource extends AbstractC4625j {

    /* loaded from: classes.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, DataSpec lVar) {
            super("Invalid content type: " + str, lVar, 1);
            this.contentType = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;
        @Nullable
        public final String responseMessage;

        @Deprecated
        public InvalidResponseCodeException(int i, Map<String, List<String>> map, DataSpec lVar) {
            this(i, null, map, lVar);
        }

        public InvalidResponseCodeException(int i, @Nullable String str, Map<String, List<String>> map, DataSpec lVar) {
            super("Response code: " + i, lVar, 1);
            this.responseCode = i;
            this.responseMessage = str;
            this.headerFields = map;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1506a implements AbstractC1507b {

        /* renamed from: a */
        public final C1508c f3767a = new C1508c();

        /* renamed from: a */
        public abstract HttpDataSource mo6418a(C1508c cVar);

        /* renamed from: b */
        public final C1508c m18900b() {
            return this.f3767a;
        }

        @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j.AbstractC4626a
        /* renamed from: a */
        public final HttpDataSource mo6417a() {
            return mo6418a(this.f3767a);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$b */
    /* loaded from: classes.dex */
    public interface AbstractC1507b extends AbstractC4625j.AbstractC4626a {
    }

    static {
        C4618b bVar = C4618b.f16204a;
    }

    /* loaded from: classes.dex */
    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final DataSpec dataSpec;
        public final int type;

        public HttpDataSourceException(DataSpec lVar, int i) {
            this.dataSpec = lVar;
            this.type = i;
        }

        public HttpDataSourceException(String str, DataSpec lVar, int i) {
            super(str);
            this.dataSpec = lVar;
            this.type = i;
        }

        public HttpDataSourceException(IOException iOException, DataSpec lVar, int i) {
            super(iOException);
            this.dataSpec = lVar;
            this.type = i;
        }

        public HttpDataSourceException(String str, IOException iOException, DataSpec lVar, int i) {
            super(str, iOException);
            this.dataSpec = lVar;
            this.type = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$c */
    /* loaded from: classes.dex */
    public static final class C1508c {

        /* renamed from: a */
        public final Map<String, String> f3768a = new HashMap();

        /* renamed from: b */
        public Map<String, String> f3769b;

        /* renamed from: a */
        public synchronized void m18898a(String str, String str2) {
            this.f3769b = null;
            this.f3768a.put(str, str2);
        }

        /* renamed from: a */
        public synchronized Map<String, String> m18899a() {
            if (this.f3769b == null) {
                this.f3769b = Collections.unmodifiableMap(new HashMap(this.f3768a));
            }
            return this.f3769b;
        }
    }
}
