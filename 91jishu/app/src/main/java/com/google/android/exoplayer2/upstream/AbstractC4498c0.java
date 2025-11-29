package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4576o;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p182b.p183a.AbstractC2646h;

/* renamed from: com.google.android.exoplayer2.upstream.c0 */
/* loaded from: classes.dex */
public interface AbstractC4498c0 extends AbstractC4576o {

    /* renamed from: a */
    public static final AbstractC2646h<String> f17342a = C4506d.f17353a;

    /* renamed from: com.google.android.exoplayer2.upstream.c0$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4499a implements AbstractC4501c {

        /* renamed from: a */
        private final C4505g f17343a = new C4505g();

        /* renamed from: a */
        protected abstract AbstractC4498c0 mo7215a(C4505g c4505g);

        @Deprecated
        /* renamed from: b */
        public final C4505g m11238b() {
            return this.f17343a;
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC4498c0.AbstractC4501c, com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
        /* renamed from: createDataSource */
        public final AbstractC4498c0 mo26626createDataSource() {
            return mo7215a(this.f17343a);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$b */
    /* loaded from: classes.dex */
    public static final class C4500b extends C4502d {
        public C4500b(IOException iOException, C4580r c4580r) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, c4580r, 1);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4501c extends AbstractC4576o.AbstractC4577a {
        @Override // com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
        /* renamed from: createDataSource */
        AbstractC4498c0 mo26626createDataSource();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$d */
    /* loaded from: classes.dex */
    public static class C4502d extends IOException {

        /* renamed from: a */
        public final int f17344a;

        /* renamed from: b */
        public final C4580r f17345b;

        public C4502d(IOException iOException, C4580r c4580r, int i) {
            super(iOException);
            this.f17345b = c4580r;
            this.f17344a = i;
        }

        public C4502d(String str, C4580r c4580r, int i) {
            super(str);
            this.f17345b = c4580r;
            this.f17344a = i;
        }

        public C4502d(String str, IOException iOException, C4580r c4580r, int i) {
            super(str, iOException);
            this.f17345b = c4580r;
            this.f17344a = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$e */
    /* loaded from: classes.dex */
    public static final class C4503e extends C4502d {

        /* renamed from: c */
        public final String f17346c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4503e(String str, C4580r c4580r) {
            super(r0.length() != 0 ? "Invalid content type: ".concat(r0) : new String("Invalid content type: "), c4580r, 1);
            String valueOf = String.valueOf(str);
            this.f17346c = str;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$f */
    /* loaded from: classes.dex */
    public static final class C4504f extends C4502d {

        /* renamed from: c */
        public final int f17347c;

        /* renamed from: d */
        public final String f17348d;

        /* renamed from: e */
        public final Map<String, List<String>> f17349e;

        /* renamed from: f */
        public final byte[] f17350f;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4504f(int i, String str, Map<String, List<String>> map, C4580r c4580r, byte[] bArr) {
            super(r0.toString(), c4580r, 1);
            StringBuilder sb = new StringBuilder(26);
            sb.append("Response code: ");
            sb.append(i);
            this.f17347c = i;
            this.f17348d = str;
            this.f17349e = map;
            this.f17350f = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.c0$g */
    /* loaded from: classes.dex */
    public static final class C4505g {

        /* renamed from: a */
        private final Map<String, String> f17351a = new HashMap();

        /* renamed from: b */
        private Map<String, String> f17352b;

        /* renamed from: a */
        public synchronized Map<String, String> m11237a() {
            if (this.f17352b == null) {
                this.f17352b = Collections.unmodifiableMap(new HashMap(this.f17351a));
            }
            return this.f17352b;
        }

        /* renamed from: b */
        public synchronized void m11236b(String str, String str2) {
            this.f17352b = null;
            this.f17351a.put(str, str2);
        }
    }
}
