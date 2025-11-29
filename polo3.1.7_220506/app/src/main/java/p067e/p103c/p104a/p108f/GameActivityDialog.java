package p067e.p103c.p104a.p108f;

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
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.c0 */
/* loaded from: classes.dex */
public class GameActivityDialog extends Dialog {

    /* renamed from: b */
    public TextView f12733b;

    /* renamed from: c */
    public TextView f12734c;

    /* renamed from: d */
    public String f12735d;

    /* renamed from: e */
    public String f12736e;

    public GameActivityDialog(@NonNull Context context, String str, String str2) {
        this(context, R.style.ScaleAnimDialog);
        this.f12735d = str;
        this.f12736e = str2;
    }

    /* renamed from: a */
    public void m9938a() {
        if (!TextUtils.isEmpty(this.f12736e)) {
            this.f12733b.setText(getContext().getString(R.string.str_view_detail));
            this.f12733b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GameActivityDialog.this.m9937a(view);
                }
            });
        } else {
            this.f12733b.setText(getContext().getString(R.string.str_i_know));
            this.f12733b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GameActivityDialog.this.m9935b(view);
                }
            });
        }
        this.f12734c.setAutoLinkMask(1);
        this.f12734c.setMovementMethod(ScrollingMovementMethod.getInstance());
        try {
            if (!TextUtils.isEmpty(this.f12735d)) {
                String[] split = this.f12735d.split("#");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i = 0;
                for (int i2 = 0; i2 < split.length; i2++) {
                    if (split[i2].contains("\\*")) {
                        String replaceAll = split[i2].replaceAll("\\*", "    ");
                        int indexOf = replaceAll.indexOf("    ") + i;
                        int length = i + replaceAll.length();
                        spannableStringBuilder.append((CharSequence) replaceAll);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(R.color.color_ff9a17)), indexOf, length, 33);
                        if (i2 != split.length - 1) {
                            spannableStringBuilder.append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX);
                        }
                        i = spannableStringBuilder.length();
                    }
                }
                if (spannableStringBuilder.length() > 0) {
                    this.f12734c.setText(spannableStringBuilder);
                } else {
                    this.f12734c.setText(this.f12735d);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m9935b(View view) {
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_game_activity);
        m9936a(getWindow());
        m9938a();
    }

    public GameActivityDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public /* synthetic */ void m9937a(View view) {
        WebViewActivity.m20642a(getContext(), this.f12736e);
        dismiss();
    }

    /* renamed from: a */
    public final void m9936a(Window window) {
        this.f12733b = (TextView) window.findViewById(R.id.btn_confirm);
        this.f12734c = (TextView) window.findViewById(R.id.tv_content);
    }
}
