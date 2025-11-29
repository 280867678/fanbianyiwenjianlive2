package com.one.cucumber.widget;

import android.app.Activity;
import android.support.annotation.AbstractC0220ap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.widget.v */
/* loaded from: classes4.dex */
public class C11122v extends C11019c {

    /* renamed from: c */
    public static final int f38041c = 1;

    /* renamed from: h */
    private String f38046h;

    /* renamed from: i */
    private String f38047i;

    /* renamed from: d */
    private final TextView f38042d = (TextView) m35000c(C8607R.C8610id.tv_title);

    /* renamed from: e */
    private final TextView f38043e = (TextView) m35000c(C8607R.C8610id.tv_content);

    /* renamed from: g */
    private final TextView f38045g = (TextView) m35000c(C8607R.C8610id.tv_sure);

    /* renamed from: f */
    private final TextView f38044f = (TextView) m35000c(C8607R.C8610id.tv_cancel);

    /* renamed from: j */
    private AbstractC11124b f38048j = new AbstractC11124b() { // from class: com.one.cucumber.widget.-$$Lambda$n1A8F4YyrPgGw3x_F92ULlQOC90
        @Override // com.one.cucumber.widget.C11122v.AbstractC11124b
        public final void onSure() {
            C11122v.this.dismiss();
        }
    };

    /* renamed from: k */
    private AbstractC11123a f38049k = new AbstractC11123a() { // from class: com.one.cucumber.widget.-$$Lambda$loLVX4TPing0MfPJsweDyKxsQgk
        @Override // com.one.cucumber.widget.C11122v.AbstractC11123a
        public final void onCancel() {
            C11122v.this.dismiss();
        }
    };

    /* renamed from: com.one.cucumber.widget.v$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11123a {
        void onCancel();
    }

    /* renamed from: com.one.cucumber.widget.v$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11124b {
        void onSure();
    }

    /* renamed from: a */
    public static C11122v m34579a(Activity activity) {
        return new C11122v(activity);
    }

    private C11122v(Activity activity) {
        super(activity);
        setWidth(-1);
        setHeight(-2);
        m35009a(C8607R.C8611layout.pop_sure);
        this.f38045g.setText(C8607R.string.sure);
        this.f38044f.setText(C8607R.string.cancel);
        this.f38045g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$v$uoYSuXsmCFQsKQ6hG7Dcf3bD5XI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11122v.this.m34572c(view);
            }
        });
        this.f38044f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$v$pw_O1E8U2rvAleB3su01-Uv1vQo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11122v.this.m34575b(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m34572c(View view) {
        this.f38048j.onSure();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m34575b(View view) {
        this.f38049k.onCancel();
        dismiss();
    }

    /* renamed from: d */
    public C11122v m34570d(int i) {
        if (i == 1) {
            this.f38044f.setVisibility(8);
        }
        return this;
    }

    /* renamed from: a */
    public C11122v m34576a(String str) {
        this.f38046h = str;
        return this;
    }

    /* renamed from: e */
    public C11122v m34568e(@AbstractC0220ap int i) {
        this.f38046h = this.f37720a.getResources().getString(i);
        return this;
    }

    /* renamed from: b */
    public C11122v m34574b(String str) {
        this.f38047i = str;
        return this;
    }

    /* renamed from: f */
    public C11122v m34567f(@AbstractC0220ap int i) {
        this.f38047i = this.f37720a.getResources().getString(i);
        return this;
    }

    /* renamed from: c */
    public C11122v m34571c(String str) {
        this.f38045g.setText(str);
        return this;
    }

    /* renamed from: g */
    public C11122v m34566g(@AbstractC0220ap int i) {
        this.f38045g.setText(i);
        return this;
    }

    /* renamed from: d */
    public C11122v m34569d(String str) {
        this.f38044f.setText(str);
        return this;
    }

    /* renamed from: h */
    public C11122v m34565h(@AbstractC0220ap int i) {
        this.f38044f.setText(i);
        return this;
    }

    /* renamed from: c */
    public void m34573c() {
        if (TextUtils.isEmpty(this.f38046h)) {
            this.f38042d.setVisibility(8);
        } else {
            this.f38042d.setText(this.f38046h);
        }
        if (TextUtils.isEmpty(this.f38047i)) {
            this.f38043e.setVisibility(8);
        } else {
            this.f38043e.setText(this.f38047i);
        }
        m35011a();
    }

    /* renamed from: a */
    public C11122v m34577a(AbstractC11124b bVar) {
        this.f38048j = bVar;
        return this;
    }

    /* renamed from: a */
    public C11122v m34578a(AbstractC11123a aVar) {
        this.f38049k = aVar;
        return this;
    }
}
