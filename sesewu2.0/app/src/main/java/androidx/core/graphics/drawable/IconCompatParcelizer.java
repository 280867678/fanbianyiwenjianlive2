package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import java.nio.charset.Charset;
import java.util.Objects;
import tencent.p521q1.VersionedParcel;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f850a = aVar.m4803k(iconCompat.f850a, 1);
        byte[] bArr = iconCompat.f852c;
        if (aVar.mo4794i(2)) {
            bArr = aVar.mo4796g();
        }
        iconCompat.f852c = bArr;
        iconCompat.f853d = aVar.m4802m(iconCompat.f853d, 3);
        iconCompat.f854e = aVar.m4803k(iconCompat.f854e, 4);
        iconCompat.f855f = aVar.m4803k(iconCompat.f855f, 5);
        iconCompat.f856g = (ColorStateList) aVar.m4802m(iconCompat.f856g, 6);
        String str = iconCompat.f858i;
        if (aVar.mo4794i(7)) {
            str = aVar.mo4791n();
        }
        iconCompat.f858i = str;
        String str2 = iconCompat.f859j;
        if (aVar.mo4794i(8)) {
            str2 = aVar.mo4791n();
        }
        iconCompat.f859j = str2;
        iconCompat.f857h = PorterDuff.Mode.valueOf(iconCompat.f858i);
        switch (iconCompat.f850a) {
            case -1:
                Parcelable parcelable = iconCompat.f853d;
                if (parcelable != null) {
                    iconCompat.f851b = parcelable;
                    break;
                } else {
                    throw new IllegalArgumentException("Invalid icon");
                }
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f853d;
                if (parcelable2 == null) {
                    byte[] bArr2 = iconCompat.f852c;
                    iconCompat.f851b = bArr2;
                    iconCompat.f850a = 3;
                    iconCompat.f854e = 0;
                    iconCompat.f855f = bArr2.length;
                    break;
                } else {
                    iconCompat.f851b = parcelable2;
                    break;
                }
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f852c, Charset.forName("UTF-16"));
                iconCompat.f851b = str3;
                if (iconCompat.f850a == 2 && iconCompat.f859j == null) {
                    iconCompat.f859j = str3.split(":", -1)[0];
                    break;
                }
                break;
            case 3:
                iconCompat.f851b = iconCompat.f852c;
                break;
        }
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel aVar) {
        Objects.requireNonNull(aVar);
        iconCompat.f858i = iconCompat.f857h.name();
        switch (iconCompat.f850a) {
            case -1:
                iconCompat.f853d = (Parcelable) iconCompat.f851b;
                break;
            case 1:
            case 5:
                iconCompat.f853d = (Parcelable) iconCompat.f851b;
                break;
            case 2:
                iconCompat.f852c = ((String) iconCompat.f851b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f852c = (byte[]) iconCompat.f851b;
                break;
            case 4:
            case 6:
                iconCompat.f852c = iconCompat.f851b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f850a;
        if (-1 != i) {
            aVar.mo4790p(1);
            aVar.mo4786t(i);
        }
        byte[] bArr = iconCompat.f852c;
        if (bArr != null) {
            aVar.mo4790p(2);
            aVar.mo4788r(bArr);
        }
        Parcelable parcelable = iconCompat.f853d;
        if (parcelable != null) {
            aVar.mo4790p(3);
            aVar.mo4785u(parcelable);
        }
        int i2 = iconCompat.f854e;
        if (i2 != 0) {
            aVar.mo4790p(4);
            aVar.mo4786t(i2);
        }
        int i3 = iconCompat.f855f;
        if (i3 != 0) {
            aVar.mo4790p(5);
            aVar.mo4786t(i3);
        }
        ColorStateList colorStateList = iconCompat.f856g;
        if (colorStateList != null) {
            aVar.mo4790p(6);
            aVar.mo4785u(colorStateList);
        }
        String str = iconCompat.f858i;
        if (str != null) {
            aVar.mo4790p(7);
            aVar.mo4784v(str);
        }
        String str2 = iconCompat.f859j;
        if (str2 != null) {
            aVar.mo4790p(8);
            aVar.mo4784v(str2);
        }
    }
}
