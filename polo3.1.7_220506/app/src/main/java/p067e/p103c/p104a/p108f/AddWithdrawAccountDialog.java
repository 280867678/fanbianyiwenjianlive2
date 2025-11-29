package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p001v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.x */
/* loaded from: classes.dex */
public class AddWithdrawAccountDialog extends AbsDialog implements View.OnClickListener {

    /* renamed from: b */
    public EditText f12902b;

    /* renamed from: c */
    public EditText f12903c;

    /* renamed from: d */
    public EditText f12904d;

    /* renamed from: e */
    public AbstractC4173b f12905e;

    /* compiled from: AddWithdrawAccountDialog.java */
    /* renamed from: e.c.a.f.x$a */
    /* loaded from: classes.dex */
    public class C4172a extends HttpCallback {
        public C4172a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(AddWithdrawAccountDialog.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            ToastUtil.m9102c(AddWithdrawAccountDialog.this.getContext(), AddWithdrawAccountDialog.this.getContext().getResources().getString(R.string.str_add_success));
            AddWithdrawAccountDialog.this.dismiss();
            AddWithdrawAccountDialog.this.f12902b.setText("");
            AddWithdrawAccountDialog.this.f12903c.setText("");
            AddWithdrawAccountDialog.this.f12904d.setText("");
            if (AddWithdrawAccountDialog.this.f12905e != null) {
                AddWithdrawAccountDialog.this.f12905e.onComplete();
            }
        }
    }

    /* compiled from: AddWithdrawAccountDialog.java */
    /* renamed from: e.c.a.f.x$b */
    /* loaded from: classes.dex */
    public interface AbstractC4173b {
        void onComplete();
    }

    public AddWithdrawAccountDialog(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_add_withdraw_account;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return DpUtil.m9101a(getContext(), MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            String trim = this.f12902b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                ToastUtil.m9106a(getContext(), (int) R.string.str_input_bank_name);
                return;
            }
            String trim2 = this.f12903c.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                ToastUtil.m9106a(getContext(), (int) R.string.str_input_bank_account);
                return;
            }
            String trim3 = this.f12904d.getText().toString().trim();
            if (TextUtils.isEmpty(trim3)) {
                ToastUtil.m9106a(getContext(), (int) R.string.str_input_account_user_name);
            } else {
                HttpUtil.m9753a(trim2, trim3, trim, 1, new C4172a());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public AddWithdrawAccountDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public void m9815a(AbstractC4173b bVar) {
        this.f12905e = bVar;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        if (window != null) {
            try {
                this.f12902b = (EditText) window.findViewById(R.id.et_bank_name);
                this.f12903c = (EditText) window.findViewById(R.id.et_bank_account);
                this.f12904d = (EditText) window.findViewById(R.id.et_user_name);
                ((TextView) window.findViewById(R.id.btn_confirm)).setOnClickListener(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        LogUtil.m9410a("BL_DIALOG_ADD_WITHDRAW_ACCOUNT");
    }
}
