package com.lxj.xpopup.interfaces;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import java.io.File;

/* loaded from: classes6.dex */
public interface XPopupImageLoader {

    /* renamed from: com.lxj.xpopup.interfaces.XPopupImageLoader$-CC  reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static void $default$cleanCache(XPopupImageLoader xPopupImageLoader, Context context, ImageView imageView) {
        }

        public static void $default$releaseMemory(XPopupImageLoader xPopupImageLoader, Context context) {
        }
    }

    void cleanCache(Context context, ImageView imageView);

    File getImageFile(@NonNull Context context, @NonNull Object obj);

    void loadImage(int i, @NonNull Object obj, @NonNull PagerImgLoadingView pagerImgLoadingView);

    void releaseMemory(Context context);
}
