package com.slzhibo.library.p018ui.view.dialog;

import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.PopularCardEntity;
import com.slzhibo.library.p018ui.view.dialog.UsePopularCardDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.UsePopularCardDialog */
/* loaded from: classes2.dex */
public class UsePopularCardDialog extends BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b */
    public AbstractC2722a f7408b;

    /* renamed from: c */
    public PopularCardEntity f7409c;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UsePopularCardDialog$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2722a {
        /* renamed from: c */
        void m14967c();
    }

    /* renamed from: a */
    public /* synthetic */ void m14968a(View view) {
        if (this.f7408b != null) {
            dismiss();
            this.f7408b.m14967c();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_use_popular_card_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_content_tips);
        PopularCardEntity popularCardEntity = this.f7409c;
        if (popularCardEntity != null) {
            textView2.setText(Html.fromHtml(getString(R$string.fq_use_popular_car_content, popularCardEntity.addition, popularCardEntity.duration)));
        }
        textView.setOnClickListener(this);
        view.findViewById(R$id.tv_start).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UsePopularCardDialog.this.m14968a(view2);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }
}
