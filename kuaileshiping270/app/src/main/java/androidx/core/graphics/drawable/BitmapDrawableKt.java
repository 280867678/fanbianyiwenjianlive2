package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class BitmapDrawableKt {
    public static final BitmapDrawable toDrawable(Bitmap bitmap, Resources resources) {
        C1907tw.OooO0o0(bitmap, "<this>");
        C1907tw.OooO0o0(resources, "resources");
        return new BitmapDrawable(resources, bitmap);
    }
}
