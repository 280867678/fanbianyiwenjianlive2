package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.UUID;

/* renamed from: androidx.work.n */
/* loaded from: classes.dex */
public interface ProgressUpdater {
    @NonNull
    /* renamed from: a */
    ListenableFuture<Void> mo34401a(@NonNull Context context, @NonNull UUID uuid, @NonNull Data dVar);
}
