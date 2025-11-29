package org.fourthline.cling.support.model;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

public class SortCriterion {
    protected final boolean ascending;
    protected final String propertyName;

    public SortCriterion(boolean z, String str) {
        this.ascending = z;
        this.propertyName = str;
    }

    public SortCriterion(String str) {
        String str2 = Marker.ANY_NON_NULL_MARKER;
        this(str.startsWith(str2), str.substring(1));
        if (!str.startsWith(HelpFormatter.DEFAULT_OPT_PREFIX)) {
            if (!str.startsWith(str2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Missing sort prefix +/- on criterion: ");
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
    }

    public boolean isAscending() {
        return this.ascending;
    }

    public String getPropertyName() {
        return this.propertyName;
    }

    public static SortCriterion[] valueOf(String str) {
        int i = 0;
        if (str != null) {
            if (str.length() != 0) {
                List arrayList = new ArrayList();
                str = str.split(",");
                int length = str.length;
                while (i < length) {
                    arrayList.add(new SortCriterion(str[i].trim()));
                    i++;
                }
                return (SortCriterion[]) arrayList.toArray(new SortCriterion[arrayList.size()]);
            }
        }
        return new SortCriterion[0];
    }

    public static String toString(SortCriterion[] sortCriterionArr) {
        if (sortCriterionArr == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        int length = sortCriterionArr.length;
        int i = 0;
        while (true) {
            String str = ",";
            if (i >= length) {
                break;
            }
            stringBuilder.append(sortCriterionArr[i].toString());
            stringBuilder.append(str);
            i++;
        }
        if (stringBuilder.toString().endsWith(str) != null) {
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.ascending ? Marker.ANY_NON_NULL_MARKER : HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(this.propertyName);
        return stringBuilder.toString();
    }
}
