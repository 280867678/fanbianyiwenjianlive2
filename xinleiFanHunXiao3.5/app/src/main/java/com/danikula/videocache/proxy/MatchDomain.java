package com.danikula.videocache.proxy;

import com.danikula.videocache.file.FileNameUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class MatchDomain {
    private static final MatchDomain ourInstance = new MatchDomain();

    public static MatchDomain getInstance() {
        return ourInstance;
    }

    private MatchDomain() {
    }

    public String fetchSourceUrl(String str) {
        if (FileNameUtil.isM3U8(str)) {
            return MatchM3U8.getInstance().fetchSourceUrl(str);
        }
        return MatchTs.getInstance().fetchSourceUrl(str);
    }

    public String changeSourceUrl(String str) {
        if (FileNameUtil.isM3U8(str)) {
            return MatchM3U8.getInstance().changeSourceUrl(str);
        }
        return MatchTs.getInstance().changeSourceUrl(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r8 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int findDomainPosition(List<String> list, List<String> list2, String str) {
        ArrayList arrayList;
        if (list2 == null) {
            arrayList = new ArrayList();
        }
        int i = -1;
        if (list == null) {
            return -1;
        }
        arrayList.clear();
        String str2 = str;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str3 = list.get(i2);
            if (str3.endsWith("/")) {
                str3 = str3.substring(0, str3.length() - 1);
            }
            if (str2.endsWith("/")) {
                str2 = str2.substring(0, str2.length() - 1);
            }
            if (!str3.equals(str2)) {
                arrayList.add(str3);
                i = i2;
            }
        }
        return i;
    }
}
