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
        this.f7358b = context;
    }

    @Override // androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.AbstractC0903a
    /* renamed from: a */
    public boolean mo36835a(@NonNull MediaSessionManager.AbstractC0905c cVar) {
        return m36837c(cVar) || super.mo36835a(cVar);
    }

    /* renamed from: c */
    private boolean m36837c(@NonNull MediaSessionManager.AbstractC0905c cVar) {
        return mo36836a().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.mo36831b(), cVar.mo36830c()) == 0;
    }
}
