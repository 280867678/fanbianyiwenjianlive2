package com.bytedance.pangle.download;

import android.content.SharedPreferences;
import com.bytedance.pangle.util.l;
import java.util.List;

/* loaded from: classes7.dex */
public class PluginDownloadBean {
    public List<String> mBackupUrlList;
    public int mFlag;
    public long mFollowId;
    public String mMd5;
    public String mPackageName;
    public String mUrl;
    public int mVersionCode;
    public int mApiVersionMin = 0;
    public int mApiVersionMax = Integer.MAX_VALUE;

    public boolean isUnInstall() {
        return this.mFlag == 1;
    }

    public boolean isRevert() {
        return this.mFlag == 3;
    }

    public boolean allowDownload() {
        l a2 = l.a();
        String str = this.mPackageName;
        int i = this.mVersionCode;
        SharedPreferences sharedPreferences = a2.f1031a;
        return sharedPreferences.getBoolean("ALLOW_DOWNLOAD__" + str + "_" + i, true);
    }
}
