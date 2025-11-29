package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Predicate;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface HttpDataSource extends DataSource {

    /* renamed from: c */
    public static final Predicate<String> f18014c = new Predicate<String>() { // from class: com.google.android.exoplayer2.upstream.HttpDataSource.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo20151a(String str) {
            String d = C2493ab.m20329d(str);
            return !TextUtils.isEmpty(d) && (!d.contains(MimeTypes.f18429c) || d.contains(MimeTypes.f18403O)) && !d.contains("html") && !d.contains("xml");
        }
    };

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$b */
    /* loaded from: classes.dex */
    public interface AbstractC2472b extends DataSource.AbstractC2486a {
        @Deprecated
        /* renamed from: a */
        void mo20658a(String str);

        @Deprecated
        /* renamed from: a */
        void mo20657a(String str, String str2);

        /* renamed from: b */
        HttpDataSource mo20656b();

        /* renamed from: c */
        C2473c mo20655c();

        @Deprecated
        /* renamed from: d */
        void mo20654d();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    int mo9034a(byte[] bArr, int i, int i2) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    long mo9037a(DataSpec dataSpec) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    void mo9038a() throws HttpDataSourceException;

    /* renamed from: a */
    void mo9036a(String str);

    /* renamed from: a */
    void mo9035a(String str, String str2);

    /* renamed from: c */
    Map<String, List<String>> mo9030c();

    /* renamed from: d */
    void mo9029d();

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$c */
    /* loaded from: classes.dex */
    public static final class C2473c {

        /* renamed from: a */
        private final Map<String, String> f18016a = new HashMap();

        /* renamed from: b */
        private Map<String, String> f18017b;

        /* renamed from: a */
        public synchronized void m20651a(String str, String str2) {
            this.f18017b = null;
            this.f18016a.put(str, str2);
        }

        /* renamed from: a */
        public synchronized void m20650a(Map<String, String> map) {
            this.f18017b = null;
            this.f18016a.putAll(map);
        }

        /* renamed from: b */
        public synchronized void m20648b(Map<String, String> map) {
            this.f18017b = null;
            this.f18016a.clear();
            this.f18016a.putAll(map);
        }

        /* renamed from: a */
        public synchronized void m20652a(String str) {
            this.f18017b = null;
            this.f18016a.remove(str);
        }

        /* renamed from: a */
        public synchronized void m20653a() {
            this.f18017b = null;
            this.f18016a.clear();
        }

        /* renamed from: b */
        public synchronized Map<String, String> m20649b() {
            if (this.f18017b == null) {
                this.f18017b = Collections.unmodifiableMap(new HashMap(this.f18016a));
            }
            return this.f18017b;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.HttpDataSource$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2471a implements AbstractC2472b {

        /* renamed from: a */
        private final C2473c f18015a = new C2473c();

        /* renamed from: b */
        protected abstract HttpDataSource mo9022b(C2473c cVar);

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2472b
        /* renamed from: b */
        public final HttpDataSource mo20430a() {
            return mo9022b(this.f18015a);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2472b
        /* renamed from: c */
        public final C2473c mo20655c() {
            return this.f18015a;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2472b
        @Deprecated
        /* renamed from: a */
        public final void mo20657a(String str, String str2) {
            this.f18015a.m20651a(str, str2);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2472b
        @Deprecated
        /* renamed from: a */
        public final void mo20658a(String str) {
            this.f18015a.m20652a(str);
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2472b
        @Deprecated
        /* renamed from: d */
        public final void mo20654d() {
            this.f18015a.m20653a();
        }
    }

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
}
