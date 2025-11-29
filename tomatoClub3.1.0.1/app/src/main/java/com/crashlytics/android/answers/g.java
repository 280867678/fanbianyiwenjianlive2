package com.crashlytics.android.answers;

import android.annotation.SuppressLint;
import android.content.Context;

/* compiled from: AnswersPreferenceManager.java */
/* loaded from: classes.dex */
class g {
    private final tr a;

    g(tr trVar) {
        this.a = trVar;
    }

    public static g a(Context context) {
        return new g(new ur(context, "settings"));
    }

    @SuppressLint({"CommitPrefEdits"})
    public void b() {
        tr trVar = this.a;
        trVar.a(trVar.a().putBoolean("analytics_launched", true));
    }

    @SuppressLint({"CommitPrefEdits"})
    public boolean a() {
        return this.a.get().getBoolean("analytics_launched", false);
    }
}
