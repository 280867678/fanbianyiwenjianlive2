package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import dagger.BindsInstance;
import dagger.Component;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

@Singleton
/* loaded from: classes.dex */
public abstract class TransportRuntimeComponent implements Closeable {

    /* JADX INFO: Access modifiers changed from: package-private */
    @Component.Builder
    /* loaded from: classes.dex */
    public interface Builder {
        @BindsInstance
        /* renamed from: a */
        Builder mo31027a(Context context);

        TransportRuntimeComponent build();
    }

    /* renamed from: a */
    public abstract EventStore mo31029a();

    /* renamed from: b */
    public abstract TransportRuntime mo31028b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo31029a().close();
    }
}
