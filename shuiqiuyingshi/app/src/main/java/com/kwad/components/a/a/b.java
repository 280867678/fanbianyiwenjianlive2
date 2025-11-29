package com.kwad.components.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.o;
import java.io.File;

/* loaded from: classes6.dex */
public final class b {
    public static synchronized boolean a(Context context, com.kwad.sdk.e.kwai.b bVar) {
        synchronized (b.class) {
            String str = bVar.c;
            File file = new File(str);
            if (!o.a(file)) {
                return false;
            }
            if (!TextUtils.isEmpty(bVar.g)) {
                String b2 = com.kwad.sdk.utils.a.b(file);
                if (b2 != null && b2.length() > 10) {
                    b2 = b2.substring(0, 10);
                }
                if (!at.a(b2, bVar.g)) {
                    o.l(file);
                    return false;
                }
            }
            com.kwad.components.a.b.b.a(bVar, 2);
            try {
                com.kwad.components.a.b.a.a(str, com.kwad.components.a.b.a.a(context, bVar.f3611b));
                o.l(file);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                com.kwad.components.a.b.b.a(bVar, 0, 2, e.getMessage());
                return false;
            }
        }
    }
}
