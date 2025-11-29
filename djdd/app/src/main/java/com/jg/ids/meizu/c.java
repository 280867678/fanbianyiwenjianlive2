package com.jg.ids.meizu;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.jg.ids.a;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class c extends a implements b {
    /* renamed from: ًًٌٌٌٍٍُِِِّْٟٖٟٖٟٖٕٟٜٗٚ٘ٙٗٝٛٞٛٗٗٚٝٝ٘ٙٗ٘  reason: not valid java name and contains not printable characters */
    private static int m4529(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1417184486;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍِِِِّْْْْٜٖٖٕٟٞٔٝٞٓٞٓٓٓٙٝٗ٘ٞٙٗٙٞٔٔٛ  reason: not valid java name and contains not printable characters */
    private static String m4530(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10069));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43973));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8262));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public c(Context context) {
        super(context, m4530("✸\uaba0 ﾅ✠\uab9a′ﾗ✧\uaba0‧ﾛ").intern());
        a.a().a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.a
    public final void a(Message message) {
        if (message != null) {
            try {
                int i2 = message.getData().getInt(m4530("✡\uabbc‶ﾚ").intern(), -1);
                String str = "";
                switch (i2) {
                    case 0:
                        str = a.a().c(this.f5453a);
                        break;
                    case 1:
                        str = a.a().d(this.f5453a);
                        break;
                    case 2:
                        str = a.a().b(this.f5453a);
                        break;
                }
                a(i2, str);
            } catch (Throwable th) {
            }
        }
    }

    @Override // com.jg.ids.a
    protected final void b() {
        b(2);
        b(0);
        b(1);
    }

    private void b(int i2) {
        try {
            Message a2 = a();
            a2.what = 0;
            Bundle bundle = new Bundle();
            bundle.putInt(m4530("✡\uabbc‶ﾚ").intern(), i2);
            a2.setData(bundle);
            b(a2);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.f
    public final boolean d(Context context) {
        return a.a().a(context);
    }

    @Override // com.jg.ids.meizu.b
    public final void a(int i2) {
        switch (i2) {
            case 0:
                b(0);
                return;
            case 1:
                b(1);
                return;
            case 2:
                b(2);
                return;
            default:
                return;
        }
    }
}
