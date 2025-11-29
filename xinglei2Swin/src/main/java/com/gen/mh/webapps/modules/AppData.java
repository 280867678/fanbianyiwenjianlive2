package com.gen.mh.webapps.modules;

import com.gen.mh.webapps.database.DBModule;
import com.gen.mh.webapps.database.DatabaseProperty;
import com.gen.mh.webapps.database.DatabaseTable;
import com.gen.mh.webapps.database.Table;
import com.gen.mh.webapps.database.Table.Blob;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.SerializableUtils;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@DatabaseTable(version = "1.6")
public class AppData extends DBModule {
    @DatabaseProperty(index = true)
    private String appID;
    @DatabaseProperty
    private String scope;
    private Map<String, Object> scopeMap = null;
    @DatabaseProperty
    private Blob storageBlob;
    private boolean storageBlobChange = false;
    public Map<String, Object> storageBlobMap = null;

    public String getAppID() {
        return this.appID;
    }

    public void setAppID(String str) {
        this.appID = str;
    }

    public Map<String, Object> getScopeMap() {
        if (this.scopeMap == null) {
            if (this.scope == null) {
                this.scopeMap = new HashMap();
            } else {
                this.scopeMap = (Map) new Gson().fromJson(this.scope, Map.class);
            }
        }
        return this.scopeMap;
    }

    public Map<String, Object> getStorageBlobMap() {
        if (this.storageBlobMap == null) {
            Blob blob = this.storageBlob;
            if (blob == null) {
                this.storageBlobMap = new StorageLinkedHashMap(true);
            } else {
                Map storageLinkedHashMap;
                try {
                    this.storageBlobMap = SerializableUtils.deSerializableMap(blob.getBuffer());
                    if (this.storageBlobMap == null) {
                        storageLinkedHashMap = new StorageLinkedHashMap(true);
                        this.storageBlobMap = storageLinkedHashMap;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (this.storageBlobMap == null) {
                        storageLinkedHashMap = new StorageLinkedHashMap(true);
                    }
                } catch (Throwable th) {
                    if (this.storageBlobMap == null) {
                        this.storageBlobMap = new StorageLinkedHashMap(true);
                    }
                }
            }
        }
        return this.storageBlobMap;
    }

    public Object getStorageBlob(String str) {
        return getStorageBlobMap().containsKey(str) ? getStorageBlobMap().get(str) : null;
    }

    public void setStorageBlob(String str, Object obj) {
        getStorageBlobMap().put(str, obj);
        this.storageBlobChange = true;
        SerializableUtils.clearLast(getStorageBlobMap());
        Logger.i("setData", "key success");
    }

    public void clearStorageBlob() {
        getStorageBlobMap().clear();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("storageBlobMap.size = ");
        stringBuilder.append(getStorageBlobMap().size());
        Logger.i("storageBlobMap", stringBuilder.toString());
        this.storageBlobChange = true;
    }

    public void clearStorageBlob(String str) {
        getStorageBlobMap().remove(str);
        this.storageBlobChange = true;
    }

    public static AppData fromAppID(String str) {
        AppData appData;
        try {
            Table from = Table.from(AppData.class);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("appID=\"");
            stringBuilder.append(str);
            stringBuilder.append("\"");
            appData = (AppData) from.findOne(stringBuilder.toString());
            if (appData != null) {
                return appData;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        appData = new AppData();
        appData.setAppID(str);
        return appData;
    }

    public static AppData[] fromAppID() {
        try {
            AppData[] appDataArr = (AppData[]) Table.from(AppData.class).findAll();
            if (appDataArr != null) {
                return appDataArr;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AppData[0];
    }

    public void save() {
        if (this.storageBlobChange) {
            try {
                if (getStorageBlobMap() != null) {
                    this.storageBlob = new Blob(SerializableUtils.serializableMap(getStorageBlobMap()));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        super.save();
    }
}
