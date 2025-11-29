package com.bilibili.boxing.model.p127b.p128a;

import android.content.ContentResolver;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.p126a.IMediaTaskCallback;
import com.bilibili.boxing.model.p127b.IMediaTask;
import com.bilibili.boxing.utils.BoxingExecutor;
import com.bilibili.boxing.utils.BoxingLog;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;
import java.util.Map;

@WorkerThread
/* renamed from: com.bilibili.boxing.model.b.a.b */
/* loaded from: classes.dex */
public class ImageTask implements IMediaTask<ImageMedia> {

    /* renamed from: b */
    private static final String f10458b = "=? or";

    /* renamed from: c */
    private static final String f10459c = "mime_type=? or mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: d */
    private static final String f10460d = "mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: e */
    private static final String f10461e = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: f */
    private static final String f10462f = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: g */
    private static final String f10463g = "image/jpeg";

    /* renamed from: h */
    private static final String f10464h = "image/png";

    /* renamed from: i */
    private static final String f10465i = "image/jpg";

    /* renamed from: j */
    private static final String f10466j = "image/gif";

    /* renamed from: k */
    private static final String[] f10467k = {f10463g, f10464h, f10465i, f10466j};

    /* renamed from: l */
    private static final String[] f10468l = {f10463g, f10464h, f10465i};

    /* renamed from: m */
    private static final String f10469m = " desc";

    /* renamed from: o */
    private Map<String, String> f10471o = new ArrayMap();

    /* renamed from: n */
    private BoxingConfig f10470n = BoxingManager.m28020a().m28016b();

    @Override // com.bilibili.boxing.model.p127b.IMediaTask
    /* renamed from: a */
    public void mo27998a(@NonNull ContentResolver contentResolver, int i, String str, @NonNull IMediaTaskCallback<ImageMedia> bVar) {
        m28006a(contentResolver);
        m28005a(contentResolver, str, i, bVar);
    }

    /* renamed from: a */
    private void m28006a(ContentResolver contentResolver) {
        m28002a(contentResolver, new String[]{"image_id", "_data"});
    }

