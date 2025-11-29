package com.bumptech.glide.integration.webp.p273d;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3479c;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3924a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.integration.webp.d.l */
/* loaded from: classes.dex */
public class C3454l implements AbstractC3527m<C3452k> {
    @Override // com.bumptech.glide.load.AbstractC3527m
    /* renamed from: b */
    public EnumC3479c mo12839b(C3524j c3524j) {
        return EnumC3479c.SOURCE;
    }

    @Override // com.bumptech.glide.load.AbstractC3480d
    /* renamed from: c */
    public boolean mo12838a(AbstractC3640v<C3452k> abstractC3640v, File file, C3524j c3524j) {
        try {
            C3924a.m17409e(abstractC3640v.get().mo12816c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("WebpEncoder", 5)) {
                Log.w("WebpEncoder", "Failed to encode WebP drawable data", e);
            }
            return false;
        }
    }
}
