package com.yanzhenjie.permission.n;

import a.b.a.g0;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.n.i.c;
import com.yanzhenjie.permission.p.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: Runtime.java */
/* loaded from: classes.dex */
public class g implements com.yanzhenjie.permission.n.h.a {

    /* renamed from: b  reason: collision with root package name */
    private static final a f6207b;

    /* renamed from: c  reason: collision with root package name */
    private static List<String> f6208c;

    /* renamed from: a  reason: collision with root package name */
    private d f6209a;

    /* compiled from: Runtime.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٌٌٌٍَََُِِِِّّْٜٜٖٟٕٖٜٙٛٝٛٚٛٔٔٗٙٙٙٓٞٝ  reason: not valid java name and contains not printable characters */
        private static int m5564(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1525150328);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍُُِِِِّْٜٜٜٟٕٟٕٜٜٞٓٗٓٔٛٗٓٚٛٞٝٛٛٞٞ٘ٙ٘  reason: not valid java name and contains not printable characters */
        private static String m5565(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14814));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11652));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31484));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        f a(d dVar);
    }

    static {
        if (Build.VERSION.SDK_INT >= 23) {
            f6207b = new d();
        } else {
            f6207b = new b();
        }
    }

    public g(d dVar) {
        this.f6209a = dVar;
    }

    private void b(String... strArr) {
        if (f6208c == null) {
            f6208c = a(this.f6209a.f());
        }
        if (strArr.length != 0) {
            for (String str : strArr) {
                if (!f6208c.contains(str) && (!m5562("Ⓖﶔ䈌\uffd1Ⓘﶕ䈅ﾍ⒰ﶒ䈅\uffd1⒩ﶔ䈈ﾜⒺﶖ䈀ﾖ⒳\ufdd5䈑ﾚ⒭ﶖ䈈ﾌ⒬ﶒ䈎ﾑ⓱ﶺ䈥ﾻ⒀ﶭ䈮ﾶ⒜ﶾ䈬ﾾ⒖ﶷ").intern().equals(str) || !f6208c.contains(m5562("Ⓘﶕ䈅ﾍ⒰ﶒ䈅\uffd1⒯ﶞ䈓ﾒⒶﶈ䈒ﾖ⒰ﶕ䉏ﾾ⒛ﶿ䈾ﾩ⒐ﶲ䈢ﾺ⒒ﶺ䈨ﾳ").intern()))) {
                    throw new IllegalStateException(String.format(m5562("⒋ﶓ䈄\uffdf⒯ﶞ䈓ﾒⒶﶈ䈒ﾖ⒰ﶕ䉁ￚ⓮\ufddf䈒\uffdfⒶﶈ䉁ﾑ⒰ﶏ䉁ﾍⒺﶜ䈈ﾌ⒫ﶞ䈓ﾚⒻ\ufddb䈈ﾑ⓿ﶖ䈀ﾑⒶﶝ䈄ﾌ⒫\ufdd5䈙ﾒ⒳").intern(), str));
                }
            }
            return;
        }
        throw new IllegalArgumentException(m5562("⒏ﶗ䈄ﾞ⒬ﶞ䉁ﾚ⒱ﶏ䈄ﾍ⓿ﶚ䈕\uffdf⒳ﶞ䈀ﾌ⒫\ufddb䈎ﾑⒺ\ufddb䈑ﾚ⒭ﶖ䈈ﾌ⒬ﶒ䈎ﾑ⓱").intern());
    }

    /* renamed from: ًًٌٍَُُُِّّّْٖٟٟٕٟٕٜٟٖٕٔٞٝٗٝٛٛٙٗٗ٘ٙٚٝٞٔٚ  reason: not valid java name and contains not printable characters */
    private static String m5562(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9439));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65019));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16993));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍَََُِِِّّّْْٕٖٖٟٕٜٖٟٕٟٝٙٝٔٔٓٗٛٓٚٛٓٞٝ٘  reason: not valid java name and contains not printable characters */
    private static int m5563(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1793557198);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.n.h.a
    public f a(@g0 String... strArr) {
        b(strArr);
        return f6207b.a(this.f6209a).a(strArr);
    }

    @Override // com.yanzhenjie.permission.n.h.a
    public f a(@g0 String[]... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            b(strArr2);
            arrayList.addAll(Arrays.asList(strArr2));
        }
        return a((String[]) arrayList.toArray(new String[0]));
    }

    @Override // com.yanzhenjie.permission.n.h.a
    public c a() {
        return new com.yanzhenjie.permission.n.i.a(this.f6209a);
    }

    private static List<String> a(Context context) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), com.heytap.mcssdk.n.d.MESSAGE_BASE).requestedPermissions;
            if (strArr != null && strArr.length != 0) {
                return Collections.unmodifiableList(Arrays.asList(strArr));
            }
            throw new IllegalStateException(m5562("⒆ﶔ䈔\uffdfⒻﶒ䈅\uffdf⒱ﶔ䈕\uffdf⒭ﶞ䈆ﾖ⒬ﶏ䈄ﾍ⓿ﶚ䈏ﾆ⓿ﶋ䈄ﾍ⒲ﶒ䈒ﾌⒶﶔ䈏ﾌ⓿ﶒ䈏\uffdf⒫ﶓ䈄\uffdf⒲ﶚ䈏ﾖⒹﶞ䈒ﾋ⓱ﶃ䈌ﾓ⓱").intern());
        } catch (PackageManager.NameNotFoundException unused) {
            throw new AssertionError(m5562("⒏ﶚ䈂ﾔⒾﶜ䈄\uffdf⒱ﶚ䈌ﾚ⓿ﶘ䈀ﾑ⒱ﶔ䈕\uffdfⒽﶞ䉁ﾙ⒰ﶎ䈏ﾛ⓱").intern());
        }
    }
}
