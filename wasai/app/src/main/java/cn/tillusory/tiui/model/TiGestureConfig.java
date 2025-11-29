package cn.tillusory.tiui.model;

import cn.tillusory.sdk.TiSDK;
import cn.tillusory.tiui.custom.TiConfigTools;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public class TiGestureConfig {
    private List<TiGesture> gestures;

    public List<TiGesture> getGestures() {
        return this.gestures;
    }

    public void setGestures(List<TiGesture> list) {
        this.gestures = list;
    }

    /* loaded from: classes.dex */
    public static class TiGesture {
        public static final TiGesture NO_Gesture = new TiGesture("", "", "", "", false, true, "");
        private String category;
        private String dir;
        private boolean downloaded;
        private String hint;
        private String name;
        private String thumb;
        private boolean voiced;

        public TiGesture(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5) {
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
            return TiSDK.getGestureUrl() + File.separator + this.thumb;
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
            return TiSDK.getGestureUrl() + File.separator + this.dir + ".zip";
        }

        public void setDownloaded(boolean z) {
            this.downloaded = z;
        }

        public void downloaded() {
            TiGestureConfig gestureList = TiConfigTools.getInstance().getGestureList();
            for (TiGesture tiGesture : gestureList.gestures) {
                if (tiGesture.name.equals(this.name) && tiGesture.dir.equals(this.dir)) {
                    tiGesture.setDownloaded(true);
                }
            }
            TiConfigTools.getInstance().gestureDownload(new Gson().toJson(gestureList));
        }

        public String getHint() {
            return this.hint;
        }

        public void setHint(String str) {
            this.hint = str;
        }
    }
}
