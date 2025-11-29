package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4649o;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p184b.p185a.AbstractC2670h;

/* renamed from: com.google.android.exoplayer2.upstream.c0 */
/* loaded from: classes.dex */
public interface AbstractC4571c0 extends AbstractC4649o {

    /* renamed from: a */
    public static final AbstractC2670h<String> f17515a = C4579d.f17526a;

    /* renamed from: com.google.android.exoplayer2.upstream.c0$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4572a implements AbstractC4574c {

        /* renamed from: a */
        private final C4578g f17516a = new C4578g();

        /* renamed from: a */
        protected abstract AbstractC4571c0 mo7976a(C4578g c4578g);

        @Deprecated
        /* renamed from: b */
        public final C4578g m12148b() {
            return this.f17516a;
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC4571c0.AbstractC4574c, com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
        /* renamed from: createDataSource */
        public final AbstractC4571c0 mo27661createDataSource() {
            return mo7976a(this.f17516a);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$b */
    /* loaded from: classes.dex */
    public static final class C4573b extends C4575d {
        public C4573b(IOException iOException, C4653r c4653r) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, c4653r, 1);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4574c extends AbstractC4649o.AbstractC4650a {
        @Override // com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
        /* renamed from: createDataSource */
        AbstractC4571c0 mo27661createDataSource();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$d */
    /* loaded from: classes.dex */
    public static class C4575d extends IOException {

        /* renamed from: a */
        public final int f17517a;

        /* renamed from: b */
        public final C4653r f17518b;

        public C4575d(IOException iOException, C4653r c4653r, int i) {
            super(iOException);
            this.f17518b = c4653r;
            this.f17517a = i;
        }

        public C4575d(String str, C4653r c4653r, int i) {
            super(str);
            this.f17518b = c4653r;
            this.f17517a = i;
        }

        public C4575d(String str, IOException iOException, C4653r c4653r, int i) {
            super(str, iOException);
            this.f17518b = c4653r;
            this.f17517a = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$e */
    /* loaded from: classes.dex */
    public static final class C4576e extends C4575d {

        /* renamed from: c */
        public final String f17519c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4576e(String str, C4653r c4653r) {
            super(r0.length() != 0 ? "Invalid content type: ".concat(r0) : new String("Invalid content type: "), c4653r, 1);
            String valueOf = String.valueOf(str);
            this.f17519c = str;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$f */
    /* loaded from: classes.dex */
    public static final class C4577f extends C4575d {

        /* renamed from: c */
        public final int f17520c;

        /* renamed from: d */
        public final String f17521d;

        /* renamed from: e */
        public final Map<String, List<String>> f17522e;

        /* renamed from: f */
        public final byte[] f17523f;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4577f(int i, String str, Map<String, List<String>> map, C4653r c4653r, byte[] bArr) {
            super(r0.toString(), c4653r, 1);
            StringBuilder sb = new StringBuilder(26);
            sb.append("Response code: ");
            sb.append(i);
            this.f17520c = i;
            this.f17521d = str;
            this.f17522e = map;
            this.f17523f = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$g */
    /* loaded from: classes.dex */
    public static final class C4578g {

        /* renamed from: a */
        private final Map<String, String> f17524a = new HashMap();

        /* renamed from: b */
        private Map<String, String> f17525b;

        /* renamed from: a */
        public synchronized Map<String, String> m12147a() {
            if (this.f17525b == null) {
                this.f17525b = Collections.unmodifiableMap(new HashMap(this.f17524a));
            }
            return this.f17525b;
        }

        /* renamed from: b */
        public synchronized void m12146b(String str, String str2) {
            this.f17525b = null;
            this.f17524a.put(str, str2);
        }
    }
}
