package kotlinx.coroutines.android;

import android.os.Looper;
import com.google.android.exoplayer2.util.c20;
import com.google.android.exoplayer2.util.e20;
import java.util.List;
import kotlinx.coroutines.internal.MainDispatcherFactory;

/* loaded from: classes5.dex */
public final class AndroidDispatcherFactory implements MainDispatcherFactory {
    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public int getLoadPriority() {
        return 1073741823;
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    public c20 createDispatcher(List<? extends MainDispatcherFactory> list) {
        return new c20(e20.OooO00o(Looper.getMainLooper(), true), null, 2, null);
    }
}
