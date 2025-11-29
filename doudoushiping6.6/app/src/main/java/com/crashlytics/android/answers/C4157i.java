package com.crashlytics.android.answers;

import android.annotation.SuppressLint;
import android.content.Context;
import io.fabric.sdk.android.services.p463c.AbstractC17602d;
import io.fabric.sdk.android.services.p463c.C17603e;

/* renamed from: com.crashlytics.android.answers.i */
/* loaded from: classes2.dex */
class C4157i {

    /* renamed from: a */
    static final String f12153a = "settings";

    /* renamed from: b */
    static final String f12154b = "analytics_launched";

    /* renamed from: c */
    private final AbstractC17602d f12155c;

    /* renamed from: a */
    public static C4157i m56771a(Context context) {
        return new C4157i(new C17603e(context, f12153a));
    }

    C4157i(AbstractC17602d dVar) {
        this.f12155c = dVar;
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: a */
    public void m56772a() {
        AbstractC17602d dVar = this.f12155c;
        dVar.mo17929a(dVar.mo17928b().putBoolean(f12154b, true));
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: b */
    public boolean m56770b() {
        return this.f12155c.mo17930a().getBoolean(f12154b, false);
    }
}
