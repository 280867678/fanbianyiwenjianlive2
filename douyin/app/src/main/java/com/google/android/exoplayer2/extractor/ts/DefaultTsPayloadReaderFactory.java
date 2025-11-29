package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements u.c {

    /* renamed from: c  reason: collision with root package name */
    public static final int f4819c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4820d = 2;
    public static final int e = 4;
    public static final int f = 8;
    public static final int g = 16;
    public static final int h = 32;
    private static final int i = 134;

    /* renamed from: a  reason: collision with root package name */
    private final int f4821a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Format> f4822b;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u.c
    public SparseArray<u> a() {
        return new SparseArray<>();
    }

    public DefaultTsPayloadReaderFactory(int i2) {
        this(i2, Collections.emptyList());
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u.c
    public u a(int i2, u.b bVar) {
        if (i2 == 2) {
            return new o(new h());
        }
        if (i2 == 3 || i2 == 4) {
            return new o(new m(bVar.f4914b));
        }
        if (i2 != 15) {
            if (i2 != 17) {
                if (i2 == 21) {
                    return new o(new k());
                }
                if (i2 != 27) {
                    if (i2 == 36) {
                        return new o(new j(a(bVar)));
                    }
                    if (i2 == 89) {
                        return new o(new f(bVar.f4915c));
                    }
                    if (i2 != 138) {
                        if (i2 != 129) {
                            if (i2 != 130) {
                                if (i2 != 134) {
                                    if (i2 != 135) {
                                        return null;
                                    }
                                } else if (a(16)) {
                                    return null;
                                } else {
                                    return new r(new t());
                                }
                            }
                        }
                        return new o(new b(bVar.f4914b));
                    }
                    return new o(new e(bVar.f4914b));
                } else if (a(4)) {
                    return null;
                } else {
                    return new o(new i(a(bVar), a(1), a(8)));
                }
            } else if (a(2)) {
                return null;
            } else {
                return new o(new l(bVar.f4914b));
            }
        } else if (a(2)) {
            return null;
        } else {
            return new o(new d(false, bVar.f4914b));
        }
    }

    public DefaultTsPayloadReaderFactory(int i2, List<Format> list) {
        this.f4821a = i2;
        if (!a(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.a(null, n.W, 0, null));
        }
        this.f4822b = list;
    }

    private s a(u.b bVar) {
        int i2;
        String str;
        if (a(32)) {
            return new s(this.f4822b);
        }
        q qVar = new q(bVar.f4916d);
        List<Format> list = this.f4822b;
        while (qVar.a() > 0) {
            int x = qVar.x();
            int c2 = qVar.c() + qVar.x();
            if (x == 134) {
                list = new ArrayList<>();
                int x2 = qVar.x() & 31;
                for (int i3 = 0; i3 < x2; i3++) {
                    String b2 = qVar.b(3);
                    int x3 = qVar.x();
                    if ((x3 & 128) != 0) {
                        i2 = x3 & 63;
                        str = n.X;
                    } else {
                        str = n.W;
                        i2 = 1;
                    }
                    list.add(Format.a((String) null, str, (String) null, -1, 0, b2, i2, (DrmInitData) null));
                    qVar.f(2);
                }
            }
            qVar.e(c2);
        }
        return new s(list);
    }

    private boolean a(int i2) {
        return (i2 & this.f4821a) != 0;
    }
}
