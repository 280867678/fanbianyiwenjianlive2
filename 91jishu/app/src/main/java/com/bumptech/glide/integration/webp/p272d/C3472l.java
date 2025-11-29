package com.bumptech.glide.integration.webp.p272d;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3545m;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3497c;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3942a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.integration.webp.d.l */
/* loaded from: classes.dex */
public class C3472l implements AbstractC3545m<C3470k> {
    @Override // com.bumptech.glide.load.AbstractC3545m
    /* renamed from: b */
    public EnumC3497c mo13372b(C3542j c3542j) {
        return EnumC3497c.SOURCE;
    }

    @Override // com.bumptech.glide.load.AbstractC3498d
    /* renamed from: c */
    public boolean mo13373a(AbstractC3658v<C3470k> abstractC3658v, File file, C3542j c3542j) {
        try {
            C3942a.m12991e(abstractC3658v.get().m14087c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("WebpEncoder", 5)) {
                Log.w("WebpEncoder", "Failed to encode WebP drawable data", e);
            }
            return false;
        }
    }
}
