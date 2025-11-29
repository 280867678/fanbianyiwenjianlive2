package com.bilibili.boxing.g.d.b;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bilibili.boxing.g.b;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: AlbumTask.java */
@WorkerThread
/* loaded from: classes.dex */
public class a {
    private static final String e = "unknow";
    private static final String f = "mime_type=? or mime_type=? or mime_type=? or mime_type=?";
    private static final String g = "mime_type=? or mime_type=? or mime_type=?";
    private static final String h = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )";
    private static final String i = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )";
    private static final String[] j = {"image/jpeg", "image/png", "image/jpg", "image/gif"};
    private static final String[] k = {"image/jpeg", "image/png", "image/jpg"};

    /* renamed from: a  reason: collision with root package name */
    private int f3362a = 1;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, AlbumEntity> f3363b = new b.b.a();

    /* renamed from: c  reason: collision with root package name */
    private AlbumEntity f3364c = AlbumEntity.b();

    /* renamed from: d  reason: collision with root package name */
    private BoxingConfig f3365d = b.b().a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AlbumTask.java */
    /* renamed from: com.bilibili.boxing.g.d.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0126a implements Runnable {
        final /* synthetic */ com.bilibili.boxing.g.c.a o0;
        final /* synthetic */ List p0;

        RunnableC0126a(com.bilibili.boxing.g.c.a aVar, List list) {
            this.o0 = aVar;
            this.p0 = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.a(this.p0);
        }
    }

    public void a(@NonNull ContentResolver contentResolver, @NonNull com.bilibili.boxing.g.c.a aVar) {
        a(contentResolver);
        a(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.ContentResolver r10) {
        /*
            r9 = this;
            java.lang.String r0 = "bucket_display_name"
            java.lang.String r1 = "bucket_id"
            java.lang.String[] r4 = new java.lang.String[]{r1, r0}
            r8 = 0
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: all -> 0x0046
            java.lang.String r5 = "0==0) GROUP BY(bucket_id"
            r6 = 0
            java.lang.String r7 = "date_modified desc"
            r2 = r10
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)     // Catch: all -> 0x0046
            if (r8 == 0) goto L_0x0040
            boolean r2 = r8.moveToFirst()     // Catch: all -> 0x0046
            if (r2 == 0) goto L_0x0040
        L_0x001d:
            int r2 = r8.getColumnIndex(r1)     // Catch: all -> 0x0046
            java.lang.String r2 = r8.getString(r2)     // Catch: all -> 0x0046
            int r3 = r8.getColumnIndex(r0)     // Catch: all -> 0x0046
            java.lang.String r3 = r8.getString(r3)     // Catch: all -> 0x0046
            com.bilibili.boxing.model.entity.AlbumEntity r3 = r9.a(r3, r2)     // Catch: all -> 0x0046
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: all -> 0x0046
            if (r4 != 0) goto L_0x003a
            r9.a(r10, r2, r3)     // Catch: all -> 0x0046
        L_0x003a:
            boolean r2 = r8.moveToNext()     // Catch: all -> 0x0046
            if (r2 != 0) goto L_0x001d
        L_0x0040:
            if (r8 == 0) goto L_0x0045
            r8.close()
        L_0x0045:
            return
        L_0x0046:
            r10 = move-exception
            if (r8 == 0) goto L_0x004c
            r8.close()
        L_0x004c:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.g.d.b.a.a(android.content.ContentResolver):void");
    }

    private void a(ContentResolver contentResolver, String str, AlbumEntity albumEntity) {
        String[] strArr = {FileDownloadModel.C0, "_data"};
        BoxingConfig boxingConfig = this.f3365d;
        boolean z = boxingConfig != null && boxingConfig.q();
        String str2 = z ? h : i;
        String[] strArr2 = z ? j : k;
        String[] strArr3 = new String[strArr2.length + 1];
        strArr3[0] = str;
        for (int i2 = 1; i2 < strArr3.length; i2++) {
            strArr3[i2] = strArr2[i2 - 1];
        }
        Cursor query = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str2, strArr3, "date_modified desc");
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("_data"));
                    String string2 = query.getString(query.getColumnIndex(FileDownloadModel.C0));
                    albumEntity.o0 = query.getCount();
                    albumEntity.s0.add(new ImageMedia(string2, string));
                    if (albumEntity.s0.size() > 0) {
                        this.f3363b.put(str, albumEntity);
                    }
                }
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
    }

    private void a(@NonNull com.bilibili.boxing.g.c.a aVar) {
        this.f3364c.o0 = 0;
        List<AlbumEntity> arrayList = new ArrayList<>();
        Map<String, AlbumEntity> map = this.f3363b;
        if (map == null) {
            a(aVar, arrayList);
            return;
        }
        for (Map.Entry<String, AlbumEntity> entry : map.entrySet()) {
            arrayList.add(entry.getValue());
            this.f3364c.o0 += entry.getValue().o0;
        }
        if (arrayList.size() > 0 && arrayList.get(0) != null) {
            this.f3364c.s0 = arrayList.get(0).s0;
            arrayList.add(0, this.f3364c);
        }
        a(aVar, arrayList);
        a();
    }

    private void a(@NonNull com.bilibili.boxing.g.c.a aVar, List<AlbumEntity> list) {
        com.bilibili.boxing.utils.a.c().a(new RunnableC0126a(aVar, list));
    }

    @NonNull
    private AlbumEntity a(String str, String str2) {
        AlbumEntity albumEntity = !TextUtils.isEmpty(str2) ? this.f3363b.get(str2) : null;
        if (albumEntity == null) {
            albumEntity = new AlbumEntity();
            if (!TextUtils.isEmpty(str2)) {
                albumEntity.q0 = str2;
            } else {
                albumEntity.q0 = String.valueOf(this.f3362a);
                this.f3362a++;
            }
            if (!TextUtils.isEmpty(str)) {
                albumEntity.r0 = str;
            } else {
                albumEntity.r0 = e;
                this.f3362a++;
            }
            if (albumEntity.s0.size() > 0) {
                this.f3363b.put(str2, albumEntity);
            }
        }
        return albumEntity;
    }

    private void a() {
        Map<String, AlbumEntity> map = this.f3363b;
        if (map != null) {
            map.clear();
        }
    }
}
