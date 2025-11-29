package cn.bertsir.zbar.format_control;

import com.gen.mh.webapps.utils.Logger;
import com.google.zxing.BarcodeFormat;
import java.util.Map;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getScanTypeNameFromSymbolType: ");
        stringBuilder.append(i);
        Logger.i(TAG, stringBuilder.toString());
        return (String) declaredFieldNameList.get(String.valueOf(i));
    }
}
