package com.yanzhenjie.permission.m;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.f;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;

/* compiled from: BaseRequest.java */
/* loaded from: classes.dex */
abstract class a implements f {

    /* renamed from: a  reason: collision with root package name */
    private d f6179a;

    /* renamed from: b  reason: collision with root package name */
    private g<Void> f6180b = new C0158a();

    /* renamed from: c  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6181c;

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6182d;

    /* compiled from: BaseRequest.java */
    /* renamed from: com.yanzhenjie.permission.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0158a implements g<Void> {
        C0158a() {
        }

        /* renamed from: ًًًٌٌََََُِِْْٜٟٜٕٕٕٟٟٜٜٖٔٝٔٞ٘ٛٝٚٓٗٛٙٔٙٗ  reason: not valid java name and contains not printable characters */
        private static int m5526(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-41998211);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍََََُُِِّّْْٖٜٖٟٕٜٜٖٞٚٓٙٞ٘ٗٙٚٗٗٙ٘ٝٚٝ  reason: not valid java name and contains not printable characters */
        private static String m5527(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9114));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14332));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58815));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(Context context, Void r2, h hVar) {
            hVar.V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f6179a = dVar;
    }

    /* renamed from: ًًًًٌٍَُِِِِِِّْٜٟٟٖٟٕٕٜٜٝٗٝٙٔٞ٘٘ٓٝٗٛٙٙ٘  reason: not valid java name and contains not printable characters */
    private static String m5524(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14594));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54946));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20130));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٍٍَََِِّْٖٕٜٜٜٖٖٜٜٔٔٚٛٗ٘ٓٚٞٙٗٚ٘ٛٞٙ  reason: not valid java name and contains not printable characters */
    private static int m5525(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 836600104;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.m.f
    public final f a(g<Void> gVar) {
        this.f6180b = gVar;
        return this;
    }

    @Override // com.yanzhenjie.permission.m.f
    public final f b(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6182d = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6181c;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    @Override // com.yanzhenjie.permission.m.f
    public final f a(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6181c = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6182d;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(h hVar) {
        this.f6180b.a(this.f6179a.f(), null, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        Dialog dialog = new Dialog(context, f.i.Permission_Theme);
        dialog.getWindow().setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2003);
        try {
            dialog.show();
            if (!dialog.isShowing()) {
                return true;
            }
            dialog.dismiss();
            return true;
        } catch (Exception unused) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            return false;
        } catch (Throwable th) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            throw th;
        }
    }
}
