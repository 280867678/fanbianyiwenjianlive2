package androidx.appcompat.app;

import androidx.annotation.Nullable;
import androidx.appcompat.c.b;

/* compiled from: AppCompatCallback.java */
/* loaded from: classes.dex */
public interface d {
    void onSupportActionModeFinished(b bVar);

    void onSupportActionModeStarted(b bVar);

    @Nullable
    b onWindowStartingSupportActionMode(b.a aVar);
}
