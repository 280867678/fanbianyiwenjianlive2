package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StrikethroughSpan;
import android.widget.TextView;
import com.zzhoujay.markdown.style.EmailSpan;
import com.zzhoujay.markdown.style.FontSpan;
import com.zzhoujay.markdown.style.LinkSpan;
import com.zzhoujay.markdown.style.MarkDownBulletSpan;
import com.zzhoujay.markdown.style.MarkDownQuoteSpan;
import com.zzhoujay.markdown.style.QuotaBulletSpan;
import com.zzhoujay.markdown.style.a;
import com.zzhoujay.markdown.style.b;
import com.zzhoujay.markdown.style.d;
import java.lang.ref.WeakReference;

/* compiled from: StyleBuilderImpl.java */
/* renamed from: yo  reason: default package */
/* loaded from: classes2.dex */
public class yo implements xo {
    private static final int c = Color.parseColor("#333333");
    private static final int d = Color.parseColor("#777777");
    private static final int e = Color.parseColor("#DDDDDD");
    private static final int f = Color.parseColor("#F0F0F0");
    private static final int g = Color.parseColor("#4078C0");
    private static final int h = Color.parseColor("#eeeeee");
    private WeakReference<TextView> a;
    private Html.ImageGetter b;

    public yo(TextView textView, Html.ImageGetter imageGetter) {
        this.a = new WeakReference<>(textView);
        this.b = imageGetter;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
        valueOf.setSpan(new ForegroundColorSpan(c), 0, charSequence.length(), 33);
        valueOf.setSpan(strikethroughSpan, 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder b(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new FontSpan(1.0f, 1, c), 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder c(CharSequence charSequence) {
        return a(charSequence, 1.75f);
    }

    @Override // defpackage.xo
    public SpannableStringBuilder d(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new FontSpan(1.0f, 2, c), 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder e(CharSequence charSequence) {
        return a(charSequence, 2.25f);
    }

    @Override // defpackage.xo
    public SpannableStringBuilder f(CharSequence charSequence) {
        return a(charSequence, 1.25f, c);
    }

    @Override // defpackage.xo
    public SpannableStringBuilder g(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new MarkDownQuoteSpan(e), 0, valueOf.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder h(CharSequence charSequence) {
        return a(charSequence, 1.5f, c);
    }

    @Override // defpackage.xo
    public SpannableStringBuilder i(CharSequence charSequence) {
        return a(charSequence, 1.0f, d);
    }

    @Override // defpackage.xo
    public SpannableStringBuilder j(CharSequence charSequence) {
        return a(charSequence, 1.0f, c);
    }

    @Override // defpackage.xo
    public SpannableStringBuilder k(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new FontSpan(1.0f, 3, c), 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder l(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new EmailSpan(charSequence.toString(), g), 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder m(CharSequence charSequence) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new b(f), 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder b(CharSequence charSequence, int i, int i2) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new QuotaBulletSpan(i, i2, e, c, 0, this.a.get()), 0, valueOf.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a(CharSequence charSequence, int i) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new MarkDownBulletSpan(i, c, 0), 0, valueOf.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder b(CharSequence charSequence, String str, String str2) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new LinkSpan(str, g), 0, charSequence.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a(CharSequence charSequence, int i, int i2) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new MarkDownBulletSpan(i, c, i2, this.a.get()), 0, valueOf.length(), 33);
        return valueOf;
    }

    private int b() {
        TextView textView = this.a.get();
        if (textView != null) {
            return (textView.getWidth() - textView.getPaddingRight()) - textView.getPaddingLeft();
        }
        return 0;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a(CharSequence charSequence, int i, int i2, int i3) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new QuotaBulletSpan(i, i2, e, c, i3, this.a.get()), 0, valueOf.length(), 33);
        return valueOf;
    }

    public SpannableStringBuilder a(CharSequence... charSequenceArr) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf("$");
        valueOf.setSpan(new a(b(), f, charSequenceArr), 0, valueOf.length(), 33);
        return valueOf;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a(String str) {
        return a(str.split("\n"));
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a(CharSequence charSequence, String str, String str2) {
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = "$";
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        Drawable drawable = null;
        Html.ImageGetter imageGetter = this.b;
        if (imageGetter != null) {
            drawable = imageGetter.getDrawable(str);
        }
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        valueOf.setSpan(new ImageSpan(drawable, str), 0, valueOf.length(), 33);
        return valueOf;
    }

    protected SpannableStringBuilder a(CharSequence charSequence, float f2, int i) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.setSpan(new FontSpan(f2, 1, i), 0, valueOf.length(), 33);
        return valueOf;
    }

    private SpannableStringBuilder a(CharSequence charSequence, float f2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new FontSpan(f2, 1, c), 0, spannableStringBuilder.length(), 33);
        d dVar = new d(new ColorDrawable(h), b(), 5);
        spannableStringBuilder.append('\n');
        spannableStringBuilder.append((CharSequence) "$");
        spannableStringBuilder.setSpan(dVar, charSequence.length() + 1 + 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // defpackage.xo
    public SpannableStringBuilder a() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("$");
        spannableStringBuilder.setSpan(new d(new ColorDrawable(h), b(), 10), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }
}
