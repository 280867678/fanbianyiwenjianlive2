package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class NobilityGoldUseDescDialog extends BaseDialogFragment {
    public static final String TYPE_GOLD = "typeGold";
    public static final String TYPE_RECOMMEND = "typeRecommend";
    private static final String TYPE_TIPS = "typeTips";

    public double getWidthScale() {
        return 0.65d;
    }

    public static NobilityGoldUseDescDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        Fragment nobilityGoldUseDescDialog = new NobilityGoldUseDescDialog();
        bundle.putString(TYPE_TIPS, str);
        nobilityGoldUseDescDialog.setArguments(bundle);
        return nobilityGoldUseDescDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_nobility_gold_use_desc;
    }

    protected void initView(View view) {
        Object obj;
        String[] stringArray;
        StringBuilder stringBuilder;
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_desc);
        String argumentsString = getArgumentsString(TYPE_TIPS);
        int hashCode = argumentsString.hashCode();
        int i = 1;
        if (hashCode != -676702534) {
            if (hashCode == -305782110) {
                if (argumentsString.equals(TYPE_RECOMMEND)) {
                    obj = 1;
                    if (obj != null) {
                        stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_money_use_tips);
                        textView.setText(stringArray[0]);
                        stringBuilder = new StringBuilder();
                        while (i < stringArray.length) {
                            stringBuilder.append(stringArray[i]);
                            i++;
                        }
                        textView2.setText(stringBuilder.toString());
                    } else if (obj != 1) {
                        textView.setText(R.string.fq_text_nobility_recommend_hot_count_title);
                        textView2.setText(R.string.fq_text_nobility_recommend_hot_count_tips);
                    }
                }
            }
        } else if (argumentsString.equals(TYPE_GOLD)) {
            obj = null;
            if (obj != null) {
                stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_money_use_tips);
                textView.setText(stringArray[0]);
                stringBuilder = new StringBuilder();
                while (i < stringArray.length) {
                    stringBuilder.append(stringArray[i]);
                    i++;
                }
                textView2.setText(stringBuilder.toString());
            } else if (obj != 1) {
                textView.setText(R.string.fq_text_nobility_recommend_hot_count_title);
                textView2.setText(R.string.fq_text_nobility_recommend_hot_count_tips);
            }
        }
        obj = -1;
        if (obj != null) {
            stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_money_use_tips);
            textView.setText(stringArray[0]);
            stringBuilder = new StringBuilder();
            while (i < stringArray.length) {
                stringBuilder.append(stringArray[i]);
                i++;
            }
            textView2.setText(stringBuilder.toString());
        } else if (obj != 1) {
            textView.setText(R.string.fq_text_nobility_recommend_hot_count_title);
            textView2.setText(R.string.fq_text_nobility_recommend_hot_count_tips);
        }
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new -$$Lambda$NobilityGoldUseDescDialog$V2bxzybped4ekZzd-7ZOwg_rYvY());
    }

    public /* synthetic */ void lambda$initListener$0$NobilityGoldUseDescDialog(View view) {
        dismiss();
    }
}
