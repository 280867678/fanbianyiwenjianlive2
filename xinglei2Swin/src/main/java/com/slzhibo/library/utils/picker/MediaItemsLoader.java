package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.MediaStore.Files;
import androidx.loader.content.CursorLoader;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import java.util.Set;

public class MediaItemsLoader extends CursorLoader {
    private static final String ORDER_BY = "date_modified DESC";
    private static final String[] PROJECTION = new String[]{TransferTable.COLUMN_ID, "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};
    private static final Uri QUERY_URI = Files.getContentUri("external");
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0) GROUP BY (bucket_id";
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE_29 = "media_type=? AND _size>0";

    public void onContentChanged() {
    }

    private MediaItemsLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, PROJECTION, str, strArr, ORDER_BY);
    }

    private static boolean beforeAndroidTen() {
        return VERSION.SDK_INT < 29;
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    static CursorLoader newInstance(Context context, ImageSet imageSet, Set<MimeType> set) {
        String[] strArr;
        String str;
        String str2;
        set = MimeType.getMimeTypeList(set);
        String str3 = "";
        if (!imageSet.isAllMedia()) {
            if (!imageSet.isAllVideo()) {
                strArr = new String[(set.size() + 1)];
                strArr[0] = imageSet.id;
                str = " bucket_id=? AND ";
                imageSet = true;
                set = set.iterator();
                while (set.hasNext()) {
                    strArr[imageSet] = (String) set.next();
                    str3 = String.format("%s =? OR %s", new Object[]{"mime_type", str3});
                    imageSet += 1;
                }
                imageSet = " OR ";
                if (str3.endsWith(imageSet) != null) {
                    str3 = str3.substring(0, str3.length() - 4);
                }
                set = new StringBuilder();
                set.append(str);
                set.append("(");
                str2 = "media_type";
                set.append(str2);
                str = "=";
                set.append(str);
                set.append(1);
                set.append(imageSet);
                set.append(str2);
                set.append(str);
                set.append(3);
                set.append(") AND ");
                set.append("_size");
                set.append(">0 AND (");
                set.append(str3);
                set.append(")");
                return new MediaItemsLoader(context, set.toString(), strArr);
            }
        }
        strArr = new String[set.size()];
        str = str3;
        imageSet = null;
        set = set.iterator();
        while (set.hasNext()) {
            strArr[imageSet] = (String) set.next();
            str3 = String.format("%s =? OR %s", new Object[]{"mime_type", str3});
            imageSet += 1;
        }
        imageSet = " OR ";
        if (str3.endsWith(imageSet) != null) {
            str3 = str3.substring(0, str3.length() - 4);
        }
        set = new StringBuilder();
        set.append(str);
        set.append("(");
        str2 = "media_type";
        set.append(str2);
        str = "=";
        set.append(str);
        set.append(1);
        set.append(imageSet);
        set.append(str2);
        set.append(str);
        set.append(3);
        set.append(") AND ");
        set.append("_size");
        set.append(">0 AND (");
        set.append(str3);
        set.append(")");
        return new MediaItemsLoader(context, set.toString(), strArr);
    }
}
