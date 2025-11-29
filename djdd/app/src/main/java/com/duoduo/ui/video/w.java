package com.duoduo.ui.video;

import a.b.a.h0;
import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.PowerManager;
import android.support.v4.app.Fragment;
import android.support.v4.app.s;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.util.o0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.f;
import com.duoduo.util.w0.k;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.f.y;
import fr.castorflex.android.verticalviewpager.VerticalViewPager;
import i.b.a.j;
import i.b.a.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoHomeFragment.java */
/* loaded from: classes.dex */
public class w extends d.e.d.h1.c {
    public static String TAG = "VideoHomeFragmentAd";
    private int B0;
    private View C0;
    private VerticalViewPager D0;
    private e E0;
    private boolean F0;
    int G0;
    boolean H0;
    private Video I0;
    private JSONObject v0;
    private PowerManager.WakeLock w0;
    private String x0;
    private int z0;
    private List<Video> y0 = new ArrayList();
    private int A0 = 1;

    /* compiled from: VideoHomeFragment.java */
    /* loaded from: classes.dex */
    class a implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        int f4371a;

        a() {
        }

        /* renamed from: ٌٍٍَََََُِِِِِّّّْٕٟٟٖٕٖٖٜٜٟٖٖ٘ٞٔٓٙٞٝٚٙٝ  reason: not valid java name and contains not printable characters */
        private static String m3503(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7516));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65243));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11262));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍَُُِِْْْٜٟٟٟٟٟٜٕٟٖٔٗٙٝٝ٘ٔٓٚٞٚٔٔٙٗٚٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3504(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 607437492;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void onPageScrollStateChanged(int i2) {
            if (i2 == 0 && w.this.E0.getCount() - this.f4371a <= 5 && !w.this.F0) {
                w.this.B0();
            }
        }

        public void onPageScrolled(int i2, float f2, int i3) {
        }

        public void onPageSelected(int i2) {
            this.f4371a = i2;
            d.e.b.a.PlayingVideoPosition = i2;
            w wVar = w.this;
            wVar.I0 = wVar.E0.b().get(i2);
            String str = w.TAG;
            com.duoduo.util.v0.a.b(str, m3503("ᴳﺵ\u2baeﾞᴻﺾ\u2badﾚᴰﺾ\u2b9dﾋᴹﺿ\u2baeﾐᴯﺲ\u2b8aﾖᴳﺵ\u2bc3").intern() + i2);
            w wVar2 = w.this;
            if (wVar2.H0 && i2 >= (wVar2.G0 + d.e.b.g.a.L().Z) - 1) {
                w.this.H0 = false;
            }
            if (d.e.b.g.a.L().t()) {
                w wVar3 = w.this;
                if (i2 >= wVar3.G0 && !wVar3.H0) {
                    wVar3.H0 = true;
                    d.e.b.g.a.L().d((Activity) w.this.b());
                    com.duoduo.util.v0.a.b(w.TAG, m3503("ᴳﺵ\u2baeﾞᴻﺾ\u2badﾚᴰﺾ\u2b9dﾋᴹﺿ").intern());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoHomeFragment.java */
    /* loaded from: classes.dex */
    public class b implements d.a<JSONObject> {
        b() {
        }

        /* renamed from: ًًٍٍَََُُِِّّْْْْْٜٜٖٟٕٟٟٖٚٞٓٛٝٚٓٔ٘ٗٓٝٛٓ  reason: not valid java name and contains not printable characters */
        private static String m3505(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42876));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45336));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6333));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍَََُّْْٜٕٕٜٜٝٓٝٓٓٙٚٝ٘ٛٛٗٔٔ٘ٓٗٞ٘ٗٙ٘ٙٞ  reason: not valid java name and contains not printable characters */
        private static int m3506(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 544630219;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(JSONObject jSONObject) {
            w.this.v0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoHomeFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.c<JSONObject> {
        c() {
        }

        /* renamed from: ًًًًٌٌٌٌََُُُُُِِّْْْْْٕٕٕٖٔٙٝٙٚٞٙٚٓٗٝٛٝ  reason: not valid java name and contains not printable characters */
        private static String m3507(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50952));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58202));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64747));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍٍَََُِِِْٖٜٜٟٖٟٖٓٚٔٓ٘ٔ٘٘ٗ٘ٔٓٙٗٚٔٝٙٝٚٙ  reason: not valid java name and contains not printable characters */
        private static int m3508(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 544745419;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(JSONObject jSONObject) {
            int i2;
            w.e(w.this);
            try {
                i2 = jSONObject.getInt(m3507("읚\ue33fﲟﾼ읧\ue33eﲎ").intern());
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || w.this.v0 == null) {
                w.this.a(jSONObject);
                return;
            }
            w wVar = w.this;
            wVar.a(wVar.v0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoHomeFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.b {
        d() {
        }

        /* renamed from: ًٌَُُُْْْٖٟٖٜٖٖٕٖٗٔٔ٘ٝٙٛٓٛٞ٘ٝٓٙٗٙٙٔٛٗ٘٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m3509(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23508));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30246));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31554));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍَُّّْْٟٖٖٖٖٕٜٕٜٜٕٖٜٛ٘ٛ٘ٚٝٞٝٚٚٗٗٗ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m3510(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 489839674;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            w.this.F0 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.x0 = g2.getString(m3502("䑯篒ऌﾒ䑚篒ऀ").intern());
            this.z0 = g2.getInt(m3502("䑹篁ऄﾚ䑇篕ऎ").intern());
            this.A0 = this.z0;
            this.d0 = (q) g2.getSerializable(m3502("䑻篅ऒﾊ䑬篓ग").intern());
            Video video = (Video) g2.getParcelable(m3502("䑺篔ंﾍ䑽篶ऊﾛ䑬篏").intern());
            ArrayList parcelableArrayList = g2.getParcelableArrayList(m3502("䑭篁गﾞ").intern());
            for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                if (((Video) parcelableArrayList.get(i2)).w != 2) {
                    this.y0.add(parcelableArrayList.get(i2));
                }
            }
            this.B0 = this.y0.indexOf(video);
            int i3 = this.B0;
            d.e.b.a.PlayingVideoPosition = i3;
            if (i3 == 0) {
                this.H0 = true;
                d.e.b.g.a.L().d((Activity) b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        this.F0 = true;
        f z0 = z0();
        if (z0 != null) {
            k.c().a(z0, new b(), new c(), new d());
        }
    }

    static /* synthetic */ int e(w wVar) {
        int i2 = wVar.A0;
        wVar.A0 = i2 + 1;
        return i2;
    }

    private f z0() {
        q qVar = this.d0;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.MusicLib) {
            return d.e.b.c.j(qVar.f3681e, this.A0);
        }
        if (cVar == q.c.Recommend) {
            return d.e.b.c.g(qVar, this.A0);
        }
        if (cVar == q.c.DownloadMV) {
        }
        return null;
    }

    /* renamed from: ًًًٌٍٍُّّّّّْْٖٕٟٜٟٕٜٔ٘ٛٙٝٗٓ٘ٝٞٗٓٙٗٛٚٗٔٗ  reason: not valid java name and contains not printable characters */
    private static int m3501(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1304113156;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍَُُِِّّْْٜٕٕٜٖٟٟٟٙٞٝٚٛٔٗٗٔٓٔٙٞٛٚٓٚٔٞ  reason: not valid java name and contains not printable characters */
    private static String m3502(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17417));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31648));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2403));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void c0() {
        w.super.c0();
        i.b.a.c.e().g(this);
    }

    public void e0() {
        w.super.e0();
        PowerManager.WakeLock wakeLock = this.w0;
        if (wakeLock != null) {
            wakeLock.release();
        }
        AudioManager audioManager = (AudioManager) i().getSystemService(m3502("䑨篕इﾖ䑦").intern());
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
        o0.b(m3502("䑟築इﾚ䑦篨ऌﾒ䑬篦ऑﾞ䑮篍आﾑ䑽").intern());
    }

    public void f0() {
        w.super.f0();
        PowerManager powerManager = (PowerManager) i().getSystemService(m3502("䑹篏औﾚ䑻").intern());
        if (powerManager != null) {
            this.w0 = powerManager.newWakeLock(26, w.class.getSimpleName());
            this.w0.setReferenceCounted(false);
            this.w0.acquire();
        }
        AudioManager audioManager = (AudioManager) i().getSystemService(m3502("䑨篕इﾖ䑦").intern());
        if (audioManager != null) {
            audioManager.requestAudioFocus(null, 3, 1);
        }
        o0.c(m3502("䑟築इﾚ䑦篨ऌﾒ䑬篦ऑﾞ䑮篍आﾑ䑽").intern());
    }

    public void h0() {
        w.super.h0();
        if (this.A0 > this.z0) {
            List<Video> b2 = this.E0.b();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < b2.size(); i2++) {
                Video video = b2.get(i2);
                if (video.w != 2) {
                    arrayList.add(video);
                }
            }
            i.b.a.c.e().c(new y(this.A0, this.x0, this.I0, arrayList));
            return;
        }
        i.b.a.c.e().c(new y(this.x0, this.I0, null));
    }

    @j(threadMode = o.MAIN)
    public void onEventFeedAdLoaded(d.e.b.f.a aVar) {
        if (aVar.f7815a == 2) {
            this.E0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoHomeFragment.java */
    /* loaded from: classes.dex */
    public class e extends s {

        /* renamed from: h  reason: collision with root package name */
        List<Video> f4376h = new ArrayList();

        public e(android.support.v4.app.o oVar) {
            super(oVar);
        }

        /* renamed from: ًًٍََُُِِِّّّّْْٜٟٟٖٖٕٕٚ٘ٝٙ٘ٛٔٗ٘ٓٓٔٔٓٚٗٗ  reason: not valid java name and contains not printable characters */
        private static int m3511(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-152042713);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌَََُُِِِّّّّْٖٖٕٕٕٟٟٗٞٝٝٚٔٙٝٙٞٝٓٛٞٞٛ  reason: not valid java name and contains not printable characters */
        private static String m3512(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8195));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50977));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41776));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public Fragment a(int i2) {
            if (this.f4376h.get(i2).w != 2) {
                return h.a(i2, this.f4376h.get(i2), w.this.x0);
            }
            d.e.b.a.CurShowFeedAD = (TTDrawFeedAd) this.f4376h.get(i2).x;
            return s.g(i2);
        }

        public List<Video> b() {
            return this.f4376h;
        }

        public int getCount() {
            return this.f4376h.size();
        }

        public void a(List<Video> list) {
            this.f4376h.addAll(list);
            notifyDataSetChanged();
        }

        public void a() {
            if (d.e.b.g.a.L().B1 && d.e.b.g.a.L().t()) {
                w.this.a(this.f4376h);
                notifyDataSetChanged();
            }
        }
    }

    public static w a(ArrayList<Video> arrayList, Video video, q qVar, int i2, String str) {
        w wVar = new w();
        Bundle bundle = new Bundle();
        bundle.putString(m3502("䑯篒ऌﾒ䑚篒ऀ").intern(), str);
        bundle.putInt(m3502("䑹篁ऄﾚ䑇篕ऎ").intern(), i2);
        bundle.putParcelable(m3502("䑺篔ंﾍ䑽篶ऊﾛ䑬篏").intern(), video);
        bundle.putParcelableArrayList(m3502("䑭篁गﾞ").intern(), arrayList);
        bundle.putSerializable(m3502("䑻篅ऒﾊ䑬篓ग").intern(), qVar);
        wVar.m(bundle);
        return wVar;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        i.b.a.c.e().e(this);
        this.C0 = layoutInflater.inflate(m3501(2064122968), viewGroup, false);
        this.D0 = (VerticalViewPager) this.C0.findViewById(R.id.yViewPager_homeFra);
        this.D0.setOnPageChangeListener(new a());
        return this.C0;
    }

    public void a(View view, @h0 Bundle bundle) {
        w.super.a(view, bundle);
        A0();
        this.E0 = new e(h());
        this.D0.setAdapter(this.E0);
        this.E0.a(this.y0);
        this.D0.setCurrentItem(this.B0);
        this.D0.setOffscreenPageLimit(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        e eVar;
        List<Video> b2 = Video.b(jSONObject);
        if (!(b2 == null || (eVar = this.E0) == null)) {
            eVar.a(b2);
        }
        this.F0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Video> list) {
        if (list == null || list.size() <= 0) {
            this.H0 = false;
            return;
        }
        int i2 = (this.B0 + d.e.b.g.a.L().Z) - 1;
        int size = list.size();
        if (i2 >= size) {
            this.H0 = false;
            return;
        }
        int i3 = 0;
        for (int i4 = i2; i4 < size; i4++) {
            if (i4 == i2 || (i4 - i2) % (d.e.b.g.a.L().Z - 1) == 0) {
                int i5 = i4 + i3;
                if (i5 >= list.size()) {
                    break;
                }
                Video video = list.get(i5);
                if (video == null) {
                    continue;
                } else if (video.w != 2) {
                    Video video2 = new Video();
                    video2.w = 2;
                    TTDrawFeedAd b2 = d.e.b.g.a.L().b((Activity) b());
                    if (b2 == null) {
                        break;
                    }
                    video2.x = b2;
                    list.add(i5, video2);
                    i3++;
                    this.G0 = i5;
                } else {
                    i3++;
                }
            }
        }
        this.H0 = false;
    }
}
