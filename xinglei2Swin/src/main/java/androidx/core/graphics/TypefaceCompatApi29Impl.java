package androidx.core.graphics;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.provider.FontsContractCompat.FontInfo;
import java.io.InputStream;

@RequiresApi(29)
@RestrictTo({Scope.LIBRARY_GROUP})
public class TypefaceCompatApi29Impl extends TypefaceCompatBaseImpl {
    protected FontInfo findBestInfo(FontInfo[] fontInfoArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    protected Typeface createFromInputStream(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @androidx.annotation.Nullable
    public android.graphics.Typeface createFromFontInfo(android.content.Context r11, @androidx.annotation.Nullable android.os.CancellationSignal r12, @androidx.annotation.NonNull androidx.core.provider.FontsContractCompat.FontInfo[] r13, int r14) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r11 = r11.getContentResolver();
        r0 = r13.length;
        r1 = 0;
        r2 = 0;
        r4 = r1;
        r3 = 0;
    L_0x0009:
        r5 = 1;
        if (r3 >= r0) goto L_0x0063;
    L_0x000c:
        r6 = r13[r3];
        r7 = r6.getUri();	 Catch:{ IOException -> 0x0060 }
        r8 = "r";	 Catch:{ IOException -> 0x0060 }
        r7 = r11.openFileDescriptor(r7, r8, r12);	 Catch:{ IOException -> 0x0060 }
        if (r7 != 0) goto L_0x0020;	 Catch:{ IOException -> 0x0060 }
    L_0x001a:
        if (r7 == 0) goto L_0x0060;	 Catch:{ IOException -> 0x0060 }
    L_0x001c:
        r7.close();	 Catch:{ IOException -> 0x0060 }
        goto L_0x0060;
    L_0x0020:
        r8 = new android.graphics.fonts.Font$Builder;	 Catch:{ all -> 0x0054 }
        r8.<init>(r7);	 Catch:{ all -> 0x0054 }
        r9 = r6.getWeight();	 Catch:{ all -> 0x0054 }
        r8 = r8.setWeight(r9);	 Catch:{ all -> 0x0054 }
        r9 = r6.isItalic();	 Catch:{ all -> 0x0054 }
        if (r9 == 0) goto L_0x0034;	 Catch:{ all -> 0x0054 }
    L_0x0033:
        goto L_0x0035;	 Catch:{ all -> 0x0054 }
    L_0x0034:
        r5 = 0;	 Catch:{ all -> 0x0054 }
    L_0x0035:
        r5 = r8.setSlant(r5);	 Catch:{ all -> 0x0054 }
        r6 = r6.getTtcIndex();	 Catch:{ all -> 0x0054 }
        r5 = r5.setTtcIndex(r6);	 Catch:{ all -> 0x0054 }
        r5 = r5.build();	 Catch:{ all -> 0x0054 }
        if (r4 != 0) goto L_0x004e;	 Catch:{ all -> 0x0054 }
    L_0x0047:
        r6 = new android.graphics.fonts.FontFamily$Builder;	 Catch:{ all -> 0x0054 }
        r6.<init>(r5);	 Catch:{ all -> 0x0054 }
        r4 = r6;	 Catch:{ all -> 0x0054 }
        goto L_0x0051;	 Catch:{ all -> 0x0054 }
    L_0x004e:
        r4.addFont(r5);	 Catch:{ all -> 0x0054 }
    L_0x0051:
        if (r7 == 0) goto L_0x0060;
    L_0x0053:
        goto L_0x001c;
    L_0x0054:
        r5 = move-exception;
        if (r7 == 0) goto L_0x005f;
    L_0x0057:
        r7.close();	 Catch:{ all -> 0x005b }
        goto L_0x005f;
    L_0x005b:
        r6 = move-exception;
        r5.addSuppressed(r6);	 Catch:{ IOException -> 0x0060 }
    L_0x005f:
        throw r5;	 Catch:{ IOException -> 0x0060 }
    L_0x0060:
        r3 = r3 + 1;
        goto L_0x0009;
    L_0x0063:
        if (r4 != 0) goto L_0x0066;
    L_0x0065:
        return r1;
    L_0x0066:
        r11 = new android.graphics.fonts.FontStyle;
        r12 = r14 & 1;
        if (r12 == 0) goto L_0x006f;
    L_0x006c:
        r12 = 700; // 0x2bc float:9.81E-43 double:3.46E-321;
        goto L_0x0071;
    L_0x006f:
        r12 = 400; // 0x190 float:5.6E-43 double:1.976E-321;
    L_0x0071:
        r13 = r14 & 2;
        if (r13 == 0) goto L_0x0076;
    L_0x0075:
        r2 = 1;
    L_0x0076:
        r11.<init>(r12, r2);
        r12 = new android.graphics.Typeface$CustomFallbackBuilder;
        r13 = r4.build();
        r12.<init>(r13);
        r11 = r12.setStyle(r11);
        r11 = r11.build();
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromFontInfo(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[], int):android.graphics.Typeface");
    }

    @androidx.annotation.Nullable
    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context r9, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r10, android.content.res.Resources r11, int r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r9 = r10.getEntries();
        r10 = r9.length;
        r0 = 0;
        r1 = 0;
        r3 = r0;
        r2 = 0;
    L_0x0009:
        r4 = 1;
        if (r2 >= r10) goto L_0x004e;
    L_0x000c:
        r5 = r9[r2];
        r6 = new android.graphics.fonts.Font$Builder;	 Catch:{ IOException -> 0x004b }
        r7 = r5.getResourceId();	 Catch:{ IOException -> 0x004b }
        r6.<init>(r11, r7);	 Catch:{ IOException -> 0x004b }
        r7 = r5.getWeight();	 Catch:{ IOException -> 0x004b }
        r6 = r6.setWeight(r7);	 Catch:{ IOException -> 0x004b }
        r7 = r5.isItalic();	 Catch:{ IOException -> 0x004b }
        if (r7 == 0) goto L_0x0026;	 Catch:{ IOException -> 0x004b }
    L_0x0025:
        goto L_0x0027;	 Catch:{ IOException -> 0x004b }
    L_0x0026:
        r4 = 0;	 Catch:{ IOException -> 0x004b }
    L_0x0027:
        r4 = r6.setSlant(r4);	 Catch:{ IOException -> 0x004b }
        r6 = r5.getTtcIndex();	 Catch:{ IOException -> 0x004b }
        r4 = r4.setTtcIndex(r6);	 Catch:{ IOException -> 0x004b }
        r5 = r5.getVariationSettings();	 Catch:{ IOException -> 0x004b }
        r4 = r4.setFontVariationSettings(r5);	 Catch:{ IOException -> 0x004b }
        r4 = r4.build();	 Catch:{ IOException -> 0x004b }
        if (r3 != 0) goto L_0x0048;	 Catch:{ IOException -> 0x004b }
    L_0x0041:
        r5 = new android.graphics.fonts.FontFamily$Builder;	 Catch:{ IOException -> 0x004b }
        r5.<init>(r4);	 Catch:{ IOException -> 0x004b }
        r3 = r5;	 Catch:{ IOException -> 0x004b }
        goto L_0x004b;	 Catch:{ IOException -> 0x004b }
    L_0x0048:
        r3.addFont(r4);	 Catch:{ IOException -> 0x004b }
    L_0x004b:
        r2 = r2 + 1;
        goto L_0x0009;
    L_0x004e:
        if (r3 != 0) goto L_0x0051;
    L_0x0050:
        return r0;
    L_0x0051:
        r9 = new android.graphics.fonts.FontStyle;
        r10 = r12 & 1;
        if (r10 == 0) goto L_0x005a;
    L_0x0057:
        r10 = 700; // 0x2bc float:9.81E-43 double:3.46E-321;
        goto L_0x005c;
    L_0x005a:
        r10 = 400; // 0x190 float:5.6E-43 double:1.976E-321;
    L_0x005c:
        r11 = r12 & 2;
        if (r11 == 0) goto L_0x0061;
    L_0x0060:
        r1 = 1;
    L_0x0061:
        r9.<init>(r10, r1);
        r10 = new android.graphics.Typeface$CustomFallbackBuilder;
        r11 = r3.build();
        r10.<init>(r11);
        r9 = r10.setStyle(r9);
        r9 = r9.build();
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromFontFamilyFilesResourceEntry(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, android.content.res.Resources, int):android.graphics.Typeface");
    }

