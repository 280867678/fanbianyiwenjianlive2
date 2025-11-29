package com.github.mjdev.libaums.f.f;

import android.util.Log;
import com.github.mjdev.libaums.f.b;
import com.github.mjdev.libaums.f.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FileSystemPartitionTable.java */
/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5286b = "a";

    /* renamed from: a  reason: collision with root package name */
    List<c> f5287a = new ArrayList();

    public a(com.github.mjdev.libaums.d.a aVar, com.github.mjdev.libaums.e.b bVar) {
        Log.i(f5286b, m4304("\uf6d0饺痚ﾑ\uf6f2餵痎\uffdf\uf6f2饰痙ﾖ\uf6f5饰疏ﾈ\uf6ff饡症ﾐ\uf6e3饡疏ﾏ\uf6f7饧痛ﾖ\uf6e2饼痀ﾑ\uf6b6饡痎ﾝ\uf6fa饰疃\uffdf\uf6ef饴痖\uffde").intern());
        int f2 = ((int) bVar.f()) / aVar.a();
        if (bVar.f() % aVar.a() != 0) {
            Log.w(f5286b, m4304("\uf6f0饦疏ﾜ\uf6f7饥痎ﾜ\uf6ff饡痖\uffdf\uf6ff饦疏ﾑ\uf6f9饡疏ﾒ\uf6e3饹痛ﾖ\uf6e6饹痊\uffdf\uf6f9饳疏ﾝ\uf6fa饺痌ﾔ\uf6b6饦痆ﾅ\uf6f3").intern());
        }
        this.f5287a.add(new c(bVar.a(), 0, f2));
    }

    /* renamed from: ٌٌٌٍٍٍُُِِّْْٖٖٜٟٜٜٙٔٔ٘٘٘٘٘ٚٗٝٞٛٚٞ٘ٓٝٛٙٚ  reason: not valid java name and contains not printable characters */
    private static int m4303(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1968967338;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍٍُْْْْٕٖٕٟٖٜٙٝٗٛٓٙٛٙٔٙٗٞٛٔٞٞٓٛٙٗ  reason: not valid java name and contains not printable characters */
    private static String m4304(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63126));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39189));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30127));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.f.b
    public List<c> a() {
        return this.f5287a;
    }

    @Override // com.github.mjdev.libaums.f.b
    public int b() {
        return 0;
    }
}
