package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import e.c.a.i.d;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: AddWithdrawAccountDialog.java */
/* loaded from: classes.dex */
public class x extends e.f.a.a.a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public EditText f8462b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f8463c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f8464d;

    /* renamed from: e  reason: collision with root package name */
    public b f8465e;

    /* compiled from: AddWithdrawAccountDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(x.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m0.c(x.this.getContext(), x.this.getContext().getResources().getString(R.string.str_add_success));
            x.this.dismiss();
            x.this.f8462b.setText("");
            x.this.f8463c.setText("");
            x.this.f8464d.setText("");
            if (x.this.f8465e != null) {
                x.this.f8465e.onComplete();
            }
        }
    }

    /* compiled from: AddWithdrawAccountDialog.java */
    /* loaded from: classes.dex */
    public interface b {
        void onComplete();
    }

    public x(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_add_withdraw_account;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return n.a(getContext(), MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            String trim = this.f8462b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                m0.a(getContext(), (int) R.string.str_input_bank_name);
                return;
            }
            String trim2 = this.f8463c.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                m0.a(getContext(), (int) R.string.str_input_bank_account);
                return;
            }
            String trim3 = this.f8464d.getText().toString().trim();
            if (TextUtils.isEmpty(trim3)) {
                m0.a(getContext(), (int) R.string.str_input_account_user_name);
            } else {
                d.a(trim2, trim3, trim, 1, new a());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public x(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public void a(b bVar) {
        this.f8465e = bVar;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null) {
            try {
                this.f8462b = (EditText) window.findViewById(R.id.et_bank_name);
                this.f8463c = (EditText) window.findViewById(R.id.et_bank_account);
                this.f8464d = (EditText) window.findViewById(R.id.et_user_name);
                ((TextView) window.findViewById(R.id.btn_confirm)).setOnClickListener(this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        v.a("BL_DIALOG_ADD_WITHDRAW_ACCOUNT");
    }
}
