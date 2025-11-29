package com.flurry.sdk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.flurry.sdk.ag */
/* loaded from: classes.dex */
public final class C0989ag extends C1409m<C1003ak> {

    /* renamed from: a */
    public C1003ak f2202a;

    /* renamed from: b */
    public C1418q f2203b;

    /* renamed from: g */
    public AtomicBoolean f2207g = new AtomicBoolean(false);

    /* renamed from: h */
    public AbstractC1416o<C1422r> f2208h = new AbstractC1416o<C1422r>() { // from class: com.flurry.sdk.ag.5
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1422r rVar) {
            C0989ag.this.m19877b();
            C0989ag.m19879a(rVar);
        }
    };

    /* renamed from: d */
    public C1000ai f2204d = new C1000ai();

    /* renamed from: e */
    public C0987af f2205e = new C0987af();

    /* renamed from: f */
    public C0986ae f2206f = new C0986ae();

    /* renamed from: com.flurry.sdk.ag$3 */
    /* loaded from: classes.dex */
    public class C09923 extends AbstractRunnableC1204eb {

        /* renamed from: a */
        public final /* synthetic */ AbstractC1416o f2211a;

        public C09923(AbstractC1416o oVar) {
            this.f2211a = oVar;
        }

        @Override // com.flurry.sdk.AbstractRunnableC1204eb
        /* renamed from: a */
        public final void mo19295a() throws Exception {
            this.f2211a.mo19294a(C0989ag.this.f2202a.m19865b());
        }
    }

    public C0989ag(C1418q qVar) {
        super("IdProvider");
        this.f2202a = null;
        this.f2203b = qVar;
        this.f2202a = new C1003ak();
        this.f2203b.subscribe(this.f2208h);
    }

    /* renamed from: b */
    public final void m19877b() {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ag.4
            /* JADX WARN: Can't wrap try/catch for region: R(19:2|62|3|(1:5)(1:6)|7|(1:9)|10|(1:12)|64|15|(4:17|(1:19)(1:20)|21|(8:23|(1:33)|66|36|(5:38|(1:40)(1:41)|42|(3:44|(1:46)(2:47|(1:49)(1:50))|51)(1:52)|53)|(1:55)|58|(2:60|61)(1:68))(3:24|(3:26|(1:28)|29)|30))|31|(0)|66|36|(0)|(0)|58|(0)(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x01c8, code lost:
                r2 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x01c9, code lost:
                com.flurry.sdk.C1150cy.m19609a(6, "IdProvider", "Error Fetching Install Id - " + r2.getLocalizedMessage());
                com.flurry.sdk.C1050be.m19806a();
                com.flurry.sdk.C1050be.m19805a("Error fetching Install Id", "Exception happened during fetching Install Id", r2);
             */
            /* JADX WARN: Removed duplicated region for block: B:33:0x012f A[Catch: Exception -> 0x0139, TRY_LEAVE, TryCatch #1 {Exception -> 0x0139, blocks: (B:15:0x009e, B:17:0x00aa, B:20:0x00c8, B:21:0x00d2, B:24:0x00d9, B:26:0x00e3, B:28:0x00ed, B:29:0x0126, B:30:0x0129, B:31:0x012b, B:33:0x012f), top: B:64:0x009e }] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0162 A[Catch: Exception -> 0x01c8, TryCatch #2 {Exception -> 0x01c8, blocks: (B:36:0x0159, B:38:0x0162, B:40:0x0168, B:41:0x016b, B:42:0x016d, B:44:0x0177, B:47:0x018c, B:49:0x019b, B:50:0x01ac, B:51:0x01b0, B:53:0x01b6, B:55:0x01ba), top: B:66:0x0159 }] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x01ba A[Catch: Exception -> 0x01c8, TRY_LEAVE, TryCatch #2 {Exception -> 0x01c8, blocks: (B:36:0x0159, B:38:0x0162, B:40:0x0168, B:41:0x016b, B:42:0x016d, B:44:0x0177, B:47:0x018c, B:49:0x019b, B:50:0x01ac, B:51:0x01b0, B:53:0x01b6, B:55:0x01ba), top: B:66:0x0159 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01f7  */
            /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void mo19295a() {
                /*
                    Method dump skipped, instructions count: 515
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.C0989ag.C09934.mo19295a():void");
            }
        });
    }

    /* renamed from: c */
    public final boolean m19876c() {
        boolean z = this.f2207g.get();
        C1003ak akVar = this.f2202a;
        return z && (akVar != null && akVar.m19867a() != null && this.f2202a.m19867a().size() > 0);
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2203b.unsubscribe(this.f2208h);
    }

    @Override // com.flurry.sdk.C1409m
    public final void start() {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ag.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C0989ag.this.f2204d.m19875a();
            }
        });
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ag.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1050be.m19806a();
                C1050be.m19802b("IdProvider: Provider start", Collections.emptyMap());
                C0989ag.this.m19877b();
            }
        });
    }

    @Override // com.flurry.sdk.C1409m
    public final void subscribe(AbstractC1416o<C1003ak> oVar) {
        super.subscribe(oVar);
    }

    /* renamed from: a */
    public final C1003ak m19883a() {
        return this.f2202a;
    }

    /* renamed from: a */
    public final void m19880a(EnumC1004al alVar, String str) {
        if (alVar.f2240g >= 1001) {
            this.f2202a.m19866a(alVar, str);
            m19877b();
        }
    }

    /* renamed from: a */
    public final void m19878a(Map<EnumC1004al, String> map) {
        boolean z = false;
        for (Map.Entry<EnumC1004al, String> entry : map.entrySet()) {
            if (entry.getKey().f2240g >= 1001) {
                z = true;
                this.f2202a.m19866a(entry.getKey(), entry.getValue());
            }
        }
        if (z) {
            m19877b();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m19879a(C1422r rVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("previous_state", rVar.f3213a.name());
        hashMap.put("current_state", rVar.f3214b.name());
        C1050be.m19806a();
        C1050be.m19802b("IdProvider: App State Change", hashMap);
    }
}
