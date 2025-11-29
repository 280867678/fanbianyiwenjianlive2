package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface HttpDataSource extends h {

    /* renamed from: a  reason: collision with root package name */
    public static final s<String> f5507a = new a();

    /* loaded from: classes.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, DataSpec dataSpec) {
            super("Invalid content type: " + str, dataSpec, 1);
            this.contentType = str;
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;

        public InvalidResponseCodeException(int i, Map<String, List<String>> map, DataSpec dataSpec) {
            super("Response code: " + i, dataSpec, 1);
            this.responseCode = i;
            this.headerFields = map;
        }
    }

    /* loaded from: classes.dex */
    static class a implements s<String> {
        a() {
        }

        public boolean a(String str) {
            String k = b0.k(str);
            return !TextUtils.isEmpty(k) && (!k.contains("text") || k.contains(n.O)) && !k.contains("html") && !k.contains("xml");
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final d f5508a = new d();

        protected abstract HttpDataSource a(d dVar);

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.c
        @Deprecated
        public final void a(String str, String str2) {
            this.f5508a.a(str, str2);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.c
        public final d c() {
            return this.f5508a;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.c
        @Deprecated
        public final void a(String str) {
            this.f5508a.a(str);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.c, com.google.android.exoplayer2.upstream.h.a
        public final HttpDataSource b() {
            return a(this.f5508a);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.c
        @Deprecated
        public final void a() {
            this.f5508a.a();
        }
    }

    /* loaded from: classes.dex */
    public interface c extends h.a {
        @Deprecated
        void a();

        @Deprecated
        void a(String str);

        @Deprecated
        void a(String str, String str2);

        @Override // com.google.android.exoplayer2.upstream.h.a
        HttpDataSource b();

        d c();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    long a(DataSpec dataSpec) throws HttpDataSourceException;

    Map<String, List<String>> a();

    void a(String str);

    void a(String str, String str2);

    void b();

    @Override // com.google.android.exoplayer2.upstream.h
    void close() throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.h
    int read(byte[] bArr, int i, int i2) throws HttpDataSourceException;

    /* loaded from: classes.dex */
    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final DataSpec dataSpec;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Type {
        }

        public HttpDataSourceException(DataSpec dataSpec, int i) {
            this.dataSpec = dataSpec;
            this.type = i;
        }

        public HttpDataSourceException(String str, DataSpec dataSpec, int i) {
            super(str);
            this.dataSpec = dataSpec;
            this.type = i;
        }

        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i) {
            super(iOException);
            this.dataSpec = dataSpec;
            this.type = i;
        }

        public HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec, int i) {
            super(str, iOException);
            this.dataSpec = dataSpec;
            this.type = i;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, String> f5509a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private Map<String, String> f5510b;

        public synchronized void a(String str, String str2) {
            this.f5510b = null;
            this.f5509a.put(str, str2);
        }

        public synchronized void b(Map<String, String> map) {
            this.f5510b = null;
            this.f5509a.putAll(map);
        }

        public synchronized void a(Map<String, String> map) {
            this.f5510b = null;
            this.f5509a.clear();
            this.f5509a.putAll(map);
        }

        public synchronized Map<String, String> b() {
            if (this.f5510b == null) {
                this.f5510b = Collections.unmodifiableMap(new HashMap(this.f5509a));
            }
            return this.f5510b;
        }

        public synchronized void a(String str) {
            this.f5510b = null;
            this.f5509a.remove(str);
        }

        public synchronized void a() {
            this.f5510b = null;
            this.f5509a.clear();
        }
    }
}
