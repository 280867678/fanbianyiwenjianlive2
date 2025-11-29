package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4554o;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p182b.p183a.AbstractC2628h;

/* renamed from: com.google.android.exoplayer2.upstream.c0 */
/* loaded from: classes.dex */
public interface AbstractC4476c0 extends AbstractC4554o {

    /* renamed from: a */
    public static final AbstractC2628h<String> f17329a = C4484d.f17340a;

    /* renamed from: com.google.android.exoplayer2.upstream.c0$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4477a implements AbstractC4479c {

        /* renamed from: a */
        private final C4483g f17330a = new C4483g();

        /* renamed from: a */
        protected abstract AbstractC4476c0 mo15713a(C4483g c4483g);

        @Deprecated
        /* renamed from: b */
        public final C4483g mo15714b() {
            return this.f17330a;
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC4476c0.AbstractC4479c, com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
        /* renamed from: createDataSource */
        public final AbstractC4476c0 mo33091createDataSource() {
            return mo15713a(this.f17330a);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$b */
    /* loaded from: classes.dex */
    public static final class C4478b extends C4480d {
        public C4478b(IOException iOException, C4558r c4558r) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, c4558r, 1);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4479c extends AbstractC4554o.AbstractC4555a {
        @Override // com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
        /* renamed from: createDataSource */
        AbstractC4476c0 mo33091createDataSource();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$d */
    /* loaded from: classes.dex */
    public static class C4480d extends IOException {

        /* renamed from: a */
        public final int f17331a;

        /* renamed from: b */
        public final C4558r f17332b;

        public C4480d(IOException iOException, C4558r c4558r, int i) {
            super(iOException);
            this.f17332b = c4558r;
            this.f17331a = i;
        }

        public C4480d(String str, C4558r c4558r, int i) {
            super(str);
            this.f17332b = c4558r;
            this.f17331a = i;
        }

        public C4480d(String str, IOException iOException, C4558r c4558r, int i) {
            super(str, iOException);
            this.f17332b = c4558r;
            this.f17331a = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$e */
    /* loaded from: classes.dex */
    public static final class C4481e extends C4480d {

        /* renamed from: c */
        public final String f17333c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4481e(String str, C4558r c4558r) {
            super(r0.length() != 0 ? "Invalid content type: ".concat(r0) : new String("Invalid content type: "), c4558r, 1);
            String valueOf = String.valueOf(str);
            this.f17333c = str;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$f */
    /* loaded from: classes.dex */
    public static final class C4482f extends C4480d {

        /* renamed from: c */
        public final int f17334c;

        /* renamed from: d */
        public final String f17335d;

        /* renamed from: e */
        public final Map<String, List<String>> f17336e;

        /* renamed from: f */
        public final byte[] f17337f;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4482f(int i, String str, Map<String, List<String>> map, C4558r c4558r, byte[] bArr) {
            super(r0.toString(), c4558r, 1);
            StringBuilder sb = new StringBuilder(26);
            sb.append("Response code: ");
            sb.append(i);
            this.f17334c = i;
            this.f17335d = str;
            this.f17336e = map;
            this.f17337f = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$g */
    /* loaded from: classes.dex */
    public static final class C4483g {

        /* renamed from: a */
        private final Map<String, String> f17338a = new HashMap();

        /* renamed from: b */
        private Map<String, String> f17339b;

        /* renamed from: a */
        public synchronized Map<String, String> mo15715a() {
            if (this.f17339b == null) {
                this.f17339b = Collections.unmodifiableMap(new HashMap(this.f17338a));
            }
            return this.f17339b;
        }

        /* renamed from: b */
        public synchronized void mo15716b(String str, String str2) {
            this.f17339b = null;
            this.f17338a.put(str, str2);
        }
    }
}
