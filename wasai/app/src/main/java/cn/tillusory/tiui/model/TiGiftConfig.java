package cn.tillusory.tiui.model;

import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.custom.TiConfigTools;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class TiGiftConfig {
    private List<TiGift> gifts;

    public List<TiGift> getGifts() {
        return this.gifts;
    }

    public void setGifts(List<TiGift> list) {
        this.gifts = list;
    }

    /* loaded from: classes.dex */
    public static class TiGift {
        public static final TiGift NO_GIFT = new TiGift("", "", "", "", false, true);
        private String category;
        private String dir;
        private boolean downloaded;
        private String name;
        private String thumb;
        private boolean voiced;

        public TiGift(String str, String str2, String str3, String str4, boolean z, boolean z2) {
            this.name = str;
            this.dir = str2;
            this.category = str3;
            this.thumb = str4;
            this.voiced = z;
            this.downloaded = z2;
        }

        public String getUrl() {
            return TiSDK.getGiftUrl() + File.separator + this.dir + ".zip";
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
            return TiSDK.getGiftUrl() + File.separator + this.thumb;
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

        public void downLoaded() {
            TiGiftConfig gifList = TiConfigTools.getInstance().getGifList();
            for (TiGift tiGift : gifList.gifts) {
                if (tiGift.name.equals(this.name) && tiGift.thumb.equals(this.thumb)) {
                    tiGift.setDownloaded(true);
                }
            }
            TiConfigTools.getInstance().giftDownload(new Gson().toJson(gifList));
        }

        public void setDownloaded(boolean z) {
            this.downloaded = z;
        }
    }
}
