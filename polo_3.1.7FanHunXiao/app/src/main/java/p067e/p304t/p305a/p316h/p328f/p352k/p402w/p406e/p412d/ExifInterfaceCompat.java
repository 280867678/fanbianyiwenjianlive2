package p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p412d;

import android.media.ExifInterface;
import java.io.IOException;

/* renamed from: e.t.a.h.f.k.w.e.d.a */
/* loaded from: classes2.dex */
public final class ExifInterfaceCompat {
    /* renamed from: a */
    public static ExifInterface m1996a(String str) throws IOException {
        if (str != null) {
            return new ExifInterface(str);
        }
        throw new NullPointerException("filename should not be null");
    }
}
