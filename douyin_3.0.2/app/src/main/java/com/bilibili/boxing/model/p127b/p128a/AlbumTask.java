package com.bilibili.boxing.model.p127b.p128a;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.p126a.IAlbumTaskCallback;
import com.bilibili.boxing.utils.BoxingExecutor;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@WorkerThread
/* renamed from: com.bilibili.boxing.model.b.a.a */
/* loaded from: classes.dex */
public class AlbumTask {

    /* renamed from: a */
    private static final String f10444a = "unknow";

    /* renamed from: b */
    private static final String f10445b = "mime_type=? or mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: c */
    private static final String f10446c = "mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: d */
    private static final String f10447d = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: e */
    private static final String f10448e = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: f */
    private static final String[] f10449f = {"image/jpeg", "image/png", "image/jpg", "image/gif"};

    /* renamed from: g */
    private static final String[] f10450g = {"image/jpeg", "image/png", "image/jpg"};

    /* renamed from: h */
    private int f10451h = 1;

    /* renamed from: i */
    private Map<String, AlbumEntity> f10452i = new ArrayMap();

    /* renamed from: j */
    private AlbumEntity f10453j = AlbumEntity.m27951a();

    /* renamed from: k */
    private BoxingConfig f10454k = BoxingManager.m28020a().m28016b();

    /* renamed from: a */
    public void m28013a(@NonNull ContentResolver contentResolver, @NonNull IAlbumTaskCallback aVar) {
        m28014a(contentResolver);
        m28011a(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m28014a(android.content.ContentResolver r9) {
        /*
            r8 = this;
            java.lang.String r0 = "bucket_id"
            java.lang.String r1 = "bucket_display_name"
            java.lang.String[] r4 = new java.lang.String[]{r0, r1}
            r0 = 0
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: all -> 0x004a
            java.lang.String r5 = "0==0) GROUP BY(bucket_id"
            r6 = 0
            java.lang.String r7 = "date_modified desc"
            r2 = r9
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)     // Catch: all -> 0x004a
            if (r0 == 0) goto L_0x0044
            boolean r1 = r0.moveToFirst()     // Catch: all -> 0x004a
            if (r1 == 0) goto L_0x0044
        L_0x001d:
            java.lang.String r1 = "bucket_id"
            int r1 = r0.getColumnIndex(r1)     // Catch: all -> 0x004a
            java.lang.String r1 = r0.getString(r1)     // Catch: all -> 0x004a
            java.lang.String r2 = "bucket_display_name"
            int r2 = r0.getColumnIndex(r2)     // Catch: all -> 0x004a
            java.lang.String r2 = r0.getString(r2)     // Catch: all -> 0x004a
            com.bilibili.boxing.model.entity.AlbumEntity r2 = r8.m28009a(r2, r1)     // Catch: all -> 0x004a
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x004a
            if (r3 != 0) goto L_0x003e
            r8.m28012a(r9, r1, r2)     // Catch: all -> 0x004a
        L_0x003e:
            boolean r1 = r0.moveToNext()     // Catch: all -> 0x004a
            if (r1 != 0) goto L_0x001d
        L_0x0044:
            if (r0 == 0) goto L_0x0049
            r0.close()
        L_0x0049:
            return
        L_0x004a:
            r9 = move-exception
            if (r0 == 0) goto L_0x0050
            r0.close()
        L_0x0050:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.model.p127b.p128a.AlbumTask.m28014a(android.content.ContentResolver):void");
    }

    /* renamed from: a */
    private void m28012a(ContentResolver contentResolver, String str, AlbumEntity albumEntity) {
        String[] strArr = {FileDownloadModel.f25357c, "_data"};
        BoxingConfig boxingConfig = this.f10454k;
        boolean z = boxingConfig != null && boxingConfig.m27966s();
        String str2 = z ? f10447d : f10448e;
        String[] strArr2 = z ? f10449f : f10450g;
        String[] strArr3 = new String[strArr2.length + 1];
        strArr3[0] = str;
        for (int i = 1; i < strArr3.length; i++) {
            strArr3[i] = strArr2[i - 1];
        }
        Cursor query = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, str2, strArr3, "date_modified desc");
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("_data"));
                    String string2 = query.getString(query.getColumnIndex(FileDownloadModel.f25357c));
                    albumEntity.f10505b = query.getCount();
                    albumEntity.f10509f.add(new ImageMedia(string2, string));
                    if (albumEntity.f10509f.size() > 0) {
                        this.f10452i.put(str, albumEntity);
                    }
                }
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
    }

    /* renamed from: a */
    private void m28011a(@NonNull IAlbumTaskCallback aVar) {
        this.f10453j.f10505b = 0;
        List<AlbumEntity> arrayList = new ArrayList<>();
        Map<String, AlbumEntity> map = this.f10452i;
        if (map == null) {
            m28010a(aVar, arrayList);
            return;
        }
        for (Map.Entry<String, AlbumEntity> entry : map.entrySet()) {
            arrayList.add(entry.getValue());
            this.f10453j.f10505b += entry.getValue().f10505b;
        }
        if (arrayList.size() > 0 && arrayList.get(0) != null) {
            this.f10453j.f10509f = arrayList.get(0).f10509f;
            arrayList.add(0, this.f10453j);
        }
        m28010a(aVar, arrayList);
        m28015a();
    }

    /* renamed from: a */
    private void m28010a(@NonNull final IAlbumTaskCallback aVar, final List<AlbumEntity> list) {
        BoxingExecutor.m27856a().m27852b(new Runnable() { // from class: com.bilibili.boxing.model.b.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                aVar.mo28023a(list);
            }
        });
    }

    @NonNull
    /* renamed from: a */
    private AlbumEntity m28009a(String str, String str2) {
        AlbumEntity albumEntity = !TextUtils.isEmpty(str2) ? this.f10452i.get(str2) : null;
        if (albumEntity == null) {
            albumEntity = new AlbumEntity();
            if (!TextUtils.isEmpty(str2)) {
                albumEntity.f10507d = str2;
            } else {
                albumEntity.f10507d = String.valueOf(this.f10451h);
                this.f10451h++;
            }
            if (!TextUtils.isEmpty(str)) {
                albumEntity.f10508e = str;
            } else {
                albumEntity.f10508e = f10444a;
                this.f10451h++;
            }
            if (albumEntity.f10509f.size() > 0) {
                this.f10452i.put(str2, albumEntity);
            }
        }
        return albumEntity;
    }

    /* renamed from: a */
    private void m28015a() {
        Map<String, AlbumEntity> map = this.f10452i;
        if (map != null) {
            map.clear();
        }
    }
}
