package defpackage;

import android.net.Uri;
import android.support.annotation.NonNull;

/* compiled from: BitmapCropCallback.java */
/* renamed from: mn  reason: default package */
/* loaded from: classes2.dex */
public interface mn {
    void onBitmapCropped(@NonNull Uri uri, int i, int i2, int i3, int i4);

    void onCropFailure(@NonNull Throwable th);
}
