package e.t.a.h.f.i;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.RadioGroup;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$style;
import com.slzhibo.library.ui.view.sticker.view.IMGColorGroup;
import e.t.a.h.f.i.b.c;
import e.t.a.i.a0;

/* compiled from: IMGTextEditDialog.java */
/* loaded from: classes2.dex */
public class a extends Dialog implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: b  reason: collision with root package name */
    public EditText f13094b;

    /* renamed from: c  reason: collision with root package name */
    public AbstractC0134a f13095c;

    /* renamed from: d  reason: collision with root package name */
    public c f13096d;

    /* renamed from: e  reason: collision with root package name */
    public IMGColorGroup f13097e;

    /* compiled from: IMGTextEditDialog.java */
    /* renamed from: e.t.a.h.f.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0134a {
        void a(c cVar);
    }

    public a(Context context, AbstractC0134a aVar) {
        super(context, R$style.ImageTextDialog);
        setContentView(R$layout.fq_dialog_sticker_text_color);
        this.f13095c = aVar;
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    public void a(c cVar) {
        this.f13096d = cVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        a0.a(this);
        super.dismiss();
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i2) {
        this.f13094b.setTextColor(this.f13097e.getCheckColor());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_done) {
            a();
        } else if (id == R$id.tv_cancel) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f13097e = (IMGColorGroup) findViewById(R$id.cg_colors);
        this.f13097e.setOnCheckedChangeListener(this);
        this.f13094b = (EditText) findViewById(R$id.et_text);
        findViewById(R$id.tv_cancel).setOnClickListener(this);
        findViewById(R$id.tv_done).setOnClickListener(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        c cVar = this.f13096d;
        if (cVar != null) {
            this.f13094b.setText(cVar.b());
            this.f13094b.setTextColor(this.f13096d.a());
            if (!this.f13096d.c()) {
                EditText editText = this.f13094b;
                editText.setSelection(editText.length());
            }
            this.f13096d = null;
        } else {
            this.f13094b.setText("");
        }
        this.f13097e.setCheckColor(this.f13094b.getCurrentTextColor());
    }

    public final void a() {
        AbstractC0134a aVar;
        String obj = this.f13094b.getText().toString();
        if (!TextUtils.isEmpty(obj) && (aVar = this.f13095c) != null) {
            aVar.a(new c(obj, this.f13094b.getCurrentTextColor()));
        }
        dismiss();
    }
}
