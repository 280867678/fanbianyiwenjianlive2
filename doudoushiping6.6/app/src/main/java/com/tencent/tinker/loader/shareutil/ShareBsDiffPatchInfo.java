package com.tencent.tinker.loader.shareutil;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ShareBsDiffPatchInfo {
    public String md5;
    public String name;
    public String patchMd5;
    public String path;
    public String rawCrc;

    public ShareBsDiffPatchInfo(String str, String str2, String str3, String str4, String str5) {
        this.name = str;
        this.md5 = str2;
        this.rawCrc = str4;
        this.patchMd5 = str5;
        this.path = str3;
    }

    public static void parseDiffPatchInfo(String str, ArrayList<ShareBsDiffPatchInfo> arrayList) {
        String[] split;
        String[] split2;
        if (!(str == null || str.length() == 0)) {
            for (String str2 : str.split("\n")) {
                if (str2 != null && str2.length() > 0 && (split2 = str2.split(C16737c.f52602r, 5)) != null && split2.length >= 5) {
                    arrayList.add(new ShareBsDiffPatchInfo(split2[0].trim(), split2[2].trim(), split2[1].trim(), split2[3].trim(), split2[4].trim()));
                }
            }
        }
    }

    public static boolean checkDiffPatchInfo(ShareBsDiffPatchInfo shareBsDiffPatchInfo) {
        if (shareBsDiffPatchInfo == null) {
            return false;
        }
        String str = shareBsDiffPatchInfo.name;
        String str2 = shareBsDiffPatchInfo.md5;
        return str != null && str.length() > 0 && str2 != null && str2.length() == 32;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.name);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(this.path);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(this.md5);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(this.rawCrc);
        stringBuffer.append(C16737c.f52602r);
        stringBuffer.append(this.patchMd5);
        return stringBuffer.toString();
    }
}
