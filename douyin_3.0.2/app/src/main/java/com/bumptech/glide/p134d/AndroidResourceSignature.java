package com.bumptech.glide.p134d;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.C1996l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.a */
/* loaded from: classes.dex */
public final class AndroidResourceSignature implements Key {

    /* renamed from: c */
    private final int f11290c;

    /* renamed from: d */
    private final Key f11291d;

    @NonNull
    /* renamed from: a */
    public static Key m25446a(@NonNull Context context) {
        return new AndroidResourceSignature(context.getResources().getConfiguration().uiMode & 48, ApplicationVersionSignature.m25444a(context));
    }

    private AndroidResourceSignature(int i, Key cVar) {
        this.f11290c = i;
        this.f11291d = cVar;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof AndroidResourceSignature)) {
            return false;
        }
        AndroidResourceSignature aVar = (AndroidResourceSignature) obj;
        return this.f11290c == aVar.f11290c && this.f11291d.equals(aVar.f11291d);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return C1996l.m24176a(this.f11291d, this.f11290c);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f11291d.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f11290c).array());
    }
}
