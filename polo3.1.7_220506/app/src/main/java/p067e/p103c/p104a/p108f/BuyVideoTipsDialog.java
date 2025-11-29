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

/* renamed from: e.c.a.f.z */
/* loaded from: classes.dex */
public class BuyVideoTipsDialog extends AbsDialog {

    /* renamed from: b */
    public TextView f12911b;

    /* renamed from: c */
    public TextView f12912c;

    public BuyVideoTipsDialog(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    /* renamed from: a */
    public /* synthetic */ void m9807a(View view) {
        dismiss();
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: a */
    public boolean mo9246a() {
        return false;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        if (window != null) {
            this.f12912c = (TextView) window.findViewById(R.id.tv_content);
            String string = getContext().getString(R.string.str_buy_video_exception_hint);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), 19, 30, 33);
            this.f12912c.setText(spannableStringBuilder);
            this.f12911b = (TextView) window.findViewById(R.id.tv_know);
            this.f12911b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BuyVideoTipsDialog.this.m9807a(view);
                }
            });
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public boolean mo9244b() {
        return false;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_buy_video_exception;
    }

    public BuyVideoTipsDialog(@NonNull Context context, int i) {
        super(context, i);
    }
}
