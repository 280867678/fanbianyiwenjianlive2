package e.c.a.f;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blmvl.blvl.activity.WebViewActivity;
import com.tencent.qcloud.core.util.IOUtils;
import me.pzyhe.gdlrup.R;

/* compiled from: GameActivityDialog.java */
/* loaded from: classes.dex */
public class c0 extends Dialog {

    /* renamed from: b  reason: collision with root package name */
    public TextView f8325b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8326c;

    /* renamed from: d  reason: collision with root package name */
    public String f8327d;

    /* renamed from: e  reason: collision with root package name */
    public String f8328e;

    public c0(@NonNull Context context, String str, String str2) {
        this(context, R.style.ScaleAnimDialog);
        this.f8327d = str;
        this.f8328e = str2;
    }

    public void a() {
        if (!TextUtils.isEmpty(this.f8328e)) {
            this.f8325b.setText(getContext().getString(R.string.str_view_detail));
            this.f8325b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c0.this.a(view);
                }
            });
        } else {
            this.f8325b.setText(getContext().getString(R.string.str_i_know));
            this.f8325b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c0.this.b(view);
                }
            });
        }
        this.f8326c.setAutoLinkMask(1);
        this.f8326c.setMovementMethod(ScrollingMovementMethod.getInstance());
        try {
            if (!TextUtils.isEmpty(this.f8327d)) {
                String[] split = this.f8327d.split("#");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i2 = 0;
                for (int i3 = 0; i3 < split.length; i3++) {
                    if (split[i3].contains("\\*")) {
                        String replaceAll = split[i3].replaceAll("\\*", "    ");
                        int indexOf = replaceAll.indexOf("    ") + i2;
                        int length = i2 + replaceAll.length();
                        spannableStringBuilder.append((CharSequence) replaceAll);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(R.color.color_ff9a17)), indexOf, length, 33);
                        if (i3 != split.length - 1) {
                            spannableStringBuilder.append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX);
                        }
                        i2 = spannableStringBuilder.length();
                    }
                }
                if (spannableStringBuilder.length() > 0) {
                    this.f8326c.setText(spannableStringBuilder);
                } else {
                    this.f8326c.setText(this.f8327d);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void b(View view) {
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_game_activity);
        a(getWindow());
        a();
    }

    public c0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public /* synthetic */ void a(View view) {
        WebViewActivity.a(getContext(), this.f8328e);
        dismiss();
    }

    public final void a(Window window) {
        this.f8325b = (TextView) window.findViewById(R.id.btn_confirm);
        this.f8326c = (TextView) window.findViewById(R.id.tv_content);
    }
}
