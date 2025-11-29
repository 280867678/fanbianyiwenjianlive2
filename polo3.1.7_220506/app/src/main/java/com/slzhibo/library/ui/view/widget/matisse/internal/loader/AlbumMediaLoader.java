package com.slzhibo.library.ui.view.widget.matisse.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.p001v4.content.CursorLoader;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumMediaLoader */
/* loaded from: classes2.dex */
public class AlbumMediaLoader extends CursorLoader {

    /* renamed from: b */
    public static final Uri f8889b = MediaStore.Files.getContentUri("external");

    /* renamed from: c */
    public static final String[] f8890c = {"_id", "_display_name", "mime_type", "_size", LocalMediaLoader.DURATION};

    /* renamed from: d */
    public static final String[] f8891d = {String.valueOf(1), String.valueOf(3)};

    /* renamed from: a */
    public final boolean f8892a;

    public AlbumMediaLoader(Context context, String str, String[] strArr, boolean z) {
        super(context, f8889b, f8890c, str, strArr, "datetaken DESC");
        this.f8892a = z;
    }

    /* renamed from: a */
    public static String[] m13787a(int i) {
        return new String[]{String.valueOf(i)};
    }

    @Override // android.support.p001v4.content.Loader
    public void onContentChanged() {
    }

    /* renamed from: a */
    public static String[] m13784a(String str) {
        return new String[]{String.valueOf(1), String.valueOf(3), str};
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.p001v4.content.CursorLoader, android.support.p001v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (!this.f8892a || !MediaStoreCompat.m1994a(getContext())) {
            return loadInBackground;
        }
        MatrixCursor matrixCursor = new MatrixCursor(f8890c);
        matrixCursor.addRow(new Object[]{-1L, "Capture", "", 0, 0});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }

    /* renamed from: a */
    public static String[] m13786a(int i, String str) {
        return new String[]{String.valueOf(i), str};
    }

    /* renamed from: a */
    public static CursorLoader m13785a(Context context, Album album, boolean z) {
        String[] strArr;
        String str;
        if (album.m13799r()) {
            boolean b = SelectionSpec.m2024g().m2029b();
            str = LocalMediaLoader.SELECTION;
            if (b) {
                strArr = m13787a(1);
            } else if (SelectionSpec.m2024g().m2028c()) {
                strArr = m13787a(3);
            } else {
                strArr = f8891d;
                str = "(media_type=? OR media_type=?) AND _size>0";
            }
        } else {
            str = "media_type=? AND  bucket_id=? AND _size>0";
            if (SelectionSpec.m2024g().m2029b()) {
                strArr = m13786a(1, album.m13800q());
            } else if (SelectionSpec.m2024g().m2028c()) {
                strArr = m13786a(3, album.m13800q());
            } else {
                strArr = m13784a(album.m13800q());
                str = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
            }
            z = false;
        }
        return new AlbumMediaLoader(context, str, strArr, z);
    }
}
