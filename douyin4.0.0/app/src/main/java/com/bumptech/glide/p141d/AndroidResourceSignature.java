package com.bumptech.glide.p141d;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.util.C2281l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.d.a */
/* loaded from: classes.dex */
public final class AndroidResourceSignature implements AbstractC2119c {

    /* renamed from: c */
    private final int f13034c;

    /* renamed from: d */
    private final AbstractC2119c f13035d;

    @NonNull
    /* renamed from: a */
    public static AbstractC2119c m28579a(@NonNull Context context) {
        return new AndroidResourceSignature(context.getResources().getConfiguration().uiMode & 48, ApplicationVersionSignature.m28577a(context));
    }

    private AndroidResourceSignature(int i, AbstractC2119c cVar) {
        this.f13034c = i;
        this.f13035d = cVar;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof AndroidResourceSignature)) {
            return false;
        }
        AndroidResourceSignature aVar = (AndroidResourceSignature) obj;
        return this.f13034c == aVar.f13034c && this.f13035d.equals(aVar.f13035d);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return C2281l.m27309a(this.f13035d, this.f13034c);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f13035d.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f13034c).array());
    }
}
