package com.gen.mh.webapp_extensions.modules;

import android.text.TextUtils;
import com.gen.mh.webapps.database.DBModule;
import com.gen.mh.webapps.database.DatabaseProperty;
import com.gen.mh.webapps.database.DatabaseTable;
import com.gen.mh.webapps.database.Table;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@DatabaseTable(version = "1.3")
public class AppInfo extends DBModule {
    @DatabaseProperty(index = true)
    private String appID;
    @DatabaseProperty
    private int needUpdate;
    @DatabaseProperty
    private String title;
    @DatabaseProperty
    private String version;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppInfo{appID='");
        stringBuilder.append(this.appID);
        stringBuilder.append('\'');
        stringBuilder.append(", title='");
        stringBuilder.append(this.title);
        stringBuilder.append('\'');
        stringBuilder.append(", version='");
        stringBuilder.append(this.version);
        stringBuilder.append('\'');
        stringBuilder.append(", needUpdate=");
        stringBuilder.append(this.needUpdate);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void setAppID(String str) {
        this.appID = str;
    }

    public String getAppID() {
        return this.appID;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getVersion() {
        return this.version;
    }

    public int isNeedUpdate() {
        return this.needUpdate;
    }

    public void setNeedUpdate(int i) {
        this.needUpdate = i;
    }

    public static AppInfo fromAppID(String str) {
        AppInfo appInfo;
        try {
            Table from = Table.from(AppInfo.class);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("appID=\"");
            stringBuilder.append(str);
            stringBuilder.append("\"");
            appInfo = (AppInfo) from.findOne(stringBuilder.toString());
            if (appInfo != null) {
                return appInfo;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        appInfo = new AppInfo();
        appInfo.setAppID(str);
        return appInfo;
    }

    public static List<AppInfo> findAll() {
        List arrayList = new ArrayList();
        try {
            AppInfo[] appInfoArr = (AppInfo[]) Table.from(AppInfo.class).findAll();
            if (appInfoArr != null) {
                return Arrays.asList(appInfoArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public boolean isNewVersion(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.version) || TextUtils.equals(str, this.version) || getVersionCode(str) <= getVersionCode(this.version)) {
            return false;
        }
        return true;
    }

    private int getVersionCode(String str) {
        try {
            return Integer.valueOf(str.substring(0, str.indexOf("."))).intValue();
        } catch (String str2) {
            str2.printStackTrace();
            return 0;
        }
    }
}
