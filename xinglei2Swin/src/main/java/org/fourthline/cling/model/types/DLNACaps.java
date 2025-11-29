package org.fourthline.cling.model.types;

import java.util.Arrays;
import org.fourthline.cling.model.ModelUtil;

public class DLNACaps {
    final String[] caps;

    public DLNACaps(String[] strArr) {
        this.caps = strArr;
    }

    public String[] getCaps() {
        return this.caps;
    }

    public static DLNACaps valueOf(String str) throws InvalidValueException {
        int i = 0;
        if (str != null) {
            if (str.length() != 0) {
                str = str.split(",");
                String[] strArr = new String[str.length];
                while (i < str.length) {
                    strArr[i] = str[i].trim();
                    i++;
                }
                return new DLNACaps(strArr);
            }
        }
        return new DLNACaps(new String[0]);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (DLNACaps.class == obj.getClass()) {
                return Arrays.equals(this.caps, ((DLNACaps) obj).caps) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.caps);
    }

    public String toString() {
        return ModelUtil.toCommaSeparatedList(getCaps());
    }
}
