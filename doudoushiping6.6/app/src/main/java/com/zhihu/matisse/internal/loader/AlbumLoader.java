package com.zhihu.matisse.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.p019v4.content.CursorLoader;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.C17402c;

/* loaded from: classes5.dex */
public class AlbumLoader extends CursorLoader {

    /* renamed from: a */
    public static final String f55280a = "count";

    /* renamed from: e */
    private static final String f55284e = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";

    /* renamed from: g */
    private static final String f55286g = "media_type=? AND _size>0) GROUP BY (bucket_id";

    /* renamed from: h */
    private static final String f55287h = "datetaken DESC";

    /* renamed from: b */
    private static final Uri f55281b = MediaStore.Files.getContentUri("external");

    /* renamed from: c */
    private static final String[] f55282c = {TransferTable.f7658b, "bucket_id", "bucket_display_name", "_data", "count"};

    /* renamed from: d */
    private static final String[] f55283d = {TransferTable.f7658b, "bucket_id", "bucket_display_name", "_data", "COUNT(*) AS count"};

    /* renamed from: f */
    private static final String[] f55285f = {String.valueOf(1), String.valueOf(3)};

    @Override // android.support.p019v4.content.Loader
    public void onContentChanged() {
    }

    /* renamed from: a */
    private static String[] m18412a(int i) {
        return new String[]{String.valueOf(i)};
    }

    private AlbumLoader(Context context, String str, String[] strArr) {
        super(context, f55281b, f55283d, str, strArr, f55287h);
    }

    /* renamed from: a */
    public static CursorLoader m18411a(Context context) {
        String[] strArr;
        boolean e = C17402c.m18420a().m18416e();
        String str = f55286g;
        if (e) {
            strArr = m18412a(1);
        } else if (C17402c.m18420a().m18415f()) {
            strArr = m18412a(3);
        } else {
            strArr = f55285f;
            str = f55284e;
        }
        return new AlbumLoader(context, str, strArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.p019v4.content.CursorLoader, android.support.p019v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        int i;
        Cursor loadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(f55282c);
        String str = "";
        if (loadInBackground != null) {
            i = 0;
            while (loadInBackground.moveToNext()) {
                i += loadInBackground.getInt(loadInBackground.getColumnIndex("count"));
            }
            if (loadInBackground.moveToFirst()) {
                str = loadInBackground.getString(loadInBackground.getColumnIndex("_data"));
            }
        } else {
            i = 0;
        }
        matrixCursor.addRow(new String[]{Album.f55231a, Album.f55231a, "All", str, String.valueOf(i)});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
