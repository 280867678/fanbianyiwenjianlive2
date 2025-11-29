package com.slzhibo.library.p018ui.view.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.dialog.AddAddressDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.AddAddressDialog */
/* loaded from: classes2.dex */
public class AddAddressDialog extends BaseDialogFragment {

    /* renamed from: b */
    public AbstractC2411c f6590b;

    /* renamed from: c */
    public int f6591c = 150;

    /* renamed from: com.slzhibo.library.ui.view.dialog.AddAddressDialog$a */
    /* loaded from: classes2.dex */
    public class C2409a extends SimpleRxObserver<Integer> {

        /* renamed from: b */
        public final /* synthetic */ TextView f6592b;

        public C2409a(TextView textView) {
            this.f6592b = textView;
        }

        /* renamed from: a */
        public void accept(Integer num) {
            this.f6592b.setText(AddAddressDialog.this.m15920a(num.intValue()));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            this.f6592b.setText(AddAddressDialog.this.m15920a(0));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.AddAddressDialog$b */
    /* loaded from: classes2.dex */
    public class C2410b implements Function<CharSequence, Integer> {
        public C2410b(AddAddressDialog addAddressDialog) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.length());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.AddAddressDialog$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2411c {
        /* renamed from: a */
        void mo15913a(String str);
    }

    private void setListener(AbstractC2411c cVar) {
        this.f6590b = cVar;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hd_add_address;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        final EditText editText = (EditText) view.findViewById(R$id.et_address);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddAddressDialog.this.m15919a(view2);
            }
        });
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddAddressDialog.this.m15918a(editText, view2);
            }
        });
        RxTextView.m2837a(editText).m484c(new C2410b(this)).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2409a((TextView) view.findViewById(R$id.tv_num)));
    }

    /* renamed from: a */
    public static AddAddressDialog m15917a(AbstractC2411c cVar) {
        AddAddressDialog addAddressDialog = new AddAddressDialog();
        addAddressDialog.setListener(cVar);
        return addAddressDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15919a(View view) {
        dismiss();
    }

    /* renamed from: a */
    public /* synthetic */ void m15918a(EditText editText, View view) {
        String trim = editText.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(R$string.fq_hd_add_address_empty_tips);
        } else if (this.f6590b != null) {
            dismiss();
            this.f6590b.mo15913a(trim);
        }
    }

    /* renamed from: a */
    public final String m15920a(int i) {
        return i + "/" + this.f6591c;
    }
}
