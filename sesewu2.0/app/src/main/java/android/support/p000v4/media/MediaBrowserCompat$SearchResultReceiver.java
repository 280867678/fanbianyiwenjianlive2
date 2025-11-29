package android.support.p000v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.p000v4.media.session.MediaSessionCompat;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p114d.ResultReceiver;

/* renamed from: android.support.v4.media.MediaBrowserCompat$SearchResultReceiver */
/* loaded from: classes.dex */
public class MediaBrowserCompat$SearchResultReceiver extends ResultReceiver {
    @Override // tencent.p114d.ResultReceiver
    /* renamed from: a */
    public void mo9303a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = MediaSessionCompat.m12552b(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
            throw null;
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        Objects.requireNonNull(parcelableArray);
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : parcelableArray) {
            arrayList.add((MediaBrowserCompat$MediaItem) parcelable);
        }
        throw null;
    }
}
