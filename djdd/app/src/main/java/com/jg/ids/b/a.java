package com.jg.ids.b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.jg.ids.g;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class a extends g {
    /* renamed from: ًًٌٍَُُِِِّّّّّْٟٕٟٗٗٔٚٚٗٙٗٗٔٙٗ٘٘ٔٛٓٙٛٚٛ  reason: not valid java name and contains not printable characters */
    private static int m4471(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 833829510;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَُِِّّّْْٖٟٜٟٜٟٜ٘ٗٗٞٗٞٓٗٓ٘ٔٝٗٞٛٛٚٙ  reason: not valid java name and contains not printable characters */
    private static String m4472(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42242));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19292));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16748));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public a(Context context) {
        super(context);
    }

    @Override // com.jg.ids.g
    protected final Intent a() {
        Intent intent = new Intent(m4472("ꕡ䬳䄁\uffd1ꕷ䬳䄈ﾖꕱ䭲䄃ﾏꕧ䬲䄈ﾚꕴ䬵䄏ﾚꔬ䬓䄼ﾺꕌ䬕䄨ﾬꕝ䬏䄩ﾭꕔ䬕䄯ﾺ").intern());
        intent.setPackage(m4472("ꕡ䬳䄁\uffd1ꕪ䬩䄍ﾈꕧ䬵䅂ﾗꕵ䬵䄈").intern());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.g
    public final void a(IBinder iBinder) {
        try {
            c cVar = new c(iBinder);
            b(new b(cVar.a(), cVar.b()).a());
            b();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.f
    public final boolean d(Context context) {
        try {
            if (context.getPackageManager().getPackageInfo(m4472("ꕡ䬳䄁\uffd1ꕪ䬩䄍ﾈꕧ䬵䅂ﾗꕵ䬵䄈").intern(), 0) != null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }
}
