package co.tinode.tinodesdk.model;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.SPUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class JCConfigData implements Serializable {
    String httpHost;
    JCCoreUserData jcCoreUserData;
    JCInitData jcInitData;
    String websocketHost;

    public void setHost(String str, String str2) {
        this.httpHost = str;
        this.websocketHost = str2;
    }

    public void save() {
        SPUtils.putData("JCConfigData", this);
    }

    public static JCConfigData getInstance() {
        String str = "" + SPUtils.getData("JCConfigData", "");
        if (!JCCoreHttpInterface.isNull(str)) {
            return (JCConfigData) new Gson().fromJson(str, new TypeToken<JCConfigData>() { // from class: co.tinode.tinodesdk.model.JCConfigData.1
            }.getType());
        }
        return new JCConfigData();
    }

    public boolean isCfg() {
        return !JCCoreHttpInterface.isNull(this.httpHost) && !JCCoreHttpInterface.isNull(this.websocketHost);
    }

    public boolean isInit() {
        JCInitData jCInitData;
        return isCfg() && (jCInitData = this.jcInitData) != null && !JCCoreHttpInterface.isNull(jCInitData.getToken());
    }

    public boolean isLogin() {
        JCCoreUserData jCCoreUserData;
        if (isInit() && (jCCoreUserData = this.jcCoreUserData) != null) {
            return jCCoreUserData.getId() > 0 ? true : true;
        }
        return false;
    }

    public String getHttpHost() {
        return this.httpHost;
    }

    public void setHttpHost(String str) {
        this.httpHost = str;
    }

    public String getWebsocketHost() {
        return this.websocketHost;
    }

    public void setWebsocketHost(String str) {
        this.websocketHost = str;
    }

    public JCInitData getJcInitData() {
        JCInitData jCInitData = this.jcInitData;
        return jCInitData == null ? new JCInitData() : jCInitData;
    }

    public void setJcInitData(JCInitData jCInitData) {
        this.jcInitData = jCInitData;
    }

    public JCCoreUserData getJcCoreUserData() {
        JCCoreUserData jCCoreUserData = this.jcCoreUserData;
        return jCCoreUserData == null ? new JCCoreUserData() : jCCoreUserData;
    }

    public void setJcCoreUserData(JCCoreUserData jCCoreUserData) {
        this.jcCoreUserData = jCCoreUserData;
    }
}
