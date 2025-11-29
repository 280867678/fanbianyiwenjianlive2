package d.m;

import d.j.b.d;
import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class c implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public final Pattern f2942b;

    public c(String str) {
        d.d(str, "pattern");
        Pattern compile = Pattern.compile(str);
        d.c(compile, "Pattern.compile(pattern)");
        d.d(compile, "nativePattern");
        this.f2942b = compile;
    }

    public final boolean a(CharSequence charSequence) {
        d.d(charSequence, "input");
        return this.f2942b.matcher(charSequence).matches();
    }

    public String toString() {
        String pattern = this.f2942b.toString();
        d.c(pattern, "nativePattern.toString()");
        return pattern;
    }
}
