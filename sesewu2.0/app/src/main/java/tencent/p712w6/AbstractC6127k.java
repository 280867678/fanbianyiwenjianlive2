package tencent.p712w6;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: DataSource.java */
/* renamed from: tencent.w6.k */
/* loaded from: classes.dex */
public interface AbstractC6127k extends DataReader {

    /* compiled from: DataSource.java */
    /* renamed from: tencent.w6.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC6128a {
        AbstractC6127k createDataSource();
    }

    /* renamed from: a */
    long mo226a(DataSpec mVar);

    void close();

    /* renamed from: i */
    default Map<String, List<String>> mo224i() {
        return Collections.emptyMap();
    }

    /* renamed from: m */
    void mo223m(TransferListener d0Var);

    /* renamed from: n */
    Uri mo222n();
}
