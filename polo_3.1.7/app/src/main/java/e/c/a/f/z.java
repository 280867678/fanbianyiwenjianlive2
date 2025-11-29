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

/* compiled from: BuyVideoTipsDialog.java */
/* loaded from: classes.dex */
public class z extends a {

    /* renamed from: b  reason: collision with root package name */
    public TextView f8471b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8472c;

    public z(@NonNull Context context) {
        this(context, R.style.CustomDialogWithBg);
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // e.f.a.a.a
    public boolean a() {
        return false;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null) {
            this.f8472c = (TextView) window.findViewById(R.id.tv_content);
            String string = getContext().getString(R.string.str_buy_video_exception_hint);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), 19, 30, 33);
            this.f8472c.setText(spannableStringBuilder);
            this.f8471b = (TextView) window.findViewById(R.id.tv_know);
            this.f8471b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z.this.a(view);
                }
            });
        }
    }

    @Override // e.f.a.a.a
    public boolean b() {
        return false;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_buy_video_exception;
    }

    public z(@NonNull Context context, int i2) {
        super(context, i2);
    }
}
