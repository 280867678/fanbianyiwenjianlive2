package org.fourthline.cling.support.model.dlna.message.header;

import com.alipay.sdk.util.i;
import org.fourthline.cling.model.message.header.InvalidHeaderException;

public class SupportedHeader extends DLNAHeader<String[]> {
    public SupportedHeader() {
        setValue(new String[0]);
    }

    public void setString(String str) throws InvalidHeaderException {
        if (str.length() != 0) {
            if (str.endsWith(i.b)) {
                str = str.substring(0, str.length() - 1);
            }
            setValue(str.split("\\s*,\\s*"));
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid Supported header value: ");
        stringBuilder.append(str);
        throw new InvalidHeaderException(stringBuilder.toString());
    }

    public String getString() {
        String[] strArr = (String[]) getValue();
        String str = strArr.length > 0 ? strArr[0] : "";
        for (int i = 1; i < strArr.length; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(",");
            stringBuilder.append(strArr[i]);
            str = stringBuilder.toString();
        }
        return str;
    }
}
