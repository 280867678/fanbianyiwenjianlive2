package com.gen.p172mh.webapp_extensions.modules;

import com.gen.p172mh.webapps.database.DBModule;
import com.gen.p172mh.webapps.database.DatabaseProperty;
import com.gen.p172mh.webapps.database.DatabaseTable;

@DatabaseTable(version = "1.0")
/* renamed from: com.gen.mh.webapp_extensions.modules.DownloadInfo */
/* loaded from: classes4.dex */
public class DownloadInfo extends DBModule {
    @DatabaseProperty(index = true)
    public String downloadId;
    @DatabaseProperty
    public C5287a downloadState;
    @DatabaseProperty
    public String path;
    @DatabaseProperty
    public String url;

    public String getDownloadId() {
        return this.downloadId;
    }

    public void setDownloadId(String str) {
        this.downloadId = str;
    }

    public C5287a getDownloadState() {
        return this.downloadState;
    }

    public void setDownloadState(C5287a aVar) {
        this.downloadState = aVar;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }
}
