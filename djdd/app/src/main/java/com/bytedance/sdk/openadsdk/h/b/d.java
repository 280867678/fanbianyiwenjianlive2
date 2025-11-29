package com.bytedance.sdk.openadsdk.h.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: VideoProxyDBHelper.java */
/* loaded from: classes.dex */
public class d extends SQLiteOpenHelper {
    public d(Context context) {
        super(context, m2166("量\u08bf\ud87cﾐ釋\u08ae\ud84dﾠ釈\u08af\ud848ﾠ重ࢢ\ud847ﾚ釔ࣥ\ud847ﾝ").intern(), (SQLiteDatabase.CursorFactory) null, 3);
    }

    /* renamed from: ًًٌٌٍَُِِِِّّٟٜٕٖٖٕٕٟٙٙٝٓٞٛٚٚٙٛٔٓٗٙٔٔ٘ٔ٘  reason: not valid java name and contains not printable characters */
    private static int m2165(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1795446699;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍَََُُُُّّْْْْٜٜٖٟٓٔٛٙٚٞٗٔ٘ٚٔٙٗٓ٘ٛٔٗ  reason: not valid java name and contains not printable characters */
    private static String m2166(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37307));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2251));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55331));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(m2166("釸\u0899\ud866ﾾ釯\u088e\ud803ﾫ釺\u0889\ud86fﾺ醛\u0882\ud865\uffdf釵\u0884\ud877\uffdf釾\u0893\ud86aﾬ釯\u0898\ud803ﾉ釒\u08af\ud846ﾐ釤ࢣ\ud857ﾋ釋\u0894\ud84bﾚ釚\u08af\ud846ﾍ釤\u08bf\ud80bﾠ釒\u08af\ud803ﾶ釵\u089f\ud866ﾸ釾\u0899\ud803ﾯ釩\u0882\ud86eﾾ釩\u0892\ud803ﾴ釾\u0892\ud803ﾾ釮\u089f\ud86cﾶ釵\u0888\ud871ﾺ釶\u088e\ud86dﾫ醗ࢠ\ud846ﾆ醛\u089f\ud866ﾧ釯ࣧ\ud84eﾖ釖\u08ae\ud803ﾫ釾\u0893\ud877ￓ釘ࢤ\ud84dﾋ釞ࢥ\ud857ﾳ釞ࢥ\ud844ﾋ釓࣫\ud86aﾱ釯\u088e\ud864ﾺ釩ࣧ\ud845ﾓ釚ࢬ\ud803ﾶ釵\u089f\ud866ﾸ釾\u0899\ud80fﾚ釃\u08bf\ud851ﾞ醛\u089f\ud866ﾧ釯\u08e2").intern());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        String intern = m2166("釺\u0887\ud877ﾺ釩࣫\ud877ﾾ釹\u0887\ud866\uffdf重ࢢ\ud847ﾚ釔\u0894\ud84bﾋ量\u08bb\ud87cﾗ釞ࢪ\ud847ﾚ釉\u0894\ud857\uffdf釺\u088f\ud867\uffdf釸\u0884\ud86fﾪ釶\u0885\ud803ﾚ釃\u08bf\ud851ﾞ醛\u089f\ud866ﾧ釯࣫\ud867ﾺ釽\u088a\ud876ﾳ釯࣫\ud804\uffd8").intern();
        if (i2 == 1) {
            sQLiteDatabase.execSQL(m2166("釺\u0887\ud877ﾺ釩࣫\ud877ﾾ釹\u0887\ud866\uffdf重ࢢ\ud847ﾚ釔\u0894\ud84bﾋ量\u08bb\ud87cﾗ釞ࢪ\ud847ﾚ釉\u0894\ud857\uffdf釺\u088f\ud867\uffdf釸\u0884\ud86fﾪ釶\u0885\ud803ﾙ釗ࢪ\ud844\uffdf釲\u0885\ud877ﾺ釼\u088e\ud871\uffdf釿\u088e\ud865ﾾ釮\u0887\ud877\uffdf醋").intern());
            sQLiteDatabase.execSQL(intern);
        } else if (i2 == 2) {
            sQLiteDatabase.execSQL(intern);
        } else {
            sQLiteDatabase.execSQL(m2166("釿\u0899\ud86cﾯ醛\u089f\ud862ﾽ釷\u088e\ud803ﾶ釽࣫\ud866ﾧ釲\u0898\ud877ﾬ醛\u08bd\ud84aﾛ釞ࢤ\ud87cﾗ量\u08bf\ud853ﾠ釓\u08ae\ud842ﾛ釞\u08b9\ud87cﾋ").intern());
            onCreate(sQLiteDatabase);
        }
    }
}
