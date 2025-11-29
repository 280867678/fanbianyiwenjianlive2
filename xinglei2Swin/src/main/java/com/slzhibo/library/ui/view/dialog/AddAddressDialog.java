package com.slzhibo.library.ui.view.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;

public class AddAddressDialog extends BaseDialogFragment {
    private int maxTextLen = 150;
    private OnAddAddressListener onAddAddressListener;

    public interface OnAddAddressListener {
        void OnAddAddress(String str);
    }

    public static AddAddressDialog newInstance(OnAddAddressListener onAddAddressListener) {
        AddAddressDialog addAddressDialog = new AddAddressDialog();
        addAddressDialog.setListener(onAddAddressListener);
        return addAddressDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_hd_add_address;
    }

    public void initView(View view) {
        EditText editText = (EditText) view.findViewById(R.id.et_address);
        final TextView textView = (TextView) view.findViewById(R.id.tv_num);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$AddAddressDialog$HySVkRKXCPI8j3wz69LVqJmFQPA());
        view.findViewById(R.id.tv_sure).setOnClickListener(new -$$Lambda$AddAddressDialog$Di15KC6v6L2pmDsfE3StZ5ux-Us(this, editText));
        RxTextView.textChanges(editText).map(new Function<CharSequence, Integer>() {
            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Integer>() {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                textView.setText(AddAddressDialog.this.setWordNumTips(0));
            }

            public void accept(Integer num) {
                textView.setText(AddAddressDialog.this.setWordNumTips(num.intValue()));
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$AddAddressDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$AddAddressDialog(EditText editText, View view) {
        editText = editText.getText().toString().trim();
        if (TextUtils.isEmpty(editText) != null) {
            showToast(R.string.fq_hd_add_address_empty_tips);
            return;
        }
        if (this.onAddAddressListener != null) {
            dismiss();
            this.onAddAddressListener.OnAddAddress(editText);
        }
    }

    private void setListener(OnAddAddressListener onAddAddressListener) {
        this.onAddAddressListener = onAddAddressListener;
    }

    private String setWordNumTips(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("/");
        stringBuilder.append(this.maxTextLen);
        return stringBuilder.toString();
    }
}
