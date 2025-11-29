package p067e.slzhibo.library.ui.interfaces;

import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;

/* renamed from: e.t.a.h.d.c */
/* loaded from: classes2.dex */
public interface OnGlideDownloadCallback<T> {
    /* renamed from: a */
    void mo2946a(T t);

    void onLoadFailed(@Nullable Drawable drawable);

    void onLoadStarted(@Nullable Drawable drawable);
}
