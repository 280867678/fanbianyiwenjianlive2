package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.model.PopularCardEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class UsePopularCardDialog extends BaseDialogFragment implements OnClickListener {
    private PopularCardEntity popularCardEntity;
    private PopularClickListener popularClickListener;

    public interface PopularClickListener {
        void onClick();
    }

    public void setPopularCardEntity(PopularCardEntity popularCardEntity) {
        this.popularCardEntity = popularCardEntity;
    }

    public static UsePopularCardDialog newInstance(PopularCardEntity popularCardEntity, PopularClickListener popularClickListener) {
        Bundle bundle = new Bundle();
        Fragment usePopularCardDialog = new UsePopularCardDialog();
        usePopularCardDialog.setPopularCardEntity(popularCardEntity);
        usePopularCardDialog.setArguments(bundle);
        usePopularCardDialog.setPopularClickListener(popularClickListener);
        return usePopularCardDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_use_popular_card_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_content_tips);
        if (this.popularCardEntity != null) {
            textView2.setText(Html.fromHtml(getString(R.string.fq_use_popular_car_content, new Object[]{r2.addition, r2.duration})));
        }
        textView.setOnClickListener(this);
        view.findViewById(R.id.tv_start).setOnClickListener(new -$$Lambda$UsePopularCardDialog$jYWdIw2efeRKdgUTaImyOr6ZC9Y());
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

    private void setPopularClickListener(PopularClickListener popularClickListener) {
        this.popularClickListener = popularClickListener;
    }
}
