package com;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import arm.q6;
import arm.t7;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: ۢۢۢۢۖۖۖۖۖۖۖۢۖۢۢۖۖۖۢۖۖۖۢۢۢۢۢۢۢۖ */
/* renamed from: com.pD */
/* loaded from: classes6.dex */
public class C11207pD implements t7<File> {

    /* renamed from: c */
    public static final String[] f38349c = {"_data"};

    /* renamed from: a */
    public final Context f38350a;

    /* renamed from: b */
    public final Uri f38351b;

    public C11207pD(Context context, Uri uri) {
        this.f38350a = context;
        this.f38351b = uri;
    }

    /* renamed from: a */
    public Class<File> m34243a() {
        return File.class;
    }

    /* renamed from: a */
    public void m34242a(q6 q6Var, t7.a<? super File> aVar) {
        Cursor query = this.f38350a.getContentResolver().query(this.f38351b, f38349c, null, null, null);
        String str = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    str = query.getString(query.getColumnIndexOrThrow("_data"));
                }
            } finally {
                query.close();
            }
        }
        if (TextUtils.isEmpty(str)) {
            StringBuilder a = C7565hQ.m44562a("Failed to find file path for: ");
            a.append(this.f38351b);
            aVar.m68463a(new FileNotFoundException(a.toString()));
            return;
        }
        aVar.m68462a(new File(str));
    }

    /* renamed from: b */
    public void m34241b() {
    }

    /* renamed from: c */
    public void m34240c() {
    }

    /* renamed from: d */
    public EnumC4534do m34239d() {
        return EnumC4534do.LOCAL;
    }
}
