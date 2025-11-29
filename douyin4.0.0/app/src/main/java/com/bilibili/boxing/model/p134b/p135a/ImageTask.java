package com.bilibili.boxing.model.p134b.p135a;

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
import com.bilibili.boxing.model.p133a.IMediaTaskCallback;
import com.bilibili.boxing.model.p134b.IMediaTask;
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
    private static final String f11988b = "=? or";

    /* renamed from: c */
    private static final String f11989c = "mime_type=? or mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: d */
    private static final String f11990d = "mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: e */
    private static final String f11991e = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: f */
    private static final String f11992f = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: g */
    private static final String f11993g = "image/jpeg";

    /* renamed from: h */
    private static final String f11994h = "image/png";

    /* renamed from: i */
    private static final String f11995i = "image/jpg";

    /* renamed from: j */
    private static final String f11996j = "image/gif";

    /* renamed from: k */
    private static final String[] f11997k = {f11993g, f11994h, f11995i, f11996j};

    /* renamed from: l */
    private static final String[] f11998l = {f11993g, f11994h, f11995i};

    /* renamed from: m */
    private static final String f11999m = " desc";

    /* renamed from: o */
    private Map<String, String> f12001o = new ArrayMap();

    /* renamed from: n */
    private BoxingConfig f12000n = BoxingManager.m31870a().m31866b();

    @Override // com.bilibili.boxing.model.p134b.IMediaTask
    /* renamed from: a */
    public void mo31848a(@NonNull ContentResolver contentResolver, int i, String str, @NonNull IMediaTaskCallback<ImageMedia> bVar) {
        m31856a(contentResolver);
        m31855a(contentResolver, str, i, bVar);
    }

    /* renamed from: a */
    private void m31856a(ContentResolver contentResolver) {
        m31852a(contentResolver, new String[]{"image_id", "_data"});
    }

    /* renamed from: a */
    private void m31852a(ContentResolver contentResolver, String[] strArr) {
        Cursor cursor = null;
        try {
            cursor = MediaStore.Images.Thumbnails.queryMiniThumbnails(contentResolver, MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, 1, strArr);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    this.f12001o.put(cursor.getString(cursor.getColumnIndex("image_id")), cursor.getString(cursor.getColumnIndex("_data")));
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
    private java.util.List<com.bilibili.boxing.model.entity.impl.ImageMedia> m31855a(android.content.ContentResolver r18, java.lang.String r19, int r20, @androidx.annotation.NonNull com.bilibili.boxing.model.p133a.IMediaTaskCallback<com.bilibili.boxing.model.entity.impl.ImageMedia> r21) {
        /*
            r17 = this;
            r11 = r17
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String[] r7 = r17.m31858a()
            r12 = 0
            boolean r8 = android.text.TextUtils.isEmpty(r19)     // Catch: all -> 0x0098
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f12000n     // Catch: all -> 0x0098
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0021
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f12000n     // Catch: all -> 0x0098
            boolean r1 = r1.m31840b()     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r9 = 0
            goto L_0x0022
        L_0x0021:
            r9 = 1
        L_0x0022:
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f12000n     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x0030
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f12000n     // Catch: all -> 0x0098
            boolean r1 = r1.m31812u()     // Catch: all -> 0x0098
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
            int r13 = r1.m31854a(r2, r3, r4, r5, r6)     // Catch: all -> 0x0098
            if (r10 == 0) goto L_0x0043
            java.lang.String r1 = "mime_type=? or mime_type=? or mime_type=? or mime_type=?"
            goto L_0x0045
        L_0x0043:
            java.lang.String r1 = "mime_type=? or mime_type=? or mime_type=?"
        L_0x0045:
            r14 = r1
            if (r10 == 0) goto L_0x004b
            java.lang.String[] r1 = com.bilibili.boxing.model.p134b.p135a.ImageTask.f11997k     // Catch: all -> 0x0098
            goto L_0x004d
        L_0x004b:
            java.lang.String[] r1 = com.bilibili.boxing.model.p134b.p135a.ImageTask.f11998l     // Catch: all -> 0x0098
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
            android.database.Cursor r12 = r1.m31853a(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0098
            r1 = r21
            r11.m31857a(r13, r0, r12, r1)     // Catch: all -> 0x0098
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
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.model.p134b.p135a.ImageTask.m31855a(android.content.ContentResolver, java.lang.String, int, com.bilibili.boxing.model.a.b):java.util.List");
    }

    /* renamed from: a */
    private void m31857a(int i, List<ImageMedia> list, Cursor cursor, @NonNull IMediaTaskCallback<ImageMedia> bVar) {
        int i2;
        int i3;
        if (cursor == null || !cursor.moveToFirst()) {
            m31851a(list, 0, bVar);
        } else {
            do {
                String string = cursor.getString(cursor.getColumnIndex("_data"));
                if (bVar.mo31872a(string)) {
                    BoxingLog.m31721a("path:" + string + " has been filter");
                } else {
                    String string2 = cursor.getString(cursor.getColumnIndex(FileDownloadModel.f27541c));
                    String string3 = cursor.getString(cursor.getColumnIndex("_size"));
                    String string4 = cursor.getString(cursor.getColumnIndex("mime_type"));
                    if (Build.VERSION.SDK_INT >= 16) {
                        i3 = cursor.getInt(cursor.getColumnIndex("width"));
                        i2 = cursor.getInt(cursor.getColumnIndex("height"));
                    } else {
                        i3 = 0;
                        i2 = 0;
                    }
                    ImageMedia a = new ImageMedia.C1816a(string2, string).m31787a(this.f12001o.get(string2)).m31781c(string3).m31783b(string4).m31789a(i2).m31785b(i3).m31790a();
                    if (!list.contains(a)) {
                        list.add(a);
                    }
                }
                if (cursor.isLast()) {
                    break;
                }
            } while (cursor.moveToNext());
            m31851a(list, i, bVar);
        }
        m31850b();
    }

    /* renamed from: a */
    private void m31851a(final List<ImageMedia> list, final int i, @NonNull final IMediaTaskCallback<ImageMedia> bVar) {
        BoxingExecutor.m31735a().m31731b(new Runnable() { // from class: com.bilibili.boxing.model.b.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                bVar.mo31871a(list, i);
            }
        });
    }

    /* renamed from: a */
    private Cursor m31853a(ContentResolver contentResolver, String str, String[] strArr, boolean z, boolean z2, String str2, String[] strArr2, String str3, String str4) {
        if (z) {
            return contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str2, strArr2, str3);
        }
        return z2 ? contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str4, new String[]{str, strArr2[0], strArr2[1], strArr2[2], strArr2[3]}, str3) : contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str4, new String[]{str, strArr2[0], strArr2[1], strArr2[2]}, str3);
    }

    @NonNull
    /* renamed from: a */
    private String[] m31858a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new String[]{FileDownloadModel.f27541c, "_data", "_size", "mime_type", "width", "height"};
        }
        return new String[]{FileDownloadModel.f27541c, "_data", "_size", "mime_type"};
    }

    /* renamed from: a */
    private int m31854a(ContentResolver contentResolver, String str, String[] strArr, boolean z, boolean z2) {
        int i = 0;
        Cursor cursor = null;
        try {
            if (z) {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, f11989c, f11997k, "date_modified desc");
            } else if (z2) {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, f11991e, new String[]{str, f11993g, f11994h, f11995i, f11996j}, "date_modified desc");
            } else {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, f11992f, new String[]{str, f11993g, f11994h, f11995i}, "date_modified desc");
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
    private void m31850b() {
        Map<String, String> map = this.f12001o;
        if (map != null) {
            map.clear();
        }
    }
}
