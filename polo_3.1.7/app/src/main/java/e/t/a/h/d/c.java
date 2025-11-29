package e.t.a.h.d;

import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;

/* compiled from: OnGlideDownloadCallback.java */
/* loaded from: classes2.dex */
public interface c<T> {
    void a(T t);

    void onLoadFailed(@Nullable Drawable drawable);

    void onLoadStarted(@Nullable Drawable drawable);
}
