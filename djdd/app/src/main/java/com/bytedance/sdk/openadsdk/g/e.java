package com.bytedance.sdk.openadsdk.g;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.c.b.a.b.b;
import d.c.b.a.b.d;
import d.c.b.a.c;
import d.c.b.a.e.h;
import d.c.b.a.e.o;
import d.c.b.a.e.p;
import d.c.b.a.e.q;

/* compiled from: TTNetClient.java */
/* loaded from: classes.dex */
public class e {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile e f3137a;

    /* renamed from: c  reason: collision with root package name */
    private static d.c.b.a.g.a f3138c;

    /* renamed from: b  reason: collision with root package name */
    private Context f3139b;

    /* renamed from: d  reason: collision with root package name */
    private o f3140d;

    /* renamed from: e  reason: collision with root package name */
    private b f3141e;

    /* renamed from: f  reason: collision with root package name */
    private o f3142f;

    /* renamed from: g  reason: collision with root package name */
    private o f3143g;

    /* renamed from: h  reason: collision with root package name */
    private d f3144h;

    /* renamed from: i  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.g.a.b f3145i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTNetClient.java */
    /* loaded from: classes.dex */
    public static class a implements d.i {

        /* renamed from: a  reason: collision with root package name */
        private ImageView f3146a;

        /* renamed from: b  reason: collision with root package name */
        private final String f3147b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3148c;

        /* renamed from: d  reason: collision with root package name */
        private final int f3149d;

        a(ImageView imageView, String str, int i2, int i3) {
            this.f3146a = imageView;
            this.f3147b = str;
            this.f3148c = i2;
            this.f3149d = i3;
            ImageView imageView2 = this.f3146a;
            if (imageView2 != null) {
                imageView2.setTag(1094453505, str);
            }
        }

        private boolean c() {
            Object tag;
            ImageView imageView = this.f3146a;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(this.f3147b)) ? false : true;
        }

        /* renamed from: ًًًٌٌٍَُُِِّّّّْْٖٖٜٟٕٕٜٚٚٔٛٓ٘ٔٗٗٙٗ٘ٛٝٔٛ  reason: not valid java name and contains not printable characters */
        private static int m2119(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 449152233;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍََََُُِِِّْْْْٜٟٖٜٕٜٕٝٝٙ٘ٝ٘ٔٔٔ٘ٓٔٚٞٙ  reason: not valid java name and contains not printable characters */
        private static String m2120(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38789));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15878));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27068));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.c.b.a.b.d.i
        public void a() {
            int i2;
            ImageView imageView = this.f3146a;
            if ((imageView == null || !(imageView.getContext() instanceof Activity) || !((Activity) this.f3146a.getContext()).isFinishing()) && this.f3146a != null && c() && (i2 = this.f3148c) != 0) {
                this.f3146a.setImageResource(i2);
            }
        }

        @Override // d.c.b.a.e.p.a
        public void a(p<Bitmap> pVar) {
        }

        @Override // d.c.b.a.b.d.i
        public void b() {
            this.f3146a = null;
        }

        @Override // d.c.b.a.e.p.a
        public void b(p<Bitmap> pVar) {
            ImageView imageView = this.f3146a;
            if ((imageView == null || !(imageView.getContext() instanceof Activity) || !((Activity) this.f3146a.getContext()).isFinishing()) && this.f3146a != null && this.f3149d != 0 && c()) {
                this.f3146a.setImageResource(this.f3149d);
            }
        }

        @Override // d.c.b.a.b.d.i
        public void a(d.h hVar, boolean z) {
            ImageView imageView = this.f3146a;
            if ((imageView == null || !(imageView.getContext() instanceof Activity) || !((Activity) this.f3146a.getContext()).isFinishing()) && this.f3146a != null && c() && hVar.a() != null) {
                this.f3146a.setImageBitmap(hVar.a());
            }
        }
    }

    private e(Context context) {
        this.f3139b = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    public static d.c.b.a.g.a a() {
        return f3138c;
    }

    public static h b() {
        return new h();
    }

    private void h() {
        if (this.f3145i == null) {
            k();
            this.f3145i = new com.bytedance.sdk.openadsdk.g.a.b(this.f3143g);
        }
    }

    private void i() {
        if (this.f3144h == null) {
            k();
            this.f3144h = new d(this.f3143g, com.bytedance.sdk.openadsdk.g.a.a());
        }
    }

    private void j() {
        if (this.f3140d == null) {
            this.f3140d = c.a(this.f3139b, a());
        }
    }

    private void k() {
        if (this.f3143g == null) {
            this.f3143g = c.a(this.f3139b, l());
        }
    }

    private d.c.b.a.g.a l() {
        if (a() != null) {
            return a();
        }
        return new d(null, new com.bytedance.sdk.openadsdk.downloadnew.a.a.h());
    }

    /* renamed from: ًًًٌٌٍٍََُُِّّْْٜٜٕٟٜٕٜٔٚٝٝٚٛٓٞٝ٘ٙٝٓٗٝٗٛ  reason: not valid java name and contains not printable characters */
    private static String m2117(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19940));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10306));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3685));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَََِِِِّْْٟٕٟٖٜٟٟٕٜٟٟ٘ٝٔٗٝٓٞٚٙٚٝٞٝٗٛٗ  reason: not valid java name and contains not printable characters */
    private static int m2118(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1020854005);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public o c() {
        j();
        return this.f3140d;
    }

    public o d() {
        k();
        return this.f3143g;
    }

    public o e() {
        if (this.f3142f == null) {
            this.f3142f = c.a(this.f3139b, l());
        }
        return this.f3142f;
    }

    public com.bytedance.sdk.openadsdk.g.a.b f() {
        h();
        return this.f3145i;
    }

    public d g() {
        i();
        return this.f3144h;
    }

    public static void a(d.c.b.a.g.a aVar) {
        f3138c = aVar;
    }

    public static e a(Context context) {
        if (f3137a == null) {
            synchronized (e.class) {
                if (f3137a == null) {
                    f3137a = new e(context);
                }
            }
        }
        return f3137a;
    }

    public void a(String str, b.AbstractC0187b bVar) {
        j();
        if (this.f3141e == null) {
            this.f3141e = new b(this.f3139b, this.f3140d);
        }
        this.f3141e.a(str, bVar);
    }

    public void a(String str, ImageView imageView) {
        a(str, imageView, a(str, imageView, 0, 0));
    }

    public void a(String str, ImageView imageView, d.i iVar) {
        i();
        this.f3144h.a(str, iVar);
    }

    public static a a(String str, ImageView imageView, int i2, int i3) {
        return new a(imageView, str, i2, i3);
    }

    public void a(q qVar) {
        c.a(qVar);
    }
}
