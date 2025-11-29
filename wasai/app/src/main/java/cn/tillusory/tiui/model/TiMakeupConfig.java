package cn.tillusory.tiui.model;

import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.custom.TiConfigTools;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class TiMakeupConfig {
    private List<TiMakeup> makeups;

    public List<TiMakeup> getMakeups() {
        return this.makeups;
    }

    public void setMakeups(List<TiMakeup> list) {
        this.makeups = list;
    }

    /* loaded from: classes.dex */
    public static class TiMakeup {
        public static final TiMakeup NO_MAKEUP = new TiMakeup("", "", "", false);
        private boolean downloaded;
        private String name;
        private String thumb;
        private String type;

        public TiMakeup(String str, String str2, String str3, boolean z) {
            this.name = str;
            this.thumb = str2;
            this.type = str3;
            this.downloaded = z;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getThumb() {
            return TiSDK.getMakeupUrl() + File.separator + this.thumb;
        }

        public void setThumb(String str) {
            this.thumb = str;
        }

        public String getType() {
            return this.type;
        }

        public String getUrl() {
            return TiSDK.getMakeupUrl() + File.separator + this.name + ".png";
        }

        public void downloaded() {
            TiMakeupConfig makeupList = TiConfigTools.getInstance().getMakeupList();
            for (TiMakeup tiMakeup : makeupList.getMakeups()) {
                if (tiMakeup.name.equals(this.name) && tiMakeup.type.equals(this.type)) {
                    tiMakeup.setDownloaded(true);
                }
            }
            TiConfigTools.getInstance().makeupDownLoad(new Gson().toJson(makeupList));
        }

        public void setType(String str) {
            this.type = str;
        }

        public boolean isDownloaded() {
            return this.downloaded;
        }

        public void setDownloaded(boolean z) {
            this.downloaded = z;
        }
    }
}
