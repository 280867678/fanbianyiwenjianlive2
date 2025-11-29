package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class RecommendDialog extends BaseDialogFragment {
    private static final String KEY_ANCHOR_NAME = "KEY_ANCHOR_NAME";
    private static final String KEY_CONTENT = "KEY_CONTENT";
    private static final String KEY_DIALOG_TYPE = "KEY_DIALOG_TYPE";
    private static final String KEY_TITLE = "KEY_TITLE";
    public static final String RECOMMEND_ANONYMOUS = "RECOMMEND_ANONYMOUS";
    public static final String RECOMMEND_FAIL = "RECOMMEND_FAIL";
    public static final String RECOMMEND_FAIL_2 = "RECOMMEND_FAIL_2";
    public static final String RECOMMEND_FAIL_3 = "RECOMMEND_FAIL_3";
    public static final String RECOMMEND_PUBLIC = "RECOMMEND_PUBLIC";
    private OnRecommendListener listener;

    public interface OnRecommendListener {
        void onRecommend();
    }

    public static RecommendDialog newInstance(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_DIALOG_TYPE, str);
        bundle.putString(KEY_ANCHOR_NAME, str2);
        str = new RecommendDialog();
        str.setArguments(bundle);
        return str;
    }

    public static RecommendDialog newInstance(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_DIALOG_TYPE, str);
        bundle.putString(KEY_TITLE, str2);
        bundle.putString(KEY_CONTENT, str3);
        str = new RecommendDialog();
        str.setArguments(bundle);
        return str;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_recommend;
    }

    public void initView(View view) {
        String string;
        TextView textView = (TextView) view.findViewById(R.id.fq_recommend_anchor_name);
        CharSequence argumentsString = getArgumentsString(KEY_ANCHOR_NAME);
        if (TextUtils.isEmpty(argumentsString)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(argumentsString);
        }
        textView = (TextView) view.findViewById(R.id.fq_dialog_recommend_content);
        TextView textView2 = (TextView) view.findViewById(R.id.fq_btn_recommend_sure);
        TextView textView3 = (TextView) view.findViewById(R.id.fq_btn_recommend_cancel);
        TextView textView4 = (TextView) view.findViewById(R.id.fq_recommend_title);
        view = view.findViewById(R.id.v_divider);
        String argumentsString2 = getArgumentsString(KEY_DIALOG_TYPE);
        int i = -1;
        switch (argumentsString2.hashCode()) {
            case -1984918422:
                if (argumentsString2.equals(RECOMMEND_ANONYMOUS)) {
                    i = 0;
                    break;
                }
                break;
            case 43958356:
                if (argumentsString2.equals(RECOMMEND_FAIL_2)) {
                    i = 3;
                    break;
                }
                break;
            case 43958357:
                if (argumentsString2.equals(RECOMMEND_FAIL_3)) {
                    i = 4;
                    break;
                }
                break;
            case 348511084:
                if (argumentsString2.equals(RECOMMEND_PUBLIC)) {
                    i = 1;
                    break;
                }
                break;
            case 1112893665:
                if (argumentsString2.equals(RECOMMEND_FAIL)) {
                    i = 2;
                    break;
                }
                break;
            default:
                break;
        }
        if (i == 0) {
            string = getString(R.string.fq_text_dialog_recommend_title_anonymous);
            textView3.setVisibility(0);
            view.setVisibility(0);
        } else if (i != 1) {
            argumentsString2 = KEY_CONTENT;
            String str = KEY_TITLE;
            if (i == 2) {
                textView3.setVisibility(8);
                view.setVisibility(8);
                view = getArgumentsString(str);
                textView.setText(getArgumentsString(argumentsString2));
                textView2.setText(getString(R.string.fq_btn_sure));
            } else if (i == 3) {
                String argumentsString3 = getArgumentsString(str);
                textView3.setVisibility(0);
                view.setVisibility(0);
                textView.setText(getArgumentsString(argumentsString2));
                textView2.setText(getString(R.string.fq_text_renewal));
                view = argumentsString3;
            } else if (i == 4) {
                textView3.setVisibility(8);
                view.setVisibility(8);
                view = getArgumentsString(str);
                textView.setText(Html.fromHtml(this.mContext.getString(R.string.fq_text_recommend_fail_tips_time_end, new Object[]{getArgumentsString(argumentsString2)})));
                textView2.setText(getString(R.string.fq_btn_sure));
            } else {
                return;
            }
            textView4.setText(view);
            textView2.setOnClickListener(new -$$Lambda$RecommendDialog$2VMKJS5jSudXdILx7R1mK8ke8lc());
            textView3.setOnClickListener(new -$$Lambda$RecommendDialog$TkhvpQpL8GmjssuySBgtwPQUsro());
        } else {
            string = getString(R.string.fq_text_dialog_recommend_title_public);
            textView3.setVisibility(0);
            view.setVisibility(0);
        }
        view = string;
        textView4.setText(view);
        textView2.setOnClickListener(new -$$Lambda$RecommendDialog$2VMKJS5jSudXdILx7R1mK8ke8lc());
        textView3.setOnClickListener(new -$$Lambda$RecommendDialog$TkhvpQpL8GmjssuySBgtwPQUsro());
    }

    public /* synthetic */ void lambda$initView$0$RecommendDialog(View view) {
        dismiss();
        view = this.listener;
        if (view != null) {
            view.onRecommend();
        }
    }

    public /* synthetic */ void lambda$initView$1$RecommendDialog(View view) {
        dismiss();
    }

    public RecommendDialog setOnSureListener(OnRecommendListener onRecommendListener) {
        this.listener = onRecommendListener;
        return this;
    }

    public void show(FragmentManager fragmentManager) {
        super.show(fragmentManager, getArgumentsString(KEY_DIALOG_TYPE));
    }
}
