package tencent.p339k5;

import java.util.ArrayList;
import java.util.List;
import tencent.p060b9.C1049h;
import tencent.p060b9.C1050i;
import tencent.p060b9.CharMatcher;

/* renamed from: tencent.k5.k */
/* loaded from: classes.dex */
public final class SefReader {

    /* renamed from: d */
    public static final C1050i f12512d = new C1050i(new C1049h(new CharMatcher.C1045b(':')));

    /* renamed from: e */
    public static final C1050i f12513e = new C1050i(new C1049h(new CharMatcher.C1045b('*')));

    /* renamed from: a */
    public final List<C2840a> f12514a = new ArrayList();

    /* renamed from: b */
    public int f12515b = 0;

    /* renamed from: c */
    public int f12516c;

    /* compiled from: SefReader.java */
    /* renamed from: tencent.k5.k$a */
    /* loaded from: classes.dex */
    public static final class C2840a {

        /* renamed from: a */
        public final long f12517a;

        /* renamed from: b */
        public final int f12518b;

        public C2840a(int i, long j, int i2) {
            this.f12517a = j;
            this.f12518b = i2;
        }
    }
}
