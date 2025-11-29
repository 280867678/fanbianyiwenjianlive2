package tencent.p332jt;

import java.util.Comparator;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: tencent.jt.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2776b implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C2776b f12081a = new C2776b();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        Map<String, CipherSuite> map = CipherSuite.f12209b;
        int min = Math.min(str.length(), str2.length());
        int i = 4;
        while (true) {
            if (i < min) {
                char charAt = str.charAt(i);
                char charAt2 = str2.charAt(i);
                if (charAt == charAt2) {
                    i++;
                } else if (charAt < charAt2) {
                    return -1;
                }
            } else {
                int length = str.length();
                int length2 = str2.length();
                if (length == length2) {
                    return 0;
                }
                if (length < length2) {
                    return -1;
                }
            }
        }
        return 1;
    }
}
