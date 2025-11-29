package com.yanzhenjie.permission.j;

import android.content.Context;
import android.content.Intent;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.b;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;
import java.io.File;

/* compiled from: BaseRequest.java */
/* loaded from: classes.dex */
abstract class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private d f6156a;

    /* renamed from: b  reason: collision with root package name */
    private File f6157b;

    /* renamed from: c  reason: collision with root package name */
    private g<File> f6158c = new C0155a();

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<File> f6159d;

    /* renamed from: e  reason: collision with root package name */
    private com.yanzhenjie.permission.a<File> f6160e;

    /* compiled from: BaseRequest.java */
    /* renamed from: com.yanzhenjie.permission.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0155a implements g<File> {
        C0155a() {
        }

        /* renamed from: ًٌٌٌٌٍَََُُُِّّْْٕٜٟٕٖٖ٘ٛٓٔٝٛٔٓٝٙٙٗٞٛٓٚٙ  reason: not valid java name and contains not printable characters */
        private static String m5474(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10716));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22601));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7652));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍَََََِْْٟٟٖٕٜٟٕٖٞٙٝٞٙٞٓ٘ٙٝٓٚٓ٘٘ٔ٘٘ٛٞٛ  reason: not valid java name and contains not printable characters */
        private static int m5475(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2126734349;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(Context context, File file, h hVar) {
            hVar.V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f6156a = dVar;
    }

    /* renamed from: ًًًٌٍَََِِِّّْْْْٟٕٟٕٕٟٜٟٖٖٖٟ٘ٙ٘ٗٔ٘ٛٛٛٚٗ  reason: not valid java name and contains not printable characters */
    private static String m5472(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5202));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54724));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15494));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَُُُِِِٜٜٕٜٟٖٟٞ٘ٛٚٗٝٙٙٙٓٞٛٚٔٚ٘ٞٚٚٙٙٞٙ  reason: not valid java name and contains not printable characters */
    private static int m5473(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-8703146);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.j.b
    public final b a(File file) {
        this.f6157b = file;
        return this;
    }

    @Override // com.yanzhenjie.permission.j.b
    public final b b(com.yanzhenjie.permission.a<File> aVar) {
        this.f6160e = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        com.yanzhenjie.permission.a<File> aVar = this.f6159d;
        if (aVar != null) {
            aVar.a(this.f6157b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        Intent intent = new Intent(m5472("ᐳ햪㳢ﾍᐽ햭㳢\uffd1ᐻ햪㳲ﾚᐼ햰㲨ﾞᐱ햰㳯ﾐᐼ헪㳏ﾱᐁ햐㳇ﾳᐞ햛㳖ﾾᐑ햏㳇ﾸᐗ").intern());
        intent.setFlags(268435456);
        intent.addFlags(1);
        intent.setDataAndType(b.a(this.f6156a.f(), this.f6157b), m5472("ᐳ햴㳶ﾓᐻ햧㳧ﾋᐻ햫㳨\uffd0ᐤ햪㳢\uffd1ᐳ햪㳢ﾍᐽ햭㳢\uffd1ᐢ향㳥ﾔᐳ햣㳣ￒᐳ햶㳥ﾗᐻ햲㳣").intern());
        this.f6156a.a(intent);
    }

    @Override // com.yanzhenjie.permission.j.b
    public final b a(g<File> gVar) {
        this.f6158c = gVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        com.yanzhenjie.permission.a<File> aVar = this.f6160e;
        if (aVar != null) {
            aVar.a(this.f6157b);
        }
    }

    @Override // com.yanzhenjie.permission.j.b
    public final b a(com.yanzhenjie.permission.a<File> aVar) {
        this.f6159d = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(h hVar) {
        this.f6158c.a(this.f6156a.f(), null, hVar);
    }
}
