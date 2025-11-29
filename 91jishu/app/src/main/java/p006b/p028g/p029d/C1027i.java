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
import p006b.p028g.p035i.C1044b;

/* renamed from: b.g.d.i */
/* loaded from: classes.dex */
public class C1027i extends C1028j {
    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: b */
    public Typeface mo21972b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m24610a = c0471b.m24610a();
        int length = m24610a.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            C0469c.C0472c c0472c = m24610a[i3];
            try {
                Font.Builder weight = new Font.Builder(resources, c0472c.m24608b()).setWeight(c0472c.m24605e());
                if (!c0472c.m24604f()) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(c0472c.m24607c()).setFontVariationSettings(c0472c.m24606d()).build();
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

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: c */
    public Typeface mo21971c(Context context, CancellationSignal cancellationSignal, C1044b.C1050f[] c1050fArr, int i) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        int length = c1050fArr.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            C1044b.C1050f c1050f = c1050fArr[i3];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(c1050f.m21912c(), "r", cancellationSignal);
            } catch (IOException unused) {
            }
            if (openFileDescriptor != null) {
                Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(c1050f.m21911d());
                if (!c1050f.m21910e()) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(c1050f.m21913b()).build();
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
    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: d */
    public Typeface mo21970d(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: e */
    public Typeface mo21969e(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: h */
    public C1044b.C1050f mo21966h(C1044b.C1050f[] c1050fArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
