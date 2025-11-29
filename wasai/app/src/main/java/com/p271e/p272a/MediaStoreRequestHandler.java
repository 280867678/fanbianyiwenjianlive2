package com.p271e.p272a;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.o */
/* loaded from: classes.dex */
public class MediaStoreRequestHandler extends ContentStreamRequestHandler {

    /* renamed from: b */
    private static final String[] f14694b = {"orientation"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaStoreRequestHandler(Context context) {
        super(context);
    }

    @Override // com.p271e.p272a.ContentStreamRequestHandler, com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        Uri uri = wVar.f14768d;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.p271e.p272a.ContentStreamRequestHandler, com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        Bitmap bitmap;
        ContentResolver contentResolver = this.f14651a.getContentResolver();
        int a = m10109a(contentResolver, wVar.f14768d);
        String type = contentResolver.getType(wVar.f14768d);
        boolean z = type != null && type.startsWith("video/");
        if (wVar.m10074d()) {
            EnumC2987a a2 = m10110a(wVar.f14772h, wVar.f14773i);
            if (!z && a2 == EnumC2987a.FULL) {
                return new RequestHandler.C3002a(null, m10152b(wVar), Picasso.EnumC2994d.DISK, a);
            }
            long parseId = ContentUris.parseId(wVar.f14768d);
            BitmapFactory.Options c = m10047c(wVar);
            c.inJustDecodeBounds = true;
            m10052a(wVar.f14772h, wVar.f14773i, a2.f14700e, a2.f14701f, c, wVar);
            if (z) {
                bitmap = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, parseId, a2 == EnumC2987a.FULL ? 1 : a2.f14699d, c);
            } else {
                bitmap = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, parseId, a2.f14699d, c);
            }
            if (bitmap != null) {
                return new RequestHandler.C3002a(bitmap, null, Picasso.EnumC2994d.DISK, a);
            }
        }
        return new RequestHandler.C3002a(null, m10152b(wVar), Picasso.EnumC2994d.DISK, a);
    }

    /* renamed from: a */
    static EnumC2987a m10110a(int i, int i2) {
        if (i <= EnumC2987a.MICRO.f14700e && i2 <= EnumC2987a.MICRO.f14701f) {
            return EnumC2987a.MICRO;
        }
        if (i > EnumC2987a.MINI.f14700e || i2 > EnumC2987a.MINI.f14701f) {
            return EnumC2987a.FULL;
        }
        return EnumC2987a.MINI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        r1.close();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int m10109a(android.content.ContentResolver r8, android.net.Uri r9) {
        /*
            r0 = 0
            r1 = 0
            java.lang.String[] r4 = com.p271e.p272a.MediaStoreRequestHandler.f14694b     // Catch: all -> 0x0026, RuntimeException -> 0x002d
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r8
            r3 = r9
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch: all -> 0x0026, RuntimeException -> 0x002d
            if (r1 == 0) goto L_0x0020
            boolean r8 = r1.moveToFirst()     // Catch: all -> 0x0026, RuntimeException -> 0x002d
            if (r8 != 0) goto L_0x0016
            goto L_0x0020
        L_0x0016:
            int r8 = r1.getInt(r0)     // Catch: all -> 0x0026, RuntimeException -> 0x002d
            if (r1 == 0) goto L_0x001f
            r1.close()
        L_0x001f:
            return r8
        L_0x0020:
            if (r1 == 0) goto L_0x0025
            r1.close()
        L_0x0025:
            return r0
        L_0x0026:
            r8 = move-exception
            if (r1 == 0) goto L_0x002c
            r1.close()
        L_0x002c:
            throw r8
        L_0x002d:
            if (r1 == 0) goto L_0x0033
            r1.close()
        L_0x0033:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p271e.p272a.MediaStoreRequestHandler.m10109a(android.content.ContentResolver, android.net.Uri):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaStoreRequestHandler.java */
    /* renamed from: com.e.a.o$a */
    /* loaded from: classes.dex */
    public enum EnumC2987a {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);
        

        /* renamed from: d */
        final int f14699d;

        /* renamed from: e */
        final int f14700e;

        /* renamed from: f */
        final int f14701f;

        EnumC2987a(int i, int i2, int i3) {
            this.f14699d = i;
            this.f14700e = i2;
            this.f14701f = i3;
        }
    }
}
