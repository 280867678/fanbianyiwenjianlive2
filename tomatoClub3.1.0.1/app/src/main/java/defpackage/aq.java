package defpackage;

import android.graphics.Color;
import android.text.Editable;
import android.text.Html;
import android.widget.TextView;
import com.zzhoujay.markdown.style.MarkDownBulletSpan;
import com.zzhoujay.markdown.style.b;
import java.lang.ref.SoftReference;
import java.util.Stack;
import org.xml.sax.XMLReader;

/* compiled from: HtmlTagHandler.java */
/* renamed from: aq  reason: default package */
/* loaded from: classes2.dex */
public class aq implements Html.TagHandler {
    private static final int e = Color.parseColor("#F0F0F0");
    private static final int f = Color.parseColor("#333333");
    private SoftReference<TextView> d;
    private int c = 0;
    private Stack<Integer> a = new Stack<>();
    private Stack<Boolean> b = new Stack<>();

    public aq(TextView textView) {
        this.d = new SoftReference<>(textView);
    }

    private void a(String str, Editable editable, XMLReader xMLReader) {
        char c;
        String lowerCase = str.toLowerCase();
        int hashCode = lowerCase.hashCode();
        if (hashCode == 3549) {
            if (lowerCase.equals("ol")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 3735) {
            if (hashCode == 111267 && lowerCase.equals("pre")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (lowerCase.equals("ul")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            this.b.push(true);
            editable.append('\n');
        } else if (c == 1) {
            this.b.push(false);
            editable.append('\n');
        }
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
        if (z) {
            a(str, editable, xMLReader);
            this.a.push(Integer.valueOf(editable.length()));
            return;
        }
        a(this.a.isEmpty() ? 0 : this.a.pop().intValue(), editable.length(), str.toLowerCase(), editable, xMLReader);
    }

    private void a(int i, int i2, String str, Editable editable, XMLReader xMLReader) {
        char c;
        String lowerCase = str.toLowerCase();
        int hashCode = lowerCase.hashCode();
        int i3 = -1;
        if (hashCode == 3453) {
            if (lowerCase.equals("li")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 3549) {
            if (lowerCase.equals("ol")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 3735) {
            if (hashCode == 3059181 && lowerCase.equals("code")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (lowerCase.equals("ul")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            editable.setSpan(new b(e), i, i2, 33);
        } else if (c == 1 || c == 2) {
            editable.append('\n');
            if (!this.b.isEmpty()) {
                this.b.pop();
            }
        } else if (c == 3) {
            if (this.b.peek().booleanValue()) {
                this.c = 0;
            } else {
                i3 = this.c + 1;
                this.c = i3;
            }
            editable.append('\n');
            TextView textView = this.d.get();
            if (textView != null) {
                editable.setSpan(new MarkDownBulletSpan(this.b.size() - 1, f, i3, textView), i, editable.length(), 33);
            }
        }
    }
}
