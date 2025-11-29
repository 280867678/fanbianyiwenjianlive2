package p067e.slzhibo.library.ui.view.widget.p402w.p406e.p412d;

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
