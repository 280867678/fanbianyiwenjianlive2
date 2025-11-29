package com.crashlytics.android.core;

import android.annotation.SuppressLint;
import io.fabric.sdk.android.services.p463c.AbstractC17602d;
import io.fabric.sdk.android.services.p463c.C17603e;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"CommitPrefEdits"})
/* renamed from: com.crashlytics.android.core.ak */
/* loaded from: classes2.dex */
public class C4200ak {

    /* renamed from: a */
    static final String f12304a = "always_send_reports_opt_in";

    /* renamed from: b */
    private static final boolean f12305b = false;

    /* renamed from: c */
    private static final String f12306c = "preferences_migration_complete";

    /* renamed from: d */
    private final AbstractC17602d f12307d;

    /* renamed from: e */
    private final C4287m f12308e;

    /* renamed from: a */
    public static C4200ak m56560a(AbstractC17602d dVar, C4287m mVar) {
        return new C4200ak(dVar, mVar);
    }

    public C4200ak(AbstractC17602d dVar, C4287m mVar) {
        this.f12307d = dVar;
        this.f12308e = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56559a(boolean z) {
        AbstractC17602d dVar = this.f12307d;
        dVar.mo17929a(dVar.mo17928b().putBoolean(f12304a, z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m56561a() {
        if (!this.f12307d.mo17930a().contains(f12306c)) {
            C17603e eVar = new C17603e(this.f12308e);
            if (!this.f12307d.mo17930a().contains(f12304a) && eVar.mo17930a().contains(f12304a)) {
                boolean z = eVar.mo17930a().getBoolean(f12304a, false);
                AbstractC17602d dVar = this.f12307d;
                dVar.mo17929a(dVar.mo17928b().putBoolean(f12304a, z));
            }
            AbstractC17602d dVar2 = this.f12307d;
            dVar2.mo17929a(dVar2.mo17928b().putBoolean(f12306c, true));
        }
        return this.f12307d.mo17930a().getBoolean(f12304a, false);
    }
}
