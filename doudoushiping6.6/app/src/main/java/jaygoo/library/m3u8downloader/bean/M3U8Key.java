package jaygoo.library.m3u8downloader.bean;

import android.net.Uri;
import java.io.Serializable;
import org.eclipse.jetty.util.C20977w;

/* loaded from: classes3.dex */
public class M3U8Key implements Serializable {
    private String url;

    public M3U8Key() {
    }

    public M3U8Key(String str) {
        this.url = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String obtainKeyFileName() {
        String str = this.url;
        if (str == null) {
            return "encryption.key";
        }
        if (str.startsWith("http://") || this.url.startsWith("https://")) {
            return Uri.parse(this.url).getLastPathSegment();
        }
        return this.url;
    }

    public String obtainFullUrl(String str) {
        String str2 = this.url;
        if (str2 == null) {
            return null;
        }
        if (str2.startsWith("http")) {
            return this.url;
        }
        if (this.url.startsWith("//")) {
            return C20977w.f65411c.concat(this.url);
        }
        return str.concat(this.url);
    }
}
