package e.t.a.i.m0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.support.v4.app.FragmentActivity;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import com.slzhibo.library.utils.picker.MimeType;
import java.util.Set;

/* compiled from: VideoPicker.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f14039a = {"_id", "_data", "_display_name", "width", "height", "mime_type", "_size", LocalMediaLoader.DURATION, "date_modified"};

    public static void a(FragmentActivity fragmentActivity, Set<MimeType> set, MediaItemsDataSource.e eVar) {
        ImageSet imageSet = new ImageSet();
        imageSet.id = ImageSet.ID_ALL_MEDIA;
        a(fragmentActivity, imageSet, set, eVar);
    }

    public static String b(Cursor cursor, String str) {
        int c2 = c(cursor, str);
        return c2 != -1 ? cursor.getString(c2) : "";
    }

    public static int c(Cursor cursor, String str) {
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static void a(FragmentActivity fragmentActivity, ImageSet imageSet, Set<MimeType> set, MediaItemsDataSource.e eVar) {
        MediaItemsDataSource.a(fragmentActivity, imageSet).a(set).a(eVar);
    }

    public static HJProductContentEntity a(Context context, Uri uri) {
        Cursor query = context.getContentResolver().query(uri, f14039a, null, null, null);
        try {
            if (!query.isClosed() && query.moveToFirst()) {
                HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                hJProductContentEntity.cursor_id = a(query, "_id");
                hJProductContentEntity.fileSize = a(query, "_size");
                hJProductContentEntity.displayName = b(query, "_display_name");
                hJProductContentEntity.path = b(query, "_data");
                if (query != null) {
                    query.close();
                }
                return hJProductContentEntity;
            } else if (query == null) {
                return null;
            } else {
                query.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (query != null) {
                    try {
                        query.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public static long a(Cursor cursor, String str) {
        int c2 = c(cursor, str);
        if (c2 != -1) {
            return cursor.getLong(c2);
        }
        return 0L;
    }
}
