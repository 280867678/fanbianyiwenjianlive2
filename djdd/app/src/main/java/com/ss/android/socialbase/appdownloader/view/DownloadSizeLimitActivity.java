package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.format.Formatter;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.appdownloader.k;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import com.stub.StubApp;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes.dex */
public class DownloadSizeLimitActivity extends Activity implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private d.k f5827a;

    /* renamed from: b  reason: collision with root package name */
    private Queue<Intent> f5828b = new LinkedList();

    /* renamed from: c  reason: collision with root package name */
    private Intent f5829c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5830d;

    /* renamed from: e  reason: collision with root package name */
    private int f5831e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnCancelListener {
        a() {
        }

        /* renamed from: ًًًٌَََُُُِِّْْٕٜٖٟٜٖٖٝٛٗٗٗٙٙٙٗٚٗٙٛٔٝٞٙٙ  reason: not valid java name and contains not printable characters */
        private static int m4962(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-494120552);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍٍَََُُِِِّّْْٕٟٕٟٕٗٓٞٔ٘ٚٗٔٙ٘ٓٔٚٛٛ  reason: not valid java name and contains not printable characters */
        private static String m4963(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46389));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37539));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40679));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            DownloadSizeLimitActivity.this.finish();
        }
    }

    private void a() {
        if (this.f5827a == null) {
            if (this.f5828b.isEmpty()) {
                finish();
                return;
            }
            this.f5829c = this.f5828b.poll();
            c g2 = f.a(StubApp.getOrigApplicationContext(getApplicationContext())).g(this.f5829c.getIntExtra(m4960("\ue43f感憫ﾍ\ue43b愸憼ﾓ\ue433愄憴ﾠ\ue43e愈憨ﾑ\ue436愈憾ﾛ\ue405愎憻ﾌ").intern(), 0));
            if (g2 == null) {
                b();
                return;
            }
            this.f5831e = g2.q0();
            this.f5830d = g2.H0();
            String formatFileSize = Formatter.formatFileSize(this, g2.s());
            String intern = m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憽ﾊ\ue42e愓憰ﾑ\ue405愖憪ﾚ\ue42f愂憀ﾙ\ue435愕憀ﾈ\ue433愁憶").intern();
            String string = getString(k.b(this, intern));
            d.f a2 = d.m().a();
            if (a2 != null) {
                d.l a3 = a2.a(this);
                if (a3 == null) {
                    a3 = new com.ss.android.socialbase.appdownloader.e.a(this);
                }
                if (a3 != null) {
                    if (this.f5830d) {
                        int b2 = k.b(this, m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憨ﾖ\ue43c愎憀ﾍ\ue43f愖憪ﾖ\ue428愂憻ﾠ\ue42e愎憫ﾓ\ue43f").intern());
                        int b3 = k.b(this, m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憨ﾖ\ue43c愎憀ﾍ\ue43f愖憪ﾖ\ue428愂憻ﾠ\ue438愈憻ﾆ").intern());
                        a3.a(b2).a(getString(b3, new Object[]{formatFileSize, string})).b(k.b(this, intern), this).a(k.b(this, m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憽ﾊ\ue42e愓憰ﾑ\ue405愄憾ﾑ\ue439愂憳ﾠ\ue43e愈憨ﾑ\ue436愈憾ﾛ").intern()), this);
                    } else {
                        int b4 = k.b(this, m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憨ﾖ\ue43c愎憀ﾍ\ue43f愄憰ﾒ\ue437愂憱ﾛ\ue43f愃憀ﾋ\ue433愓憳ﾚ").intern());
                        int b5 = k.b(this, m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憨ﾖ\ue43c愎憀ﾍ\ue43f愄憰ﾒ\ue437愂憱ﾛ\ue43f愃憀ﾝ\ue435愃憦").intern());
                        a3.a(b4).a(getString(b5, new Object[]{formatFileSize, string})).b(k.b(this, m4960("\ue43b愗憯ﾛ\ue435愐憱ﾓ\ue435愆憻ﾚ\ue428愸憽ﾊ\ue42e愓憰ﾑ\ue405愔憫ﾞ\ue428愓憀ﾑ\ue435愐").intern()), this).a(k.b(this, intern), this);
                    }
                    this.f5827a = a3.a(new a()).a();
                }
            }
        }
    }

    private void b() {
        this.f5827a = null;
        this.f5830d = false;
        this.f5831e = 0;
        a();
    }

    /* renamed from: ًًٌٍٍٍََُِِِّّّْْْْٜٕٖٜٕٟٜٜٟٜٔٔٛٛٞٚٔ٘ٚٓٝ  reason: not valid java name and contains not printable characters */
    private static String m4960(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58458));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24935));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25055));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًَُُِِّْْْْْٟٜٜٟٖٖٟٖٜٕٖٝٙٝٝٛٛٙٛٔٞٙٓٗٞٞٝ  reason: not valid java name and contains not printable characters */
    private static int m4961(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1094231720);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i2) {
        if (!this.f5830d || i2 != -2) {
            if (!this.f5830d && i2 == -1) {
                f.a(StubApp.getOrigApplicationContext(getApplicationContext())).j(this.f5831e);
            }
        } else if (this.f5831e != 0) {
            f.a(StubApp.getOrigApplicationContext(getApplicationContext())).i(this.f5831e);
        }
        b();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Intent intent = getIntent();
        if (intent != null) {
            this.f5828b.add(intent);
            setIntent(null);
            a();
        }
        d.k kVar = this.f5827a;
        if (kVar != null && !kVar.b()) {
            this.f5827a.a();
        }
    }
}
