package b.c.a.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import b.a.a.a.a;

/* loaded from: classes.dex */
public class p {
    public String a(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            String str = "";
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                String trim = a(viewGroup.getChildAt(i)).trim();
                if (!trim.equals("")) {
                    str = a.f(str, trim, "\n\n");
                }
            }
            return str;
        } else if (!(view instanceof TextView)) {
            return "";
        } else {
            String charSequence = ((TextView) view).getText().toString();
            return !charSequence.equals("") ? charSequence : "";
        }
    }
}
