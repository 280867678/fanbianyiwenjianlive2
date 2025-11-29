package com.google.android.exoplayer2.extractor.p202f;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.f.e */
/* loaded from: classes4.dex */
public final class C6147e implements AbstractC6177w.AbstractC6180c {

    /* renamed from: a */
    public static final int f18529a = 1;

    /* renamed from: b */
    public static final int f18530b = 2;

    /* renamed from: c */
    public static final int f18531c = 4;

    /* renamed from: d */
    public static final int f18532d = 8;

    /* renamed from: e */
    public static final int f18533e = 16;

    /* renamed from: f */
    public static final int f18534f = 32;

    /* renamed from: g */
    private static final int f18535g = 134;

    /* renamed from: h */
    private final int f18536h;

    /* renamed from: i */
    private final List<Format> f18537i;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.f.e$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6148a {
    }

    public C6147e() {
        this(0);
    }

    public C6147e(int i) {
        this(i, Collections.emptyList());
    }

    public C6147e(int i, List<Format> list) {
        this.f18536h = i;
        if (!m50420a(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.m51139a(null, C6828n.f22556W, 0, null));
        }
        this.f18537i = list;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w.AbstractC6180c
    /* renamed from: a */
    public SparseArray<AbstractC6177w> mo50328a() {
        return new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6177w.AbstractC6180c
    /* renamed from: a */
    public AbstractC6177w mo50327a(int i, AbstractC6177w.C6179b bVar) {
        if (i == 2) {
            return new C6164p(new C6152i());
        }
        if (i == 3 || i == 4) {
            return new C6164p(new C6162n(bVar.f18853b));
        }
        if (i != 15) {
            if (i != 17) {
                if (i == 21) {
                    return new C6164p(new C6160l());
                }
                if (i != 27) {
                    if (i == 36) {
                        return new C6164p(new C6158k(m50419a(bVar)));
                    }
                    if (i == 89) {
                        return new C6164p(new C6150g(bVar.f18854c));
                    }
                    if (i != 138) {
                        if (i != 129) {
                            if (i != 130) {
                                if (i != 134) {
                                    if (i != 135) {
                                        return null;
                                    }
                                } else if (m50420a(16)) {
                                    return null;
                                } else {
                                    return new C6169s(new C6171u());
                                }
                            }
                        }
                        return new C6164p(new C6143b(bVar.f18853b));
                    }
                    return new C6164p(new C6149f(bVar.f18853b));
                } else if (m50420a(4)) {
                    return null;
                } else {
                    return new C6164p(new C6154j(m50419a(bVar), m50420a(1), m50420a(8)));
                }
            } else if (m50420a(2)) {
                return null;
            } else {
                return new C6164p(new C6161m(bVar.f18853b));
            }
        } else if (m50420a(2)) {
            return null;
        } else {
            return new C6164p(new C6146d(false, bVar.f18853b));
        }
    }

    /* renamed from: a */
    private C6170t m50419a(AbstractC6177w.C6179b bVar) {
        int i;
        String str;
        if (m50420a(32)) {
            return new C6170t(this.f18537i);
        }
        C6836r rVar = new C6836r(bVar.f18855d);
        List<Format> list = this.f18537i;
        while (rVar.m47599b() > 0) {
            int h = rVar.m47588h();
            int d = rVar.m47595d() + rVar.m47588h();
            if (h == 134) {
                list = new ArrayList<>();
                int h2 = rVar.m47588h() & 31;
                for (int i2 = 0; i2 < h2; i2++) {
                    String e = rVar.m47592e(3);
                    int h3 = rVar.m47588h();
                    if ((h3 & 128) != 0) {
                        i = h3 & 63;
                        str = C6828n.f22557X;
                    } else {
                        str = C6828n.f22556W;
                        i = 1;
                    }
                    list.add(Format.m51129a((String) null, str, (String) null, -1, 0, e, i, (DrmInitData) null));
                    rVar.m47594d(2);
                }
            }
            rVar.m47596c(d);
        }
        return new C6170t(list);
    }

    /* renamed from: a */
    private boolean m50420a(int i) {
        return (i & this.f18536h) != 0;
    }
}
