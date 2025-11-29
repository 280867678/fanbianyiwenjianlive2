package d.e.d.u0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.duoduo.util.d0;
import com.duoduo.util.h;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.UCrop;
import d.e.b.g.f;

/* compiled from: CutPhotoAction.java */
/* loaded from: classes.dex */
public class b {
    public static final int CHOOSE_PICTURE = 4;
    public static final int CUT_PICTURE = 3;

    /* renamed from: a  reason: collision with root package name */
    private static b f9074a;

    /* renamed from: b  reason: collision with root package name */
    private static AbstractC0255b f9075b;

    /* renamed from: c  reason: collision with root package name */
    private static int f9076c;

    /* renamed from: d  reason: collision with root package name */
    private static int f9077d;

    /* renamed from: e  reason: collision with root package name */
    private static int f9078e;

    /* renamed from: f  reason: collision with root package name */
    private static int f9079f;

    /* renamed from: g  reason: collision with root package name */
    private static Uri f9080g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CutPhotoAction.java */
    /* loaded from: classes.dex */
    public class a implements d0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9081a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9082b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9083c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9084d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ AbstractC0255b f9085e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Activity f9086f;

        a(int i2, int i3, int i4, int i5, AbstractC0255b bVar, Activity activity) {
            this.f9081a = i2;
            this.f9082b = i3;
            this.f9083c = i4;
            this.f9084d = i5;
            this.f9085e = bVar;
            this.f9086f = activity;
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            int unused = b.f9076c = this.f9081a;
            int unused2 = b.f9077d = this.f9082b;
            int unused3 = b.f9078e = this.f9083c;
            int unused4 = b.f9079f = this.f9084d;
            AbstractC0255b unused5 = b.f9075b = this.f9085e;
            b.this.a(this.f9086f);
        }
    }

    /* compiled from: CutPhotoAction.java */
    /* renamed from: d.e.d.u0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0255b {
        void a(int i2, Bitmap bitmap);
    }

    private b() {
    }

    private boolean b() {
        String b2 = f.b().b("UserUpload", "SpecialPhone", "Huawei|OPPO|HONOR");
        if (k0.e(b2)) {
            return false;
        }
        return b2.toLowerCase().contains(h.BRAND.toLowerCase());
    }

    public static b a() {
        if (f9074a == null) {
            f9074a = new b();
        }
        return f9074a;
    }

    public void a(Activity activity, int i2, int i3, int i4, int i5, AbstractC0255b bVar) {
        d0.a(activity, new a(i2, i3, i4, i5, bVar, activity), k0.b((int) R.string.permission_purpose_sel_image));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        Intent intent;
        a((Context) activity);
        if (b()) {
            intent = new Intent("android.intent.action.PICK");
            intent.setDataAndType(MediaStore.Images.Media.INTERNAL_CONTENT_URI, "image/*");
        } else {
            intent = new Intent();
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            intent.putExtra("return-data", false);
        }
        activity.startActivityForResult(intent, 4);
    }

    private void a(Context context) {
        try {
            MediaScannerConnection.scanFile(context, new String[]{Environment.getExternalStorageDirectory().toString()}, null, null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a(Activity activity, Uri uri) {
        f9080g = Uri.parse("file://" + i.a(11) + "TempSongCover.jpg");
        UCrop.of(uri, f9080g).withAspectRatio((float) f9076c, (float) f9077d).withMaxResultSize(f9078e, f9079f).start(activity);
    }

    public void a(Activity activity, int i2, int i3, Intent intent) {
        if (i2 == 3 || i2 == 69) {
            if (intent == null) {
                AbstractC0255b bVar = f9075b;
                if (bVar != null) {
                    bVar.a(1, null);
                    return;
                }
                return;
            }
            Uri data = intent.getData();
            if (data == null) {
                data = f9080g;
            }
            Bitmap a2 = a(data);
            AbstractC0255b bVar2 = f9075b;
            if (bVar2 != null) {
                bVar2.a(0, a2);
            }
        } else if (i2 != 4) {
        } else {
            if (intent != null) {
                a(activity, intent.getData());
                return;
            }
            AbstractC0255b bVar3 = f9075b;
            if (bVar3 != null) {
                bVar3.a(0, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r2, android.graphics.Bitmap r3) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            r2 = 0
            r0.createNewFile()     // Catch: all -> 0x001e, Exception -> 0x0022
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: all -> 0x001e, Exception -> 0x0022
            r1.<init>(r0)     // Catch: all -> 0x001e, Exception -> 0x0022
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: Exception -> 0x001c, all -> 0x0033
            r0 = 80
            r3.compress(r2, r0, r1)     // Catch: Exception -> 0x001c, all -> 0x0033
            r1.flush()     // Catch: Exception -> 0x001c, all -> 0x0033
            r1.close()     // Catch: IOException -> 0x002e
            goto L_0x0032
        L_0x001c:
            r2 = move-exception
            goto L_0x0025
        L_0x001e:
            r3 = move-exception
            r1 = r2
            r2 = r3
            goto L_0x0034
        L_0x0022:
            r3 = move-exception
            r1 = r2
            r2 = r3
        L_0x0025:
            r2.printStackTrace()     // Catch: all -> 0x0033
            if (r1 == 0) goto L_0x0032
            r1.close()     // Catch: IOException -> 0x002e
            goto L_0x0032
        L_0x002e:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0032:
            return
        L_0x0033:
            r2 = move-exception
        L_0x0034:
            if (r1 == 0) goto L_0x003e
            r1.close()     // Catch: IOException -> 0x003a
            goto L_0x003e
        L_0x003a:
            r3 = move-exception
            r3.printStackTrace()
        L_0x003e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.d.u0.b.a(java.lang.String, android.graphics.Bitmap):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Bitmap a(android.net.Uri r3) {
        /*
            r0 = 0
            com.duoduo.dj.App r1 = com.duoduo.dj.App.d()     // Catch: all -> 0x001e, FileNotFoundException -> 0x0020
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: all -> 0x001e, FileNotFoundException -> 0x0020
            java.io.InputStream r3 = r1.openInputStream(r3)     // Catch: all -> 0x001e, FileNotFoundException -> 0x0020
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r3)     // Catch: FileNotFoundException -> 0x001c, all -> 0x0030
            if (r3 == 0) goto L_0x001b
            r3.close()     // Catch: IOException -> 0x0017
            goto L_0x001b
        L_0x0017:
            r3 = move-exception
            r3.printStackTrace()
        L_0x001b:
            return r0
        L_0x001c:
            r1 = move-exception
            goto L_0x0022
        L_0x001e:
            r3 = move-exception
            goto L_0x0034
        L_0x0020:
            r1 = move-exception
            r3 = r0
        L_0x0022:
            r1.printStackTrace()     // Catch: all -> 0x0030
            if (r3 == 0) goto L_0x002f
            r3.close()     // Catch: IOException -> 0x002b
            goto L_0x002f
        L_0x002b:
            r3 = move-exception
            r3.printStackTrace()
        L_0x002f:
            return r0
        L_0x0030:
            r0 = move-exception
            r2 = r0
            r0 = r3
            r3 = r2
        L_0x0034:
            if (r0 == 0) goto L_0x003e
            r0.close()     // Catch: IOException -> 0x003a
            goto L_0x003e
        L_0x003a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.d.u0.b.a(android.net.Uri):android.graphics.Bitmap");
    }
}
