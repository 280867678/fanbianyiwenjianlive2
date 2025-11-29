package cd;

import android.graphics.drawable.Drawable;
import java.io.InputStream;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̙̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22409 {
    /* renamed from: ̗ */
    public static Drawable m69547(InputStream inputStream) {
        return Drawable.createFromStream(inputStream, CryptoBox.decrypt("3577B6E635644962CAD4AD27EFB65A2D"));
    }
}
