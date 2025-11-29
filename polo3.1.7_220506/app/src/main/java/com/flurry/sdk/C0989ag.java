package com.flurry.sdk;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.flurry.sdk.C1406k;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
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
            */
            public final void mo19295a() {
                byte[] bArr;
                C0987af afVar;
                String str;
                C0989ag.this.f2207g.set(false);
                C0989ag.this.f2204d.m19875a();
                byte[] bArr2 = null;
                try {
                    C0986ae aeVar = C0989ag.this.f2206f;
                    String b = C1241fe.m19449b("advertising_id", (String) null);
                    boolean z = !C1038b.m19815a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getBoolean(String.format(Locale.US, "com.flurry.sdk.%s", "ad_tracking_enabled"), false);
                    if (b != null) {
                        aeVar.f2196a = b;
                        aeVar.f2197b = z;
                    } else {
                        aeVar.m19888a();
                    }
                    final String str2 = C0989ag.this.f2206f.f2196a;
                    final boolean z2 = C0989ag.this.f2206f.f2197b;
                    if (!str2.isEmpty()) {
                        C0989ag.this.f2202a.m19866a(EnumC1004al.AndroidAdvertisingId, str2);
                        C0989ag.this.f2202a.f2232b = z2;
                    }
                    if (!C0989ag.this.f2206f.f2198d.get()) {
                        C0989ag.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ag.4.1
                            @Override // com.flurry.sdk.AbstractRunnableC1204eb
                            /* renamed from: a */
                            public final void mo19295a() throws Exception {
                                C0989ag.this.f2206f.m19888a();
                                boolean z3 = z2;
                                C0986ae aeVar2 = C0989ag.this.f2206f;
                                if (z3 != aeVar2.f2197b || !str2.equals(aeVar2.f2196a)) {
                                    C1050be.m19806a();
                                    C1050be.m19802b("IdProvider: Advertising Info update", Collections.emptyMap());
                                    C0989ag.this.m19877b();
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    C1150cy.m19609a(6, "IdProvider", "Error Fetching Ad Id - " + e.getLocalizedMessage());
                    C1050be.m19806a();
                    C1050be.m19805a("Error fetching Ad Id", "Exception happened during fetching Ad Id", e);
                }
                try {
                    afVar = C0989ag.this.f2205e;
                } catch (Exception e2) {
                    C1150cy.m19609a(6, "IdProvider", "Error Fetching Device Id - " + e2.getLocalizedMessage());
                    C1050be.m19806a();
                    C1050be.m19805a("Error fetching Device Id", "Exception happened during fetching Device Id", e2);
                }
                if (TextUtils.isEmpty(afVar.f2199a)) {
                    String string = Settings.Secure.getString(C1038b.m19815a().getContentResolver(), "android_id");
                    str = afVar.f2200b.contains(string.toLowerCase(Locale.US)) ? null : "AND".concat(String.valueOf(string));
                    if (!TextUtils.isEmpty(str)) {
                        if (str != null) {
                            C0989ag.this.f2202a.m19866a(EnumC1004al.DeviceId, str);
                        }
                        C1000ai aiVar = C0989ag.this.f2204d;
                        bArr = aiVar.f2224a;
                        if (bArr == null) {
                            C1406k.EnumC1407a aVar = Build.VERSION.SDK_INT < 23 ? C1406k.EnumC1407a.CRYPTO_ALGO_PADDING_5 : C1406k.EnumC1407a.CRYPTO_ALGO_PADDING_7;
                            byte[] a = aiVar.m19874a(aiVar.m19872b());
                            if (a == null) {
                                String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.ENGLISH);
                                if (!TextUtils.isEmpty(lowerCase)) {
                                    String replaceAll = lowerCase.replaceAll("[^a-f0-9]+", "");
                                    if (replaceAll.length() % 2 != 0) {
                                        C1150cy.m19609a(4, "InstallationIdProvider", "Input string must contain an even number of characters ".concat(String.valueOf(replaceAll)));
                                    } else {
                                        bArr2 = C1200dz.m19504c(replaceAll);
                                    }
                                }
                                aiVar.m19873a(bArr2, aVar);
                                bArr = bArr2;
                            } else {
                                bArr = a;
                            }
                            aiVar.f2224a = bArr;
                        }
                        if (bArr != null) {
                            C0989ag.this.f2202a.m19866a(EnumC1004al.AndroidInstallationId, Base64.encodeToString(bArr, 2));
                        }
                        C0989ag.this.f2207g.set(true);
                        if (!C0989ag.this.m19876c()) {
                            C0989ag agVar = C0989ag.this;
                            agVar.notifyObservers(agVar.f2202a.m19865b());
                            return;
                        }
                        return;
                    }
                    String a2 = C0987af.m19886a();
                    if (TextUtils.isEmpty(a2)) {
                        a2 = afVar.m19884b();
                        if (TextUtils.isEmpty(a2)) {
                            long doubleToLongBits = Double.doubleToLongBits(new SecureRandom().nextDouble()) + ((System.nanoTime() + (C1200dz.m19502e(C1197dx.m19522a(C1038b.m19815a())) * 37)) * 37);
                            a2 = "ID" + Long.toString(doubleToLongBits, 16);
                        }
                        C0987af.m19885a(a2);
                    }
                    afVar.f2199a = a2;
                }
                str = afVar.f2199a;
                if (str != null) {
                }
                C1000ai aiVar2 = C0989ag.this.f2204d;
                bArr = aiVar2.f2224a;
                if (bArr == null) {
                }
                if (bArr != null) {
                }
                C0989ag.this.f2207g.set(true);
                if (!C0989ag.this.m19876c()) {
                }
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
