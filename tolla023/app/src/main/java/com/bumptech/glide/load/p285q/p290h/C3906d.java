package com.bumptech.glide.load.p285q.p290h;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3570c;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4015a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.q.h.d */
/* loaded from: classes.dex */
public class C3906d implements AbstractC3618m<C3904c> {
    @Override // com.bumptech.glide.load.AbstractC3618m
    /* renamed from: b */
    public EnumC3570c mo14283b(C3615j c3615j) {
        return EnumC3570c.SOURCE;
    }

    @Override // com.bumptech.glide.load.AbstractC3571d
    /* renamed from: c */
    public boolean mo14284a(AbstractC3731v<C3904c> abstractC3731v, File file, C3615j c3615j) {
        try {
            C4015a.m13902e(abstractC3731v.get().m14297c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
