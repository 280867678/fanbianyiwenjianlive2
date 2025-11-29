package com.uuzuche.lib_zxing.decoding;

import android.content.Intent;
import android.net.Uri;
import com.google.zxing.BarcodeFormat;
import com.uuzuche.lib_zxing.decoding.C16580f;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;
import java.util.regex.Pattern;

/* renamed from: com.uuzuche.lib_zxing.decoding.a */
/* loaded from: classes5.dex */
public class C16573a {

    /* renamed from: e */
    private static final Pattern f52070e = Pattern.compile(C16737c.f52602r);

    /* renamed from: a */
    public static final Vector<BarcodeFormat> f52066a = new Vector<>(5);

    /* renamed from: b */
    public static final Vector<BarcodeFormat> f52067b = new Vector<>(f52066a.size() + 4);

    /* renamed from: c */
    public static final Vector<BarcodeFormat> f52068c = new Vector<>(1);

    /* renamed from: d */
    public static final Vector<BarcodeFormat> f52069d = new Vector<>(1);

    static {
        f52066a.add(BarcodeFormat.UPC_A);
        f52066a.add(BarcodeFormat.UPC_E);
        f52066a.add(BarcodeFormat.EAN_13);
        f52066a.add(BarcodeFormat.EAN_8);
        f52067b.addAll(f52066a);
        f52067b.add(BarcodeFormat.CODE_39);
        f52067b.add(BarcodeFormat.CODE_93);
        f52067b.add(BarcodeFormat.CODE_128);
        f52067b.add(BarcodeFormat.ITF);
        f52068c.add(BarcodeFormat.QR_CODE);
        f52069d.add(BarcodeFormat.DATA_MATRIX);
    }

    private C16573a() {
    }

    /* renamed from: a */
    static Vector<BarcodeFormat> m22327a(Intent intent) {
        String stringExtra = intent.getStringExtra(C16580f.C16582b.f52090c);
        return m22325a(stringExtra != null ? Arrays.asList(f52070e.split(stringExtra)) : null, intent.getStringExtra(C16580f.C16582b.f52089b));
    }

    /* renamed from: a */
    static Vector<BarcodeFormat> m22326a(Uri uri) {
        List<String> queryParameters = uri.getQueryParameters(C16580f.C16582b.f52090c);
        if (!(queryParameters == null || queryParameters.size() != 1 || queryParameters.get(0) == null)) {
            queryParameters = Arrays.asList(f52070e.split(queryParameters.get(0)));
        }
        return m22325a(queryParameters, uri.getQueryParameter(C16580f.C16582b.f52089b));
    }

    /* renamed from: a */
    private static Vector<BarcodeFormat> m22325a(Iterable<String> iterable, String str) {
        if (iterable != null) {
            Vector<BarcodeFormat> vector = new Vector<>();
            try {
                for (String str2 : iterable) {
                    vector.add(BarcodeFormat.valueOf(str2));
                }
                return vector;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str == null) {
            return null;
        }
        if (C16580f.C16582b.f52092e.equals(str)) {
            return f52066a;
        }
        if (C16580f.C16582b.f52094g.equals(str)) {
            return f52068c;
        }
        if (C16580f.C16582b.f52095h.equals(str)) {
            return f52069d;
        }
        if (C16580f.C16582b.f52093f.equals(str)) {
            return f52067b;
        }
        return null;
    }
}
