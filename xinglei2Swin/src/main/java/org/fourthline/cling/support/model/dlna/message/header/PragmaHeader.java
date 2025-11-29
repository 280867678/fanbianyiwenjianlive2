package org.fourthline.cling.support.model.dlna.message.header;

import com.alipay.sdk.util.i;
import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.types.PragmaType;

public class PragmaHeader extends DLNAHeader<List<PragmaType>> {
    public PragmaHeader() {
        setValue(new ArrayList());
    }

    public void setString(String str) throws InvalidHeaderException {
        if (str.length() != 0) {
            int i = 0;
            if (str.endsWith(i.b)) {
                str = str.substring(0, str.length() - 1);
            }
            str = str.split("\\s*;\\s*");
            List arrayList = new ArrayList();
            int length = str.length;
            while (i < length) {
                arrayList.add(PragmaType.valueOf(str[i]));
                i++;
            }
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid Pragma header value: ");
        stringBuilder.append(str);
        throw new InvalidHeaderException(stringBuilder.toString());
    }

    public String getString() {
        String str = "";
        String str2 = str;
        for (PragmaType pragmaType : (List) getValue()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str2.length() == 0 ? str : ",");
            stringBuilder.append(pragmaType.getString());
            str2 = stringBuilder.toString();
        }
        return str2;
    }
}
