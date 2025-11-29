package com.flurry.sdk;

import com.flurry.sdk.AbstractC1254fm;
import com.flurry.sdk.C1222ex;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.flurry.sdk.fr */
/* loaded from: classes.dex */
public abstract class AbstractC1264fr extends C1232f implements AbstractC1254fm {

    /* renamed from: a */
    public AbstractC1254fm f2857a;

    /* renamed from: e */
    public volatile int f2858e;

    /* renamed from: f */
    public Queue<AbstractC1397jq> f2859f = new ConcurrentLinkedQueue();

    /* renamed from: g */
    public AbstractC1256fn f2860g;

    /* renamed from: com.flurry.sdk.fr$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C12651 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2861a = new int[EnumC1269b.m19405a().length];

        static {
            try {
                f2861a[EnumC1269b.f2865a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2861a[EnumC1269b.f2869e - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2861a[EnumC1269b.f2866b - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2861a[EnumC1269b.f2867c - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2861a[EnumC1269b.f2868d - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.flurry.sdk.fr$a */
    /* loaded from: classes.dex */
    public class C1266a implements AbstractC1256fn {
        public C1266a() {
        }

        @Override // com.flurry.sdk.AbstractC1256fn
        /* renamed from: a */
        public final void mo19406a() {
            AbstractC1264fr.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fr.a.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    AbstractC1264fr.this.m19408d();
                    AbstractC1264fr frVar = AbstractC1264fr.this;
                    frVar.f2858e = EnumC1269b.f2868d;
                    frVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fr.a.1.1
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            AbstractC1256fn fnVar = AbstractC1264fr.this.f2860g;
                            if (fnVar != null) {
                                fnVar.mo19406a();
                            }
                        }
                    });
                }
            });
        }

        public /* synthetic */ C1266a(AbstractC1264fr frVar, byte b) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: com.flurry.sdk.fr$b */
    /* loaded from: classes.dex */
    public static final class EnumC1269b extends Enum<EnumC1269b> {

        /* renamed from: a */
        public static final int f2865a = 1;

        /* renamed from: b */
        public static final int f2866b = 2;

        /* renamed from: c */
        public static final int f2867c = 3;

        /* renamed from: d */
        public static final int f2868d = 4;

        /* renamed from: e */
        public static final int f2869e = 5;

        /* renamed from: f */
        public static final /* synthetic */ int[] f2870f = {f2865a, f2866b, f2867c, f2868d, f2869e};

        /* renamed from: a */
        public static int[] m19405a() {
            return (int[]) f2870f.clone();
        }
    }

    public AbstractC1264fr(String str, AbstractC1254fm fmVar) {
        super(str, C1222ex.m19477a(C1222ex.EnumC1224a.CORE));
        this.f2858e = EnumC1269b.f2865a;
        this.f2857a = fmVar;
        this.f2858e = EnumC1269b.f2866b;
    }

    /* renamed from: a */
    public abstract void mo19415a(AbstractC1397jq jqVar);

    /* renamed from: a_ */
    public void mo19414a_() {
    }

    @Override // com.flurry.sdk.AbstractC1254fm
    /* renamed from: c */
    public final AbstractC1254fm.EnumC1255a mo19409c(AbstractC1397jq jqVar) {
        AbstractC1254fm.EnumC1255a aVar = AbstractC1254fm.EnumC1255a.ERROR;
        int i = C12651.f2861a[this.f2858e - 1];
        if (i == 1 || i == 2) {
            return aVar;
        }
        if (i == 3 || i == 4) {
            AbstractC1254fm.EnumC1255a aVar2 = AbstractC1254fm.EnumC1255a.DEFERRED;
            this.f2859f.add(jqVar);
            C1150cy.m19609a(4, "StreamingCoreModule", "Adding frame to deferred queue:" + jqVar.mo19322e());
            return aVar2;
        } else if (i != 5) {
            return aVar;
        } else {
            AbstractC1254fm.EnumC1255a aVar3 = AbstractC1254fm.EnumC1255a.QUEUED;
            mo19415a(jqVar);
            return aVar3;
        }
    }

    /* renamed from: c */
    public void mo19410c() {
    }

    /* renamed from: d */
    public final void m19407d(AbstractC1397jq jqVar) {
        AbstractC1254fm fmVar = this.f2857a;
        if (fmVar != null) {
            AbstractC1254fm.EnumC1255a c = fmVar.mo19409c(jqVar);
            C1150cy.m19609a(4, "StreamingCoreModule", "Enqueue message status for module: " + this.f2857a + " is: " + c);
        }
    }

    @Override // com.flurry.sdk.AbstractC1254fm
    /* renamed from: a */
    public final void mo19417a(AbstractC1256fn fnVar) {
        this.f2858e = EnumC1269b.f2867c;
        this.f2860g = fnVar;
        mo19414a_();
        AbstractC1254fm fmVar = this.f2857a;
        if (fmVar != null) {
            fmVar.mo19417a(new C1266a(this, (byte) 0));
            return;
        }
        if (fnVar != null) {
            fnVar.mo19406a();
        }
        this.f2858e = EnumC1269b.f2868d;
    }

    /* renamed from: b */
    public AbstractC1254fm.EnumC1255a mo19411b(AbstractC1397jq jqVar) {
        AbstractC1254fm.EnumC1255a aVar = AbstractC1254fm.EnumC1255a.ERROR;
        AbstractC1254fm fmVar = this.f2857a;
        return fmVar != null ? fmVar.mo19411b(jqVar) : aVar;
    }

    /* renamed from: d */
    public final void m19408d() {
        while (this.f2859f.peek() != null) {
            AbstractC1397jq poll = this.f2859f.poll();
            C1150cy.m19609a(4, "StreamingCoreModule", "Processing deferred message status for module: " + poll.mo19322e());
            mo19415a(poll);
        }
    }

    @Override // com.flurry.sdk.AbstractC1254fm
    /* renamed from: b */
    public final void mo19413b() {
        mo19410c();
        AbstractC1254fm fmVar = this.f2857a;
        if (fmVar != null) {
            fmVar.mo19413b();
        }
    }
}
