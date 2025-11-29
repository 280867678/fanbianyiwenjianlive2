package com.bumptech.glide.load.p243a;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p243a.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.l */
/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    private final Uri f13753a;

    /* renamed from: b */
    private final ContentResolver f13754b;

    /* renamed from: c */
    private T f13755c;

    /* renamed from: a */
    protected abstract void mo11075a(T t) throws IOException;

    /* renamed from: b */
    protected abstract T mo11074b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: c */
    public void mo10701c() {
    }

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.f13754b = contentResolver;
        this.f13753a = uri;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public final void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super T> aVar) {
        try {
            this.f13755c = mo11074b(this.f13753a, this.f13754b);
            aVar.mo10726a((DataFetcher.AbstractC2739a<? super T>) ((T) this.f13755c));
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.mo10727a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: b */
    public void mo10702b() {
        T t = this.f13755c;
        if (t != null) {
            try {
                mo11075a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: d */
    public DataSource mo10700d() {
        return DataSource.LOCAL;
    }
}
