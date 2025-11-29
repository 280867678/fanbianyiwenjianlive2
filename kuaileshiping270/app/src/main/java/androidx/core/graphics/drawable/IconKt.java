package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class IconKt {
    @RequiresApi(26)
    public static final Icon toAdaptiveIcon(Bitmap bitmap) {
        C1907tw.OooO0o0(bitmap, "<this>");
        Icon createWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap(bitmap);
        C1907tw.OooO0Oo(createWithAdaptiveBitmap, "createWithAdaptiveBitmap(this)");
        return createWithAdaptiveBitmap;
    }

    @RequiresApi(26)
    public static final Icon toIcon(Bitmap bitmap) {
        C1907tw.OooO0o0(bitmap, "<this>");
        Icon createWithBitmap = Icon.createWithBitmap(bitmap);
        C1907tw.OooO0Oo(createWithBitmap, "createWithBitmap(this)");
        return createWithBitmap;
    }

    @RequiresApi(26)
    public static final Icon toIcon(Uri uri) {
        C1907tw.OooO0o0(uri, "<this>");
        Icon createWithContentUri = Icon.createWithContentUri(uri);
        C1907tw.OooO0Oo(createWithContentUri, "createWithContentUri(this)");
        return createWithContentUri;
    }

    @RequiresApi(26)
    public static final Icon toIcon(byte[] bArr) {
        C1907tw.OooO0o0(bArr, "<this>");
        Icon createWithData = Icon.createWithData(bArr, 0, bArr.length);
        C1907tw.OooO0Oo(createWithData, "createWithData(this, 0, size)");
        return createWithData;
    }
}
