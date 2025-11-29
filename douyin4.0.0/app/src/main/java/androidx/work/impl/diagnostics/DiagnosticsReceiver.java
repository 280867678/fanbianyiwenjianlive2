package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import androidx.work.impl.workers.DiagnosticsWorker;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final String f9773a = Logger.m34417a("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        if (intent != null) {
            Logger.m34419a().mo34415b(f9773a, "Requesting diagnostics", new Throwable[0]);
            try {
                WorkManager.m34390a(context).m34386a((WorkRequest) OneTimeWorkRequest.m34411a(DiagnosticsWorker.class));
            } catch (IllegalStateException e) {
                Logger.m34419a().mo34412e(f9773a, "WorkManager is not initialized", e);
            }
        }
    }
}
