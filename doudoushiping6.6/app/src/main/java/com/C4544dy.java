package com;

import android.net.Uri;
import android.text.TextUtils;
import arm.xa;
import java.io.File;

/* compiled from: ۢۢۖۖۖۖۖۖۖۖۖۢۢۢۢۖۖۢۢۖۖۢۖۢۢۖۢۢۢۢ */
/* renamed from: com.dy */
/* loaded from: classes6.dex */
public class C4544dy<Data> implements xa<String, Data> {

    /* renamed from: a */
    public final xa<Uri, Data> f13214a;

    public C4544dy(xa<Uri, Data> xaVar) {
        this.f13214a = xaVar;
    }

    /* renamed from: a */
    public C11437rQ m55443a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri;
        File file;
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            uri = null;
        } else {
            if (str.charAt(0) == '/') {
                file = new File(str);
            } else {
                uri = Uri.parse(str);
                if (uri.getScheme() == null) {
                    file = new File(str);
                }
            }
            uri = Uri.fromFile(file);
        }
        if (uri == null || !this.f13214a.m68453a(uri)) {
            return null;
        }
        return this.f13214a.m68452a(uri, i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m55444a(Object obj) {
        String str = (String) obj;
        return true;
    }
}
