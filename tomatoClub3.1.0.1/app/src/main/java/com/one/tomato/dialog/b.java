package com.one.tomato.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.fq.ad.R;

/* compiled from: DeleMsgDialog.java */
/* loaded from: classes.dex */
public class b extends Dialog {
    private TextView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private d e;
    private c f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeleMsgDialog.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.e != null) {
                b.this.e.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeleMsgDialog.java */
    /* renamed from: com.one.tomato.dialog.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0075b implements View.OnClickListener {
        View$OnClickListenerC0075b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.dismiss();
        }
    }

    /* compiled from: DeleMsgDialog.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(TextView textView);

        void b(TextView textView);
    }

    /* compiled from: DeleMsgDialog.java */
    /* loaded from: classes.dex */
    public interface d {
        void a();
    }

    public b(Context context) {
        super(context, R.style.MyDialog);
    }

    private void b() {
        this.a = (TextView) findViewById(R.id.yes);
        this.b = (TextView) findViewById(R.id.no);
        this.c = (TextView) findViewById(R.id.title);
        this.d = (TextView) findViewById(R.id.message);
        c cVar = this.f;
        if (cVar != null) {
            cVar.a(this.c);
            this.f.b(this.d);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_dele);
        setCanceledOnTouchOutside(false);
        b();
        a();
    }

    public void setYesOnclickListener(d dVar) {
        this.e = dVar;
    }

    public void a(c cVar) {
        this.f = cVar;
    }

    private void a() {
        this.a.setOnClickListener(new a());
        this.b.setOnClickListener(new View$OnClickListenerC0075b());
    }
}
