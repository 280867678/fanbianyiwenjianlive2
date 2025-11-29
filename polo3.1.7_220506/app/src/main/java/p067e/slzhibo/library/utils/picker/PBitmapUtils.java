package p067e.slzhibo.library.utils.picker;

import android.content.ContentUris;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.slzhibo.library.utils.picker.MimeType;

/* renamed from: e.t.a.i.m0.a */
/* loaded from: classes2.dex */
public class PBitmapUtils {
    /* renamed from: a */
    public static int[] m1193a(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            return new int[]{options.outWidth, options.outHeight};
        } catch (Exception e) {
            e.printStackTrace();
            return new int[]{0, 0};
        }
    }

    /* renamed from: a */
    public static Uri m1192a(String str, long j) {
        Uri uri;
        if (j <= 0) {
            return null;
        }
        if (MimeType.isImage(str)) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(str)) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(uri, j);
    }
}
