package p477jc.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0212aj;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.AbstractC0242p;
import java.io.File;
import java.net.URL;

/* renamed from: jc.glide.ModelTypes */
/* loaded from: classes.dex */
interface ModelTypes<T> {
    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag Bitmap bitmap);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag Drawable drawable);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag Uri uri);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag File file);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag @AbstractC0242p @AbstractC0212aj Integer num);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag Object obj);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag String str);

    @AbstractC0236j
    @Deprecated
    T load(@AbstractC0209ag URL url);

    @AbstractC0208af
    @AbstractC0236j
    T load(@AbstractC0209ag byte[] bArr);
}
