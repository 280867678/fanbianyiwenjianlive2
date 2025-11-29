package com.kwad.components.ad.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import com.kwad.components.core.widget.e;
import com.kwad.components.core.widget.f;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.b;

/* loaded from: classes6.dex */
public class KsPriceView extends TextView implements e {

    /* renamed from: b  reason: collision with root package name */
    private static String f2481b = "¥%s 到手约 ¥%s";
    private static String c = "¥%s  ¥%s";
    private static String d = "¥%s";

    /* renamed from: a  reason: collision with root package name */
    private a f2482a = new a();
    private String e;
    private String f;
    private boolean g;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f2483a;

        /* renamed from: b  reason: collision with root package name */
        private int f2484b;
        private int c;
        private int d;
        private int e;
        private int f;

        public final int a() {
            return this.c;
        }

        public final a a(int i) {
            this.f2484b = i;
            return this;
        }

        public final int b() {
            return this.e;
        }

        public final a b(int i) {
            this.e = i;
            return this;
        }

        public final int c() {
            return this.d;
        }

        public final a c(int i) {
            this.f = i;
            return this;
        }

        public final int d() {
            return this.f;
        }

        public final int e() {
            return this.f2483a;
        }

        public final int f() {
            return this.f2484b;
        }
    }

    public KsPriceView(Context context) {
        super(context);
        a(context);
    }

    public KsPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsPriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsPriceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    private static SpannableString a(String str, String str2, boolean z, a aVar) {
        String format;
        if (str2 == null) {
            format = String.format(d, str);
        } else {
            format = String.format(z ? c : f2481b, str, str2);
        }
        SpannableString spannableString = new SpannableString(format);
        if (format.startsWith("¥")) {
            spannableString.setSpan(new ForegroundColorSpan(aVar.e()), 0, 1, 17);
            spannableString.setSpan(new AbsoluteSizeSpan(aVar.f()), 0, 1, 17);
        }
        int indexOf = format.indexOf(str);
        if (indexOf < 0) {
            return null;
        }
        int length = str.length() + indexOf;
        spannableString.setSpan(new ForegroundColorSpan(aVar.a()), indexOf, length, 18);
        spannableString.setSpan(new AbsoluteSizeSpan(aVar.c()), indexOf, length, 18);
        if (str2 != null) {
            int lastIndexOf = format.lastIndexOf(str2) - 1;
            int length2 = str2.length() + 1 + lastIndexOf;
            spannableString.setSpan(new ForegroundColorSpan(aVar.b()), lastIndexOf, length2, 18);
            spannableString.setSpan(new AbsoluteSizeSpan(aVar.d()), lastIndexOf, length2, 18);
            spannableString.setSpan(new StrikethroughSpan(), lastIndexOf, length2, 18);
        }
        return spannableString;
    }

    private void a(Context context) {
        setMaxLines(1);
        this.f2482a.c = context.getResources().getColor(R.color.ksad_reward_main_color);
        this.f2482a.d = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_order_price_size);
        this.f2482a.e = context.getResources().getColor(R.color.ksad_reward_original_price);
        this.f2482a.f = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_order_original_price_size);
        this.f2482a.f2483a = context.getResources().getColor(R.color.ksad_reward_main_color);
        this.f2482a.f2484b = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_order_price_size);
    }

    @Override // com.kwad.components.core.widget.e
    public final void a(f fVar) {
        this.f2482a.c = fVar.a();
        a(this.e, this.f, this.g);
    }

    public final void a(String str, String str2) {
        a(str, str2, false);
    }

    public final void a(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
            this.e = str;
            this.f = str2;
            this.g = z;
            SpannableString spannableString = null;
            if (TextUtils.isEmpty(str2)) {
                this.f = null;
            }
            if (str != null && str.startsWith("¥")) {
                str = str.replaceFirst("¥", "");
            }
            setTextColor(this.f2482a.a());
            try {
                spannableString = a(str, this.f, z, this.f2482a);
            } catch (Exception e) {
                b.b(e);
            }
            if (spannableString == null) {
                return;
            }
            setText(spannableString);
        }
    }

    public a getConfig() {
        return this.f2482a;
    }
}
