package tencent.p734ws;

import java.io.Serializable;
import java.util.Objects;
import tencent.p610ss.C5383b;
import tencent.p703vs.DefaultConstructorMarker;

/* renamed from: tencent.ws.c */
/* loaded from: classes.dex */
public abstract class Random {

    /* renamed from: a */
    public static final C6306a f23944a = new C6306a(null);

    /* renamed from: b */
    public static final Random f23945b = new C6304b();

    /* compiled from: Random.kt */
    /* renamed from: tencent.ws.c$a */
    /* loaded from: classes.dex */
    public static final class C6306a extends Random implements Serializable {

        /* compiled from: Random.kt */
        /* renamed from: tencent.ws.c$a$a */
        /* loaded from: classes.dex */
        public static final class C6307a implements Serializable {

            /* renamed from: a */
            public static final C6307a f23946a = new C6307a();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return Random.f23944a;
            }
        }

        public C6306a() {
        }

        private final Object writeReplace() {
            return C6307a.f23946a;
        }

        @Override // tencent.p734ws.Random
        /* renamed from: a */
        public int mo1727a(int i) {
            return Random.f23945b.mo1727a(i);
        }

        public C6306a(DefaultConstructorMarker fVar) {
        }
    }

    static {
        Objects.requireNonNull(C5383b.f20414a);
    }

    /* renamed from: a */
    public abstract int mo1727a(int i);
}
