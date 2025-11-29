package tencent.p250h9;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import tencent.p558r7.C4855h6;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
/* renamed from: tencent.h9.b */
/* loaded from: classes.dex */
public final class C2238b {

    /* renamed from: a */
    public static final Set f10155a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* renamed from: b */
    public static final List f10156b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c */
    public static final List f10157c = Arrays.asList("auto", "app", "am");

    /* renamed from: d */
    public static final List f10158d = Arrays.asList("_r", "_dbg");

    /* renamed from: e */
    public static final List f10159e;

    /* renamed from: f */
    public static final List f10160f;

    static {
        String[][] strArr = {C4855h6.f18887a, C4855h6.f18888b};
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            i += strArr[i2].length;
        }
        Object[] copyOf = Arrays.copyOf(strArr[0], i);
        int length = strArr[0].length;
        for (int i3 = 1; i3 < 2; i3++) {
            String[] strArr2 = strArr[i3];
            int length2 = strArr2.length;
            System.arraycopy(strArr2, 0, copyOf, length, length2);
            length += length2;
        }
        f10159e = Arrays.asList((String[]) copyOf);
        f10160f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    /* renamed from: a */
    public static boolean m8318a(String str) {
        return !f10157c.contains(str);
    }
}
