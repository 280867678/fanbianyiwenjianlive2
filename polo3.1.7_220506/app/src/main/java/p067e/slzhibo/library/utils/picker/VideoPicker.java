package p067e.slzhibo.library.utils.picker;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.support.p001v4.app.FragmentActivity;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import com.slzhibo.library.utils.picker.MimeType;
import java.util.Set;

/* renamed from: e.t.a.i.m0.b */
/* loaded from: classes2.dex */
public class VideoPicker {

    /* renamed from: a */
    public static final String[] f20290a = {"_id", "_data", "_display_name", "width", "height", "mime_type", "_size", LocalMediaLoader.DURATION, "date_modified"};

    /* renamed from: a */
    public static void m1188a(FragmentActivity fragmentActivity, Set<MimeType> set, MediaItemsDataSource.AbstractC3225e eVar) {
        ImageSet imageSet = new ImageSet();
        imageSet.f9756id = ImageSet.ID_ALL_MEDIA;
        m1189a(fragmentActivity, imageSet, set, eVar);
    }

    /* renamed from: b */
    public static String m1187b(Cursor cursor, String str) {
        int c = m1186c(cursor, str);
        return c != -1 ? cursor.getString(c) : "";
    }

    /* renamed from: c */
    public static int m1186c(Cursor cursor, String str) {
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static void m1189a(FragmentActivity fragmentActivity, ImageSet imageSet, Set<MimeType> set, MediaItemsDataSource.AbstractC3225e eVar) {
        MediaItemsDataSource.m13119a(fragmentActivity, imageSet).m13109a(set).m13115a(eVar);
    }

    /* renamed from: a */
    public static HJProductContentEntity m1191a(Context context, Uri uri) {
        Cursor query = context.getContentResolver().query(uri, f20290a, null, null, null);
        try {
            if (!query.isClosed() && query.moveToFirst()) {
                HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                hJProductContentEntity.cursor_id = m1190a(query, "_id");
                hJProductContentEntity.fileSize = m1190a(query, "_size");
                hJProductContentEntity.displayName = m1187b(query, "_display_name");
                hJProductContentEntity.path = m1187b(query, "_data");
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

    /* renamed from: a */
    public static long m1190a(Cursor cursor, String str) {
        int c = m1186c(cursor, str);
        if (c != -1) {
            return cursor.getLong(c);
        }
        return 0L;
    }
}
