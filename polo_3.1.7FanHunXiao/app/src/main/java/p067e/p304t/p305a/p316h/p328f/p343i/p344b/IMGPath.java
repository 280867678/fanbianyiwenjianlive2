package p067e.p304t.p305a.p316h.p328f.p343i.p344b;

import android.graphics.Path;
import com.slzhibo.library.p018ui.view.sticker.core.IMGMode;

/* renamed from: e.t.a.h.f.i.b.b */
/* loaded from: classes2.dex */
public class IMGPath {
    public IMGPath() {
        this(new Path());
    }

    /* renamed from: a */
    public void m2892a(int i) {
    }

    /* renamed from: a */
    public void m2891a(IMGMode iMGMode) {
    }

    public IMGPath(Path path) {
        this(path, IMGMode.DOODLE);
    }

    public IMGPath(Path path, IMGMode iMGMode) {
        this(path, iMGMode, -65536);
    }

    public IMGPath(Path path, IMGMode iMGMode, int i) {
        this(path, iMGMode, i, 72.0f);
    }

    public IMGPath(Path path, IMGMode iMGMode, int i, float f) {
        IMGMode iMGMode2 = IMGMode.DOODLE;
        if (iMGMode == IMGMode.MOSAIC) {
            path.setFillType(Path.FillType.EVEN_ODD);
        }
    }
}
