package com.bumptech.glide.load.p142a;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p142a.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.l */
/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    private static final String f13245a = "LocalUriFetcher";

    /* renamed from: b */
    private final Uri f13246b;

    /* renamed from: c */
    private final ContentResolver f13247c;

    /* renamed from: d */
    private T f13248d;

    /* renamed from: a */
    protected abstract void mo28410a(T t) throws IOException;

    /* renamed from: b */
    protected abstract T mo28409b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: c */
    public void mo11774c() {
    }

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.f13247c = contentResolver;
        this.f13246b = uri;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: a */
    public final void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super T> aVar) {
        try {
            this.f13248d = mo28409b(this.f13246b, this.f13247c);
            aVar.mo27925a((DataFetcher.AbstractC2044a<? super T>) ((T) this.f13248d));
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(f13245a, 3)) {
                Log.d(f13245a, "Failed to open Uri", e);
            }
            aVar.mo27926a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: b */
    public void mo11775b() {
        T t = this.f13248d;
        if (t != null) {
            try {
                mo28410a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo11773d() {
        return DataSource.LOCAL;
    }
}
