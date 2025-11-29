package p006b.p028g.p029d;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.core.content.p005d.C0469c;
import java.io.IOException;
import java.io.InputStream;
import p006b.p028g.p035i.C1052b;

/* renamed from: b.g.d.i */
/* loaded from: classes.dex */
public class C1035i extends C1036j {
    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: b */
    public Typeface mo23017b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m25645a = c0471b.m25645a();
        int length = m25645a.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            C0469c.C0472c c0472c = m25645a[i3];
            try {
                Font.Builder weight = new Font.Builder(resources, c0472c.m25643b()).setWeight(c0472c.m25640e());
                if (!c0472c.m25639f()) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(c0472c.m25642c()).setFontVariationSettings(c0472c.m25641d()).build();
                if (builder == null) {
                    builder = new FontFamily.Builder(build);
                } else {
                    builder.addFont(build);
                }
            } catch (IOException unused) {
            }
            i3++;
        }
        if (builder == null) {
            return null;
        }
        int i5 = (i & 1) != 0 ? 700 : 400;
        if ((i & 2) != 0) {
            i2 = 1;
        }
        return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(i5, i2)).build();
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: c */
    public Typeface mo23016c(Context context, CancellationSignal cancellationSignal, C1052b.C1058f[] c1058fArr, int i) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        int length = c1058fArr.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            C1052b.C1058f c1058f = c1058fArr[i3];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(c1058f.m22957c(), "r", cancellationSignal);
            } catch (IOException unused) {
            }
            if (openFileDescriptor != null) {
                Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(c1058f.m22956d());
                if (!c1058f.m22955e()) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(c1058f.m22958b()).build();
                if (builder == null) {
                    builder = new FontFamily.Builder(build);
                } else {
                    builder.addFont(build);
                }
            } else if (openFileDescriptor == null) {
                i3++;
            }
            openFileDescriptor.close();
            i3++;
        }
        if (builder == null) {
            return null;
        }
        int i5 = (i & 1) != 0 ? 700 : 400;
        if ((i & 2) != 0) {
            i2 = 1;
        }
        return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(i5, i2)).build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: d */
    public Typeface mo23015d(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: e */
    public Typeface mo23014e(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: h */
    public C1052b.C1058f mo23011h(C1052b.C1058f[] c1058fArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
