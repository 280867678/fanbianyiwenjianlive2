package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.AbstractC0819b;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC0819b abstractC0819b) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2812b = abstractC0819b.m23921p(iconCompat.f2812b, 1);
        iconCompat.f2814d = abstractC0819b.m23924j(iconCompat.f2814d, 2);
        iconCompat.f2815e = abstractC0819b.m23920r(iconCompat.f2815e, 3);
        iconCompat.f2816f = abstractC0819b.m23921p(iconCompat.f2816f, 4);
        iconCompat.f2817g = abstractC0819b.m23921p(iconCompat.f2817g, 5);
        iconCompat.f2818h = (ColorStateList) abstractC0819b.m23920r(iconCompat.f2818h, 6);
        iconCompat.f2820j = abstractC0819b.m23919t(iconCompat.f2820j, 7);
        iconCompat.m25594l();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC0819b abstractC0819b) {
        abstractC0819b.m23916x(true, true);
        iconCompat.m25593m(abstractC0819b.m23926f());
        int i = iconCompat.f2812b;
        if (-1 != i) {
            abstractC0819b.m23936F(i, 1);
        }
        byte[] bArr = iconCompat.f2814d;
        if (bArr != null) {
            abstractC0819b.m23938B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2815e;
        if (parcelable != null) {
            abstractC0819b.m23935H(parcelable, 3);
        }
        int i2 = iconCompat.f2816f;
        if (i2 != 0) {
            abstractC0819b.m23936F(i2, 4);
        }
        int i3 = iconCompat.f2817g;
        if (i3 != 0) {
            abstractC0819b.m23936F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f2818h;
        if (colorStateList != null) {
            abstractC0819b.m23935H(colorStateList, 6);
        }
        String str = iconCompat.f2820j;
        if (str != null) {
            abstractC0819b.m23934J(str, 7);
        }
    }
}
