package com.slzhibo.library.p095ui.view.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.view.dialog.AddAddressDialog */
public class AddAddressDialog extends BaseDialogFragment {
    private int maxTextLen = 150;
    private OnAddAddressListener onAddAddressListener;

    /* renamed from: com.slzhibo.library.ui.view.dialog.AddAddressDialog$OnAddAddressListener */
    public interface OnAddAddressListener {
        void OnAddAddress(String str);
    }

    public static AddAddressDialog newInstance(OnAddAddressListener onAddAddressListener2) {
        AddAddressDialog addAddressDialog = new AddAddressDialog();
        addAddressDialog.setListener(onAddAddressListener2);
        return addAddressDialog;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hd_add_address;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        EditText editText = (EditText) view.findViewById(R$id.et_address);
        final TextView textView = (TextView) view.findViewById(R$id.tv_num);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$AddAddressDialog$HySVkRKXCPI8j3wz69LVqJmFQPA */

            public final void onClick(View view) {
                AddAddressDialog.this.lambda$initView$0$AddAddressDialog(view);
            }
        });
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener(editText) {
            /* class com.slzhibo.library.p095ui.view.dialog.$$Lambda$AddAddressDialog$Di15KC6v6L2pmDsfE3StZ5uxUs */
            private final /* synthetic */ EditText f$1;

            {
                this.f$1 = r2;
            }

            public final void onClick(View view) {
                AddAddressDialog.this.lambda$initView$1$AddAddressDialog(this.f$1, view);
            }
        });
        RxTextView.textChanges(editText).map(new Function<CharSequence, Integer>(this) {
            /* class com.slzhibo.library.p095ui.view.dialog.AddAddressDialog.C36262 */

            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Integer>() {
            /* class com.slzhibo.library.p095ui.view.dialog.AddAddressDialog.C36251 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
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
        String trim = editText.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(R$string.fq_hd_add_address_empty_tips);
        } else if (this.onAddAddressListener != null) {
            dismiss();
            this.onAddAddressListener.OnAddAddress(trim);
        }
    }

    private void setListener(OnAddAddressListener onAddAddressListener2) {
        this.onAddAddressListener = onAddAddressListener2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String setWordNumTips(int i) {
        return i + "/" + this.maxTextLen;
    }
}
