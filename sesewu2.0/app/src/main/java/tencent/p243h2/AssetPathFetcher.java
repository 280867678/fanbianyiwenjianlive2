package tencent.p243h2;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import tencent.p085c2.Priority;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;

/* renamed from: tencent.h2.b */
/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    public final String f10050a;

    /* renamed from: b */
    public final AssetManager f10051b;

    /* renamed from: c */
    public T f10052c;

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.f10051b = assetManager;
        this.f10050a = str;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        T t = this.f10052c;
        if (t != null) {
            try {
                mo8355c(t);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public abstract void mo8355c(T t);

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
    }

    /* renamed from: d */
    public abstract T mo8354d(AssetManager assetManager, String str);

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super T> aVar) {
        try {
            T d = mo8354d(this.f10051b, this.f10050a);
            this.f10052c = d;
            aVar.mo6886d(d);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.mo6887c(e);
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
