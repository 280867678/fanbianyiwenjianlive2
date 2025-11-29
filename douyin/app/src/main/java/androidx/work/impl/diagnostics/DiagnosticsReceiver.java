package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.j;
import androidx.work.k;
import androidx.work.q;
import androidx.work.s;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2219a = j.a("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        if (intent != null) {
            j.a().a(f2219a, "Requesting diagnostics", new Throwable[0]);
            try {
                q.a(context).a((s) k.a(DiagnosticsWorker.class));
            } catch (IllegalStateException e) {
                j.a().b(f2219a, "WorkManager is not initialized", e);
            }
        }
    }
}
