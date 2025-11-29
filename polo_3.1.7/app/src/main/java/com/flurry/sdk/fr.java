package com.flurry.sdk;

import com.flurry.sdk.ex;
import com.flurry.sdk.fm;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public abstract class fr extends f implements fm {

    /* renamed from: a  reason: collision with root package name */
    public fm f2055a;

    /* renamed from: e  reason: collision with root package name */
    public volatile int f2056e;

    /* renamed from: f  reason: collision with root package name */
    public Queue<jq> f2057f = new ConcurrentLinkedQueue();

    /* renamed from: g  reason: collision with root package name */
    public fn f2058g;

    /* renamed from: com.flurry.sdk.fr$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2059a = new int[b.a().length];

        static {
            try {
                f2059a[b.f2063a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2059a[b.f2067e - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2059a[b.f2064b - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2059a[b.f2065c - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2059a[b.f2066d - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class a implements fn {
        public a() {
        }

        @Override // com.flurry.sdk.fn
        public final void a() {
            fr.this.runAsync(new eb() { // from class: com.flurry.sdk.fr.a.1
                @Override // com.flurry.sdk.eb
                public final void a() {
                    fr.this.d();
                    fr frVar = fr.this;
                    frVar.f2056e = b.f2066d;
                    frVar.runAsync(new eb() { // from class: com.flurry.sdk.fr.a.1.1
                        @Override // com.flurry.sdk.eb
                        public final void a() {
                            fn fnVar = fr.this.f2058g;
                            if (fnVar != null) {
                                fnVar.a();
                            }
                        }
                    });
                }
            });
        }

        public /* synthetic */ a(fr frVar, byte b2) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    public static final class b extends Enum<b> {

        /* renamed from: a  reason: collision with root package name */
        public static final int f2063a = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final int f2064b = 2;

        /* renamed from: c  reason: collision with root package name */
        public static final int f2065c = 3;

        /* renamed from: d  reason: collision with root package name */
        public static final int f2066d = 4;

        /* renamed from: e  reason: collision with root package name */
        public static final int f2067e = 5;

        /* renamed from: f  reason: collision with root package name */
        public static final /* synthetic */ int[] f2068f = {f2063a, f2064b, f2065c, f2066d, f2067e};

        public static int[] a() {
            return (int[]) f2068f.clone();
        }
    }

    public fr(String str, fm fmVar) {
        super(str, ex.a(ex.a.CORE));
        this.f2056e = b.f2063a;
        this.f2055a = fmVar;
        this.f2056e = b.f2064b;
    }

    public abstract void a(jq jqVar);

    public void a_() {
    }

    @Override // com.flurry.sdk.fm
    public final fm.a c(jq jqVar) {
        fm.a aVar = fm.a.ERROR;
        int i2 = AnonymousClass1.f2059a[this.f2056e - 1];
        if (i2 == 1 || i2 == 2) {
            return aVar;
        }
        if (i2 == 3 || i2 == 4) {
            fm.a aVar2 = fm.a.DEFERRED;
            this.f2057f.add(jqVar);
            cy.a(4, "StreamingCoreModule", "Adding frame to deferred queue:" + jqVar.e());
            return aVar2;
        } else if (i2 != 5) {
            return aVar;
        } else {
            fm.a aVar3 = fm.a.QUEUED;
            a(jqVar);
            return aVar3;
        }
    }

    public void c() {
    }

    public final void d(jq jqVar) {
        fm fmVar = this.f2055a;
        if (fmVar != null) {
            fm.a c2 = fmVar.c(jqVar);
            cy.a(4, "StreamingCoreModule", "Enqueue message status for module: " + this.f2055a + " is: " + c2);
        }
    }

    @Override // com.flurry.sdk.fm
    public final void a(fn fnVar) {
        this.f2056e = b.f2065c;
        this.f2058g = fnVar;
        a_();
        fm fmVar = this.f2055a;
        if (fmVar != null) {
            fmVar.a(new a(this, (byte) 0));
            return;
        }
        if (fnVar != null) {
            fnVar.a();
        }
        this.f2056e = b.f2066d;
    }

    public fm.a b(jq jqVar) {
        fm.a aVar = fm.a.ERROR;
        fm fmVar = this.f2055a;
        return fmVar != null ? fmVar.b(jqVar) : aVar;
    }

    public final void d() {
        while (this.f2057f.peek() != null) {
            jq poll = this.f2057f.poll();
            cy.a(4, "StreamingCoreModule", "Processing deferred message status for module: " + poll.e());
            a(poll);
        }
    }

    @Override // com.flurry.sdk.fm
    public final void b() {
        c();
        fm fmVar = this.f2055a;
        if (fmVar != null) {
            fmVar.b();
        }
    }
}
