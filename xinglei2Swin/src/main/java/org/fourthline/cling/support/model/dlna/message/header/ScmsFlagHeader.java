package org.fourthline.cling.support.model.dlna.message.header;

import java.util.regex.Pattern;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.support.model.dlna.types.ScmsFlagType;

public class ScmsFlagHeader extends DLNAHeader<ScmsFlagType> {
    static final Pattern pattern = Pattern.compile("^[01]{2}$", 2);

    public void setString(String str) throws InvalidHeaderException {
        if (pattern.matcher(str).matches()) {
            boolean z = false;
            boolean z2 = str.charAt(0) == '0';
            if (str.charAt(1) == 48) {
                z = true;
            }
            setValue(new ScmsFlagType(z2, z));
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid ScmsFlag header value: ");
        stringBuilder.append(str);
        throw new InvalidHeaderException(stringBuilder.toString());
    }

    public String getString() {
        ScmsFlagType scmsFlagType = (ScmsFlagType) getValue();
        StringBuilder stringBuilder = new StringBuilder();
        String str = "0";
        String str2 = "1";
        stringBuilder.append(scmsFlagType.isCopyright() ? str : str2);
        if (!scmsFlagType.isOriginal()) {
            str = str2;
        }
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
