package tencent.p243h2;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import tencent.p085c2.Priority;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;

/* renamed from: tencent.h2.l */
/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    public final Uri f10073a;

    /* renamed from: b */
    public final ContentResolver f10074b;

    /* renamed from: c */
    public T f10075c;

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.f10074b = contentResolver;
        this.f10073a = uri;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        T t = this.f10075c;
        if (t != null) {
            try {
                mo8353c(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public abstract void mo8353c(T t);

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
    }

    /* renamed from: d */
    public abstract T mo8352d(Uri uri, ContentResolver contentResolver);

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public final void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super T> aVar) {
        try {
            T d = mo8352d(this.f10073a, this.f10074b);
            this.f10075c = d;
            aVar.mo6886d(d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            aVar.mo6887c(e);
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
