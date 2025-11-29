package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLSettingInfoEntity;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import org.apache.commons.cli.HelpFormatter;

public class MLOrderPriceEditDialog extends BaseDialogFragment {
    private MLCommonCallback commonCallback;
    private EditText editText;
    private TextView tv_content;
    private String videoCallUnitPrice = "";
    private String videoCallUnitPriceCeil = "20000";
    private String videoCallUnitPriceFloor = "5000";

    public static MLOrderPriceEditDialog newInstance(MLSettingInfoEntity mLSettingInfoEntity, MLCommonCallback mLCommonCallback) {
        Bundle bundle = new Bundle();
        Fragment mLOrderPriceEditDialog = new MLOrderPriceEditDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, mLSettingInfoEntity);
        mLOrderPriceEditDialog.setArguments(bundle);
        mLOrderPriceEditDialog.setCommonCallback(mLCommonCallback);
        return mLOrderPriceEditDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        MLSettingInfoEntity mLSettingInfoEntity = (MLSettingInfoEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        if (mLSettingInfoEntity != null) {
            this.videoCallUnitPriceFloor = mLSettingInfoEntity.videoCallUnitPriceFloor;
            this.videoCallUnitPriceCeil = mLSettingInfoEntity.videoCallUnitPriceCeil;
            this.videoCallUnitPrice = mLSettingInfoEntity.videoCallUnitPrice;
        }
    }

    protected int getLayoutRes() {
        return R.layout.fq_ml_dialog_order_price_edit;
    }

    protected void initView(View view) {
        this.tv_content = (TextView) view.findViewById(R.id.tv_content);
        this.editText = (EditText) view.findViewById(R.id.et_content);
    }

    public void onResume() {
        super.onResume();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(formatMoneyUnitStr(this.videoCallUnitPriceFloor));
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(formatMoneyUnitStr(this.videoCallUnitPriceCeil));
        String stringBuilder2 = stringBuilder.toString();
        this.tv_content.setText(Html.fromHtml(getString(R.string.fq_ml_order_price_edit_tips, new Object[]{stringBuilder2})));
        if (!TextUtils.isEmpty(this.videoCallUnitPrice)) {
            this.editText.setText(formatMoneyUnitStr(this.videoCallUnitPrice));
        }
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.tv_submit).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = MLOrderPriceEditDialog.this.editText.getText().toString().trim();
                if (TextUtils.isEmpty(view)) {
                    MLOrderPriceEditDialog.this.showToast(R.string.fq_ml_order_price_input_tips);
                    return;
                }
                view = AppUtils.formatPriceByCent(view);
                if (NumberUtils.string2long(view) >= NumberUtils.string2long(MLOrderPriceEditDialog.this.videoCallUnitPriceFloor)) {
                    if (NumberUtils.string2long(view) <= NumberUtils.string2long(MLOrderPriceEditDialog.this.videoCallUnitPriceCeil)) {
                        if (MLOrderPriceEditDialog.this.commonCallback != null) {
                            MLOrderPriceEditDialog.this.dismiss();
                            MLOrderPriceEditDialog.this.commonCallback.onOrderPriceEditCallback(view);
                            MLOrderPriceEditDialog.this.editText.setText("");
                        }
                        return;
                    }
                }
                MLOrderPriceEditDialog.this.showToast(R.string.fq_ml_order_price_input_error_tips);
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                MLOrderPriceEditDialog.this.dismiss();
            }
        });
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }

    private String formatMoneyUnitStr(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }
}
