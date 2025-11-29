package cn.tillusory.tiui.model;

import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.custom.TiConfigTools;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class TiInteractionConfig {
    private List<TiInteraction> interactions;

    public List<TiInteraction> getInteractions() {
        return this.interactions;
    }

    public void setInteractions(List<TiInteraction> list) {
        this.interactions = list;
    }

    /* loaded from: classes.dex */
    public static class TiInteraction {
        public static final TiInteraction NO_INTERACTION = new TiInteraction("", "", "", "", false, true, "");
        private String category;
        private String dir;
        private boolean downloaded;
        private String hint;
        private String name;
        private String thumb;
        private boolean voiced;

        public TiInteraction(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5) {
            this.name = str;
            this.dir = str2;
            this.category = str3;
            this.thumb = str4;
            this.voiced = z;
            this.downloaded = z2;
            this.hint = str5;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getDir() {
            return this.dir;
        }

        public void setDir(String str) {
            this.dir = str;
        }

        public String getCategory() {
            return this.category;
        }

        public void setCategory(String str) {
            this.category = str;
        }

        public String getThumb() {
            return TiSDK.getInteractionUrl() + File.separator + this.thumb;
        }

        public void setThumb(String str) {
            this.thumb = str;
        }

        public boolean isVoiced() {
            return this.voiced;
        }

        public void setVoiced(boolean z) {
            this.voiced = z;
        }

        public boolean isDownloaded() {
            return this.downloaded;
        }

        public String getUrl() {
            return TiSDK.getInteractionUrl() + File.separator + this.dir + ".zip";
        }

        public void downloaded() {
            TiInteractionConfig interactionList = TiConfigTools.getInstance().getInteractionList();
            for (TiInteraction tiInteraction : interactionList.getInteractions()) {
                if (tiInteraction.dir == this.dir && tiInteraction.name == this.name) {
                    tiInteraction.setDownloaded(true);
                }
            }
            TiConfigTools.getInstance().interactionDownload(new Gson().toJson(interactionList));
        }

        public void setDownloaded(boolean z) {
            this.downloaded = z;
        }

        public String getHint() {
            return this.hint;
        }

        public void setHint(String str) {
            this.hint = str;
        }
    }
}
