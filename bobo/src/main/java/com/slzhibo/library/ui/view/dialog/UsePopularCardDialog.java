package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.PopularCardEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class UsePopularCardDialog extends BaseDialogFragment implements View.OnClickListener {
    private PopularCardEntity popularCardEntity;
    private PopularClickListener popularClickListener;

    public interface PopularClickListener {
        void onClick();
    }

    public void setPopularCardEntity(PopularCardEntity popularCardEntity2) {
        this.popularCardEntity = popularCardEntity2;
    }

    public static UsePopularCardDialog newInstance(PopularCardEntity popularCardEntity2, PopularClickListener popularClickListener2) {
        Bundle bundle = new Bundle();
        UsePopularCardDialog usePopularCardDialog = new UsePopularCardDialog();
        usePopularCardDialog.setPopularCardEntity(popularCardEntity2);
        usePopularCardDialog.setArguments(bundle);
        usePopularCardDialog.setPopularClickListener(popularClickListener2);
        return usePopularCardDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_use_popular_card_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_content_tips);
        if (this.popularCardEntity != null) {
            textView2.setText(Html.fromHtml(getString(R.string.fq_use_popular_car_content, this.popularCardEntity.addition, this.popularCardEntity.duration)));
        }
        textView.setOnClickListener(this);
        view.findViewById(R.id.tv_start).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UsePopularCardDialog$jYWdIw2efeRKdgUTaImyOr6ZC9Y */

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

    private void setPopularClickListener(PopularClickListener popularClickListener2) {
        this.popularClickListener = popularClickListener2;
    }
}
