package defpackage;

import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.tomato.ucrop.model.b;

/* compiled from: BitmapLoadCallback.java */
/* renamed from: nn  reason: default package */
/* loaded from: classes2.dex */
public interface nn {
    void a(@NonNull Bitmap bitmap, @NonNull b bVar, @NonNull String str, @Nullable String str2);

    void onFailure(@NonNull Exception exc);
}
