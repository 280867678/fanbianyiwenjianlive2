package com.bumptech.glide.load.p135a;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p135a.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.l */
/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    private static final String f11501a = "LocalUriFetcher";

    /* renamed from: b */
    private final Uri f11502b;

    /* renamed from: c */
    private final ContentResolver f11503c;

    /* renamed from: d */
    private T f11504d;

    /* renamed from: a */
    protected abstract void mo25277a(T t) throws IOException;

    /* renamed from: b */
    protected abstract T mo25276b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: c */
    public void mo9394c() {
    }

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.f11503c = contentResolver;
        this.f11502b = uri;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: a */
    public final void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super T> aVar) {
        try {
            this.f11504d = mo25276b(this.f11502b, this.f11503c);
            aVar.mo24792a((DataFetcher.AbstractC1760a<? super T>) ((T) this.f11504d));
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(f11501a, 3)) {
                Log.d(f11501a, "Failed to open Uri", e);
            }
            aVar.mo24793a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: b */
    public void mo9395b() {
        T t = this.f11504d;
        if (t != null) {
            try {
                mo25277a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo9393d() {
        return DataSource.LOCAL;
    }
}