    /* renamed from: a */
    private void m28002a(ContentResolver contentResolver, String[] strArr) {
        Cursor cursor = null;
        try {
            cursor = MediaStore.Images.Thumbnails.queryMiniThumbnails(contentResolver, MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, 1, strArr);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    this.f10471o.put(cursor.getString(cursor.getColumnIndex("image_id")), cursor.getString(cursor.getColumnIndex("_data")));
                    if (!cursor.moveToNext()) {
                        break;
                    }
                } while (!cursor.isLast());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:3:0x000c, B:5:0x0016, B:10:0x0022, B:12:0x0026, B:16:0x0031, B:22:0x0048, B:23:0x004b, B:26:0x0050, B:32:0x007a), top: B:40:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:3:0x000c, B:5:0x0016, B:10:0x0022, B:12:0x0026, B:16:0x0031, B:22:0x0048, B:23:0x004b, B:26:0x0050, B:32:0x007a), top: B:40:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:3:0x000c, B:5:0x0016, B:10:0x0022, B:12:0x0026, B:16:0x0031, B:22:0x0048, B:23:0x004b, B:26:0x0050, B:32:0x007a), top: B:40:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[DONT_GENERATE] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.bilibili.boxing.model.entity.impl.ImageMedia> m28005a(android.content.ContentResolver r18, java.lang.String r19, int r20, @androidx.annotation.NonNull com.bilibili.boxing.model.p126a.IMediaTaskCallback<com.bilibili.boxing.model.entity.impl.ImageMedia> r21) {
        /*
            r17 = this;
            r11 = r17
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String[] r7 = r17.m28008a()
            r12 = 0
            boolean r8 = android.text.TextUtils.isEmpty(r19)     // Catch: all -> 0x0098
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f10470n     // Catch: all -> 0x0098
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0021
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f10470n     // Catch: all -> 0x0098
            boolean r1 = r1.m27991b()     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r9 = 0
            goto L_0x0022
        L_0x0021:
            r9 = 1
        L_0x0022:
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f10470n     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x0030
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f10470n     // Catch: all -> 0x0098
            boolean r1 = r1.m27966s()     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x0030
            r10 = 1
            goto L_0x0031
        L_0x0030:
            r10 = 0
        L_0x0031:
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r7
            r5 = r8
            r6 = r10
            int r13 = r1.m28004a(r2, r3, r4, r5, r6)     // Catch: all -> 0x0098
            if (r10 == 0) goto L_0x0043
            java.lang.String r1 = "mime_type=? or mime_type=? or mime_type=? or mime_type=?"
            goto L_0x0045
        L_0x0043:
            java.lang.String r1 = "mime_type=? or mime_type=? or mime_type=?"
        L_0x0045:
            r14 = r1
            if (r10 == 0) goto L_0x004b
            java.lang.String[] r1 = com.bilibili.boxing.model.p127b.p128a.ImageTask.f10467k     // Catch: all -> 0x0098
            goto L_0x004d
        L_0x004b:
            java.lang.String[] r1 = com.bilibili.boxing.model.p127b.p128a.ImageTask.f10468l     // Catch: all -> 0x0098
        L_0x004d:
            r15 = r1
            if (r9 == 0) goto L_0x0070
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x0098
            r1.<init>()     // Catch: all -> 0x0098
            java.lang.String r2 = "date_modified desc LIMIT "
            r1.append(r2)     // Catch: all -> 0x0098
            r2 = 1000(0x3e8, float:1.401E-42)
            r3 = r20
            int r3 = r3 * 1000
            r1.append(r3)     // Catch: all -> 0x0098
            java.lang.String r3 = " , "
            r1.append(r3)     // Catch: all -> 0x0098
            r1.append(r2)     // Catch: all -> 0x0098
            java.lang.String r1 = r1.toString()     // Catch: all -> 0x0098
            goto L_0x0072
        L_0x0070:
            java.lang.String r1 = "date_modified desc"
        L_0x0072:
            r9 = r1
            if (r10 == 0) goto L_0x0078
            java.lang.String r1 = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )"
            goto L_0x007a
        L_0x0078:
            java.lang.String r1 = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )"
        L_0x007a:
            r16 = r1
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r7
            r5 = r8
            r6 = r10
            r7 = r14
            r8 = r15
            r10 = r16
            android.database.Cursor r12 = r1.m28003a(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0098
            r1 = r21
            r11.m28007a(r13, r0, r12, r1)     // Catch: all -> 0x0098
            if (r12 == 0) goto L_0x0097
            r12.close()
        L_0x0097:
            return r0
        L_0x0098:
            r0 = move-exception
            if (r12 == 0) goto L_0x009e
            r12.close()
        L_0x009e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.model.p127b.p128a.ImageTask.m28005a(android.content.ContentResolver, java.lang.String, int, com.bilibili.boxing.model.a.b):java.util.List");
    }

    /* renamed from: a */
    private void m28007a(int i, List<ImageMedia> list, Cursor cursor, @NonNull IMediaTaskCallback<ImageMedia> bVar) {
        int i2;
        int i3;
        if (cursor == null || !cursor.moveToFirst()) {
            m28001a(list, 0, bVar);
        } else {
            do {
                String string = cursor.getString(cursor.getColumnIndex("_data"));
                if (bVar.mo28022a(string)) {
                    BoxingLog.m27842a("path:" + string + " has been filter");
                } else {
                    String string2 = cursor.getString(cursor.getColumnIndex(FileDownloadModel.f25357c));
                    String string3 = cursor.getString(cursor.getColumnIndex("_size"));
                    String string4 = cursor.getString(cursor.getColumnIndex("mime_type"));
                    if (Build.VERSION.SDK_INT >= 16) {
                        i3 = cursor.getInt(cursor.getColumnIndex("width"));
                        i2 = cursor.getInt(cursor.getColumnIndex("height"));
                    } else {
                        i3 = 0;
                        i2 = 0;
                    }
                    ImageMedia a = new ImageMedia.C1604a(string2, string).m27917a(this.f10471o.get(string2)).m27911c(string3).m27913b(string4).m27919a(i2).m27915b(i3).m27920a();
                    if (!list.contains(a)) {
                        list.add(a);
                    }
                }
                if (cursor.isLast()) {
                    break;
                }
            } while (cursor.moveToNext());
            m28001a(list, i, bVar);
        }
        m28000b();
    }

    /* renamed from: a */
    private void m28001a(final List<ImageMedia> list, final int i, @NonNull final IMediaTaskCallback<ImageMedia> bVar) {
        BoxingExecutor.m27856a().m27852b(new Runnable() { // from class: com.bilibili.boxing.model.b.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                bVar.mo28021a(list, i);
            }
        });
    }

    /* renamed from: a */
    private Cursor m28003a(ContentResolver contentResolver, String str, String[] strArr, boolean z, boolean z2, String str2, String[] strArr2, String str3, String str4) {
        if (z) {
            return contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str2, strArr2, str3);
        }
        return z2 ? contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str4, new String[]{str, strArr2[0], strArr2[1], strArr2[2], strArr2[3]}, str3) : contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str4, new String[]{str, strArr2[0], strArr2[1], strArr2[2]}, str3);
    }

    @NonNull
    /* renamed from: a */
    private String[] m28008a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new String[]{FileDownloadModel.f25357c, "_data", "_size", "mime_type", "width", "height"};
        }
        return new String[]{FileDownloadModel.f25357c, "_data", "_size", "mime_type"};
    }

    /* renamed from: a */
    private int m28004a(ContentResolver contentResolver, String str, String[] strArr, boolean z, boolean z2) {
        int i = 0;
        Cursor cursor = null;
        try {
            if (z) {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, f10459c, f10467k, "date_modified desc");
            } else if (z2) {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, f10461e, new String[]{str, f10463g, f10464h, f10465i, f10466j}, "date_modified desc");
            } else {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, f10462f, new String[]{str, f10463g, f10464h, f10465i}, "date_modified desc");
            }
            if (cursor != null) {
                i = cursor.getCount();
            }
            if (cursor != null) {
                cursor.close();
            }
            return i;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: b */
    private void m28000b() {
        Map<String, String> map = this.f10471o;
        if (map != null) {
            map.clear();
        }
    }
}
