package com.kwai.adclient.kscommerciallogger;

import com.kwai.adclient.kscommerciallogger.model.c;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwai.adclient.kscommerciallogger.kwai.a f3812a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwai.adclient.kscommerciallogger.kwai.b f3813b;
    private JSONObject c;
    private boolean d;
    private boolean e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwai.adclient.kscommerciallogger.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static final class C0325a {

        /* renamed from: a  reason: collision with root package name */
        private static a f3814a;

        public static a a() {
            if (f3814a == null) {
                f3814a = new a((byte) 0);
            }
            return f3814a;
        }
    }

    private a() {
        this.d = false;
        this.e = false;
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    public static a a() {
        return C0325a.a();
    }

    private void a(com.kwai.adclient.kscommerciallogger.kwai.a aVar, com.kwai.adclient.kscommerciallogger.kwai.b bVar, JSONObject jSONObject, boolean z, boolean z2) {
        this.f3812a = aVar;
        this.f3813b = bVar;
        this.c = jSONObject;
        this.d = z;
        this.e = true;
    }

    private void b(c cVar) {
        com.kwai.adclient.kscommerciallogger.kwai.a aVar = this.f3812a;
        if (aVar != null) {
            String d = cVar.d();
            String str = cVar.b() == null ? "" : cVar.b().value;
            if (cVar.c() != null) {
                String str2 = cVar.c().value;
            }
            if (cVar.e() != null) {
                cVar.e().a();
            }
            cVar.h();
            b.a(cVar.f());
            b.a(cVar.g());
            aVar.a(d, str);
        }
    }

    public final void a(com.kwai.adclient.kscommerciallogger.kwai.a aVar, com.kwai.adclient.kscommerciallogger.kwai.b bVar, JSONObject jSONObject, boolean z) {
        a(aVar, bVar, null, z, true);
    }

    public final void a(c cVar) {
        if (cVar == null) {
            this.f3812a.b("KSCommercialLogger", "rl rtLog is null please check it");
            return;
        }
        b(cVar);
        com.kwai.adclient.kscommerciallogger.kwai.b bVar = this.f3813b;
        if (bVar == null) {
            return;
        }
        bVar.a(cVar.a(), cVar.toString());
    }

    public final JSONObject b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean d() {
        return this.e;
    }
}
