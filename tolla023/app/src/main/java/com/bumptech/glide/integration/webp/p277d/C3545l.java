package com.bumptech.glide.integration.webp.p277d;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3570c;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4015a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.integration.webp.d.l */
/* loaded from: classes.dex */
public class C3545l implements AbstractC3618m<C3543k> {
    @Override // com.bumptech.glide.load.AbstractC3618m
    /* renamed from: b */
    public EnumC3570c mo14283b(C3615j c3615j) {
        return EnumC3570c.SOURCE;
    }

    @Override // com.bumptech.glide.load.AbstractC3571d
    /* renamed from: c */
    public boolean mo14284a(AbstractC3731v<C3543k> abstractC3731v, File file, C3615j c3615j) {
        try {
            C4015a.m13902e(abstractC3731v.get().m14998c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("WebpEncoder", 5)) {
                Log.w("WebpEncoder", "Failed to encode WebP drawable data", e);
            }
            return false;
        }
    }
}
