package androidx.media;

import android.media.VolumeProvider;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* renamed from: androidx.media.m */
/* loaded from: classes.dex */
class VolumeProviderCompatApi21 {

    /* compiled from: VolumeProviderCompatApi21.java */
    /* renamed from: androidx.media.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC0783a {
        /* renamed from: a */
        void mo33129a(int i);

        /* renamed from: b */
        void mo33128b(int i);
    }

    /* renamed from: a */
    public static Object m33131a(int i, int i2, int i3, final AbstractC0783a aVar) {
        return new VolumeProvider(i, i2, i3) { // from class: androidx.media.m.1
            @Override // android.media.VolumeProvider
            public void onSetVolumeTo(int i4) {
                aVar.mo33129a(i4);
            }

            @Override // android.media.VolumeProvider
            public void onAdjustVolume(int i4) {
                aVar.mo33128b(i4);
            }
        };
    }

    /* renamed from: a */
    public static void m33130a(Object obj, int i) {
        ((VolumeProvider) obj).setCurrentVolume(i);
    }

    private VolumeProviderCompatApi21() {
    }
}
