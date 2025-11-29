package com.one.cucumber.p292ui.pay.game;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.GameExchangeListBean;
import com.one.cucumber.p277b.DialogC8838b;
import com.one.cucumber.p292ui.pay.game.GameExchangeActivity;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.Locale;

/* renamed from: com.one.cucumber.ui.pay.game.a */
/* loaded from: classes4.dex */
public class DialogC10032a extends DialogC8838b {

    /* renamed from: c */
    private static final int f33708c = 50000000;

    /* renamed from: d */
    private static final int f33709d = 100;

    /* renamed from: e */
    private AbstractC10038a f33710e;

    /* renamed from: f */
    private TextView f33711f;

    /* renamed from: g */
    private TextView f33712g;

    /* renamed from: h */
    private EditText f33713h;

    /* renamed from: i */
    private TextView f33714i;

    /* renamed from: j */
    private int f33715j;

    /* renamed from: k */
    private int f33716k;

    /* renamed from: l */
    private GameExchangeListBean f33717l;

    /* renamed from: m */
    private int f33718m;

    /* renamed from: com.one.cucumber.ui.pay.game.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10038a {
        /* renamed from: a */
        void mo38392a();

        /* renamed from: a */
        void mo38391a(@GameExchangeActivity.AbstractC10031a int i, GameExchangeListBean gameExchangeListBean, int i2);
    }

    public DialogC10032a(@AbstractC0208af Context context, @AbstractC0208af AbstractC10038a aVar) {
        super(context);
        this.f33710e = aVar;
        setCancelable(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p277b.DialogC8838b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_exchange);
        this.f33711f = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f33712g = (TextView) findViewById(C8607R.C8610id.tv_balance);
        this.f33713h = (EditText) findViewById(C8607R.C8610id.et_amount);
        this.f33714i = (TextView) findViewById(C8607R.C8610id.btn_recharge);
        this.f33714i.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.game.a.1
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                DialogC10032a.this.dismiss();
                DialogC10032a.this.f33710e.mo38392a();
            }
        });
        findViewById(C8607R.C8610id.btn_cancel).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.game.a.2
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                DialogC10032a.this.dismiss();
            }
        });
        findViewById(C8607R.C8610id.btn_confirm).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.game.a.3
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                if (TextUtils.isEmpty(DialogC10032a.this.f33713h.getText())) {
                    C10650ay.m36466a(DialogC10032a.this.f33713h.getHint().toString(), 1);
                } else if (DialogC10032a.this.f33716k < 100) {
                    C10650ay.m36471a(C8607R.string.exchange_min_input_amount_warning, 1);
                } else if (DialogC10032a.this.f33716k > DialogC10032a.f33708c) {
                    C10650ay.m36471a(C8607R.string.exchange_max_input_amount_warning, 1);
                } else {
                    DialogC10032a.this.dismiss();
                    DialogC10032a.this.f33710e.mo38391a(DialogC10032a.this.f33718m, DialogC10032a.this.f33717l, DialogC10032a.this.f33716k);
                }
            }
        });
        findViewById(C8607R.C8610id.btn_exchange_all).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.game.a.4
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                DialogC10032a.this.f33713h.setText("999999999");
            }
        });
        this.f33713h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.pay.game.a.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String obj = editable.toString();
                if (obj.length() <= 1 || !obj.startsWith("0")) {
                    try {
                        DialogC10032a.this.f33716k = Integer.parseInt(obj) * 100;
                    } catch (Exception unused) {
                        DialogC10032a.this.f33716k = 0;
                    }
                    if (DialogC10032a.this.f33718m == 1) {
                        if (DialogC10032a.this.f33716k > DialogC10032a.this.f33715j) {
                            String valueOf = String.valueOf(DialogC10032a.this.f33715j / 100);
                            DialogC10032a.this.f33713h.setText(valueOf);
                            DialogC10032a.this.f33713h.setSelection(valueOf.length());
                        }
                    } else if (DialogC10032a.this.f33716k > DialogC10032a.this.f33717l.getBalance()) {
                        String valueOf2 = String.valueOf(DialogC10032a.this.f33717l.getBalance() / 100);
                        DialogC10032a.this.f33713h.setText(valueOf2);
                        DialogC10032a.this.f33713h.setSelection(valueOf2.length());
                    }
                } else {
                    editable.delete(0, 1);
                }
            }
        });
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C10708m.m36149b(this.f33713h);
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.f33713h.setText("");
        if (this.f33718m == 1) {
            this.f33711f.setText(m41558a(C8607R.string.f_balance_exchange_to_game, this.f33717l.getGameName()));
            this.f33713h.setHint(C8607R.string.please_input_transfer_in_amount);
            this.f33714i.setVisibility(0);
            this.f33712g.setText(String.format(Locale.getDefault(), "%s: %.2f", m41555d(C8607R.string.game_balance), Float.valueOf(this.f33715j / 100.0f)));
        } else {
            this.f33711f.setText(m41558a(C8607R.string.f_game_exchange_to_balance, this.f33717l.getGameName()));
            this.f33713h.setHint(C8607R.string.please_input_transfer_out_amount);
            this.f33714i.setVisibility(8);
            this.f33712g.setText(String.format(Locale.getDefault(), "%s: %.2f", this.f33717l.getGameName(), Float.valueOf(this.f33717l.getBalance() / 100.0f)));
        }
        C10708m.m36159a(this.f33713h);
    }

    /* renamed from: a */
    public void m38400a(@GameExchangeActivity.AbstractC10031a int i, int i2, GameExchangeListBean gameExchangeListBean) {
        this.f33718m = i;
        this.f33715j = i2;
        this.f33717l = gameExchangeListBean;
    }
}
