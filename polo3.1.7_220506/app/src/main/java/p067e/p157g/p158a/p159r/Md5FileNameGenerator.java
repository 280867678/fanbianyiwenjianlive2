package p067e.p157g.p158a.p159r;

import android.text.TextUtils;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import p067e.p157g.p158a.ProxyCacheUtils;

/* renamed from: e.g.a.r.f */
/* loaded from: classes.dex */
public class Md5FileNameGenerator implements FileNameGenerator {
    @Override // p067e.p157g.p158a.p159r.FileNameGenerator
    /* renamed from: a */
    public String mo8858a(String str) {
        String b = m8857b(str);
        String a = ProxyCacheUtils.m8884a(str);
        if (TextUtils.isEmpty(b)) {
            return a;
        }
        return a + InstructionFileId.DOT + b;
    }

    /* renamed from: b */
    public final String m8857b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }
}
