package com.slzhibo.library.p018ui.view.sticker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;

/* renamed from: com.slzhibo.library.ui.view.sticker.view.IMGStickerImageView */
/* loaded from: classes2.dex */
public class IMGStickerImageView extends IMGStickerView {

    /* renamed from: m */
    public ImageView f8061m;

    public IMGStickerImageView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.p018ui.view.sticker.view.IMGStickerView
    /* renamed from: a */
    public View mo14402a(Context context) {
        this.f8061m = new ImageView(context);
        this.f8061m.setImageResource(R$drawable.fq_ic_home_top_avatar_def);
        return this.f8061m;
    }

    public IMGStickerImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IMGStickerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
