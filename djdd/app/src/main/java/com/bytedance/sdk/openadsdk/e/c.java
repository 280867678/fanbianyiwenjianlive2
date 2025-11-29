package com.bytedance.sdk.openadsdk.e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.ref.WeakReference;

/* compiled from: VolumeChangeObserver.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private b f3034a;

    /* renamed from: b  reason: collision with root package name */
    private a f3035b;

    /* renamed from: c  reason: collision with root package name */
    private Context f3036c;

    /* renamed from: d  reason: collision with root package name */
    private AudioManager f3037d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3038e = false;

    /* compiled from: VolumeChangeObserver.java */
    /* loaded from: classes.dex */
    private static class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<c> f3039a;

        public a(c cVar) {
            this.f3039a = new WeakReference<>(cVar);
        }

        /* renamed from: َََُُُُُِْْٖٕٜٖٕٖٜٟٗٓٚٞٔٝٓٛ٘٘ٓٛٝ٘ٙ٘ٚٙٚٔٗ  reason: not valid java name and contains not printable characters */
        private static String m2047(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38714));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56095));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6178));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٍََََُُِِِّٜٕٕٟٜٕٟٖٖٖٞٚٓٚٗٚٞٔٙٙٙٛ  reason: not valid java name and contains not printable characters */
        private static int m2048(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1529085652);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            b d2;
            int c2;
            String intern = m2047("靬\udb70ᡎﾊ靗\udb7aᡡﾗ靛\udb71ᡅﾚ靵\udb7dᡑﾚ靈\udb69ᡇﾍ").intern();
            try {
                if (m2047("靛\udb71ᡆﾍ靕\udb76ᡆ\uffd1靗\udb7aᡆﾖ靛\udb31ᡴﾰ靶\udb4aᡯﾺ靥\udb5cᡪﾾ靴\udb58ᡧﾻ靥\udb5eᡡﾫ靳\udb50ᡬ").intern().equals(intent.getAction()) && intent.getIntExtra(m2047("靛\udb71ᡆﾍ靕\udb76ᡆ\uffd1靗\udb7aᡆﾖ靛\udb31ᡧﾧ靮\udb4dᡣﾠ靬\udb50ᡮﾪ靷\udb5a\u187dﾬ靮\udb4dᡧﾾ靷\udb40ᡶﾦ靪\udb5a").intern(), -1) == 3) {
                    s.b(intern, m2047("춨鑌近渰\uf203裇蠸\uffd1霔\udb31᠌\uffd1霔\udb31").intern());
                    c cVar = this.f3039a.get();
                    if (cVar != null && (d2 = cVar.d()) != null && (c2 = cVar.c()) >= 0) {
                        d2.c(c2);
                    }
                }
            } catch (Throwable th) {
                s.a(intern, m2047("靕\udb71ᡴﾐ靖\udb6aᡏﾚ靹\udb77ᡃﾑ靝\udb7aᡆﾺ靈\udb6dᡍﾍ需\udb3f").intern(), th);
            }
        }
    }

    public c(Context context) {
        this.f3036c = context;
        this.f3037d = (AudioManager) StubApp.getOrigApplicationContext(context.getApplicationContext()).getSystemService(m2045("졢ឰ㻕ﾖ졬").intern());
    }

    /* renamed from: ًٌٌٌٌٍٍََُُُْْْٕٖٟٜٖٔٙ٘ٚٛٔٛ٘ٛٚٗ٘ٛٗٙٚٝٔٓٙ  reason: not valid java name and contains not printable characters */
    private static String m2045(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51203));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6085));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16049));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌََُُُِِِّّْْٟٜٕٟٖٜٖٟٛ٘ٞٚٔٛٗٛٛٙٗٝٙٞ  reason: not valid java name and contains not printable characters */
    private static int m2046(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-376792561);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(b bVar) {
        this.f3034a = bVar;
    }

    public void b() {
        if (this.f3038e) {
            try {
                this.f3036c.unregisterReceiver(this.f3035b);
                this.f3034a = null;
                this.f3038e = false;
            } catch (Throwable th) {
                s.a(m2045("졕ឪ㻝ﾊ졮ហ㻲ﾗ졢ឫ㻖ﾚ졌ឧ㻂ﾚ족ឳ㻔ﾍ").intern(), m2045("졶ឫ㻃ﾚ졤ឬ㻂ﾋ졦ិ㻣ﾚ졠ហ㻘ﾉ졦ិ㻴ﾍ족ឪ㻃ￅ젣").intern(), th);
            }
        }
    }

    public int c() {
        try {
            if (this.f3037d != null) {
                return this.f3037d.getStreamVolume(3);
            }
            return -1;
        } catch (Throwable th) {
            s.a(m2045("졕ឪ㻝ﾊ졮ហ㻲ﾗ졢ឫ㻖ﾚ졌ឧ㻂ﾚ족ឳ㻔ﾍ").intern(), m2045("졤ហ㻅ﾼ졶ិ㻃ﾚ졭ឱ㻼ﾊ조ឬ㻒ﾩ졬ឩ㻄ﾒ졦ក㻃ﾍ졬ិ㺋\uffdf").intern(), th);
            return -1;
        }
    }

    public b d() {
        return this.f3034a;
    }

    public void a() {
        try {
            this.f3035b = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(m2045("졢ឫ㻕ﾍ졬ឬ㻕\uffd1졮ហ㻕ﾖ졢\u17eb㻧ﾰ졏ថ㻼ﾺ졜ឆ㻹ﾾ졍គ㻴ﾻ졜ង㻲ﾫ졊ដ㻿").intern());
            this.f3036c.registerReceiver(this.f3035b, intentFilter);
            this.f3038e = true;
        } catch (Throwable th) {
            s.a(m2045("졕ឪ㻝ﾊ졮ហ㻲ﾗ졢ឫ㻖ﾚ졌ឧ㻂ﾚ족ឳ㻔ﾍ").intern(), m2045("족ហ㻖ﾖ조ឱ㻔ﾍ졑ហ㻒ﾚ졪ឳ㻔ﾍ졆ិ㻃ﾐ족\u17ff㺑").intern(), th);
        }
    }
}
