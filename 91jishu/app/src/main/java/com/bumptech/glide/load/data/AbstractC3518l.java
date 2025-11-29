package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: classes.dex */
public abstract class AbstractC3518l<T> implements AbstractC3503d<T> {

    /* renamed from: a */
    private final Uri f14061a;

    /* renamed from: b */
    private final ContentResolver f14062b;

    /* renamed from: c */
    private T f14063c;

    public AbstractC3518l(ContentResolver contentResolver, Uri uri) {
        this.f14062b = contentResolver;
        this.f14061a = uri;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: b */
    public void mo7546b() {
        T t = this.f14063c;
        if (t != null) {
            try {
                mo13965c(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    protected abstract void mo13965c(T t);

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo13964d(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: e */
    public final void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super T> abstractC3504a) {
        try {
            T mo13964d = mo13964d(this.f14061a, this.f14062b);
            this.f14063c = mo13964d;
            abstractC3504a.mo13591d(mo13964d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            abstractC3504a.mo13592c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public EnumC3495a getDataSource() {
        return EnumC3495a.LOCAL;
    }
}
