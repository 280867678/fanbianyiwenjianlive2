package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* loaded from: classes2.dex */
public class GetIdListener implements StateListener {

    /* renamed from: a */
    public final TaskCompletionSource<String> f27550a;

    public GetIdListener(TaskCompletionSource<String> taskCompletionSource) {
        this.f27550a = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.StateListener
    /* renamed from: a */
    public boolean mo15561a(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.m15528l() && !persistedInstallationEntry.m15529k() && !persistedInstallationEntry.m15531i()) {
            return false;
        }
        this.f27550a.m21884b((TaskCompletionSource<String>) persistedInstallationEntry.mo15536d());
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    /* renamed from: a */
    public boolean mo15560a(PersistedInstallationEntry persistedInstallationEntry, Exception exc) {
        return false;
    }
}
