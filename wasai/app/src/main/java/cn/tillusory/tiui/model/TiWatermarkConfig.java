package cn.tillusory.tiui.model;

import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.custom.TiConfigTools;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class TiWatermarkConfig {
    private List<TiWatermark> watermarks;

    public List<TiWatermark> getWatermarks() {
        return this.watermarks;
    }

    public void setWatermarks(List<TiWatermark> list) {
        this.watermarks = list;
    }

    /* loaded from: classes.dex */
    public static class TiWatermark {
        public static final TiWatermark NO_WATERMARK = new TiWatermark(0, 0, 0, "", "", true);
        private boolean downloaded;
        private String name;
        private int ratio;
        private String thumb;

        /* renamed from: x */
        private int f7378x;

        /* renamed from: y */
        private int f7379y;

        public TiWatermark(int i, int i2, int i3, String str, String str2, boolean z) {
            this.f7378x = i;
            this.f7379y = i2;
            this.ratio = i3;
            this.name = str;
            this.thumb = str2;
            this.downloaded = z;
        }

        public int getX() {
            return this.f7378x;
        }

        public void setX(int i) {
            this.f7378x = i;
        }

        public int getY() {
            return this.f7379y;
        }

        public void setY(int i) {
            this.f7379y = i;
        }

        public int getRatio() {
            return this.ratio;
        }

        public void setRatio(int i) {
            this.ratio = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getThumb() {
            return TiSDK.getWatermarkUrl() + File.separator + this.thumb;
        }

        public void setThumb(String str) {
            this.thumb = str;
        }

        public boolean isDownloaded() {
            return this.downloaded;
        }

        public void setDownloaded(boolean z) {
            this.downloaded = z;
        }

        public void downloaded() {
            TiWatermarkConfig watermarkList = TiConfigTools.getInstance().getWatermarkList();
            for (TiWatermark tiWatermark : watermarkList.watermarks) {
                if (tiWatermark.name == this.name) {
                    tiWatermark.setDownloaded(true);
                }
            }
            TiConfigTools.getInstance().watermarkDownload(new Gson().toJson(watermarkList));
        }
    }
}
