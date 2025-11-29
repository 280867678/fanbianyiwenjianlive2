package kotlin.p507io;

import java.io.File;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\u0006"}, m10020e = {"constructMessage", "", "file", "Ljava/io/File;", "other", "reason", "kotlin-stdlib"})
/* renamed from: kotlin.io.e */
/* loaded from: classes.dex */
public final class C19494e {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final String m10909b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "sb.toString()");
        return sb2;
    }
}
