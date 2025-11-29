package com.slzhibo.library.p095ui.view.sticker.core.sticker;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait */
public interface IMGStickerPortrait {

    /* renamed from: com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait$Callback */
    public interface Callback {
        <V extends View & IMGSticker> void onDismiss(V v);

        <V extends View & IMGSticker> boolean onRemove(V v);

        <V extends View & IMGSticker> void onShowing(V v);
    }

    boolean dismiss();

    RectF getFrame();

    boolean isShowing();

    void onSticker(Canvas canvas);

    boolean show();

    void unregisterCallback(Callback callback);
}
