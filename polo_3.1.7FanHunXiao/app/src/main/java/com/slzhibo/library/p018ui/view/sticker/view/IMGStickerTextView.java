package com.slzhibo.library.p018ui.view.sticker.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import p067e.p304t.p305a.p316h.p328f.p343i.IMGTextEditDialog;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.IMGText;

/* renamed from: com.slzhibo.library.ui.view.sticker.view.IMGStickerTextView */
/* loaded from: classes2.dex */
public class IMGStickerTextView extends IMGStickerView implements IMGTextEditDialog.AbstractC5788a {

    /* renamed from: p */
    public static float f8062p = -1.0f;

    /* renamed from: m */
    public TextView f8063m;

    /* renamed from: n */
    public IMGText f8064n;

    /* renamed from: o */
    public IMGTextEditDialog f8065o;

    public IMGStickerTextView(Context context) {
        this(context, null, 0);
    }

    private IMGTextEditDialog getDialog() {
        if (this.f8065o == null) {
            this.f8065o = new IMGTextEditDialog(getContext(), this);
        }
        return this.f8065o;
    }

    @Override // com.slzhibo.library.p018ui.view.sticker.view.IMGStickerView
    /* renamed from: a */
    public View mo14402a(Context context) {
        this.f8063m = new TextView(context);
        this.f8063m.setTextSize(f8062p);
        this.f8063m.setPadding(20, 20, 20, 20);
        this.f8063m.setTextColor(-1);
        this.f8063m.setSingleLine();
        this.f8063m.setEllipsize(TextUtils.TruncateAt.END);
        return this.f8063m;
    }

    @Override // com.slzhibo.library.p018ui.view.sticker.view.IMGStickerView
    /* renamed from: b */
    public void mo14400b(Context context) {
        if (f8062p <= 0.0f) {
            f8062p = TypedValue.applyDimension(2, 7.0f, context.getResources().getDisplayMetrics());
        }
        super.mo14400b(context);
    }

    public IMGText getText() {
        return this.f8064n;
    }

    public void setText(IMGText cVar) {
        TextView textView;
        this.f8064n = cVar;
        IMGText cVar2 = this.f8064n;
        if (cVar2 != null && (textView = this.f8063m) != null) {
            textView.setText(cVar2.m2889b());
            this.f8063m.setTextColor(this.f8064n.m2890a());
        }
    }

    public IMGStickerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IMGStickerTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.slzhibo.library.p018ui.view.sticker.view.IMGStickerView
    /* renamed from: a */
    public void mo14403a() {
        IMGTextEditDialog dialog = getDialog();
        dialog.m2938a(this.f8064n);
        dialog.show();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.IMGTextEditDialog.AbstractC5788a
    /* renamed from: a */
    public void mo2937a(IMGText cVar) {
        TextView textView;
        this.f8064n = cVar;
        IMGText cVar2 = this.f8064n;
        if (cVar2 != null && (textView = this.f8063m) != null) {
            textView.setText(cVar2.m2889b());
            this.f8063m.setTextColor(this.f8064n.m2890a());
        }
    }
}
