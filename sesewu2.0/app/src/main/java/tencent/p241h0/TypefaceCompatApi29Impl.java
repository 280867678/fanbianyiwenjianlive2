package tencent.p241h0;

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
import tencent.p210g0.C2068b;
import tencent.p210g0.C2069c;
import tencent.p365l0.C3011l;

/* renamed from: tencent.h0.g */
/* loaded from: classes.dex */
public class TypefaceCompatApi29Impl extends C2220i {
    @Override // tencent.p241h0.C2220i
    /* renamed from: a */
    public Typeface mo8365a(Context context, C2068b bVar, Resources resources, int i) {
        try {
            C2069c[] cVarArr = bVar.f9485a;
            int length = cVarArr.length;
            int i2 = 0;
            FontFamily.Builder builder = null;
            int i3 = 0;
            while (true) {
                int i4 = 1;
                if (i3 >= length) {
                    break;
                }
                C2069c cVar = cVarArr[i3];
                try {
                    Font.Builder weight = new Font.Builder(resources, cVar.f9491f).setWeight(cVar.f9487b);
                    if (!cVar.f9488c) {
                        i4 = 0;
                    }
                    Font build = weight.setSlant(i4).setTtcIndex(cVar.f9490e).setFontVariationSettings(cVar.f9489d).build();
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
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // tencent.p241h0.C2220i
    /* renamed from: b */
    public Typeface mo8364b(Context context, CancellationSignal cancellationSignal, C3011l[] lVarArr, int i) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = lVarArr.length;
            int i2 = 0;
            FontFamily.Builder builder = null;
            int i3 = 0;
            while (true) {
                int i4 = 1;
                if (i3 < length) {
                    C3011l lVar = lVarArr[i3];
                    try {
                        openFileDescriptor = contentResolver.openFileDescriptor(lVar.f13017a, "r", cancellationSignal);
                    } catch (IOException unused) {
                    }
                    if (openFileDescriptor != null) {
                        try {
                            Font.Builder weight = new Font.Builder(openFileDescriptor).setWeight(lVar.f13019c);
                            if (!lVar.f13020d) {
                                i4 = 0;
                            }
                            Font build = weight.setSlant(i4).setTtcIndex(lVar.f13018b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(build);
                            } else {
                                builder.addFont(build);
                            }
                        } catch (Throwable th) {
                            try {
                                openFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                            break;
                        }
                    } else if (openFileDescriptor == null) {
                        i3++;
                    }
                    openFileDescriptor.close();
                    i3++;
                } else if (builder == null) {
                    return null;
                } else {
                    int i5 = (i & 1) != 0 ? 700 : 400;
                    if ((i & 2) != 0) {
                        i2 = 1;
                    }
                    return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(i5, i2)).build();
                }
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // tencent.p241h0.C2220i
    /* renamed from: c */
    public Typeface mo8363c(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
