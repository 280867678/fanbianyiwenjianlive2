package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: classes.dex */
public abstract class AbstractC3591l<T> implements AbstractC3576d<T> {

    /* renamed from: a */
    private final Uri f14234a;

    /* renamed from: b */
    private final ContentResolver f14235b;

    /* renamed from: c */
    private T f14236c;

    public AbstractC3591l(ContentResolver contentResolver, Uri uri) {
        this.f14235b = contentResolver;
        this.f14234a = uri;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: b */
    public void mo8355b() {
        T t = this.f14236c;
        if (t != null) {
            try {
                mo14876c(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    protected abstract void mo14876c(T t);

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo14875d(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: e */
    public final void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super T> abstractC3577a) {
        try {
            T mo14875d = mo14875d(this.f14234a, this.f14235b);
            this.f14236c = mo14875d;
            abstractC3577a.mo14502d(mo14875d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            abstractC3577a.mo14503c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public EnumC3568a getDataSource() {
        return EnumC3568a.LOCAL;
    }
}
