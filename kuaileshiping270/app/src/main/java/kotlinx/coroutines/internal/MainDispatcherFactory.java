package kotlinx.coroutines.internal;

import com.google.android.exoplayer2.util.m10;
import java.util.List;

/* loaded from: classes5.dex */
public interface MainDispatcherFactory {
    m10 createDispatcher(List<? extends MainDispatcherFactory> list);

    int getLoadPriority();

    String hintOnError();
}
