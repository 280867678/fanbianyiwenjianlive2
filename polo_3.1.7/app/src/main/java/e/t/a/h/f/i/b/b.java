package e.t.a.h.f.i.b;

import android.graphics.Path;
import com.slzhibo.library.ui.view.sticker.core.IMGMode;

/* compiled from: IMGPath.java */
/* loaded from: classes2.dex */
public class b {
    public b() {
        this(new Path());
    }

    public void a(int i2) {
    }

    public void a(IMGMode iMGMode) {
    }

    public b(Path path) {
        this(path, IMGMode.DOODLE);
    }

    public b(Path path, IMGMode iMGMode) {
        this(path, iMGMode, -65536);
    }

    public b(Path path, IMGMode iMGMode, int i2) {
        this(path, iMGMode, i2, 72.0f);
    }

    public b(Path path, IMGMode iMGMode, int i2, float f2) {
        IMGMode iMGMode2 = IMGMode.DOODLE;
        if (iMGMode == IMGMode.MOSAIC) {
            path.setFillType(Path.FillType.EVEN_ODD);
        }
    }
}
