package com.flurry.sdk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ag extends m<ak> {

    /* renamed from: a  reason: collision with root package name */
    public ak f1443a;

    /* renamed from: b  reason: collision with root package name */
    public q f1444b;

    /* renamed from: g  reason: collision with root package name */
    public AtomicBoolean f1448g = new AtomicBoolean(false);

    /* renamed from: h  reason: collision with root package name */
    public o<r> f1449h = new o<r>() { // from class: com.flurry.sdk.ag.5
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(r rVar) {
            ag.this.b();
            ag.a(rVar);
        }
    };

    /* renamed from: d  reason: collision with root package name */
    public ai f1445d = new ai();

    /* renamed from: e  reason: collision with root package name */
    public af f1446e = new af();

    /* renamed from: f  reason: collision with root package name */
    public ae f1447f = new ae();

    /* renamed from: com.flurry.sdk.ag$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends eb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ o f1452a;

        public AnonymousClass3(o oVar) {
            this.f1452a = oVar;
        }

        @Override // com.flurry.sdk.eb
        public final void a() throws Exception {
            this.f1452a.a(ag.this.f1443a.b());
        }
    }

    public ag(q qVar) {
        super("IdProvider");
        this.f1443a = null;
        this.f1444b = qVar;
        this.f1443a = new ak();
        this.f1444b.subscribe(this.f1449h);
    }

    public final void b() {
        runAsync(new eb() { // from class: com.flurry.sdk.ag.4
            /* JADX WARN: Can't wrap try/catch for region: R(19:2|62|3|(1:5)(1:6)|7|(1:9)|10|(1:12)|64|15|(4:17|(1:19)(1:20)|21|(8:23|(1:33)|66|36|(5:38|(1:40)(1:41)|42|(3:44|(1:46)(2:47|(1:49)(1:50))|51)(1:52)|53)|(1:55)|58|(2:60|61)(1:68))(3:24|(3:26|(1:28)|29)|30))|31|(0)|66|36|(0)|(0)|58|(0)(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x01c8, code lost:
                r2 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x01c9, code lost:
                com.flurry.sdk.cy.a(6, "IdProvider", "Error Fetching Install Id - " + r2.getLocalizedMessage());
                com.flurry.sdk.be.a();
                com.flurry.sdk.be.a("Error fetching Install Id", "Exception happened during fetching Install Id", r2);
             */
            /* JADX WARN: Removed duplicated region for block: B:33:0x012f A[Catch: Exception -> 0x0139, TRY_LEAVE, TryCatch #1 {Exception -> 0x0139, blocks: (B:15:0x009e, B:17:0x00aa, B:20:0x00c8, B:21:0x00d2, B:24:0x00d9, B:26:0x00e3, B:28:0x00ed, B:29:0x0126, B:30:0x0129, B:31:0x012b, B:33:0x012f), top: B:64:0x009e }] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0162 A[Catch: Exception -> 0x01c8, TryCatch #2 {Exception -> 0x01c8, blocks: (B:36:0x0159, B:38:0x0162, B:40:0x0168, B:41:0x016b, B:42:0x016d, B:44:0x0177, B:47:0x018c, B:49:0x019b, B:50:0x01ac, B:51:0x01b0, B:53:0x01b6, B:55:0x01ba), top: B:66:0x0159 }] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x01ba A[Catch: Exception -> 0x01c8, TRY_LEAVE, TryCatch #2 {Exception -> 0x01c8, blocks: (B:36:0x0159, B:38:0x0162, B:40:0x0168, B:41:0x016b, B:42:0x016d, B:44:0x0177, B:47:0x018c, B:49:0x019b, B:50:0x01ac, B:51:0x01b0, B:53:0x01b6, B:55:0x01ba), top: B:66:0x0159 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01f7  */
            /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
            @Override // com.flurry.sdk.eb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void a() {
                /*
                    Method dump skipped, instructions count: 515
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.ag.AnonymousClass4.a():void");
            }
        });
    }

    public final boolean c() {
        boolean z = this.f1448g.get();
        ak akVar = this.f1443a;
        return z && (akVar != null && akVar.a() != null && this.f1443a.a().size() > 0);
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1444b.unsubscribe(this.f1449h);
    }

    @Override // com.flurry.sdk.m
    public final void start() {
        runAsync(new eb() { // from class: com.flurry.sdk.ag.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                ag.this.f1445d.a();
            }
        });
        runAsync(new eb() { // from class: com.flurry.sdk.ag.2
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                be.a();
                be.b("IdProvider: Provider start", Collections.emptyMap());
                ag.this.b();
            }
        });
    }

    @Override // com.flurry.sdk.m
    public final void subscribe(o<ak> oVar) {
        super.subscribe(oVar);
    }

    public final ak a() {
        return this.f1443a;
    }

    public final void a(al alVar, String str) {
        if (alVar.f1481g >= 1001) {
            this.f1443a.a(alVar, str);
            b();
        }
    }

    public final void a(Map<al, String> map) {
        boolean z = false;
        for (Map.Entry<al, String> entry : map.entrySet()) {
            if (entry.getKey().f1481g >= 1001) {
                z = true;
                this.f1443a.a(entry.getKey(), entry.getValue());
            }
        }
        if (z) {
            b();
        }
    }

    public static /* synthetic */ void a(r rVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("previous_state", rVar.f2345a.name());
        hashMap.put("current_state", rVar.f2346b.name());
        be.a();
        be.b("IdProvider: App State Change", hashMap);
    }
}
