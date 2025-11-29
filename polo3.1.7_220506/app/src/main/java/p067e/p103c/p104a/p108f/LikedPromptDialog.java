package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import p067e.p130f.p131a.p132a.AbsDialog;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.h0 */
/* loaded from: classes.dex */
public class LikedPromptDialog extends AbsDialog implements View.OnClickListener {

    /* renamed from: b */
    public TextView f12776b;

    /* renamed from: c */
    public TextView f12777c;

    public LikedPromptDialog(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        this.f12776b = (TextView) window.findViewById(R.id.tv_prompt);
        String string = getContext().getString(R.string.str_like_hint);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), 8, 20, 33);
        this.f12776b.setText(spannableStringBuilder);
        this.f12777c = (TextView) window.findViewById(R.id.btn_know);
        this.f12777c.setOnClickListener(this);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_like_prompt;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_know) {
            dismiss();
        }
    }

    public LikedPromptDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
