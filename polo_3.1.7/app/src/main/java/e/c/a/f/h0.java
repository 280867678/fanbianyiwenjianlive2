package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import e.f.a.a.a;
import me.pzyhe.gdlrup.R;

/* compiled from: LikedPromptDialog.java */
/* loaded from: classes.dex */
public class h0 extends a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public TextView f8362b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8363c;

    public h0(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        this.f8362b = (TextView) window.findViewById(R.id.tv_prompt);
        String string = getContext().getString(R.string.str_like_hint);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), 8, 20, 33);
        this.f8362b.setText(spannableStringBuilder);
        this.f8363c = (TextView) window.findViewById(R.id.btn_know);
        this.f8363c.setOnClickListener(this);
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_like_prompt;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_know) {
            dismiss();
        }
    }

    public h0(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
