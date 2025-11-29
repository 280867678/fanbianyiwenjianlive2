package cn.tillusory.tiui.model;

import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.custom.TiConfigTools;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class TiStickerConfig {
    private List<TiSticker> stickers;

    public String toString() {
        return "TiStickerConfig{tiStickers=" + this.stickers.size() + "个}";
    }

    public List<TiSticker> getStickers() {
        return this.stickers;
    }

    public TiStickerConfig(List<TiSticker> list) {
        this.stickers = list;
    }

    public void setStickers(List<TiSticker> list) {
        this.stickers = list;
    }

    /* loaded from: classes.dex */
    public static class TiSticker {
        public static final TiSticker NO_STICKER = new TiSticker("", "", ",", "", false, true);
        private String category;
        private String dir;
        private boolean downloaded;
        private String name;
        private String thumb;
        private boolean voiced;

        public TiSticker(String str, String str2, String str3, String str4, boolean z, boolean z2) {
            this.name = str;
            this.dir = str2;
            this.category = str3;
            this.thumb = str4;
            this.voiced = z;
            this.downloaded = z2;
        }

        public String toString() {
            return "TiSticker{name='" + this.name + "', dir='" + this.dir + "', category='" + this.category + "', thumb='" + this.thumb + "', voiced=" + this.voiced + ", downloaded=" + this.downloaded + '}';
        }

        public String getUrl() {
            return TiSDK.getStickerUrl() + File.separator + this.dir + ".zip";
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
            return TiSDK.getStickerUrl() + File.separator + this.thumb;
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

        public void setDownloaded(boolean z) {
            this.downloaded = z;
        }

        public void downloaded() {
            TiStickerConfig stickerConfig = TiConfigTools.getInstance().getStickerConfig();
            for (TiSticker tiSticker : stickerConfig.getStickers()) {
                if (this.name.equals(tiSticker.name) && tiSticker.thumb.equals(this.thumb)) {
                    tiSticker.setDownloaded(true);
                }
            }
            TiConfigTools.getInstance().stickerDownload(new Gson().toJson(stickerConfig));
        }
    }
}
