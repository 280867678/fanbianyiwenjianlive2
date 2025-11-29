package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.UUID;

/* renamed from: androidx.work.g */
/* loaded from: classes.dex */
public interface ForegroundUpdater {
    @NonNull
    /* renamed from: a */
    ListenableFuture<Void> mo34440a(@NonNull Context context, @NonNull UUID uuid, @NonNull ForegroundInfo fVar);
}
