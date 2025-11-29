package p067e.p130f.p131a.p135d;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* renamed from: e.f.a.d.p */
/* loaded from: classes.dex */
public class ExtractVideoInfoUtil {

    /* renamed from: a */
    public MediaMetadataRetriever f13211a;

    public ExtractVideoInfoUtil(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists()) {
                this.f13211a = new MediaMetadataRetriever();
                this.f13211a.setDataSource(context, Uri.parse(file.getAbsolutePath()));
                String b = m9090b();
                if (!TextUtils.isEmpty(b)) {
                    Long.valueOf(b).longValue();
                    return;
                }
                return;
            }
            throw new RuntimeException("path file   not exists !");
        }
        throw new RuntimeException("path must be not null !");
    }

    /* renamed from: a */
    public int m9091a() {
        String extractMetadata = this.f13211a.extractMetadata(19);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.valueOf(extractMetadata).intValue();
        }
        return -1;
    }

    /* renamed from: b */
    public String m9090b() {
        return this.f13211a.extractMetadata(9);
    }

    /* renamed from: c */
    public int m9089c() {
        String extractMetadata = this.f13211a.extractMetadata(18);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.valueOf(extractMetadata).intValue();
        }
        return -1;
    }

    /* renamed from: d */
    public void m9088d() {
        MediaMetadataRetriever mediaMetadataRetriever = this.f13211a;
        if (mediaMetadataRetriever != null) {
            mediaMetadataRetriever.release();
        }
    }
}
