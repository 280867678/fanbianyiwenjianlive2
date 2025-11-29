package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;

public class MLSignatureEditDialog extends BaseBottomDialogFragment {
    private final int MAX_NAME_NUM = 20;
    private MLCommonCallback commonCallback;
    private EditText editText;
    private String signature;
    private TextView tvCount;

    public static MLSignatureEditDialog newInstance(String str, MLCommonCallback mLCommonCallback) {
        Bundle bundle = new Bundle();
        Fragment mLSignatureEditDialog = new MLSignatureEditDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        mLSignatureEditDialog.setArguments(bundle);
        mLSignatureEditDialog.setCommonCallback(mLCommonCallback);
        return mLSignatureEditDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.signature = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    protected int getLayoutRes() {
        return R.layout.fq_ml_dialog_signature_edit;
    }

    protected void initView(View view) {
        this.tvCount = (TextView) view.findViewById(R.id.tv_count);
        this.editText = (EditText) view.findViewById(R.id.et_content);
    }

    protected void initListener(View view) {
        super.initListener(view);
        RxTextView.textChanges(this.editText).map(new Function<CharSequence, Integer>() {
            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.toString().trim().length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
            public void accept(Integer num) {
                int intValue = num.intValue();
                if (num.intValue() <= null) {
                    intValue = 0;
                }
                num = MLSignatureEditDialog.this.tvCount;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(intValue);
                stringBuilder.append("/");
                stringBuilder.append(20);
                num.setText(stringBuilder.toString());
            }
        });
        view.findViewById(R.id.tv_submit).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = MLSignatureEditDialog.this.editText.getText().toString().trim();
                if (!(TextUtils.isEmpty(view) || MLSignatureEditDialog.this.commonCallback == null)) {
                    MLSignatureEditDialog.this.dismiss();
                    MLSignatureEditDialog.this.commonCallback.onSignatureEditCallback(view);
                    MLSignatureEditDialog.this.editText.setText("");
                }
            }
        });
    }

    public void onResume() {
        super.onResume();
        if (!TextUtils.isEmpty(this.signature)) {
            this.editText.setText(this.signature);
        }
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }
}
