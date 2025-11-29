package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.j;
import a.b.a.k0;
import a.b.a.p;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.net.URL;

/* compiled from: ModelTypes.java */
/* loaded from: classes.dex */
interface h<T> {
    @g0
    @j
    T a(@h0 Bitmap bitmap);

    @g0
    @j
    T a(@h0 Uri uri);

    @g0
    @j
    T a(@h0 File file);

    @g0
    @j
    T a(@h0 @p @k0 Integer num);

    @g0
    @j
    T a(@h0 Object obj);

    @g0
    @j
    T a(@h0 String str);

    @j
    @Deprecated
    T a(@h0 URL url);

    @g0
    @j
    T a(@h0 byte[] bArr);

    @g0
    @j
    T d(@h0 Drawable drawable);
}
