package com.bilibili.boxing.g.d.b;

import android.content.ContentResolver;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.utils.d;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;
import java.util.Map;

/* compiled from: ImageTask.java */
@WorkerThread
/* loaded from: classes.dex */
public class b implements com.bilibili.boxing.g.d.a<ImageMedia> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f3366d = "=? or";
    private static final String e = "mime_type=? or mime_type=? or mime_type=? or mime_type=?";
    private static final String f = "mime_type=? or mime_type=? or mime_type=?";
    private static final String g = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )";
    private static final String h = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )";
    private static final String i = "image/jpeg";
    private static final String j = "image/png";
    private static final String k = "image/jpg";
    private static final String l = "image/gif";
    private static final String[] m = {i, j, k, l};
    private static final String[] n = {i, j, k};
    private static final String o = " desc";

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f3368c = new b.b.a();

    /* renamed from: b  reason: collision with root package name */
    private BoxingConfig f3367b = com.bilibili.boxing.g.b.b().a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageTask.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ com.bilibili.boxing.g.c.b o0;
        final /* synthetic */ List p0;
        final /* synthetic */ int q0;

        a(com.bilibili.boxing.g.c.b bVar, List list, int i) {
            this.o0 = bVar;
            this.p0 = list;
            this.q0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.a(this.p0, this.q0);
        }
    }

    @NonNull
    private String[] b() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new String[]{FileDownloadModel.C0, "_data", "_size", "mime_type", "width", "height"};
        }
        return new String[]{FileDownloadModel.C0, "_data", "_size", "mime_type"};
    }

    @Override // com.bilibili.boxing.g.d.a
    public void a(@NonNull ContentResolver contentResolver, int i2, String str, @NonNull com.bilibili.boxing.g.c.b<ImageMedia> bVar) {
        a(contentResolver);
        a(contentResolver, str, i2, bVar);
    }

    private void a(ContentResolver contentResolver) {
        a(contentResolver, new String[]{"image_id", "_data"});
    }

    private void a(ContentResolver contentResolver, String[] strArr) {
        Cursor cursor = null;
        try {
            cursor = MediaStore.Images.Thumbnails.queryMiniThumbnails(contentResolver, MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, 1, strArr);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    this.f3368c.put(cursor.getString(cursor.getColumnIndex("image_id")), cursor.getString(cursor.getColumnIndex("_data")));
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.bilibili.boxing.model.entity.impl.ImageMedia> a(android.content.ContentResolver r18, java.lang.String r19, int r20, @androidx.annotation.NonNull com.bilibili.boxing.g.c.b<com.bilibili.boxing.model.entity.impl.ImageMedia> r21) {
        /*
            r17 = this;
            r11 = r17
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String[] r7 = r17.b()
            r12 = 0
            boolean r8 = android.text.TextUtils.isEmpty(r19)     // Catch: all -> 0x0098
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f3367b     // Catch: all -> 0x0098
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0021
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f3367b     // Catch: all -> 0x0098
            boolean r1 = r1.s()     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r9 = 0
            goto L_0x0022
        L_0x0021:
            r9 = 1
        L_0x0022:
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f3367b     // Catch: all -> 0x0098
            if (r1 == 0) goto L_0x0030
            com.bilibili.boxing.model.config.BoxingConfig r1 = r11.f3367b     // Catch: all -> 0x0098
            boolean r1 = r1.q()     // Catch: all -> 0x0098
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
            int r13 = r1.a(r2, r3, r4, r5, r6)     // Catch: all -> 0x0098
            if (r10 == 0) goto L_0x0043
            java.lang.String r1 = "mime_type=? or mime_type=? or mime_type=? or mime_type=?"
            goto L_0x0045
        L_0x0043:
            java.lang.String r1 = "mime_type=? or mime_type=? or mime_type=?"
        L_0x0045:
            r14 = r1
            if (r10 == 0) goto L_0x004b
            java.lang.String[] r1 = com.bilibili.boxing.g.d.b.b.m     // Catch: all -> 0x0098
            goto L_0x004d
        L_0x004b:
            java.lang.String[] r1 = com.bilibili.boxing.g.d.b.b.n     // Catch: all -> 0x0098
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
            android.database.Cursor r12 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0098
            r1 = r21
            r11.a(r13, r0, r12, r1)     // Catch: all -> 0x0098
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
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.g.d.b.b.a(android.content.ContentResolver, java.lang.String, int, com.bilibili.boxing.g.c.b):java.util.List");
    }

    private void a(int i2, List<ImageMedia> list, Cursor cursor, @NonNull com.bilibili.boxing.g.c.b<ImageMedia> bVar) {
        int i3;
        int i4;
        if (cursor == null || !cursor.moveToFirst()) {
            a(list, 0, bVar);
        } else {
            do {
                String string = cursor.getString(cursor.getColumnIndex("_data"));
                if (bVar.a(string)) {
                    d.a("path:" + string + " has been filter");
                } else {
                    String string2 = cursor.getString(cursor.getColumnIndex(FileDownloadModel.C0));
                    String string3 = cursor.getString(cursor.getColumnIndex("_size"));
                    String string4 = cursor.getString(cursor.getColumnIndex("mime_type"));
                    if (Build.VERSION.SDK_INT >= 16) {
                        i4 = cursor.getInt(cursor.getColumnIndex("width"));
                        i3 = cursor.getInt(cursor.getColumnIndex("height"));
                    } else {
                        i4 = 0;
                        i3 = 0;
                    }
                    ImageMedia a2 = new ImageMedia.c(string2, string).c(this.f3368c.get(string2)).b(string3).a(string4).a(i3).b(i4).a();
                    if (!list.contains(a2)) {
                        list.add(a2);
                    }
                }
                if (cursor.isLast()) {
                    break;
                }
            } while (cursor.moveToNext());
            a(list, i2, bVar);
        }
        a();
    }

    private void a(List<ImageMedia> list, int i2, @NonNull com.bilibili.boxing.g.c.b<ImageMedia> bVar) {
        com.bilibili.boxing.utils.a.c().a(new a(bVar, list, i2));
    }

    private Cursor a(ContentResolver contentResolver, String str, String[] strArr, boolean z, boolean z2, String str2, String[] strArr2, String str3, String str4) {
        if (z) {
            return contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str2, strArr2, str3);
        }
        return z2 ? contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str4, new String[]{str, strArr2[0], strArr2[1], strArr2[2], strArr2[3]}, str3) : contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str4, new String[]{str, strArr2[0], strArr2[1], strArr2[2]}, str3);
    }

    private int a(ContentResolver contentResolver, String str, String[] strArr, boolean z, boolean z2) {
        int i2 = 0;
        Cursor cursor = null;
        try {
            if (z) {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, e, m, "date_modified desc");
            } else if (z2) {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, g, new String[]{str, i, j, k, l}, "date_modified desc");
            } else {
                cursor = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, h, new String[]{str, i, j, k}, "date_modified desc");
            }
            if (cursor != null) {
                i2 = cursor.getCount();
            }
            return i2;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private void a() {
        Map<String, String> map = this.f3368c;
        if (map != null) {
            map.clear();
        }
    }
}
