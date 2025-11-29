package androidx.media;

import android.media.VolumeProvider;
import androidx.annotation.RequiresApi;

/* compiled from: VolumeProviderCompatApi21.java */
@RequiresApi(21)
/* loaded from: classes.dex */
class m {

    /* compiled from: VolumeProviderCompatApi21.java */
    /* loaded from: classes.dex */
    static class a extends VolumeProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f1508a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i, int i2, int i3, b bVar) {
            super(i, i2, i3);
            this.f1508a = bVar;
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i) {
            this.f1508a.b(i);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i) {
            this.f1508a.a(i);
        }
    }

    /* compiled from: VolumeProviderCompatApi21.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(int i);

        void b(int i);
    }

    private m() {
    }

    public static Object a(int i, int i2, int i3, b bVar) {
        return new a(i, i2, i3, bVar);
    }

    public static void a(Object obj, int i) {
        ((VolumeProvider) obj).setCurrentVolume(i);
    }
}
