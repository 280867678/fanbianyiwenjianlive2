package com.yanzhenjie.permission.n;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.bridge.a;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.i.i;
import com.yanzhenjie.permission.i.l;
import com.yanzhenjie.permission.i.s;
import com.yanzhenjie.permission.p.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MRequest.java */
/* loaded from: classes.dex */
public class c implements f, h, a.AbstractC0153a {

    /* renamed from: g  reason: collision with root package name */
    private static final l f6196g = new s();

    /* renamed from: h  reason: collision with root package name */
    private static final l f6197h = new i();

    /* renamed from: a  reason: collision with root package name */
    private d f6198a;

    /* renamed from: b  reason: collision with root package name */
    private String[] f6199b;

    /* renamed from: c  reason: collision with root package name */
    private g<List<String>> f6200c = new a();

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<List<String>> f6201d;

    /* renamed from: e  reason: collision with root package name */
    private com.yanzhenjie.permission.a<List<String>> f6202e;

    /* renamed from: f  reason: collision with root package name */
    private String[] f6203f;

    /* compiled from: MRequest.java */
    /* loaded from: classes.dex */
    class a implements g<List<String>> {
        a() {
        }

        /* renamed from: ٌٍََُُُُِِِِّّّّْٖٖٟٖٕٟٕٙٓٞ٘ٗٚٞ٘ٓ٘ٝ٘ٓٝٝٞ  reason: not valid java name and contains not printable characters */
        private static int m5550(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 716006628;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٌٌٌٍٍٍٍَِّّّّّٕٖٜٟٜٖ٘٘ٚٗٞٓ٘ٚٙٙٝٞٛٞ٘  reason: not valid java name and contains not printable characters */
        private static String m5551(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55075));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17571));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59286));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(Context context, List<String> list, h hVar) {
            hVar.V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MRequest.java */
    /* loaded from: classes.dex */
    public class b extends AsyncTask<Void, Void, List<String>> {
        b() {
        }

        /* renamed from: ٌٌٍٍٍٍُُِِِّّّْْٕٕٟٖٚٞٙٔٛٙٓٓٛٛٓٓٙٔٙٝٞٙ٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m5552(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1672425484;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌَُُُُِْٜٟٕٖٕٕٟٜٓٔٗٓٔٛٞٙٙٚٝٚٝٗٛٝٗٓٗٔٚٚٔ  reason: not valid java name and contains not printable characters */
        private static String m5553(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18989));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57567));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2856));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public List<String> doInBackground(Void... voidArr) {
            return c.b(c.f6197h, c.this.f6198a, c.this.f6199b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(List<String> list) {
            if (list.isEmpty()) {
                c.this.c();
            } else {
                c.this.a(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d dVar) {
        this.f6198a = dVar;
    }

    /* renamed from: ًًٌٍُُُِِْْْْٟٕٜٖٖٟٖٞٗٙٛ٘ٓٗ٘٘ٞٚ٘ٓٝٗٙٓٚٔٚ  reason: not valid java name and contains not printable characters */
    private static String m5548(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52865));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42481));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5774));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًََُُُُِِّّّْٟٖٜٟٞٝٝٔٝٔٞٛٗٓ٘٘ٔٛٓٔٔٗٙٓ  reason: not valid java name and contains not printable characters */
    private static int m5549(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1765976469);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.h
    public void V() {
        com.yanzhenjie.permission.bridge.a aVar = new com.yanzhenjie.permission.bridge.a(this.f6198a);
        aVar.a(2);
        aVar.a(this.f6203f);
        aVar.a(this);
        com.yanzhenjie.permission.bridge.d.a().a(aVar);
    }

    @Override // com.yanzhenjie.permission.h
    public void cancel() {
        a();
    }

    @Override // com.yanzhenjie.permission.n.f
    public void start() {
        List<String> b2 = b(f6196g, this.f6198a, this.f6199b);
        this.f6203f = (String[]) b2.toArray(new String[b2.size()]);
        String[] strArr = this.f6203f;
        if (strArr.length > 0) {
            List<String> a2 = a(this.f6198a, strArr);
            if (a2.size() > 0) {
                this.f6200c.a(this.f6198a.f(), a2, this);
            } else {
                V();
            }
        } else {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.f6201d != null) {
            List<String> asList = Arrays.asList(this.f6199b);
            try {
                this.f6201d.a(asList);
            } catch (Exception e2) {
                Log.e(m5548("컀ꖟᛪﾯ커ꖃᛣﾖ컲ꖂᛧﾐ컯").intern(), m5548("컑ꖝ᛫ﾞ컲ꖔᚮﾜ컩ꖔ᛭ﾔ캡ꖅᛦﾚ캡ꖞᛠﾸ컳ꖐᛠﾋ커ꖕᚦￖ캡ꖜ᛫ﾋ컩ꖞᛪ\uffdf컣ꖞᛪﾆ캡ꖗᛡﾍ캡ꖓ\u16fbﾘ컲ꗟ").intern(), e2);
                com.yanzhenjie.permission.a<List<String>> aVar = this.f6202e;
                if (aVar != null) {
                    aVar.a(asList);
                }
            }
        }
    }

    @Override // com.yanzhenjie.permission.n.f
    public f b(com.yanzhenjie.permission.a<List<String>> aVar) {
        this.f6202e = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> b(l lVar, d dVar, String... strArr) {
        ArrayList arrayList = new ArrayList(1);
        for (String str : strArr) {
            if (!lVar.a(dVar.f(), str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // com.yanzhenjie.permission.n.f
    public f a(String... strArr) {
        this.f6199b = strArr;
        return this;
    }

    @Override // com.yanzhenjie.permission.n.f
    public f a(g<List<String>> gVar) {
        this.f6200c = gVar;
        return this;
    }

    @Override // com.yanzhenjie.permission.n.f
    public f a(com.yanzhenjie.permission.a<List<String>> aVar) {
        this.f6201d = aVar;
        return this;
    }

    @Override // com.yanzhenjie.permission.bridge.a.AbstractC0153a
    public void a() {
        new b().execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list) {
        com.yanzhenjie.permission.a<List<String>> aVar = this.f6202e;
        if (aVar != null) {
            aVar.a(list);
        }
    }

    private static List<String> a(d dVar, String... strArr) {
        ArrayList arrayList = new ArrayList(1);
        for (String str : strArr) {
            if (dVar.a(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
