package org.apache.commons.cli;

import java.util.ArrayList;
import java.util.List;

public class GnuParser extends Parser {
    protected String[] flatten(Options options, String[] strArr, boolean z) {
        List arrayList = new ArrayList();
        int i = 0;
        boolean z2 = false;
        while (i < strArr.length) {
            String str = strArr[i];
            String str2 = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
            if (str2.equals(str)) {
                arrayList.add(str2);
                z2 = true;
            } else {
                str2 = HelpFormatter.DEFAULT_OPT_PREFIX;
                if (str2.equals(str)) {
                    arrayList.add(str2);
                } else if (str.startsWith(str2)) {
                    str2 = Util.stripLeadingHyphens(str);
                    if (options.hasOption(str2)) {
                        arrayList.add(str);
                    } else if (str2.indexOf(61) != -1 && options.hasOption(str2.substring(0, str2.indexOf(61)))) {
                        arrayList.add(str.substring(0, str.indexOf(61)));
                        arrayList.add(str.substring(str.indexOf(61) + 1));
                    } else if (options.hasOption(str.substring(0, 2))) {
                        arrayList.add(str.substring(0, 2));
                        arrayList.add(str.substring(2));
                    } else {
                        arrayList.add(str);
                        z2 = z;
                    }
                } else {
                    arrayList.add(str);
                }
            }
            if (z2) {
                while (true) {
                    i++;
                    if (i >= strArr.length) {
                        break;
                    }
                    arrayList.add(strArr[i]);
                }
            }
            i++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
