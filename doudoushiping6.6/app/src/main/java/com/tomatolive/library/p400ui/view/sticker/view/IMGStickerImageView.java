package com.tomatolive.library.p400ui.view.sticker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.sticker.view.IMGStickerImageView */
/* loaded from: classes5.dex */
public class IMGStickerImageView extends IMGStickerView {
    private ImageView mImageView;

    public IMGStickerImageView(Context context) {
        super(context);
    }

    public IMGStickerImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IMGStickerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.tomatolive.library.p400ui.view.sticker.view.IMGStickerView
    public View onCreateContentView(Context context) {
        this.mImageView = new ImageView(context);
        this.mImageView.setImageResource(C14375R.C14377drawable.fq_ic_home_top_avatar_def);
        return this.mImageView;
    }
}
