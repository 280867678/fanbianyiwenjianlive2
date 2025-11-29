package javax.servlet;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.OutputStream;
import java.text.MessageFormat;
import java.util.ResourceBundle;

/* loaded from: classes.dex */
public abstract class ServletOutputStream extends OutputStream {

    /* renamed from: a */
    private static final String f59344a = "javax.servlet.LocalStrings";

    /* renamed from: b */
    private static ResourceBundle f59345b = ResourceBundle.getBundle(f59344a);

    /* renamed from: a */
    public void mo4027a(String str) throws IOException {
        if (str == null) {
            str = Constants.f8361n;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ((65280 & charAt) == 0) {
                write(charAt);
            } else {
                throw new CharConversionException(MessageFormat.format(f59345b.getString("err.not_iso8859_1"), new Character(charAt)));
            }
        }
    }

    /* renamed from: a */
    public void m14967a(boolean z) throws IOException {
        String str;
        if (z) {
            str = f59345b.getString("value.true");
        } else {
            str = f59345b.getString("value.false");
        }
        mo4027a(str);
    }

    /* renamed from: a */
    public void m14972a(char c) throws IOException {
        mo4027a(String.valueOf(c));
    }

    /* renamed from: a */
    public void m14969a(int i) throws IOException {
        mo4027a(String.valueOf(i));
    }

    /* renamed from: a */
    public void m14968a(long j) throws IOException {
        mo4027a(String.valueOf(j));
    }

    /* renamed from: a */
    public void m14970a(float f) throws IOException {
        mo4027a(String.valueOf(f));
    }

    /* renamed from: a */
    public void m14971a(double d) throws IOException {
        mo4027a(String.valueOf(d));
    }

    /* renamed from: a */
    public void m14973a() throws IOException {
        mo4027a("\r\n");
    }

    /* renamed from: b */
    public void mo4026b(String str) throws IOException {
        mo4027a(str);
        m14973a();
    }

    /* renamed from: b */
    public void m14961b(boolean z) throws IOException {
        m14967a(z);
        m14973a();
    }

    /* renamed from: b */
    public void m14966b(char c) throws IOException {
        m14972a(c);
        m14973a();
    }

    /* renamed from: b */
    public void m14963b(int i) throws IOException {
        m14969a(i);
        m14973a();
    }

    /* renamed from: b */
    public void m14962b(long j) throws IOException {
        m14968a(j);
        m14973a();
    }

    /* renamed from: b */
    public void m14964b(float f) throws IOException {
        m14970a(f);
        m14973a();
    }

    /* renamed from: b */
    public void m14965b(double d) throws IOException {
        m14971a(d);
        m14973a();
    }
}