    @androidx.annotation.Nullable
    public android.graphics.Typeface createFromResourcesFontFile(android.content.Context r1, android.content.res.Resources r2, int r3, java.lang.String r4, int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = new android.graphics.fonts.FontFamily$Builder;	 Catch:{ IOException -> 0x0035 }
        r4 = new android.graphics.fonts.Font$Builder;	 Catch:{ IOException -> 0x0035 }
        r4.<init>(r2, r3);	 Catch:{ IOException -> 0x0035 }
        r2 = r4.build();	 Catch:{ IOException -> 0x0035 }
        r1.<init>(r2);	 Catch:{ IOException -> 0x0035 }
        r1 = r1.build();	 Catch:{ IOException -> 0x0035 }
        r2 = new android.graphics.fonts.FontStyle;
        r3 = r5 & 1;
        if (r3 == 0) goto L_0x001b;
    L_0x0018:
        r3 = 700; // 0x2bc float:9.81E-43 double:3.46E-321;
        goto L_0x001d;
    L_0x001b:
        r3 = 400; // 0x190 float:5.6E-43 double:1.976E-321;
    L_0x001d:
        r4 = r5 & 2;
        if (r4 == 0) goto L_0x0023;
    L_0x0021:
        r4 = 1;
        goto L_0x0024;
    L_0x0023:
        r4 = 0;
    L_0x0024:
        r2.<init>(r3, r4);
        r3 = new android.graphics.Typeface$CustomFallbackBuilder;
        r3.<init>(r1);
        r1 = r3.setStyle(r2);
        r1 = r1.build();
        return r1;
    L_0x0035:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi29Impl.createFromResourcesFontFile(android.content.Context, android.content.res.Resources, int, java.lang.String, int):android.graphics.Typeface");
    }
}
