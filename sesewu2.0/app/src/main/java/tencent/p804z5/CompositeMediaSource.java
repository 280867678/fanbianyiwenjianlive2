package tencent.p804z5;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p681v6.C5817h0;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MaskingMediaSource;
import tencent.p804z5.MediaSourceEventListener;

/* renamed from: tencent.z5.q */
/* loaded from: classes.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* renamed from: g */
    public final HashMap<T, C7164b<T>> f27196g = new HashMap<>();

    /* renamed from: h */
    public Handler f27197h;

    /* renamed from: i */
    public TransferListener f27198i;

    /* JADX WARN: Field signature parse error: a
    jadx.core.utils.exceptions.JadxRuntimeException: Can't parse type: TT at position 1 ('T'), unexpected: T
    	at jadx.core.dex.nodes.parser.SignatureParser.consumeType(SignatureParser.java:169)
    	at jadx.core.dex.visitors.SignatureProcessor.parseFieldSignature(SignatureProcessor.java:83)
    	at jadx.core.dex.visitors.SignatureProcessor.visit(SignatureProcessor.java:33)
     */
    /* compiled from: CompositeMediaSource.java */
    /* renamed from: tencent.z5.q$a */
    /* loaded from: classes.dex */
    public final class C7163a implements MediaSourceEventListener, DrmSessionEventListener {

        /* renamed from: a */
        public final Object f27199a;

        /* renamed from: b */
        public MediaSourceEventListener.C7138a f27200b;

        /* renamed from: c */
        public DrmSessionEventListener.C1030a f27201c;

        /* JADX WARN: Failed to parse method signature: (TT)V
        jadx.core.utils.exceptions.JadxRuntimeException: Can't parse type: (TT)V at position 2 ('T'), unexpected: T
        	at jadx.core.dex.nodes.parser.SignatureParser.consumeType(SignatureParser.java:169)
        	at jadx.core.dex.nodes.parser.SignatureParser.consumeMethodArgs(SignatureParser.java:318)
        	at jadx.core.dex.visitors.SignatureProcessor.parseMethodSignature(SignatureProcessor.java:109)
        	at jadx.core.dex.visitors.SignatureProcessor.visit(SignatureProcessor.java:36)
         */
        public C7163a(Object obj) {
            this.f27200b = CompositeMediaSource.this.m265t(null);
            this.f27201c = CompositeMediaSource.this.m266s(null);
            this.f27199a = obj;
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: a */
        public void mo246a(int i, AbstractC7134d0.C7135a aVar) {
            m240g(i, aVar);
            this.f27201c.m9757b();
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: b */
        public void mo245b(int i, AbstractC7134d0.C7135a aVar, Exception exc) {
            m240g(i, aVar);
            this.f27201c.m9754e(exc);
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: c */
        public void mo244c(int i, AbstractC7134d0.C7135a aVar) {
            m240g(i, aVar);
            this.f27201c.m9758a();
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: d */
        public void mo243d(int i, AbstractC7134d0.C7135a aVar, int i2) {
            m240g(i, aVar);
            this.f27201c.m9755d(i2);
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: e */
        public void mo242e(int i, AbstractC7134d0.C7135a aVar) {
            m240g(i, aVar);
            this.f27201c.m9753f();
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: f */
        public void mo241f(int i, AbstractC7134d0.C7135a aVar) {
            m240g(i, aVar);
            this.f27201c.m9756c();
        }

        /* renamed from: g */
        public final boolean m240g(int i, AbstractC7134d0.C7135a aVar) {
            AbstractC7134d0.C7135a aVar2;
            if (aVar != null) {
                CompositeMediaSource qVar = CompositeMediaSource.this;
                Object obj = this.f27199a;
                MaskingMediaSource zVar = (MaskingMediaSource) qVar;
                Objects.requireNonNull(zVar);
                Void r1 = (Void) obj;
                Object obj2 = aVar.f26999a;
                Object obj3 = zVar.f27235n.f27242d;
                if (obj3 != null && obj3.equals(obj2)) {
                    obj2 = MaskingMediaSource.C7168a.f27240e;
                }
                aVar2 = aVar.m358b(obj2);
            } else {
                aVar2 = null;
            }
            Objects.requireNonNull(CompositeMediaSource.this);
            MediaSourceEventListener.C7138a aVar3 = this.f27200b;
            if (aVar3.f27011a != i || !C6958m0.m628a(aVar3.f27012b, aVar2)) {
                this.f27200b = CompositeMediaSource.this.f27162c.m339r(i, aVar2, 0L);
            }
            DrmSessionEventListener.C1030a aVar4 = this.f27201c;
            if (aVar4.f5850a == i && C6958m0.m628a(aVar4.f5851b, aVar2)) {
                return true;
            }
            this.f27201c = new DrmSessionEventListener.C1030a(CompositeMediaSource.this.f27163d.f5852c, i, aVar2);
            return true;
        }

        /* renamed from: h */
        public final MediaLoadData m239h(MediaLoadData a0Var) {
            CompositeMediaSource qVar = CompositeMediaSource.this;
            long j = a0Var.f26987f;
            Objects.requireNonNull(qVar);
            CompositeMediaSource qVar2 = CompositeMediaSource.this;
            long j2 = a0Var.f26988g;
            Objects.requireNonNull(qVar2);
            return (j == a0Var.f26987f && j2 == a0Var.f26988g) ? a0Var : new MediaLoadData(a0Var.f26982a, a0Var.f26983b, a0Var.f26984c, a0Var.f26985d, a0Var.f26986e, j, j2);
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onDownstreamFormatChanged(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
            m240g(i, aVar);
            this.f27200b.m354c(m239h(a0Var));
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadCanceled(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
            m240g(i, aVar);
            this.f27200b.m351f(xVar, m239h(a0Var));
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadCompleted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
            m240g(i, aVar);
            this.f27200b.m348i(xVar, m239h(a0Var));
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadError(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
            m240g(i, aVar);
            this.f27200b.m345l(xVar, m239h(a0Var), iOException, z);
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadStarted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
            m240g(i, aVar);
            this.f27200b.m342o(xVar, m239h(a0Var));
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onUpstreamDiscarded(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
            m240g(i, aVar);
            this.f27200b.m340q(m239h(a0Var));
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: tencent.z5.q$b */
    /* loaded from: classes.dex */
    public static final class C7164b<T> {

        /* renamed from: a */
        public final AbstractC7134d0 f27202a;

        /* renamed from: b */
        public final AbstractC7134d0.AbstractC7136b f27203b;

        /* renamed from: c */
        public final CompositeMediaSource<T>.C7163a f27204c;

        public C7164b(AbstractC7134d0 d0Var, AbstractC7134d0.AbstractC7136b bVar, CompositeMediaSource<T>.C7163a aVar) {
            this.f27202a = d0Var;
            this.f27203b = bVar;
            this.f27204c = aVar;
        }
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: u */
    public void mo249u() {
        for (C7164b<T> bVar : this.f27196g.values()) {
            bVar.f27202a.mo267q(bVar.f27203b);
        }
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: v */
    public void mo248v() {
        for (C7164b<T> bVar : this.f27196g.values()) {
            bVar.f27202a.mo271i(bVar.f27203b);
        }
    }

    /* renamed from: z */
    public final void m247z(T t, AbstractC7134d0 d0Var) {
        C5817h0.m2460f(!this.f27196g.containsKey(null));
        AbstractC7134d0.AbstractC7136b aVar = new AbstractC7134d0.AbstractC7136b() { // from class: tencent.z5.a
            /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
            /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
            @Override // tencent.p804z5.AbstractC7134d0.AbstractC7136b
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void mo357a(tencent.p804z5.AbstractC7134d0 r11, tencent.p679v4.Timeline r12) {
                /*
                    Method dump skipped, instructions count: 227
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p804z5.C7129a.mo357a(tencent.z5.d0, tencent.v4.z1):void");
            }
        };
        C7163a aVar2 = new C7163a(null);
        this.f27196g.put(null, new C7164b<>(d0Var, aVar, aVar2));
        Handler handler = this.f27197h;
        Objects.requireNonNull(handler);
        d0Var.mo269m(handler, aVar2);
        Handler handler2 = this.f27197h;
        Objects.requireNonNull(handler2);
        d0Var.mo274b(handler2, aVar2);
        d0Var.mo272h(aVar, this.f27198i);
        if (!(!this.f27161b.isEmpty())) {
            d0Var.mo267q(aVar);
        }
    }
}
