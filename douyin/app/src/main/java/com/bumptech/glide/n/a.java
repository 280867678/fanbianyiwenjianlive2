package com.bumptech.glide.n;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: AndroidResourceSignature.java */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: c  reason: collision with root package name */
    private final int f4171c;

    /* renamed from: d  reason: collision with root package name */
    private final c f4172d;

    private a(int i, c cVar) {
        this.f4171c = i;
        this.f4172d = cVar;
    }

    @NonNull
    public static c a(@NonNull Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.b(context));
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4171c == aVar.f4171c && this.f4172d.equals(aVar.f4172d);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return l.a(this.f4172d, this.f4171c);
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f4172d.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f4171c).array());
    }
}
