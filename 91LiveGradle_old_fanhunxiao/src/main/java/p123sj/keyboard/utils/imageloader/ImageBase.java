package p123sj.keyboard.utils.imageloader;

import android.widget.ImageView;
import java.io.IOException;
import java.util.Locale;

/* renamed from: sj.keyboard.utils.imageloader.ImageBase */
public interface ImageBase {
    void displayImage(String str, ImageView imageView) throws IOException;

    /* renamed from: sj.keyboard.utils.imageloader.ImageBase$Scheme */
    public enum Scheme {
        HTTP("http"),
        HTTPS("https"),
        FILE("file"),
        CONTENT("content"),
        ASSETS("assets"),
        DRAWABLE("drawable"),
        UNKNOWN("");
        
        private String scheme;
        private String uriPrefix;

        private Scheme(String str) {
            this.scheme = str;
            this.uriPrefix = str + "://";
        }

        public static Scheme ofUri(String str) {
            if (str != null) {
                Scheme[] values = values();
                for (Scheme scheme2 : values) {
                    if (scheme2.belongsTo(str)) {
                        return scheme2;
                    }
                }
            }
            return UNKNOWN;
        }

        public String toUri(String str) {
            return this.uriPrefix + str;
        }

        public String crop(String str) {
            if (belongsTo(str)) {
                return str.substring(this.uriPrefix.length());
            }
            throw new IllegalArgumentException(String.format("URI [%1$s] doesn't have expected scheme [%2$s]", str, this.scheme));
        }

        /* access modifiers changed from: protected */
        public boolean belongsTo(String str) {
            return str.toLowerCase(Locale.US).startsWith(this.uriPrefix);
        }

        public static String cropScheme(String str) throws IllegalArgumentException {
            return ofUri(str).crop(str);
        }
    }
}
