package com.slzhibo.library.p095ui.view.dialog;

import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.PopularCardEntity;
import com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.UsePopularCardDialog */
public class UsePopularCardDialog extends BaseDialogFragment implements View.OnClickListener {
    private PopularCardEntity popularCardEntity;
    private PopularClickListener popularClickListener;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UsePopularCardDialog$PopularClickListener */
    public interface PopularClickListener {
        void onClick();
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_use_popular_card_tips;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_content_tips);
        PopularCardEntity popularCardEntity2 = this.popularCardEntity;
        if (popularCardEntity2 != null) {
            textView2.setText(Html.fromHtml(getString(R$string.fq_use_popular_car_content, popularCardEntity2.addition, popularCardEntity2.duration)));
        }
        textView.setOnClickListener(this);
        view.findViewById(R$id.tv_start).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$UsePopularCardDialog$jYWdIw2efeRKdgUTaImyOr6ZC9Y */

            public final void onClick(View view) {
                UsePopularCardDialog.this.lambda$initView$0$UsePopularCardDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$UsePopularCardDialog(View view) {
        if (this.popularClickListener != null) {
            dismiss();
            this.popularClickListener.onClick();
        }
    }

    public void onClick(View view) {
        dismiss();
    }
}
