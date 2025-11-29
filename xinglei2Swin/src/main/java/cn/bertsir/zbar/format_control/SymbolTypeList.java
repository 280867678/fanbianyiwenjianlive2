package cn.bertsir.zbar.format_control;

import com.gen.mh.webapps.utils.Logger;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class SymbolTypeList {
    public final int CODABAR = 38;
    public final int CODE128 = 128;
    public final int CODE39 = 39;
    public final int CODE93 = 93;
    public final int DATABAR = 34;
    public final int DATABAR_EXP = 35;
    public final int EAN13 = 13;
    public final int EAN8 = 8;
    public final int I25 = 25;
    public final int ISBN10 = 10;
    public final int ISBN13 = 14;
    public final int NONE = 0;
    public final int PARTIAL = 1;
    public final int PDF417 = 57;
    public final int QRCODE = 64;
    public final int UPCA = 12;
    public final int UPCE = 9;

    public static Map<String, String> getDeclaredFieldNameList() throws IllegalAccessException {
        Map<String, String> hashMap = new HashMap();
        SymbolTypeList symbolTypeList = new SymbolTypeList();
        hashMap.clear();
        for (Field field : SymbolTypeList.class.getDeclaredFields()) {
            field.setAccessible(true);
            String valueOf = String.valueOf(field.getInt(symbolTypeList));
            hashMap.put(valueOf, field.getName());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("变量名称为（首字母大写）：");
            stringBuilder.append(field.getName());
            stringBuilder.append(",");
            stringBuilder.append(valueOf);
            Logger.i("CZ", stringBuilder.toString());
        }
        return hashMap;
    }
}
