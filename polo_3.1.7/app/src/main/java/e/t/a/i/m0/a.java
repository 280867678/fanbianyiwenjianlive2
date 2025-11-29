package e.t.a.i.m0;

import android.content.ContentUris;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.slzhibo.library.utils.picker.MimeType;

/* compiled from: PBitmapUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static int[] a(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            return new int[]{options.outWidth, options.outHeight};
        } catch (Exception e2) {
            e2.printStackTrace();
            return new int[]{0, 0};
        }
    }

    public static Uri a(String str, long j) {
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
