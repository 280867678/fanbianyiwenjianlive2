package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.p001v4.content.CursorLoader;
import com.luck.picture.lib.model.LocalMediaLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaItemsLoader extends CursorLoader {

    /* renamed from: a */
    public static final Uri f9775a = MediaStore.Files.getContentUri("external");

    /* renamed from: b */
    public static final String[] f9776b = {"_id", "_data", "_display_name", "width", "height", "mime_type", "_size", LocalMediaLoader.DURATION, "date_modified"};

    public MediaItemsLoader(Context context, String str, String[] strArr) {
        super(context, f9775a, f9776b, str, strArr, "date_modified DESC");
    }

    /* renamed from: a */
    public static CursorLoader m13095a(Context context, ImageSet imageSet, Set<MimeType> set) {
        int i;
        String str;
        String[] strArr;
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String str2 = "";
        if (imageSet.isAllMedia() || imageSet.isAllVideo()) {
            strArr = new String[mimeTypeList.size()];
            str = str2;
            i = 0;
        } else {
            strArr = new String[mimeTypeList.size() + 1];
            strArr[0] = imageSet.f9756id;
            str = " bucket_id=? AND ";
            i = 1;
        }
        Iterator<String> it = mimeTypeList.iterator();
        while (it.hasNext()) {
            strArr[i] = it.next();
            str2 = String.format("%s =? OR %s", "mime_type", str2);
            i++;
        }
        if (str2.endsWith(" OR ")) {
            str2 = str2.substring(0, str2.length() - 4);
        }
        return new MediaItemsLoader(context, str + "(media_type=1 OR media_type=3) AND _size>0 AND (" + str2 + ")", strArr);
    }

    @Override // android.support.p001v4.content.Loader
    public void onContentChanged() {
    }
}
