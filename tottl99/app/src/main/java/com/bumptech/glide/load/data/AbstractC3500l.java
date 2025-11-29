package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: classes.dex */
public abstract class AbstractC3500l<T> implements AbstractC3485d<T> {

    /* renamed from: a */
    private final Uri f14055a;

    /* renamed from: b */
    private final ContentResolver f14056b;

    /* renamed from: c */
    private T f14057c;

    public AbstractC3500l(ContentResolver contentResolver, Uri uri) {
        this.f14056b = contentResolver;
        this.f14055a = uri;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: b */
    public void mo12954b() {
        T t = this.f14057c;
        if (t != null) {
            try {
                mo12950c(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    protected abstract void mo12950c(T t);

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo12951d(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: e */
    public final void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super T> abstractC3486a) {
        try {
            T mo12951d = mo12951d(this.f14055a, this.f14056b);
            this.f14057c = mo12951d;
            abstractC3486a.mo12966d(mo12951d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            abstractC3486a.mo12965c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public EnumC3477a getDataSource() {
        return EnumC3477a.LOCAL;
    }
}
