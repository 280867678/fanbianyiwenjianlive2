package com;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import arm.q6;
import arm.t7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۢۖۢۢۖۖۢۢۖۢۢۢۖۢۢۢۢۖۢۢۢۖۢۖۖۖۖۢۖۢ */
/* renamed from: com.eS */
/* loaded from: classes6.dex */
public class C4565eS implements t7<InputStream> {

    /* renamed from: a */
    public final Uri f13270a;

    /* renamed from: b */
    public final C5907go f13271b;

    /* renamed from: c */
    public InputStream f13272c;

    public C4565eS(Uri uri, C5907go goVar) {
        this.f13270a = uri;
        this.f13271b = goVar;
    }

    /* renamed from: a */
    public static C4565eS m55410a(Context context, Uri uri, AbstractC4562eP ePVar) {
        return new C4565eS(uri, new C5907go(ComponentCallbacks2C7966jp.m43692a(context).f26029d.m42198a(), ePVar, ComponentCallbacks2C7966jp.m43692a(context).f26030e, context.getContentResolver()));
    }

    /* renamed from: a */
    public Class<InputStream> m55411a() {
        return InputStream.class;
    }

    /* renamed from: a */
    public void m55409a(q6 q6Var, t7.a<? super InputStream> aVar) {
        try {
            InputStream e = m55405e();
            this.f13272c = e;
            aVar.m68462a(e);
        } catch (FileNotFoundException e2) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            aVar.m68463a(e2);
        }
    }

    /* renamed from: b */
    public void m55408b() {
        InputStream inputStream = this.f13272c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public void m55407c() {
    }

    /* renamed from: d */
    public EnumC4534do m55406d() {
        return EnumC4534do.LOCAL;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        if (r6 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        if (r6 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0022: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:12:0x0022 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.InputStream m55405e() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4565eS.m55405e():java.io.InputStream");
    }
}
