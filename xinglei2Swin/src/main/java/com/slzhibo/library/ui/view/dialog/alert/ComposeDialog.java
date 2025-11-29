package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class ComposeDialog extends BaseDialogFragment implements OnClickListener {
    private static final String KEY_SUC = "KEY_SUC";
    private ComposeListener composeListener;
    private PropConfigEntity entity;

    public interface ComposeListener {
        void onClick(PropConfigEntity propConfigEntity);
    }

    public static ComposeDialog newInstance(PropConfigEntity propConfigEntity, boolean z, ComposeListener composeListener) {
        Bundle bundle = new Bundle();
        Fragment composeDialog = new ComposeDialog();
        bundle.putBoolean(KEY_SUC, z);
        composeDialog.setArguments(bundle);
        composeDialog.setFragmentConfigEntity(propConfigEntity);
        composeDialog.setComposeListener(composeListener);
        return composeDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_compose_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_tips);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_content_tips);
        TextView textView4 = (TextView) view.findViewById(R.id.tv_start);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.ll_root);
        TextView textView5 = (TextView) view.findViewById(R.id.tv_know);
        String str = "50";
        if (getArguments().getBoolean(KEY_SUC)) {
            linearLayout.setVisibility(0);
            textView5.setVisibility(8);
            textView2.setText(getString(R.string.fq_sure_compose, new Object[]{this.entity.propName}));
            textView3.setText(getString(R.string.fq_compose_sure_tip, new Object[]{str, this.entity.propName}));
        } else {
            linearLayout.setVisibility(8);
            textView5.setVisibility(0);
            textView2.setText(R.string.fq_compose_fail_tips);
            textView3.setText(getString(R.string.fq_compose_tips, new Object[]{str}));
        }
        textView5.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView4.setOnClickListener(new -$$Lambda$ComposeDialog$GeW8cnkV9FIXVNZiRiVTzRpSiKg());
    }

    public /* synthetic */ void lambda$initView$0$ComposeDialog(View view) {
        if (this.composeListener != null) {
            dismiss();
            this.composeListener.onClick(this.entity);
        }
    }

    public void onClick(View view) {
        dismiss();
    }

    private void setComposeListener(ComposeListener composeListener) {
        this.composeListener = composeListener;
    }

    private void setFragmentConfigEntity(PropConfigEntity propConfigEntity) {
        this.entity = propConfigEntity;
    }
}
