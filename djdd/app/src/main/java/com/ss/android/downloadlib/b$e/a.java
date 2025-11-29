package com.ss.android.downloadlib.b$e;

import a.b.a.g0;
import a.b.a.v0;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.b$h.b;
import com.ss.android.downloadlib.f.g;
import com.ss.android.downloadlib.f.h;
import com.ss.android.downloadlib.j;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.f;
import com.stub.StubApp;
import d.k.a.a.a.a.i;
import d.k.a.a.a.d.c;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdDownloadDialogManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f5579f = "a";

    /* renamed from: g  reason: collision with root package name */
    private static a f5580g;

    /* renamed from: c  reason: collision with root package name */
    private String f5583c;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5582b = false;

    /* renamed from: e  reason: collision with root package name */
    private com.ss.android.downloadlib.b$e.b f5585e = new com.ss.android.downloadlib.b$e.b();
    @g0

    /* renamed from: a  reason: collision with root package name */
    private CopyOnWriteArrayList<com.ss.android.downloadlib.b$h.a> f5581a = this.f5585e.a(m4714("픃㕘ᛌﾞ픔㕷\u16faﾑ픃㕜\u16f2ﾓ픜㕷\u16f1ﾞ픓㕃ᛌﾛ픙㕉\u16ffﾐ픗").intern(), m4714("픛㕍ᛪﾠ픅㕆\u16faﾑ픃㕜\u16f2ﾓ픜㕍\u16f7ﾠ픜㕁ᛠﾋ").intern());
    @g0

    /* renamed from: d  reason: collision with root package name */
    private CopyOnWriteArrayList<com.ss.android.downloadlib.b$h.a> f5584d = this.f5585e.a(m4714("픃㕘ᛌﾑ픑㕅\u16f6ﾠ픙㕆ᛠﾋ픑㕄\u16ffﾚ픔㕷\u16f2ﾏ픀").intern(), m4714("픛㕍ᛪﾠ픙㕆ᛠﾋ픑㕄\u16ffﾚ픔㕷\u16ffﾖ픃㕜").intern());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdDownloadDialogManager.java */
    /* renamed from: com.ss.android.downloadlib.b$e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0125a implements c.AbstractC0284c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.downloadlib.b$h.a f5586a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5587b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f5588c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f5589d;

        C0125a(com.ss.android.downloadlib.b$h.a aVar, JSONObject jSONObject, Context context, b bVar) {
            this.f5586a = aVar;
            this.f5587b = jSONObject;
            this.f5588c = context;
            this.f5589d = bVar;
        }

        /* renamed from: ًًًًٍََِِِّّّٕٜٖٟٕٕٜٖٕٟٓٗٔٛٗٛٔٗٞٚٚٓٛ٘ٔ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m4716(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25884));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41604));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21128));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍََُّّّّْْٜٟٜٕٕٖٕٟٟٖٚٔٗٛٚٗٝٛٗٔ٘ٝٗٚٛٓ  reason: not valid java name and contains not printable characters */
        private static int m4717(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1696121365;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.k.a.a.a.d.c.AbstractC0284c
        public void a(DialogInterface dialogInterface) {
            a.this.b("");
        }

        @Override // d.k.a.a.a.d.c.AbstractC0284c
        public void b(DialogInterface dialogInterface) {
            com.ss.android.downloadlib.b$h.a aVar = this.f5586a;
            b.q.a(m4716("敹ꋼ勡ﾋ敃ꋳ勩ﾍ敲").intern(), m4716("敿ꋨ勡ﾜ敷ꋛ勭ﾇ敵ꋰ").intern(), true, aVar.f5592b, aVar.f5596f, aVar.f5593c, this.f5587b, 1, false);
            b bVar = this.f5589d;
            if (bVar != null) {
                bVar.a();
            }
            a.this.b("");
            dialogInterface.dismiss();
        }

        @Override // d.k.a.a.a.d.c.AbstractC0284c
        public void c(DialogInterface dialogInterface) {
            com.ss.android.downloadlib.b$h.a aVar = this.f5586a;
            b.q.a(m4716("敹ꋼ勡ﾋ敃ꋳ勩ﾍ敲").intern(), m4716("敿ꋨ勡ﾜ敷ꋛ勡ﾑ敯ꋰ勩ﾓ数").intern(), true, aVar.f5592b, aVar.f5596f, aVar.f5593c, this.f5587b, 1, false);
            com.ss.android.downloadlib.b.a().a(new b.a().a(this.f5586a.f5592b).b(this.f5586a.f5593c).a(this.f5586a.f5596f).a(), m4716("敹ꋼ勡ﾋ敃ꋳ勩ﾍ敲").intern(), m4716("敿ꋨ勡ﾜ敷ꋛ勡ﾑ敯ꋰ勩ﾓ数").intern());
            d.a(this.f5588c, (int) this.f5586a.f5591a);
            dialogInterface.dismiss();
        }
    }

    /* compiled from: AdDownloadDialogManager.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًٌٌٌٍٍٍُِّّّْْْٖٖٜٕٕٟٟٕٜٖٜٟٔٓ٘ٙٗٛ٘ٙٚٔٔٛ  reason: not valid java name and contains not printable characters */
        private static String m4718(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54719));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14506));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34586));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍََُُُِِّّّْْْٜٕٟٕٜٟٜٜ٘ٝٔٓٙٞٔٓٚٛ٘٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m4719(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1986664268);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();
    }

    private a() {
    }

    @v0
    public static a a() {
        if (f5580g == null) {
            f5580g = new a();
        }
        return f5580g;
    }

    /* renamed from: ًٍٍََِِِِّٟٜٕٜٟٖٜٖٖٕٟٜٟٙ٘ٞٚ٘ٗٙٛٗٓ٘ٚٛٚٙٛٙ  reason: not valid java name and contains not printable characters */
    private static String m4714(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54640));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13608));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5779));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌََِّّّّْْْٟٜٖٜٕٜٜٙٗٙ٘ٗٚٞٝٗٔٔٔ٘ٔٙٝٔ  reason: not valid java name and contains not printable characters */
    private static int m4715(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 83714222;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f5583c = "";
        } else if (TextUtils.equals(this.f5583c, str)) {
            this.f5583c = "";
        }
    }

    public boolean a(Context context, boolean z, b bVar) {
        String str = f5579f;
        g.a(str, m4714("프㕚ᛪﾬ픘㕇ᛤﾶ픞㕛ᛧﾞ픜㕄ᛗﾖ픑㕄\u16fcﾘ핐㕋\u16f2ﾑ픲㕉ᛰﾔ픢㕍\u16f5ﾍ픕㕛\u16fbￅ").intern() + z, null);
        boolean z2 = false;
        if (this.f5582b) {
            return false;
        }
        com.ss.android.socialbase.downloader.f.c a2 = a(context);
        if (a2 == null && this.f5581a.isEmpty()) {
            return false;
        }
        if (a2 == null || !this.f5581a.isEmpty()) {
            long j2 = 0;
            if (a2 != null) {
                j2 = new File(a2.x0()).lastModified();
            }
            CopyOnWriteArrayList<com.ss.android.downloadlib.b$h.a> copyOnWriteArrayList = this.f5581a;
            ListIterator<com.ss.android.downloadlib.b$h.a> listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                com.ss.android.downloadlib.b$h.a previous = listIterator.previous();
                if (previous == null || !h.b(context, previous.f5594d)) {
                    if (h.a(previous.f5597g)) {
                        if (new File(previous.f5597g).lastModified() >= j2) {
                            a(context, previous, z, bVar);
                        } else {
                            a(context, new com.ss.android.downloadlib.b$h.a(a2.q0(), 0L, 0L, a2.J0(), a2.s0(), null, a2.x0()), z, bVar);
                        }
                        z2 = true;
                    }
                }
            }
            String str2 = f5579f;
            g.a(str2, m4714("프㕚ᛪﾬ픘㕇ᛤﾶ픞㕛ᛧﾞ픜㕄ᛗﾖ픑㕄\u16fcﾘ핐㕁ᛠﾬ픘㕇ᛤￅ").intern() + z2, null);
            return z2;
        }
        a(context, new com.ss.android.downloadlib.b$h.a(a2.q0(), 0L, 0L, a2.J0(), a2.s0(), null, a2.x0()), z, bVar);
        return true;
    }

    public void a(Context context, com.ss.android.downloadlib.b$h.a aVar, boolean z, b bVar) {
        this.f5581a.clear();
        a(context, aVar, bVar, z);
        this.f5582b = true;
        j.a(context).c();
        this.f5585e.a(m4714("픃㕘ᛌﾞ픔㕷\u16faﾑ픃㕜\u16f2ﾓ픜㕷\u16f1ﾞ픓㕃ᛌﾛ픙㕉\u16ffﾐ픗").intern(), m4714("픛㕍ᛪﾠ픅㕆\u16faﾑ픃㕜\u16f2ﾓ픜㕍\u16f7ﾠ픜㕁ᛠﾋ").intern(), this.f5581a);
        g.a(f5579f, m4714("프㕚ᛪﾬ픘㕇ᛤﾶ픞㕛ᛧﾞ픜㕄ᛗﾖ픑㕄\u16fcﾘ핐㕁ᛠﾬ픘㕇ᛤￅ프㕚ᛦﾚ").intern(), null);
    }

    public com.ss.android.socialbase.downloader.f.c a(Context context) {
        long b2 = j.a(context).b();
        com.ss.android.socialbase.downloader.f.c cVar = null;
        if (b.r.h().optInt(m4714("픕㕆\u16f2ﾝ픜㕍ᛌﾒ픙㕆\u16faﾞ픀㕘ᛌﾛ픙㕉\u16ffﾐ픗").intern(), 0) == 0) {
            return null;
        }
        List<com.ss.android.socialbase.downloader.f.c> a2 = f.a(context).a(m4714("픑㕘ᛣﾓ픙㕋\u16f2ﾋ픙㕇\u16fd\uffd0픆㕆\u16f7\uffd1픑㕆\u16f7ﾍ픟㕁\u16f7\uffd1픀㕉ᛰﾔ픑㕏\u16f6ￒ픑㕚ᛰﾗ픙㕞\u16f6").intern());
        if (a2 != null && !a2.isEmpty()) {
            long j2 = 0;
            for (com.ss.android.socialbase.downloader.f.c cVar2 : a2) {
                if (cVar2 == null || !h.b(context, cVar2.J0())) {
                    if (h.a(cVar2.x0())) {
                        long lastModified = new File(cVar2.x0()).lastModified();
                        if (lastModified >= b2 && cVar2.I0() != null) {
                            try {
                                if (new JSONObject(cVar2.I0()).has(m4714("픙㕛ᛞﾖ픞㕁ᛒﾏ픀").intern()) && (j2 == 0 || lastModified > j2)) {
                                    cVar = cVar2;
                                    j2 = lastModified;
                                }
                            } catch (JSONException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
        return cVar;
    }

    public void a(long j2, long j3, long j4, String str, String str2, String str3, String str4) {
        int i2 = 0;
        while (true) {
            int size = this.f5581a.size();
            String intern = m4714("픛㕍ᛪﾠ픅㕆\u16faﾑ픃㕜\u16f2ﾓ픜㕍\u16f7ﾠ픜㕁ᛠﾋ").intern();
            String intern2 = m4714("픃㕘ᛌﾞ픔㕷\u16faﾑ픃㕜\u16f2ﾓ픜㕷\u16f1ﾞ픓㕃ᛌﾛ픙㕉\u16ffﾐ픗").intern();
            if (i2 < size) {
                com.ss.android.downloadlib.b$h.a aVar = this.f5581a.get(i2);
                if (aVar == null || aVar.f5592b != j3) {
                    i2++;
                } else {
                    this.f5581a.set(i2, new com.ss.android.downloadlib.b$h.a(j2, j3, j4, str, str2, str3, str4));
                    this.f5585e.a(intern2, intern, this.f5581a);
                    return;
                }
            } else {
                this.f5581a.add(new com.ss.android.downloadlib.b$h.a(j2, j3, j4, str, str2, str3, str4));
                this.f5585e.a(intern2, intern, this.f5581a);
                return;
            }
        }
    }

    private void a(Context context, com.ss.android.downloadlib.b$h.a aVar, b bVar, boolean z) {
        String str = f5579f;
        g.a(str, m4714("픃㕀\u16fcﾈ픲㕉ᛰﾔ픹㕆ᛠﾋ픑㕄\u16ffﾻ픙㕉\u16ffﾐ픗㔈\u16f2ﾏ픀㕦\u16f2ﾒ픕㔒").intern() + aVar.f5595e + m4714("한㕘\u16f8ﾘ핊").intern() + aVar.f5594d, null);
        d.k.a.b.b.c.a a2 = com.ss.android.downloadlib.f.d.a(aVar.f5592b);
        JSONObject h2 = a2 != null ? a2.h() : null;
        i d2 = b.r.d();
        c.b a3 = new c.b(context).a(z ? m4714("诤䀀䴚眺괞뺌").intern() : m4714("䕰擒滽瑛").intern());
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(aVar.f5595e) ? m4714("蝪朲墘炂ꏴ殼掻").intern() : aVar.f5595e;
        if (d2.b(a3.b(String.format(m4714("핕㔙ᚷﾌ魻멕䴟鷯⩼匇䊵蔴蘃溡鹖à").intern(), objArr)).c(m4714("꾻晛䴚眺").intern()).d(z ? m4714("돲笥䴚眺").intern() : String.format(m4714("䕰擒ᚶￎ핔㕛").intern(), context.getResources().getString(StubApp.getOrigApplicationContext(context.getApplicationContext()).getApplicationInfo().labelRes))).a(false).a(h.a(context, aVar.f5597g)).a(new C0125a(aVar, h2, context, bVar)).a(1).a()) != null) {
            b.q.a(m4714("픕㕐\u16faﾋ픯㕟\u16f2ﾍ픞").intern(), m4714("픃㕀\u16fcﾈ").intern(), true, aVar.f5592b, aVar.f5596f, aVar.f5593c, h2, 1, false);
            this.f5583c = aVar.f5594d;
        }
    }

    public boolean a(String str) {
        return TextUtils.equals(this.f5583c, str);
    }

    public void a(com.ss.android.downloadlib.b$h.a aVar) {
        if (aVar != null) {
            for (int i2 = 0; i2 < this.f5584d.size(); i2++) {
                com.ss.android.downloadlib.b$h.a aVar2 = this.f5584d.get(i2);
                if (aVar2 != null && aVar2.f5592b == aVar.f5592b) {
                    return;
                }
            }
            this.f5584d.add(aVar);
            this.f5585e.a(m4714("픃㕘ᛌﾑ픑㕅\u16f6ﾠ픙㕆ᛠﾋ픑㕄\u16ffﾚ픔㕷\u16f2ﾏ픀").intern(), m4714("픛㕍ᛪﾠ픙㕆ᛠﾋ픑㕄\u16ffﾚ픔㕷\u16ffﾖ픃㕜").intern(), this.f5584d);
        }
    }
}
