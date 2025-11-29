package com.tomatolive.library.p400ui.view.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.jakewharton.rxbinding2.p261b.C7867ax;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17741af;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;

/* renamed from: com.tomatolive.library.ui.view.dialog.AddAddressDialog */
/* loaded from: classes5.dex */
public class AddAddressDialog extends BaseDialogFragment {
    private int maxTextLen = 150;
    private OnAddAddressListener onAddAddressListener;

    /* renamed from: com.tomatolive.library.ui.view.dialog.AddAddressDialog$OnAddAddressListener */
    /* loaded from: classes5.dex */
    public interface OnAddAddressListener {
        void OnAddAddress(String str);
    }

    public static AddAddressDialog newInstance(OnAddAddressListener onAddAddressListener) {
        AddAddressDialog addAddressDialog = new AddAddressDialog();
        addAddressDialog.setListener(onAddAddressListener);
        return addAddressDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_hd_add_address;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        final EditText editText = (EditText) view.findViewById(C14375R.C14378id.et_address);
        final TextView textView = (TextView) view.findViewById(C14375R.C14378id.tv_num);
        view.findViewById(C14375R.C14378id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$AddAddressDialog$VhY0ZpsLQtC1YHcEoR0fpEGWNDs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddAddressDialog.this.lambda$initView$0$AddAddressDialog(view2);
            }
        });
        view.findViewById(C14375R.C14378id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$AddAddressDialog$0_cs4evrTvU7EnDsv-LwVlVhyPo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddAddressDialog.this.lambda$initView$1$AddAddressDialog(editText, view2);
            }
        });
        C7867ax.m43811c(editText).m15073u(new AbstractC17774h<CharSequence, Integer>() { // from class: com.tomatolive.library.ui.view.dialog.AddAddressDialog.2
            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.length());
            }
        }).m15250c(C17730a.m17310a()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<Integer>() { // from class: com.tomatolive.library.ui.view.dialog.AddAddressDialog.1
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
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
            showToast(C14375R.string.fq_hd_add_address_empty_tips);
        } else if (this.onAddAddressListener != null) {
            dismiss();
            this.onAddAddressListener.OnAddAddress(trim);
        }
    }

    private void setListener(OnAddAddressListener onAddAddressListener) {
        this.onAddAddressListener = onAddAddressListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String setWordNumTips(int i) {
        return i + "/" + this.maxTextLen;
    }
}
