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
import androidx.core.content.p005d.C0458c;
import java.io.IOException;
import java.io.InputStream;
import p006b.p028g.p035i.C1026b;

/* renamed from: b.g.d.i */
/* loaded from: classes.dex */
public class C1009i extends C1010j {
    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: b */
    public Typeface mo5816b(Context context, C0458c.C0460b c0460b, Resources resources, int i) {
        C0458c.C0461c[] mo2686a = c0460b.mo2686a();
        int length = mo2686a.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            C0458c.C0461c c0461c = mo2686a[i3];
            try {
                Font.Builder weight = new Font.Builder(resources, c0461c.mo2688b()).setWeight(c0461c.mo2691e());
                if (!c0461c.mo2692f()) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(c0461c.mo2689c()).setFontVariationSettings(c0461c.mo2690d()).build();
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

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: c */
    public Typeface mo5817c(Context context, CancellationSignal cancellationSignal, C1026b.C1032f[] c1032fArr, int i) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        int length = c1032fArr.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            C1026b.C1032f c1032f = c1032fArr[i3];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(c1032f.mo5859c(), "r", cancellationSignal);
            } catch (IOException unused) {
            }
            if (openFileDescriptor != null) {
                Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(c1032f.mo5860d());
                if (!c1032f.mo5861e()) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(c1032f.mo5858b()).build();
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
    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: d */
    public Typeface mo5827d(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: e */
    public Typeface mo5819e(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: h */
    public C1026b.C1032f mo5828h(C1026b.C1032f[] c1032fArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
