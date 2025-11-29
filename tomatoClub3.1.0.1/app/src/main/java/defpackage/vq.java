package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: Html2SpannedParser.java */
/* renamed from: vq  reason: default package */
/* loaded from: classes2.dex */
public class vq implements yq {
    private static final Method b;
    private Html.TagHandler a;

    static {
        Method method;
        try {
            method = Class.forName("to").getMethod("fromHtml", String.class, Html.ImageGetter.class, Html.TagHandler.class);
        } catch (Exception unused) {
            method = null;
        }
        b = method;
    }

    public vq(Html.TagHandler tagHandler) {
        this.a = tagHandler;
    }

    @Override // defpackage.yq
    public Spanned a(String str) {
        Method method = b;
        if (method != null) {
            try {
                return (Spanned) method.invoke(null, str, null, this.a);
            } catch (Exception e) {
                Log.d("Html2SpannedParser", "Z_FROM_HTML_METHOD invoke failure", e);
            }
        }
        return Html.fromHtml(str, null, this.a);
    }
}
