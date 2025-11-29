package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.AbstractC0812b;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC0812b abstractC0812b) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2812b = abstractC0812b.m22918p(iconCompat.f2812b, 1);
        iconCompat.f2814d = abstractC0812b.m22921j(iconCompat.f2814d, 2);
        iconCompat.f2815e = abstractC0812b.m22917r(iconCompat.f2815e, 3);
        iconCompat.f2816f = abstractC0812b.m22918p(iconCompat.f2816f, 4);
        iconCompat.f2817g = abstractC0812b.m22918p(iconCompat.f2817g, 5);
        iconCompat.f2818h = (ColorStateList) abstractC0812b.m22917r(iconCompat.f2818h, 6);
        iconCompat.f2820j = abstractC0812b.m22916t(iconCompat.f2820j, 7);
        iconCompat.m24559l();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC0812b abstractC0812b) {
        abstractC0812b.m22913x(true, true);
        iconCompat.m24558m(abstractC0812b.m22923f());
        int i = iconCompat.f2812b;
        if (-1 != i) {
            abstractC0812b.m22933F(i, 1);
        }
        byte[] bArr = iconCompat.f2814d;
        if (bArr != null) {
            abstractC0812b.m22935B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2815e;
        if (parcelable != null) {
            abstractC0812b.m22932H(parcelable, 3);
        }
        int i2 = iconCompat.f2816f;
        if (i2 != 0) {
            abstractC0812b.m22933F(i2, 4);
        }
        int i3 = iconCompat.f2817g;
        if (i3 != 0) {
            abstractC0812b.m22933F(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f2818h;
        if (colorStateList != null) {
            abstractC0812b.m22932H(colorStateList, 6);
        }
        String str = iconCompat.f2820j;
        if (str != null) {
            abstractC0812b.m22931J(str, 7);
        }
    }
}
