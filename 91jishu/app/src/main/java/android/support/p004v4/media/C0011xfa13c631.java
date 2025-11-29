package android.support.p004v4.media;

import android.os.Bundle;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.util.Log;
import p000a.p001a.p002a.p003a.C0003b;

/* renamed from: android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver */
/* loaded from: classes.dex */
class C0011xfa13c631 extends C0003b {

    /* renamed from: d */
    private final Bundle f8d;

    /* renamed from: e */
    private final AbstractC0019a f9e;

    @Override // p000a.p001a.p002a.p003a.C0003b
    /* renamed from: l */
    protected void mo26555l(int i, Bundle bundle) {
        if (this.f9e == null) {
            return;
        }
        MediaSessionCompat.m26535a(bundle);
        if (i == -1) {
            throw null;
        }
        if (i == 0) {
            throw null;
        }
        if (i == 1) {
            throw null;
        }
        Log.w("MediaBrowserCompat", "Unknown result code: " + i + " (extras=" + this.f8d + ", resultData=" + bundle + ")");
    }
}
