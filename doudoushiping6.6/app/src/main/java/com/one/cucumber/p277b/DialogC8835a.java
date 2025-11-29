package com.one.cucumber.p277b;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;

/* renamed from: com.one.cucumber.b.a */
/* loaded from: classes4.dex */
public class DialogC8835a extends DialogC8838b {

    /* renamed from: c */
    private CharSequence f28725c;

    /* renamed from: d */
    private CharSequence f28726d;

    /* renamed from: e */
    private CharSequence f28727e;

    /* renamed from: f */
    private CharSequence f28728f;

    /* renamed from: g */
    private View.OnClickListener f28729g;

    /* renamed from: h */
    private View.OnClickListener f28730h;

    /* renamed from: i */
    private int f28731i = 17;

    /* renamed from: j */
    private boolean f28732j = false;

    /* renamed from: k */
    private TextView f28733k;

    /* renamed from: l */
    private TextView f28734l;

    /* renamed from: m */
    private TextView f28735m;

    /* renamed from: n */
    private TextView f28736n;

    public DialogC8835a(@AbstractC0208af Context context) {
        super(context);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p277b.DialogC8838b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_alert);
        this.f28733k = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f28734l = (TextView) findViewById(C8607R.C8610id.tv_content);
        this.f28735m = (TextView) findViewById(C8607R.C8610id.btn_negative);
        this.f28736n = (TextView) findViewById(C8607R.C8610id.btn_positive);
        this.f28735m.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.b.a.1
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                DialogC8835a.this.dismiss();
                if (DialogC8835a.this.f28729g != null) {
                    DialogC8835a.this.f28729g.onClick(view);
                }
            }
        });
        this.f28736n.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.b.a.2
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                DialogC8835a.this.dismiss();
                if (DialogC8835a.this.f28730h != null) {
                    DialogC8835a.this.f28730h.onClick(view);
                }
            }
        });
        m41570a(this.f28725c);
        m41564b(this.f28726d);
        m41562c(this.f28731i);
        if (this.f28732j) {
            m41569a(this.f28728f, this.f28730h);
            return;
        }
        m41563b(this.f28727e, this.f28729g);
        m41559c(this.f28728f, this.f28730h);
    }

    @Override // android.app.Dialog
    @Deprecated
    public void setTitle(CharSequence charSequence) {
        m41570a(charSequence);
    }

    @Override // android.app.Dialog
    @Deprecated
    public void setTitle(@AbstractC0220ap int i) {
        m41574a(i);
    }

    /* renamed from: a */
    public DialogC8835a m41570a(CharSequence charSequence) {
        this.f28725c = charSequence;
        if (this.f28733k != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.f28733k.setVisibility(8);
            } else {
                this.f28733k.setText(charSequence);
                this.f28733k.setVisibility(0);
            }
        }
        return this;
    }

    /* renamed from: a */
    public DialogC8835a m41574a(@AbstractC0220ap int i) {
        return m41570a(getContext().getString(i));
    }

    /* renamed from: b */
    public DialogC8835a m41564b(CharSequence charSequence) {
        this.f28726d = charSequence;
        if (this.f28734l != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.f28734l.setVisibility(8);
            } else {
                this.f28734l.setText(charSequence);
                this.f28734l.setVisibility(0);
            }
        }
        return this;
    }

    /* renamed from: b */
    public DialogC8835a m41568b(@AbstractC0220ap int i) {
        return m41564b(getContext().getString(i));
    }

    /* renamed from: c */
    public DialogC8835a m41562c(int i) {
        this.f28731i = i;
        TextView textView = this.f28734l;
        if (textView != null) {
            textView.setGravity(i);
        }
        return this;
    }

    /* renamed from: a */
    public DialogC8835a m41572a(@AbstractC0209ag View.OnClickListener onClickListener) {
        return m41569a((CharSequence) null, onClickListener);
    }

    /* renamed from: a */
    public DialogC8835a m41569a(CharSequence charSequence, @AbstractC0209ag View.OnClickListener onClickListener) {
        this.f28732j = true;
        TextView textView = this.f28735m;
        if (textView != null) {
            textView.setVisibility(8);
        }
        return m41559c(charSequence, onClickListener);
    }

    /* renamed from: a */
    public DialogC8835a m41573a(@AbstractC0220ap int i, @AbstractC0209ag View.OnClickListener onClickListener) {
        return m41569a(getContext().getString(i), onClickListener);
    }

    /* renamed from: b */
    public DialogC8835a m41563b(@AbstractC0209ag CharSequence charSequence, @AbstractC0209ag View.OnClickListener onClickListener) {
        this.f28732j = false;
        this.f28727e = charSequence;
        this.f28729g = onClickListener;
        TextView textView = this.f28735m;
        if (textView != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            textView.setText(charSequence);
            this.f28735m.setVisibility(0);
        }
        return this;
    }

    /* renamed from: b */
    public DialogC8835a m41567b(@AbstractC0220ap int i, @AbstractC0209ag View.OnClickListener onClickListener) {
        return m41563b(getContext().getString(i), onClickListener);
    }

    /* renamed from: b */
    public DialogC8835a m41566b(@AbstractC0209ag View.OnClickListener onClickListener) {
        this.f28729g = onClickListener;
        return this;
    }

    /* renamed from: c */
    public DialogC8835a m41559c(@AbstractC0209ag CharSequence charSequence, @AbstractC0209ag View.OnClickListener onClickListener) {
        this.f28728f = charSequence;
        this.f28730h = onClickListener;
        TextView textView = this.f28736n;
        if (textView != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            textView.setText(charSequence);
        }
        return this;
    }

    /* renamed from: c */
    public DialogC8835a m41560c(@AbstractC0209ag View.OnClickListener onClickListener) {
        this.f28730h = onClickListener;
        return this;
    }

    /* renamed from: c */
    public DialogC8835a m41561c(@AbstractC0220ap int i, @AbstractC0209ag View.OnClickListener onClickListener) {
        return m41559c(getContext().getString(i), onClickListener);
    }
}
