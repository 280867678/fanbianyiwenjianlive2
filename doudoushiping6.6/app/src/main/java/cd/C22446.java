package cd;

import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: cd.̖̗̖̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22446 {
    public static final String TAG = "DrawableManager";

    /* renamed from: ̖̖̙̙̗̖̖  reason: not valid java name and contains not printable characters */
    private static C22446 f68094;

    /* renamed from: ̗̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    public static C22446 m72758() {
        if (f68094 == null) {
            synchronized (C22446.class) {
                if (f68094 == null) {
                    f68094 = new C22446();
                }
            }
        }
        return f68094;
    }

    /* renamed from: ̗ */
    public void m69419(String str, AbstractC22380<Drawable> r4) {
        new C22381(new C22445(this, str)).m69591(r4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̙ */
    public Drawable m69418(File file) {
        try {
            return Drawable.createFromStream(new FileInputStream(file), file.getName());
        } catch (IOException unused) {
            return null;
        }
    }
}
