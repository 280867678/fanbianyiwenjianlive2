package com.p271e.p272a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.p271e.p272a.Picasso;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.e.a.y */
/* loaded from: classes.dex */
public abstract class RequestHandler {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo10053a() {
        return 0;
    }

    /* renamed from: a */
    public abstract C3002a mo10040a(C2999w wVar, int i) throws IOException;

    /* renamed from: a */
    public abstract boolean mo10041a(C2999w wVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo10049a(boolean z, NetworkInfo networkInfo) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean mo10048b() {
        return false;
    }

    /* compiled from: RequestHandler.java */
    /* renamed from: com.e.a.y$a */
    /* loaded from: classes.dex */
    public static final class C3002a {

        /* renamed from: a */
        private final Picasso.EnumC2994d f14811a;

        /* renamed from: b */
        private final Bitmap f14812b;

        /* renamed from: c */
        private final InputStream f14813c;

        /* renamed from: d */
        private final int f14814d;

        public C3002a(Bitmap bitmap, Picasso.EnumC2994d dVar) {
            this((Bitmap) C2962ae.m10196a(bitmap, "bitmap == null"), null, dVar, 0);
        }

        public C3002a(InputStream inputStream, Picasso.EnumC2994d dVar) {
            this(null, (InputStream) C2962ae.m10196a(inputStream, "stream == null"), dVar, 0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3002a(Bitmap bitmap, InputStream inputStream, Picasso.EnumC2994d dVar, int i) {
            boolean z = true;
            if ((inputStream == null ? false : z) ^ (bitmap != null)) {
                this.f14812b = bitmap;
                this.f14813c = inputStream;
                this.f14811a = (Picasso.EnumC2994d) C2962ae.m10196a(dVar, "loadedFrom == null");
                this.f14814d = i;
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        public Bitmap m10046a() {
            return this.f14812b;
        }

        /* renamed from: b */
        public InputStream m10045b() {
            return this.f14813c;
        }

        /* renamed from: c */
        public Picasso.EnumC2994d m10044c() {
            return this.f14811a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public int m10043d() {
            return this.f14814d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static BitmapFactory.Options m10047c(C2999w wVar) {
        boolean d = wVar.m10074d();
        boolean z = wVar.f14781q != null;
        BitmapFactory.Options options = null;
        if (d || z) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = d;
            if (z) {
                options.inPreferredConfig = wVar.f14781q;
            }
        }
        return options;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m10050a(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10051a(int i, int i2, BitmapFactory.Options options, C2999w wVar) {
        m10052a(i, i2, options.outWidth, options.outHeight, options, wVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10052a(int i, int i2, int i3, int i4, BitmapFactory.Options options, C2999w wVar) {
        int i5;
        if (i4 <= i2 && i3 <= i) {
            i5 = 1;
        } else if (i2 == 0) {
            i5 = (int) Math.floor(i3 / i);
        } else if (i == 0) {
            i5 = (int) Math.floor(i4 / i2);
        } else {
            int floor = (int) Math.floor(i4 / i2);
            int floor2 = (int) Math.floor(i3 / i);
            if (wVar.f14775k) {
                i5 = Math.max(floor, floor2);
            } else {
                i5 = Math.min(floor, floor2);
            }
        }
        options.inSampleSize = i5;
        options.inJustDecodeBounds = false;
    }
}
