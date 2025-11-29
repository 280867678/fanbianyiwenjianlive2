package p477jc.glide.okhttp3;

import android.support.annotation.AbstractC0208af;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.HttpException;
import p477jc.glide.load.data.DataFetcher;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.util.ContentLengthInputStream;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.okhttp3.OkHttpStreamFetcher */
/* loaded from: classes.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, AbstractC20001f {
    private static final String TAG = "OkHttpFetcher";
    private volatile AbstractC19999e call;
    private DataFetcher.DataCallback<? super InputStream> callback;
    private final AbstractC19999e.AbstractC20000a client;
    private AbstractC19979ae responseBody;
    private InputStream stream;
    private final GlideUrl url;

    public OkHttpStreamFetcher(AbstractC19999e.AbstractC20000a aVar, GlideUrl glideUrl) {
        this.client = aVar;
        this.url = glideUrl;
    }

    @Override // p477jc.glide.load.data.DataFetcher
    public void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super InputStream> dataCallback) {
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(this.url.toStringUrl());
        for (Map.Entry<String, String> entry : this.url.getHeaders().entrySet()) {
            a.m8548b(entry.getKey(), entry.getValue());
        }
        C19971ab d = a.m8544d();
        this.callback = dataCallback;
        this.call = this.client.mo7596a(d);
        this.call.mo8430a(this);
    }

    @Override // okhttp3.AbstractC20001f
    public void onFailure(@AbstractC0208af AbstractC19999e eVar, @AbstractC0208af IOException iOException) {
        Log.isLoggable(TAG, 3);
        this.callback.onLoadFailed(iOException);
    }

    @Override // okhttp3.AbstractC20001f
    public void onResponse(@AbstractC0208af AbstractC19999e eVar, @AbstractC0208af C19977ad adVar) {
        this.responseBody = adVar.m8531h();
        if (adVar.m8535d()) {
            this.stream = ContentLengthInputStream.obtain(this.responseBody.m8499d(), ((AbstractC19979ae) Preconditions.checkNotNull(this.responseBody)).mo343b());
            this.callback.onDataReady(this.stream);
            return;
        }
        this.callback.onLoadFailed(new HttpException(adVar.m8534e(), adVar.m8536c()));
    }

    @Override // p477jc.glide.load.data.DataFetcher
    public void cleanup() {
        try {
            if (this.stream != null) {
                this.stream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC19979ae aeVar = this.responseBody;
        if (aeVar != null) {
            aeVar.close();
        }
        this.callback = null;
    }

    @Override // p477jc.glide.load.data.DataFetcher
    public void cancel() {
        AbstractC19999e eVar = this.call;
        if (eVar != null) {
            eVar.mo8428c();
        }
    }

    @Override // p477jc.glide.load.data.DataFetcher
    @AbstractC0208af
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // p477jc.glide.load.data.DataFetcher
    @AbstractC0208af
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
