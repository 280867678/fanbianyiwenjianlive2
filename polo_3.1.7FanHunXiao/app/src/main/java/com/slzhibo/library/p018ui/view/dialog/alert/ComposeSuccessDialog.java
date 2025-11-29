package com.slzhibo.library.p018ui.view.dialog.alert;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.GlideUtils;
import p067e.p304t.p305a.p312f.ResHotLoadManager;
import p067e.p304t.p305a.p432i.SvgaUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.alert.ComposeSuccessDialog */
/* loaded from: classes2.dex */
public class ComposeSuccessDialog extends BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b */
    public ImageView f7663b;

    /* renamed from: c */
    public SVGAParser f7664c;

    /* renamed from: d */
    public SVGAImageView f7665d;

    /* renamed from: a */
    public static ComposeSuccessDialog m14691a(String str) {
        Bundle bundle = new Bundle();
        ComposeSuccessDialog composeSuccessDialog = new ComposeSuccessDialog();
        bundle.putString("CODE_KEY", str);
        composeSuccessDialog.setArguments(bundle);
        return composeSuccessDialog;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_compose_suc_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        String string = getArguments().getString("CODE_KEY");
        this.f7665d = (SVGAImageView) view.findViewById(R$id.iv_svga);
        this.f7664c = new SVGAParser(getContext());
        this.f7663b = (ImageView) view.findViewById(R$id.iv_gift_icon);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_text);
        if (!TextUtils.isEmpty(string)) {
            m14690q();
            GlideUtils.loadImage(getContext(), this.f7663b, string);
        }
        view.findViewById(R$id.tv_start).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        SVGAImageView sVGAImageView = this.f7665d;
        if (sVGAImageView != null) {
            sVGAImageView.m13375a(true);
        }
    }

    /* renamed from: q */
    public final void m14690q() {
        SvgaUtils.m1611b(ResHotLoadManager.m4344b().m4346a("lottery_anim_compose.svga"), this.f7665d, this.f7664c);
    }
}
