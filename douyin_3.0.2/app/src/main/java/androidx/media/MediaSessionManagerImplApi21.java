package androidx.media;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.media.MediaSessionManager;

@RequiresApi(21)
/* renamed from: androidx.media.j */
/* loaded from: classes.dex */
class MediaSessionManagerImplApi21 extends MediaSessionManagerImplBase {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManagerImplApi21(Context context) {
        super(context);
        this.f5915b = context;
    }

    @Override // androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.AbstractC0777a
    /* renamed from: a */
    public boolean mo33137a(@NonNull MediaSessionManager.AbstractC0779c cVar) {
        return m33139c(cVar) || super.mo33137a(cVar);
    }

    /* renamed from: c */
    private boolean m33139c(@NonNull MediaSessionManager.AbstractC0779c cVar) {
        return mo33138a().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.mo33133b(), cVar.mo33132c()) == 0;
    }
}
