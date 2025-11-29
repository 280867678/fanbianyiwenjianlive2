package p034cn.bertsir.zbar.format_control;

import com.gen.p060mh.webapps.utils.Logger;
import com.google.zxing.BarcodeFormat;
import java.util.Map;

/* renamed from: cn.bertsir.zbar.format_control.BarCodeUtil */
public class BarCodeUtil {
    private static final String TAG = "BarCodeUtil";
    private static Map<String, String> declaredFieldNameList;

    static {
        try {
            declaredFieldNameList = SymbolTypeList.getDeclaredFieldNameList();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    public static String getScanTypeNameFromZXingBarCodeFormat(BarcodeFormat barcodeFormat) {
        return String.valueOf(barcodeFormat);
    }

    public static String getScanTypeNameFromSymbolType(int i) {
        Logger.m1712i(TAG, "getScanTypeNameFromSymbolType: " + i);
        return declaredFieldNameList.get(String.valueOf(i));
    }
}
