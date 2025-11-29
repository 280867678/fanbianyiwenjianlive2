package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface DataSource extends DataReader {

    /* loaded from: classes.dex */
    public interface Factory {
        DataSource createDataSource();
    }

    /* renamed from: a */
    long mo12514a(DataSpec dataSpec) throws IOException;

    /* renamed from: a */
    Map<String, List<String>> mo12515a();

    /* renamed from: a */
    void mo25724a(TransferListener transferListener);

    void close() throws IOException;

    @Nullable
    Uri getUri();
}
