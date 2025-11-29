package com.bumptech.glide.load.p281q.p286h;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3479c;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3924a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.q.h.d */
/* loaded from: classes.dex */
public class C3815d implements AbstractC3527m<C3813c> {
    @Override // com.bumptech.glide.load.AbstractC3527m
    /* renamed from: b */
    public EnumC3479c mo12839b(C3524j c3524j) {
        return EnumC3479c.SOURCE;
    }

    @Override // com.bumptech.glide.load.AbstractC3480d
    /* renamed from: c */
    public boolean mo12838a(AbstractC3640v<C3813c> abstractC3640v, File file, C3524j c3524j) {
        try {
            C3924a.m17409e(abstractC3640v.get().mo13442c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
