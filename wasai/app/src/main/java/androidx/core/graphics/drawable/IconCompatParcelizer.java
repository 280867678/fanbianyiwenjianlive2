package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.support.p025v4.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2105a = aVar.m21675b(iconCompat.f2105a, 1);
        iconCompat.f2107c = aVar.m21670b(iconCompat.f2107c, 2);
        iconCompat.f2108d = aVar.m21674b((VersionedParcel) iconCompat.f2108d, 3);
        iconCompat.f2109e = aVar.m21675b(iconCompat.f2109e, 4);
        iconCompat.f2110f = aVar.m21675b(iconCompat.f2110f, 5);
        iconCompat.f2111g = (ColorStateList) aVar.m21674b((VersionedParcel) iconCompat.f2111g, 6);
        iconCompat.f2113j = aVar.m21671b(iconCompat.f2113j, 7);
        iconCompat.mo21689c();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel aVar) {
        aVar.m21677a(true, true);
        iconCompat.mo21690a(aVar.m21686a());
        aVar.m21685a(iconCompat.f2105a, 1);
        aVar.m21676a(iconCompat.f2107c, 2);
        aVar.m21684a(iconCompat.f2108d, 3);
        aVar.m21685a(iconCompat.f2109e, 4);
        aVar.m21685a(iconCompat.f2110f, 5);
        aVar.m21684a(iconCompat.f2111g, 6);
        aVar.m21679a(iconCompat.f2113j, 7);
    }
}
