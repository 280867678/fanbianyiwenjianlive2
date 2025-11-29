package com.previewlibrary.p313a;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.widget.ImageView;
import com.previewlibrary.enitity.IThumbViewInfo;

/* renamed from: com.previewlibrary.a.a */
/* loaded from: classes3.dex */
public interface AbstractC11287a {
    void clearMemory(@AbstractC0208af Context context);

    void displayGifImage(@AbstractC0208af Fragment fragment, @AbstractC0208af String str, ImageView imageView, @AbstractC0208af AbstractC11288b bVar);

    void displayImage(@AbstractC0208af Context context, @AbstractC0208af IThumbViewInfo iThumbViewInfo, ImageView imageView, @AbstractC0208af AbstractC11288b bVar);

    void displayImage(@AbstractC0208af Fragment fragment, @AbstractC0208af String str, ImageView imageView, @AbstractC0208af AbstractC11288b bVar);

    void onStop(@AbstractC0208af Fragment fragment);
}
