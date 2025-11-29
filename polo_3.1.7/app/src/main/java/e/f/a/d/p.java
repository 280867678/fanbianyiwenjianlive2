package e.f.a.d;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* compiled from: ExtractVideoInfoUtil.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public MediaMetadataRetriever f8737a;

    public p(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists()) {
                this.f8737a = new MediaMetadataRetriever();
                this.f8737a.setDataSource(context, Uri.parse(file.getAbsolutePath()));
                String b2 = b();
                if (!TextUtils.isEmpty(b2)) {
                    Long.valueOf(b2).longValue();
                    return;
                }
                return;
            }
            throw new RuntimeException("path file   not exists !");
        }
        throw new RuntimeException("path must be not null !");
    }

    public int a() {
        String extractMetadata = this.f8737a.extractMetadata(19);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.valueOf(extractMetadata).intValue();
        }
        return -1;
    }

    public String b() {
        return this.f8737a.extractMetadata(9);
    }

    public int c() {
        String extractMetadata = this.f8737a.extractMetadata(18);
        if (!TextUtils.isEmpty(extractMetadata)) {
            return Integer.valueOf(extractMetadata).intValue();
        }
        return -1;
    }

    public void d() {
        MediaMetadataRetriever mediaMetadataRetriever = this.f8737a;
        if (mediaMetadataRetriever != null) {
            mediaMetadataRetriever.release();
        }
    }
}
