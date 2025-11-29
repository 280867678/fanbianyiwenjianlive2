package defpackage;

import android.text.Spanned;
import android.widget.TextView;
import com.zzhoujay.markdown.a;

/* compiled from: Markdown2SpannedParser.java */
/* renamed from: xq  reason: default package */
/* loaded from: classes2.dex */
public class xq implements yq {
    private TextView a;

    public xq(TextView textView) {
        this.a = textView;
    }

    @Override // defpackage.yq
    public Spanned a(String str) {
        return a.a(str, null, this.a);
    }
}
