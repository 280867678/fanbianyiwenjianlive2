package com.slzhibo.library.utils.picker;

import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.utils.picker.MediaItemsDataSource.MediaItemProvider;
import java.util.Set;

public class VideoPicker {
    public static String DEFAULT_FILE_NAME = "imagePicker";
    private static final String[] PROJECTION = new String[]{TransferTable.COLUMN_ID, "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};

    public static void provideAllMediaItems(FragmentActivity fragmentActivity, Set<MimeType> set, MediaItemProvider mediaItemProvider) {
        ImageSet imageSet = new ImageSet();
        imageSet.id = "-1";
        provideMediaItemsFromSet(fragmentActivity, imageSet, set, mediaItemProvider);
    }

    public static void provideMediaItemsFromSet(FragmentActivity fragmentActivity, ImageSet imageSet, Set<MimeType> set, MediaItemProvider mediaItemProvider) {
        MediaItemsDataSource.create(fragmentActivity, imageSet).setMimeTypeSet(set).loadMediaItems(mediaItemProvider);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.slzhibo.library.model.HJProductContentEntity getLocalFileInfo(android.content.Context r6, android.net.Uri r7) {
        /*
        r0 = r6.getContentResolver();
        r2 = PROJECTION;
        r3 = 0;
        r4 = 0;
        r5 = 0;
        r1 = r7;
        r6 = r0.query(r1, r2, r3, r4, r5);
        r7 = r6.isClosed();	 Catch:{ all -> 0x004c }
        if (r7 != 0) goto L_0x0045;
    L_0x0014:
        r7 = r6.moveToFirst();	 Catch:{ all -> 0x004c }
        if (r7 == 0) goto L_0x0045;
    L_0x001a:
        r7 = new com.slzhibo.library.model.HJProductContentEntity;	 Catch:{ all -> 0x004c }
        r7.<init>();	 Catch:{ all -> 0x004c }
        r0 = "_id";
        r0 = getLong(r6, r0);	 Catch:{ all -> 0x004c }
        r7.cursor_id = r0;	 Catch:{ all -> 0x004c }
        r0 = "_size";
        r0 = getLong(r6, r0);	 Catch:{ all -> 0x004c }
        r7.fileSize = r0;	 Catch:{ all -> 0x004c }
        r0 = "_display_name";
        r0 = getString(r6, r0);	 Catch:{ all -> 0x004c }
        r7.displayName = r0;	 Catch:{ all -> 0x004c }
        r0 = "_data";
        r0 = getString(r6, r0);	 Catch:{ all -> 0x004c }
        r7.path = r0;	 Catch:{ all -> 0x004c }
        if (r6 == 0) goto L_0x0044;
    L_0x0041:
        r6.close();
    L_0x0044:
        return r7;
    L_0x0045:
        if (r6 == 0) goto L_0x004a;
    L_0x0047:
        r6.close();
    L_0x004a:
        r6 = 0;
        return r6;
    L_0x004c:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x004e }
    L_0x004e:
        r0 = move-exception;
        if (r6 == 0) goto L_0x0059;
    L_0x0051:
        r6.close();	 Catch:{ all -> 0x0055 }
        goto L_0x0059;
    L_0x0055:
        r6 = move-exception;
        r7.addSuppressed(r6);
    L_0x0059:
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.VideoPicker.getLocalFileInfo(android.content.Context, android.net.Uri):com.slzhibo.library.model.HJProductContentEntity");
    }

    private static long getLong(Cursor cursor, String str) {
        str = hasColumn(cursor, str);
        return str != -1 ? cursor.getLong(str) : null;
    }

    private static String getString(Cursor cursor, String str) {
        str = hasColumn(cursor, str);
        return str != -1 ? cursor.getString(str) : "";
    }

    private static int hasColumn(android.database.Cursor r0, java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r0.getColumnIndexOrThrow(r1);	 Catch:{ Exception -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = -1;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.VideoPicker.hasColumn(android.database.Cursor, java.lang.String):int");
    }
}
