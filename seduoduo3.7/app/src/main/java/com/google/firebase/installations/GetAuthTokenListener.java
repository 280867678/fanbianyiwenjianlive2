package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* loaded from: classes2.dex */
public class GetAuthTokenListener implements StateListener {

    /* renamed from: a */
    public final Utils f27548a;

    /* renamed from: b */
    public final TaskCompletionSource<InstallationTokenResult> f27549b;

    @Override // com.google.firebase.installations.StateListener
    /* renamed from: a */
    public boolean mo15561a(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.m15529k() || this.f27548a.m15558a(persistedInstallationEntry)) {
            return false;
        }
        this.f27549b.m21886a((TaskCompletionSource<InstallationTokenResult>) InstallationTokenResult.m15572a().mo15566a(persistedInstallationEntry.mo15539b()).mo15565b(persistedInstallationEntry.mo15537c()).mo15567a(persistedInstallationEntry.mo15532h()).mo15568a());
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    /* renamed from: a */
    public boolean mo15560a(PersistedInstallationEntry persistedInstallationEntry, Exception exc) {
        if (!persistedInstallationEntry.m15531i() && !persistedInstallationEntry.m15530j() && !persistedInstallationEntry.m15528l()) {
            return false;
        }
        this.f27549b.m21885b(exc);
        return true;
    }
}
