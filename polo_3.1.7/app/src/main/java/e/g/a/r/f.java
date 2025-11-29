package e.g.a.r;

import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import e.g.a.n;

/* compiled from: Md5FileNameGenerator.java */
/* loaded from: classes.dex */
public class f implements c {
    @Override // e.g.a.r.c
    public String a(String str) {
        String b2 = b(str);
        String a2 = n.a(str);
        if (TextUtils.isEmpty(b2)) {
            return a2;
        }
        return a2 + InstructionFileId.DOT + b2;
    }

    public final String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }
}
