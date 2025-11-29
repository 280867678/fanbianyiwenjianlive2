package com.yanzhenjie.permission.n;

import android.os.AsyncTask;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.i.l;
import com.yanzhenjie.permission.i.v;
import com.yanzhenjie.permission.p.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LRequest.java */
/* loaded from: classes.dex */
public class a implements f {

    /* renamed from: e  reason: collision with root package name */
    private static final l f6190e = new v();

    /* renamed from: a  reason: collision with root package name */
    private d f6191a;

    /* renamed from: b  reason: collision with root package name */
    private String[] f6192b;

    /* renamed from: c  reason: collision with root package name */
    private com.yanzhenjie.permission.a<List<String>> f6193c;

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<List<String>> f6194d;

    /* compiled from: LRequest.java */
    /* renamed from: com.yanzhenjie.permission.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class AsyncTaskC0159a extends AsyncTask<Void, Void, List<String>> {
        AsyncTaskC0159a() {
        }

        /* renamed from: ًًٌٌٌٌٍٍٍََُُُِّّْْٕٟٜٜٕٕٖٙٚٗٚٙٓٛٞٝٛٛٔٚٚ  reason: not valid java name and contains not printable characters */
        private static int m5544(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 716689801;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌََُُُُِِّّْْٖٕٟٟٖٖٝٝٓٛٞٙ٘ٞٛٞٓٓٓٛ٘ٔٛٝ  reason: not valid java name and contains not printable characters */
        private static String m5545(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13119));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13791));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1664));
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
            return a.b(a.f6190e, a.this.f6191a, a.this.f6192b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(List<String> list) {
            if (list.isEmpty()) {
                a.this.b();
            } else {
                a.this.a(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f6191a = dVar;
    }

    /* renamed from: ًًٌٌٌٌَََُُُِِّّْْْْٜٜٕٕٕٖٟٖٔٞٚٞٓٝٚٞٛٞٓٔ  reason: not valid java name and contains not printable characters */
    private static int m5542(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1724967632;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍٍَُِِّٜٕٟٜٖٟٜٕٟٙٗٛٛ٘ٙٚٓٚٓٗٙٚٓٞٙ٘٘  reason: not valid java name and contains not printable characters */
    private static String m5543(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14462));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47243));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33270));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.n.f
    public f a(g<List<String>> gVar) {
        return this;
    }

    @Override // com.yanzhenjie.permission.n.f
    public void start() {
        new AsyncTaskC0159a().execute(new Void[0]);
    }

    @Override // com.yanzhenjie.permission.n.f
    public f b(com.yanzhenjie.permission.a<List<String>> aVar) {
        this.f6194d = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f6193c != null) {
            List<String> asList = Arrays.asList(this.f6192b);
            try {
                this.f6193c.a(asList);
            } catch (Exception e2) {
                Log.e(m5543("㠿룥膒ﾯ㠛룹膛ﾖ㠍룸膟ﾐ㠐").intern(), m5543("㠮룧膓ﾞ㠍룮臖ﾜ㠖룮膕ﾔ㡞룿膞ﾚ㡞룤膘ﾸ㠌룪膘ﾋ㠛룯臞ￖ㡞룦膓ﾋ㠖룤膒\uffdf㠜룤膒ﾆ㡞룭膙ﾍ㡞룩膃ﾘ㠍뢥").intern(), e2);
                com.yanzhenjie.permission.a<List<String>> aVar = this.f6194d;
                if (aVar != null) {
                    aVar.a(asList);
                }
            }
        }
    }

    @Override // com.yanzhenjie.permission.n.f
    public f a(String... strArr) {
        this.f6192b = strArr;
        return this;
    }

    @Override // com.yanzhenjie.permission.n.f
    public f a(com.yanzhenjie.permission.a<List<String>> aVar) {
        this.f6193c = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list) {
        com.yanzhenjie.permission.a<List<String>> aVar = this.f6194d;
        if (aVar != null) {
            aVar.a(list);
        }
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
}
