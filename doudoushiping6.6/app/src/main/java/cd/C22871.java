package cd;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22871 {
    private static final String TAG = "ResourcesFlusher";

    /* renamed from: ̗̙̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    private static Field f69443;

    /* renamed from: ̗̙̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private static boolean f69444;

    /* renamed from: ̗̙̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    private static boolean f69445;

    /* renamed from: ̗̙̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    private static boolean f69446;

    /* renamed from: ̗̙̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    private static Class f69447;

    /* renamed from: ̗̙̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    private static Field f69448;

    /* renamed from: ̙̗̗̖̖̖  reason: not valid java name and contains not printable characters */
    private static boolean f69449;

    /* renamed from: ̙̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    private static Field f69450;

    C22871() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static boolean m68879(@AbstractC22905 Resources resources) {
        if (Build.VERSION.SDK_INT >= 24) {
            return m68878(resources);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return m68877(resources);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return m68880(resources);
        }
        return false;
    }

    @AbstractC22935(21)
    /* renamed from: ̖ */
    private static boolean m68880(@AbstractC22905 Resources resources) {
        if (!f69446) {
            try {
                f69448 = Resources.class.getDeclaredField(CryptoBox.decrypt("D4E7D69B65351B66A98605BE70161272"));
                f69448.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB925E681D22F843979E534D6431E6DE1F223DA107FB26D09410B73544B79F1AAC21DFFE410989A45F04"), e);
            }
            f69446 = true;
        }
        Field field = f69448;
        if (field == null) {
            return false;
        }
        Map map = null;
        try {
            map = (Map) field.get(resources);
        } catch (IllegalAccessException e2) {
            Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB92946D054ECFEA3F807852BE047CB2C36C22810DEC58881CEBFA314E537A40273930573BAFCA5AFD16"), e2);
        }
        if (map == null) {
            return false;
        }
        map.clear();
        return true;
    }

    @AbstractC22935(23)
    /* renamed from: ̗̙ */
    private static boolean m68877(@AbstractC22905 Resources resources) {
        if (!f69446) {
            try {
                f69448 = Resources.class.getDeclaredField(CryptoBox.decrypt("D4E7D69B65351B66A98605BE70161272"));
                f69448.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB925E681D22F843979E534D6431E6DE1F223DA107FB26D09410B73544B79F1AAC21DFFE410989A45F04"), e);
            }
            f69446 = true;
        }
        Object obj = null;
        Field field = f69448;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB92946D054ECFEA3F807852BE047CB2C36C22810DEC58881CEBFA314E537A40273930573BAFCA5AFD16"), e2);
            }
        }
        return (obj == null || obj == null || !m68876(obj)) ? false : true;
    }

    @AbstractC22935(24)
    /* renamed from: ̗̗ */
    private static boolean m68878(@AbstractC22905 Resources resources) {
        Object obj;
        if (!f69445) {
            try {
                f69443 = Resources.class.getDeclaredField(CryptoBox.decrypt("6E8560E319CA6755CB545C8512EC6465"));
                f69443.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB925E681D22F843979E54ED2805009E64F204D950AD5DD166AC0A2D81C035758DE27023DC9E252B5380"), e);
            }
            f69445 = true;
        }
        Field field = f69443;
        if (field == null) {
            return false;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e2) {
            Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB92946D054ECFEA3F807852BE047CB2C36C22810DEC58881CEB5688EBEE5E74B28249B1052233FE9554"), e2);
            obj = null;
        }
        if (obj == null) {
            return false;
        }
        if (!f69446) {
            try {
                f69448 = obj.getClass().getDeclaredField(CryptoBox.decrypt("D4E7D69B65351B66A98605BE70161272"));
                f69448.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB925E681D22F843979E30D7EEA3763A9F1F9207CB959FA5FF9661BF93E1772A8F6E4AB40B3F92B7B0CF"), e3);
            }
            f69446 = true;
        }
        Field field2 = f69448;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e4) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB92946D054ECFEA3F807852BE047CB2C36C34BF06D355CE368E4ADF6331B9AF1DD06D1EBA7FF4614A7CD853D0C7BF4356EE"), e4);
            }
        }
        return obj2 != null && m68876(obj2);
    }

    @AbstractC22935(16)
    /* renamed from: ̙̗ */
    private static boolean m68876(@AbstractC22905 Object obj) {
        if (!f69444) {
            try {
                f69447 = Class.forName(CryptoBox.decrypt("F955D6CD6E76262A49BE66E8884E9C69CFE07B6456C84512B01471134EE50A93A84BC179DC646EAC"));
            } catch (ClassNotFoundException e) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF31225F89D5EFC6C843B72BA720A1BE78E58E12C43AEC13A3012BE28D422A31287161315E844056A62"), e);
            }
            f69444 = true;
        }
        Class cls = f69447;
        if (cls == null) {
            return false;
        }
        if (!f69449) {
            try {
                f69450 = cls.getDeclaredField(CryptoBox.decrypt("F5A67FC372A62F481052D5A01E365CCB959D7F1744051C40"));
                f69450.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB9287C2DAEBDB2D09D1ABB537ABE449335A61F530D4B817F7A1B226CB6578D9F476ABBFFCE309A7753AFCFA1A3173C0AF78"), e2);
            }
            f69449 = true;
        }
        Field field = f69450;
        if (field == null) {
            return false;
        }
        LongSparseArray longSparseArray = null;
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e3) {
            Log.e(CryptoBox.decrypt("CDA265FC851FE040BE7D4797D9231EC50A2B5ED7B61931B1"), CryptoBox.decrypt("20E1F00375A66CF3F21225FB6A2FEB92946D054ECFEA3F80F09E50480C5FE32DACD891C561BF0D14F1EC01DACC9591158FD5BDB6EE13612BA2FE47712105445E51E1F6CCA4F9B34C"), e3);
        }
        if (longSparseArray == null) {
            return false;
        }
        longSparseArray.clear();
        return true;
    }
}
