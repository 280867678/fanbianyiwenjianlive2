package com.tencent.tinker.loader.shareutil;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ShareArkHotDiffPatchInfo {
    public String name;
    public String patchMd5;
    public String path;

    public ShareArkHotDiffPatchInfo(String str, String str2, String str3) {
        this.name = str2;
        this.patchMd5 = str3;
        this.path = str;
    }

    public static void parseDiffPatchInfo(String str, ArrayList<ShareArkHotDiffPatchInfo> arrayList) {
        String[] split;
        String[] split2;
        if (!(str == null || arrayList == null)) {
            for (String str2 : str.split("\n")) {
                if (str2 != null && str2.length() > 0 && (split2 = str2.split(C16737c.f52602r, 4)) != null && split2.length >= 3) {
                    arrayList.add(new ShareArkHotDiffPatchInfo(split2[1].trim(), split2[0].trim(), split2[2].trim()));
                }
            }
        }
    }

    public static boolean checkDiffPatchInfo(ShareArkHotDiffPatchInfo shareArkHotDiffPatchInfo) {
        if (shareArkHotDiffPatchInfo == null) {
            return false;
        }
        String str = shareArkHotDiffPatchInfo.name;
        String str2 = shareArkHotDiffPatchInfo.patchMd5;
        return str != null && str.length() > 0 && str2 != null && str2.length() == 32;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.name);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(this.path);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(this.patchMd5);
        return stringBuffer.toString();
    }
}
