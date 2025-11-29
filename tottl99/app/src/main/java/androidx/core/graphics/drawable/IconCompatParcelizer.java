package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.AbstractC0795b;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC0795b abstractC0795b) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2812b = abstractC0795b.mo4805p(iconCompat.f2812b, 1);
        iconCompat.f2814d = abstractC0795b.mo4799j(iconCompat.f2814d, 2);
        iconCompat.f2815e = abstractC0795b.mo4807r(iconCompat.f2815e, 3);
        iconCompat.f2816f = abstractC0795b.mo4805p(iconCompat.f2816f, 4);
        iconCompat.f2817g = abstractC0795b.mo4805p(iconCompat.f2817g, 5);
        iconCompat.f2818h = (ColorStateList) abstractC0795b.mo4807r(iconCompat.f2818h, 6);
        iconCompat.f2820j = abstractC0795b.mo4809t(iconCompat.f2820j, 7);
        iconCompat.mo2704l();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC0795b abstractC0795b) {
        abstractC0795b.mo4813x(true, true);
        iconCompat.mo2705m(abstractC0795b.mo4795f());
        int i = iconCompat.f2812b;
        if (-1 != i) {
            abstractC0795b.mo4785F(i, 1);
        }
        byte[] bArr = iconCompat.f2814d;
        if (bArr != null) {
            abstractC0795b.mo4781B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2815e;
        if (parcelable != null) {
            abstractC0795b.mo4787H(parcelable, 3);
        }
        int i2 = iconCompat.f2816f;
        if (i2 != 0) {
            abstractC0795b.mo4785F(i2, 4);
        }
        int i3 = iconCompat.f2817g;
        if (i3 != 0) {
            abstractC0795b.mo4785F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f2818h;
        if (colorStateList != null) {
            abstractC0795b.mo4787H(colorStateList, 6);
        }
        String str = iconCompat.f2820j;
        if (str != null) {
            abstractC0795b.mo4789J(str, 7);
        }
    }
}
