package com.bilibili.boxing.model.p134b.p135a;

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
import com.bilibili.boxing.model.p133a.IAlbumTaskCallback;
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
    private static final String f11974a = "unknow";

    /* renamed from: b */
    private static final String f11975b = "mime_type=? or mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: c */
    private static final String f11976c = "mime_type=? or mime_type=? or mime_type=?";

    /* renamed from: d */
    private static final String f11977d = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: e */
    private static final String f11978e = "bucket_id=? and (mime_type=? or mime_type=? or mime_type=? )";

    /* renamed from: f */
    private static final String[] f11979f = {"image/jpeg", "image/png", "image/jpg", "image/gif"};

    /* renamed from: g */
    private static final String[] f11980g = {"image/jpeg", "image/png", "image/jpg"};

    /* renamed from: h */
    private int f11981h = 1;

    /* renamed from: i */
    private Map<String, AlbumEntity> f11982i = new ArrayMap();

    /* renamed from: j */
    private AlbumEntity f11983j = AlbumEntity.m31797a();

    /* renamed from: k */
    private BoxingConfig f11984k = BoxingManager.m31870a().m31866b();

    /* renamed from: a */
    public void m31863a(@NonNull ContentResolver contentResolver, @NonNull IAlbumTaskCallback aVar) {
        m31864a(contentResolver);
        m31861a(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m31864a(android.content.ContentResolver r9) {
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
            com.bilibili.boxing.model.entity.AlbumEntity r2 = r8.m31859a(r2, r1)     // Catch: all -> 0x004a
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x004a
            if (r3 != 0) goto L_0x003e
            r8.m31862a(r9, r1, r2)     // Catch: all -> 0x004a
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
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.boxing.model.p134b.p135a.AlbumTask.m31864a(android.content.ContentResolver):void");
    }

    /* renamed from: a */
    private void m31862a(ContentResolver contentResolver, String str, AlbumEntity albumEntity) {
        String[] strArr = {FileDownloadModel.f27541c, "_data"};
        BoxingConfig boxingConfig = this.f11984k;
        boolean z = boxingConfig != null && boxingConfig.m31812u();
        String str2 = z ? f11977d : f11978e;
        String[] strArr2 = z ? f11979f : f11980g;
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
                    String string2 = query.getString(query.getColumnIndex(FileDownloadModel.f27541c));
                    albumEntity.f12037b = query.getCount();
                    albumEntity.f12041f.add(new ImageMedia(string2, string));
                    if (albumEntity.f12041f.size() > 0) {
                        this.f11982i.put(str, albumEntity);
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
    private void m31861a(@NonNull IAlbumTaskCallback aVar) {
        this.f11983j.f12037b = 0;
        List<AlbumEntity> arrayList = new ArrayList<>();
        Map<String, AlbumEntity> map = this.f11982i;
        if (map == null) {
            m31860a(aVar, arrayList);
            return;
        }
        for (Map.Entry<String, AlbumEntity> entry : map.entrySet()) {
            arrayList.add(entry.getValue());
            this.f11983j.f12037b += entry.getValue().f12037b;
        }
        if (arrayList.size() > 0 && arrayList.get(0) != null) {
            this.f11983j.f12041f = arrayList.get(0).f12041f;
            arrayList.add(0, this.f11983j);
        }
        m31860a(aVar, arrayList);
        m31865a();
    }

    /* renamed from: a */
    private void m31860a(@NonNull final IAlbumTaskCallback aVar, final List<AlbumEntity> list) {
        BoxingExecutor.m31735a().m31731b(new Runnable() { // from class: com.bilibili.boxing.model.b.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                aVar.mo31873a(list);
            }
        });
    }

    @NonNull
    /* renamed from: a */
    private AlbumEntity m31859a(String str, String str2) {
        AlbumEntity albumEntity = !TextUtils.isEmpty(str2) ? this.f11982i.get(str2) : null;
        if (albumEntity == null) {
            albumEntity = new AlbumEntity();
            if (!TextUtils.isEmpty(str2)) {
                albumEntity.f12039d = str2;
            } else {
                albumEntity.f12039d = String.valueOf(this.f11981h);
                this.f11981h++;
            }
            if (!TextUtils.isEmpty(str)) {
                albumEntity.f12040e = str;
            } else {
                albumEntity.f12040e = f11974a;
                this.f11981h++;
            }
            if (albumEntity.f12041f.size() > 0) {
                this.f11982i.put(str2, albumEntity);
            }
        }
        return albumEntity;
    }

    /* renamed from: a */
    private void m31865a() {
        Map<String, AlbumEntity> map = this.f11982i;
        if (map != null) {
            map.clear();
        }
    }
}
