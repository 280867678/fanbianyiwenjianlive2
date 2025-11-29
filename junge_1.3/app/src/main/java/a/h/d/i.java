package a.h.d;

import a.h.c.b.c;
import a.h.c.b.d;
import a.h.g.e;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class i extends j {
    @Override // a.h.d.j
    public Typeface a(Context context, c cVar, Resources resources, int i) {
        d[] dVarArr = cVar.f774a;
        int length = dVarArr.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            d dVar = dVarArr[i3];
            try {
                Font.Builder weight = new Font.Builder(resources, dVar.f780f).setWeight(dVar.f776b);
                if (!dVar.f777c) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(dVar.f779e).setFontVariationSettings(dVar.f778d).build();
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

    @Override // a.h.d.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        int length = cVarArr.length;
        int i2 = 0;
        FontFamily.Builder builder = null;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= length) {
                break;
            }
            e.c cVar = cVarArr[i3];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(cVar.f839a, "r", cancellationSignal);
            } catch (IOException unused) {
            }
            if (openFileDescriptor != null) {
                Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(cVar.f841c);
                if (!cVar.f842d) {
                    i4 = 0;
                }
                Font build = weight.setSlant(i4).setTtcIndex(cVar.f840b).build();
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

    @Override // a.h.d.j
    public Typeface c(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // a.h.d.j
    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        try {
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(new Font.Builder(resources, i).build()).build()).setStyle(new FontStyle((i2 & 1) != 0 ? 700 : 400, (i2 & 2) != 0 ? 1 : 0)).build();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // a.h.d.j
    public e.c f(e.c[] cVarArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
