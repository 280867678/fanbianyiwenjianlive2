package p067e.slzhibo.library.ui.view.sticker.core.sticker;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* renamed from: e.t.a.h.f.i.b.h.e */
/* loaded from: classes2.dex */
public interface IMGStickerPortrait {

    /* compiled from: IMGStickerPortrait.java */
    /* renamed from: e.t.a.h.f.i.b.h.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5789a {
        /* renamed from: a */
        <V extends View & IMGSticker> void mo2858a(V v);

        /* renamed from: b */
        <V extends View & IMGSticker> boolean mo2857b(V v);

        <V extends View & IMGSticker> void onDismiss(V v);
    }

    /* renamed from: a */
    void mo2860a(Canvas canvas);

    /* renamed from: a */
    void mo2859a(AbstractC5789a aVar);

    boolean dismiss();

    RectF getFrame();

    boolean isShowing();

    boolean show();
}
