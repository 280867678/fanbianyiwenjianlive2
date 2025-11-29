package me.majiajie.pagerbottomtabstrip.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import java.util.Locale;
import me.majiajie.pagerbottomtabstrip.R$id;
import me.majiajie.pagerbottomtabstrip.R$layout;

/* loaded from: classes5.dex */
public class RoundMessageView extends FrameLayout {
    public final View OooO0Oo;
    public int OooO0o;
    public final TextView OooO0o0;
    public boolean OooO0oO;

    public RoundMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getMessageNumber() {
        return this.OooO0o;
    }

    public void setHasMessage(boolean z) {
        this.OooO0oO = z;
        int i = 4;
        if (z) {
            View view = this.OooO0Oo;
            if (this.OooO0o <= 0) {
                i = 0;
            }
            view.setVisibility(i);
            return;
        }
        this.OooO0Oo.setVisibility(4);
    }

    public void setMessageNumber(int i) {
        this.OooO0o = i;
        if (i > 0) {
            this.OooO0Oo.setVisibility(4);
            this.OooO0o0.setVisibility(0);
            if (this.OooO0o < 10) {
                this.OooO0o0.setTextSize(1, 12.0f);
            } else {
                this.OooO0o0.setTextSize(1, 10.0f);
            }
            int i2 = this.OooO0o;
            if (i2 <= 99) {
                this.OooO0o0.setText(String.format(Locale.ENGLISH, "%d", Integer.valueOf(i2)));
            } else {
                this.OooO0o0.setText(String.format(Locale.ENGLISH, "%d+", 99));
            }
        } else {
            this.OooO0o0.setVisibility(4);
            if (this.OooO0oO) {
                this.OooO0Oo.setVisibility(0);
            }
        }
    }

    public void setMessageNumberColor(@ColorInt int i) {
        this.OooO0o0.setTextColor(i);
    }

    public RoundMessageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R$layout.round_message_view, (ViewGroup) this, true);
        this.OooO0Oo = findViewById(R$id.oval);
        TextView textView = (TextView) findViewById(R$id.msg);
        this.OooO0o0 = textView;
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        this.OooO0o0.setTextSize(1, 10.0f);
    }
}
