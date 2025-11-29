package com.lxj.xpopup.interfaces;

import android.content.Context;
import androidx.annotation.NonNull;
import com.github.piasy.biv.view.BigImageView;
import java.io.File;

/* loaded from: classes6.dex */
public interface XPopupLargeImageLoader {

    /* renamed from: com.lxj.xpopup.interfaces.XPopupLargeImageLoader$-CC  reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static void $default$cleanCache(XPopupLargeImageLoader xPopupLargeImageLoader, Context context, BigImageView bigImageView) {
        }

        public static void $default$releaseMemory(XPopupLargeImageLoader xPopupLargeImageLoader, Context context) {
        }
    }

    void cleanCache(Context context, BigImageView bigImageView);

    File getImageFile(@NonNull Context context, @NonNull Object obj);

    void loadImage(int i, @NonNull Object obj, @NonNull BigImageView bigImageView);

    void releaseMemory(Context context);
}
