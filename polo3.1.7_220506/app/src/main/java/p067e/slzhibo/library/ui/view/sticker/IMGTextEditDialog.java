package p067e.slzhibo.library.ui.view.sticker;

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
import p067e.slzhibo.library.ui.view.sticker.core.IMGText;
import p067e.slzhibo.library.utils.SoftKeyboardUtils;

/* renamed from: e.t.a.h.f.i.a */
/* loaded from: classes2.dex */
public class IMGTextEditDialog extends Dialog implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: b */
    public EditText f18993b;

    /* renamed from: c */
    public AbstractC5788a f18994c;

    /* renamed from: d */
    public IMGText f18995d;

    /* renamed from: e */
    public IMGColorGroup f18996e;

    /* compiled from: IMGTextEditDialog.java */
    /* renamed from: e.t.a.h.f.i.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5788a {
        /* renamed from: a */
        void mo2937a(IMGText cVar);
    }

    public IMGTextEditDialog(Context context, AbstractC5788a aVar) {
        super(context, R$style.ImageTextDialog);
        setContentView(R$layout.fq_dialog_sticker_text_color);
        this.f18994c = aVar;
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    /* renamed from: a */
    public void m2938a(IMGText cVar) {
        this.f18995d = cVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        SoftKeyboardUtils.m1631a(this);
        super.dismiss();
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        this.f18993b.setTextColor(this.f18996e.getCheckColor());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_done) {
            m2939a();
        } else if (id == R$id.tv_cancel) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f18996e = (IMGColorGroup) findViewById(R$id.cg_colors);
        this.f18996e.setOnCheckedChangeListener(this);
        this.f18993b = (EditText) findViewById(R$id.et_text);
        findViewById(R$id.tv_cancel).setOnClickListener(this);
        findViewById(R$id.tv_done).setOnClickListener(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        IMGText cVar = this.f18995d;
        if (cVar != null) {
            this.f18993b.setText(cVar.m2889b());
            this.f18993b.setTextColor(this.f18995d.m2890a());
            if (!this.f18995d.m2888c()) {
                EditText editText = this.f18993b;
                editText.setSelection(editText.length());
            }
            this.f18995d = null;
        } else {
            this.f18993b.setText("");
        }
        this.f18996e.setCheckColor(this.f18993b.getCurrentTextColor());
    }

    /* renamed from: a */
    public final void m2939a() {
        AbstractC5788a aVar;
        String obj = this.f18993b.getText().toString();
        if (!TextUtils.isEmpty(obj) && (aVar = this.f18994c) != null) {
            aVar.mo2937a(new IMGText(obj, this.f18993b.getCurrentTextColor()));
        }
        dismiss();
    }
}
