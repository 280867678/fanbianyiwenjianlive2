package e.t.a.h.f.i.b.h;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: IMGStickerPortrait.java */
/* loaded from: classes2.dex */
public interface e {

    /* compiled from: IMGStickerPortrait.java */
    /* loaded from: classes2.dex */
    public interface a {
        <V extends View & e.t.a.h.f.i.b.h.a> void a(V v);

        <V extends View & e.t.a.h.f.i.b.h.a> boolean b(V v);

        <V extends View & e.t.a.h.f.i.b.h.a> void onDismiss(V v);
    }

    void a(Canvas canvas);

    void a(a aVar);

    boolean dismiss();

    RectF getFrame();

    boolean isShowing();

    boolean show();
}
