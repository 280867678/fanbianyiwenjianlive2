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
import com.zhihu.matisse.internal.p455a.C17389c;

/* loaded from: classes5.dex */
public class AlbumMediaLoader extends CursorLoader {

    /* renamed from: c */
    private static final String f55290c = "(media_type=? OR media_type=?) AND _size>0";

    /* renamed from: e */
    private static final String f55292e = "media_type=? AND _size>0";

    /* renamed from: f */
    private static final String f55293f = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";

    /* renamed from: g */
    private static final String f55294g = "media_type=? AND  bucket_id=? AND _size>0";

    /* renamed from: h */
    private static final String f55295h = "datetaken DESC";

    /* renamed from: i */
    private final boolean f55296i;

    /* renamed from: a */
    private static final Uri f55288a = MediaStore.Files.getContentUri("external");

    /* renamed from: b */
    private static final String[] f55289b = {TransferTable.f7658b, "_display_name", "mime_type", "_size", "duration"};

    /* renamed from: d */
    private static final String[] f55291d = {String.valueOf(1), String.valueOf(3)};

    @Override // android.support.p019v4.content.Loader
    public void onContentChanged() {
    }

    /* renamed from: a */
    private static String[] m18410a(int i) {
        return new String[]{String.valueOf(i)};
    }

    /* renamed from: a */
    private static String[] m18407a(String str) {
        return new String[]{String.valueOf(1), String.valueOf(3), str};
    }

    /* renamed from: a */
    private static String[] m18409a(int i, String str) {
        return new String[]{String.valueOf(i), str};
    }

    private AlbumMediaLoader(Context context, String str, String[] strArr, boolean z) {
        super(context, f55288a, f55289b, str, strArr, f55295h);
        this.f55296i = z;
    }

    /* renamed from: a */
    public static CursorLoader m18408a(Context context, Album album, boolean z) {
        String[] strArr;
        String str;
        if (album.m18433e()) {
            boolean e = C17402c.m18420a().m18416e();
            str = f55292e;
            if (e) {
                strArr = m18410a(1);
            } else if (C17402c.m18420a().m18415f()) {
                strArr = m18410a(3);
            } else {
                strArr = f55291d;
                str = f55290c;
            }
        } else {
            boolean e2 = C17402c.m18420a().m18416e();
            str = f55294g;
            if (e2) {
                strArr = m18409a(1, album.m18439a());
            } else if (C17402c.m18420a().m18415f()) {
                strArr = m18409a(3, album.m18439a());
            } else {
                strArr = m18407a(album.m18439a());
                str = f55293f;
            }
            z = false;
        }
        return new AlbumMediaLoader(context, str, strArr, z);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.p019v4.content.CursorLoader, android.support.p019v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (!this.f55296i || !C17389c.m18493a(getContext())) {
            return loadInBackground;
        }
        MatrixCursor matrixCursor = new MatrixCursor(f55289b);
        matrixCursor.addRow(new Object[]{-1L, "Capture", "", 0, 0});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
