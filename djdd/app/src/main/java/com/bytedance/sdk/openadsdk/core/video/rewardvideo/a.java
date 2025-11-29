package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.b;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.h;
import com.bytedance.sdk.openadsdk.core.video.renderview.b;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: BaseVideoController.java */
/* loaded from: classes.dex */
public abstract class a implements c, d, ai.a {
    private WeakReference<e> C;
    private int D;
    private long K;
    private int M;

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<Context> f2550a;

    /* renamed from: b  reason: collision with root package name */
    public final k f2551b;

    /* renamed from: c  reason: collision with root package name */
    public long f2552c;

    /* renamed from: h  reason: collision with root package name */
    public long f2557h;

    /* renamed from: i  reason: collision with root package name */
    private h f2558i;

    /* renamed from: j  reason: collision with root package name */
    private final ViewGroup f2559j;
    private com.bytedance.sdk.openadsdk.core.video.b.d n;
    private c.a o;
    private ArrayList<Runnable> r;
    private boolean s;
    private final boolean t;

    /* renamed from: k  reason: collision with root package name */
    private final ai f2560k = new ai(this);
    private long l = 0;
    private long m = 0;
    private long p = 0;
    private long q = 0;
    private boolean u = false;
    private boolean v = false;
    private boolean w = true;
    private boolean x = false;
    private long y = 0;
    private boolean z = false;
    private boolean A = false;
    private boolean B = false;

    /* renamed from: d  reason: collision with root package name */
    protected Map<String, Object> f2553d = null;

    /* renamed from: e  reason: collision with root package name */
    protected long f2554e = 0;

    /* renamed from: f  reason: collision with root package name */
    protected long f2555f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f2556g = false;
    private boolean E = false;
    private boolean F = true;
    private final Runnable G = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.a.2
        /* renamed from: ًًًٌٍٍَُِِّّْْْْْْٕٕٜٜٜٕٜٜٙٙٙٚ٘ٞٔٝٗٓٝٚٛٗ  reason: not valid java name and contains not printable characters */
        private static int m1695(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-750008950);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍََُِِّّْْْٕٕٜٜٕٟٗٚٞٞٚٝٞٙٓٔٛ٘ٝٝٛٛٝٙٔ  reason: not valid java name and contains not printable characters */
        private static String m1696(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57833));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27998));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43064));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.n != null) {
                a.this.n.e();
            }
        }
    };
    private final Runnable H = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.a.3
        /* renamed from: ٌٌٍٍَُُُِّّْٜٕٖٕٟٖٟٝٛٗٔٙٗٞٔٗٚٛٙٛٔٓٓٝٛٞٛٚ  reason: not valid java name and contains not printable characters */
        private static int m1697(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1797809378;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٌٌٍُِِِّْْْْٟٟٟٕٟٚٙٙٚٛٚٔٗ٘ٚٛٙ٘ٝٚٗ  reason: not valid java name and contains not printable characters */
        private static String m1698(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62611));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14146));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29832));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.o != null) {
                a.this.o.a();
            }
        }
    };
    private final Runnable I = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.a.4
        /* renamed from: ًٌٌٍٍٍٍُِِّّْْْٖٖٖٟٜٜٜٖٖ٘ٗٚٓ٘ٛٓٔٔٝٗٛ٘ٞٓٙ  reason: not valid java name and contains not printable characters */
        private static int m1699(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-85593969);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَُِِِِّٟٕٟٜٟٟٟٟٕٖٜٝٓٝٞٙٙٞٔٛٝٙٗٓٛ٘٘  reason: not valid java name and contains not printable characters */
        private static String m1700(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9088));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25605));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62532));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.n != null) {
                a aVar = a.this;
                if (aVar.f2552c <= 0) {
                    aVar.n.e();
                }
                a.this.n.f();
            }
            a.this.f2560k.postDelayed(this, 200L);
        }
    };
    private boolean J = false;
    private final BroadcastReceiver L = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.a.5
        /* renamed from: ًًٌٌٍٍٍََِّّْْْٖٕٜٖٖٖٜٕٟ٘ٗٗٔٗٛٞٙٛٞٝٛٛٚٚٝ  reason: not valid java name and contains not printable characters */
        private static int m1701(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 878940705;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍَُُُُِِِّْْْٖٟٕٖٟٕٜٖٔٛٔ٘ٓٚٞٛٚٝٗٓ٘ٝٝ  reason: not valid java name and contains not printable characters */
        private static String m1702(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13006));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46712));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32511));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (m1702("㊯똖纛ﾍ㊡똑纛\uffd1㊧똖纋ﾚ㊠똌绑ﾞ㊭똌纖ﾐ㊠뙖纬ﾼ㊜똽纺ﾱ㊑똷纹ﾹ").intern().equals(action)) {
                a.this.h();
            } else if (m1702("㊯똖纛ﾍ㊡똑纛\uffd1㊠똝纋\uffd1㊭똗纑ﾑ㋠똻纰ﾱ㊀똽纼ﾫ㊇똮纶ﾫ㊗똧纼ﾷ㊏똶纸ﾺ").intern().equals(action)) {
                a.this.b(context);
            }
        }
    };
    private boolean N = false;

    /* compiled from: BaseVideoController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.rewardvideo.a$6  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2566a = new int[e.a.values().length];

        static {
            try {
                f2566a[e.a.f2817a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2566a[e.a.f2818b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2566a[e.a.f2819c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }

        /* renamed from: ًٌٌٌٌٍٍََُُُّّّْْٜٕٜٜٜٜٜٖٔٗٝ٘٘ٓٗٞٛٓٝٛ٘ٞ٘  reason: not valid java name and contains not printable characters */
        private static String m1703(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31020));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20129));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 796));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍَُُِِِِّْْْْٜٜٜٜٟٕٕٟٜٟٝٗٙٗٔ٘ٔٔٛٙٔٙٛ  reason: not valid java name and contains not printable characters */
        private static int m1704(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 698822775;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Context context, ViewGroup viewGroup, k kVar) {
        boolean z = false;
        this.M = 1;
        this.M = u.c(context);
        this.f2559j = viewGroup;
        this.f2550a = new WeakReference<>(context);
        this.f2551b = kVar;
        a(context);
        this.D = af.d(this.f2551b.J());
        this.t = Build.VERSION.SDK_INT >= 17 ? true : z;
    }

    private void C() {
        int i2;
        int a2 = a();
        if (a2 == 2 || a2 == 1) {
            i2 = n.h().I() * 1000;
        } else {
            i2 = a2 == 3 ? n.h().f(String.valueOf(this.D)) : 5;
        }
        this.f2560k.removeCallbacks(this.H);
        this.f2560k.postDelayed(this.H, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        E();
        this.f2560k.postDelayed(this.I, 800L);
    }

    private void E() {
        this.f2560k.removeCallbacks(this.I);
    }

    private boolean F() {
        WeakReference<Context> weakReference = this.f2550a;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void G() {
        ArrayList<Runnable> arrayList = this.r;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = new ArrayList(this.r).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.r.clear();
        }
    }

    private void H() {
        String intern = m1691("頉鐺蕍ﾚ頝鐲蕚ﾚ頤鐘蕑ﾑ頿鐩蕑ﾓ頧鐾蕌").intern();
        try {
            if (!(this.f2550a == null || this.f2550a.get() == null || I() == null || this.n == null || this.n.a() == null)) {
                boolean z = true;
                if (this.f2550a.get().getResources().getConfiguration().orientation != 1) {
                    z = false;
                }
                float b2 = ag.b(this.f2550a.get());
                MediaPlayer a2 = this.n.a();
                float videoWidth = a2.getVideoWidth();
                float videoHeight = a2.getVideoHeight();
                StringBuilder sb = new StringBuilder();
                sb.append(m1691("頸鐸蕌ﾚ頮鐵蕩ﾖ頯鐯蕖ￂ").intern());
                sb.append(b2);
                sb.append(m1691("顧鐨蕝ﾍ頮鐾蕐ﾷ頮鐲蕙ﾗ頿鑦").intern());
                sb.append(ag.c(this.f2550a.get()));
                s.b(intern, sb.toString());
                float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (videoWidth <= CropImageView.DEFAULT_ASPECT_RATIO || videoHeight <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    videoWidth = this.f2551b.t().b();
                    videoHeight = this.f2551b.t().a();
                }
                s.b(intern, m1691("頽鐲蕚ﾚ頤鐓蕛ﾖ頬鐳蕊ￂ").intern() + videoHeight + m1691("顧鐭蕗ﾛ頮鐴蕩ﾖ頯鐯蕖ￂ").intern() + videoWidth);
                if (videoWidth >= videoHeight && videoHeight > CropImageView.DEFAULT_ASPECT_RATIO && videoWidth > CropImageView.DEFAULT_ASPECT_RATIO) {
                    RelativeLayout.LayoutParams layoutParams = null;
                    if (z) {
                        f2 = (videoHeight * b2) / videoWidth;
                    }
                    if (!Float.valueOf(f2).isNaN()) {
                        if (z) {
                            layoutParams = new RelativeLayout.LayoutParams((int) b2, (int) f2);
                            layoutParams.addRule(13);
                        }
                        if (layoutParams != null) {
                            if (I() != null) {
                                if (I() instanceof TextureView) {
                                    ((TextureView) I()).setLayoutParams(layoutParams);
                                } else if (I() instanceof SurfaceView) {
                                    ((SurfaceView) I()).setLayoutParams(layoutParams);
                                }
                            }
                            s.b(intern, m1691("頨鐳蕟ﾑ頬鐾蕭ﾖ頱鐾蔃ﾚ頥鐿").intern());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            s.a(intern, m1691("頨鐳蕟ﾑ頬鐾蕭ﾖ頱鐾蔞ﾚ頹鐩蕑ﾍ").intern(), th);
        }
    }

    private b I() {
        h hVar;
        WeakReference<Context> weakReference = this.f2550a;
        if (weakReference == null || weakReference.get() == null || this.f2550a.get().getResources().getConfiguration().orientation != 1 || (hVar = this.f2558i) == null) {
            return null;
        }
        return hVar.o();
    }

    private void J() {
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.c(0);
            this.f2558i.a(false, false);
            this.f2558i.b(false);
            this.f2558i.b();
            this.f2558i.d();
        }
    }

    /* renamed from: ًًًًٍٍََِّّّْْْٟٟٕٜٜٖٜٛٝٓ٘٘ٚٙٝٛٔٞٓٚٙٓٓٔٔ  reason: not valid java name and contains not printable characters */
    private static String m1691(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38987));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37979));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34110));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍُِِِِّّْْٜٜٟٟٖٖٖٜٔٞٝٛٙٚٔٞٙٓٞٝٛٗٙٔٗ  reason: not valid java name and contains not printable characters */
    private static int m1692(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 159143407;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, Object> A() {
        HashMap hashMap = new HashMap();
        Map<String, Object> map = this.f2553d;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> a2 = af.a(this.f2555f, this.f2551b, t());
        if (a2 != null) {
            for (Map.Entry<String, Object> entry2 : a2.entrySet()) {
                hashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, Object> B() {
        HashMap hashMap = new HashMap();
        Map<String, Object> a2 = af.a(this.f2551b, n(), t());
        if (a2 != null) {
            for (Map.Entry<String, Object> entry : a2.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> map = this.f2553d;
        if (map != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                hashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        return hashMap;
    }

    protected abstract int a();

    protected abstract void a(int i2, int i3);

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.AbstractC0066c cVar) {
    }

    protected abstract void b();

    protected abstract void c();

    protected abstract void d();

    protected abstract void e();

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void e(boolean z) {
    }

    protected abstract void f();

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void f(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void i() {
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void j() {
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.e();
            this.f2558i.q();
            this.f2558i.u();
        }
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.a(false, this.p, !this.x);
            D();
        }
        if (!this.v && this.u) {
            d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void k() {
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.c();
            this.n = null;
        }
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.g();
        }
        ai aiVar = this.f2560k;
        if (aiVar != null) {
            aiVar.removeCallbacks(this.H);
            this.f2560k.removeCallbacks(this.G);
            this.f2560k.removeCallbacksAndMessages(null);
            E();
        }
        this.o = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void l() {
        k();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long m() {
        return this.p;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long n() {
        if (t() == null) {
            return 0L;
        }
        return t().n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long o() {
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar == null) {
            return 0L;
        }
        return dVar.o() + this.y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long p() {
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar == null) {
            return 0L;
        }
        return dVar.p() + this.y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public int q() {
        return com.bytedance.sdk.openadsdk.core.video.c.a.a(this.q, this.f2552c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long r() {
        return this.f2552c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean s() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public com.bytedance.sdk.openadsdk.core.video.b.d t() {
        return this.n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public h u() {
        return this.f2558i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean v() {
        return this.B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean w() {
        return this.E;
    }

    public void x() {
        if (!this.v && this.u) {
            d();
        }
    }

    public boolean y() {
        return this.n.l();
    }

    public boolean z() {
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        return dVar != null && dVar.g();
    }

    private void g(boolean z) {
        this.J = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(boolean z) {
        this.w = z;
        this.f2558i.c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(long j2) {
        this.f2552c = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void d(boolean z) {
        this.B = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void e(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        a(bVar, view, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void f(boolean z) {
        this.F = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void h() {
        this.f2557h = o();
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.b();
        }
        if (!this.v && this.u) {
            c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(boolean z) {
        this.x = z;
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    public void d(long j2) {
        this.p = j2;
        long j3 = this.q;
        long j4 = this.p;
        if (j3 <= j4) {
            j3 = j4;
        }
        this.q = j3;
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.e();
        }
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.a(true, this.p, !this.x);
            D();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void g() {
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.b();
            this.f2558i.e();
        }
        h hVar2 = this.f2558i;
        if (hVar2 != null) {
            hVar2.u();
        }
        d(-1L);
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.m();
        }
    }

    @SuppressLint({"InflateParams"})
    private void a(Context context) {
        EnumSet noneOf = EnumSet.noneOf(b.a.class);
        noneOf.add(b.a.f2493a);
        noneOf.add(b.a.f2497e);
        this.f2558i = new h(StubApp.getOrigApplicationContext(context.getApplicationContext()), LayoutInflater.from(StubApp.getOrigApplicationContext(context.getApplicationContext())).inflate(z.f(context, m1691("頿鐯蕡ﾉ頢鐿蕛ﾐ頔鐫蕒ﾞ頲鐄蕒ﾞ頲鐴蕋ﾋ頔鐽蕑ﾍ頔鐷蕗ﾉ頮").intern()), (ViewGroup) null, false), true, noneOf, this.f2551b, this);
        this.f2558i.a(this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(long j2) {
        this.y = j2;
    }

    private void b(int i2) {
        if (F() && this.f2558i != null) {
            this.f2560k.removeCallbacks(this.H);
            this.f2558i.w();
            this.m = System.currentTimeMillis() - this.l;
            c.a aVar = this.o;
            if (aVar != null) {
                aVar.a(this.m, com.bytedance.sdk.openadsdk.core.video.c.a.a(this.p, this.f2552c));
            }
            if (af.b(this.f2551b)) {
                this.f2558i.a(this.f2551b, this.f2550a, true);
            }
            if (!this.v) {
                b();
                this.v = true;
                long j2 = this.f2552c;
                a(j2, j2);
                long j3 = this.f2552c;
                this.p = j3;
                this.q = j3;
            }
            this.B = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void c(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.g();
        }
        a(true);
    }

    private boolean c(int i2) {
        return this.f2558i.b(i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void d(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        if (this.J) {
            g(false);
            h hVar = this.f2558i;
            if (hVar != null) {
                hVar.b(this.f2559j);
            }
            a(1);
            return;
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean a(String str, String str2, int i2, int i3, List<String> list, String str3, long j2, boolean z) {
        String intern = m1691("頉鐺蕍ﾚ頝鐲蕚ﾚ頤鐘蕑ﾑ頿鐩蕑ﾓ頧鐾蕌").intern();
        s.b(intern, m1691("頽鐲蕚ﾚ頤鑻蕒ﾐ頨鐺蕒\uffdf頾鐩蕒\uffdf").intern() + str);
        if (TextUtils.isEmpty(str)) {
            s.e(intern, m1691("項鐴蔞ﾉ頢鐿蕛ﾐ顫鐲蕐ﾙ頤").intern());
            return false;
        }
        this.f2556g = !str.startsWith(m1691("頣鐯蕊ﾏ").intern());
        this.x = z;
        if (j2 > 0) {
            this.p = j2;
            long j3 = this.q;
            long j4 = this.p;
            if (j3 <= j4) {
                j3 = j4;
            }
            this.q = j3;
        }
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.e();
            this.f2558i.d();
            this.f2558i.c(i2, i3);
            this.f2558i.c(this.f2559j);
        }
        if (this.n == null) {
            this.n = new com.bytedance.sdk.openadsdk.core.video.b.d(this.f2560k);
        }
        this.m = 0L;
        try {
            a(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean d(int i2) {
        k kVar;
        int c2 = u.c(n.a());
        if (c2 != 4 && c2 != 0) {
            h();
            this.z = true;
            this.A = false;
            h hVar = this.f2558i;
            if (!(hVar == null || (kVar = this.f2551b) == null)) {
                return hVar.a(i2, kVar.t());
            }
        } else if (c2 == 4) {
            this.z = false;
            h hVar2 = this.f2558i;
            if (hVar2 != null) {
                hVar2.q();
            }
        }
        return true;
    }

    private void b(Runnable runnable) {
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(runnable);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i2) {
        if (this.n != null) {
            E();
        }
        h hVar = this.f2558i;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        b(bVar, view, false, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(long j2) {
        this.p = j2;
        long j3 = this.q;
        long j4 = this.p;
        if (j3 <= j4) {
            j3 = j4;
        }
        this.q = j3;
    }

    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z, boolean z2) {
        if (F()) {
            g(!this.J);
            if (!(this.f2550a.get() instanceof Activity)) {
                s.b(m1691("頉鐺蕍ﾚ頝鐲蕚ﾚ頤鐘蕑ﾑ頿鐩蕑ﾓ頧鐾蕌").intern(), m1691("頨鐴蕐ﾋ頮鐣蕊\uffdf頢鐨蔞ﾑ頤鐯蔞ﾞ頨鐯蕗ﾉ頢鐯蕇ￓ顫鐵蕑ﾋ顫鐨蕋ﾏ頻鐴蕌ﾋ顫鐯蕖ﾖ頸鑻蕘ﾊ頥鐸蕊ﾖ頤鐵蔐").intern());
                return;
            }
            if (this.J) {
                a(z ? 8 : 0);
                h hVar = this.f2558i;
                if (hVar != null) {
                    hVar.a(this.f2559j);
                    this.f2558i.b(false);
                }
            } else {
                a(1);
                h hVar2 = this.f2558i;
                if (hVar2 != null) {
                    hVar2.b(this.f2559j);
                    this.f2558i.b(false);
                }
            }
            WeakReference<com.bytedance.sdk.openadsdk.core.video.nativevideo.e> weakReference = this.C;
            com.bytedance.sdk.openadsdk.core.video.nativevideo.e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.J);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(Map<String, Object> map) {
        this.f2553d = map;
    }

    private void a(String str) throws Exception {
        if (this.n != null) {
            com.bytedance.sdk.openadsdk.core.video.a.a aVar = new com.bytedance.sdk.openadsdk.core.video.a.a();
            aVar.f2436a = str;
            k kVar = this.f2551b;
            if (kVar != null) {
                if (kVar.t() != null) {
                    aVar.f2439d = this.f2551b.t().j();
                }
                aVar.f2437b = String.valueOf(af.d(this.f2551b.J()));
            }
            aVar.f2438c = 1;
            this.n.a(aVar);
        }
        this.l = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str)) {
            this.f2558i.d(8);
            this.f2558i.d(0);
            a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.a.1
                /* renamed from: ًًٌٌٍٍَََُُُِِّّّّْْٕٟٟٕٕٟٟٜٕٙٗٙٗٛٙٙٛٗٝٛ  reason: not valid java name and contains not printable characters */
                private static String m1693(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 43110));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 48006));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 27194));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٍَُِْْٟٜٟٟٜٕٟٕٛٝٚٓٓٙٗٗٞٚٚٓٞٝ٘ٓٛٔٓٚٔٚٛ  reason: not valid java name and contains not printable characters */
                private static int m1694(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1031830917;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.l = System.currentTimeMillis();
                    a.this.f2558i.c(0);
                    if (a.this.n != null && a.this.p == 0) {
                        a.this.n.a(true, 0L, !a.this.x);
                    } else if (a.this.n != null) {
                        a.this.n.a(true, a.this.p, !a.this.x);
                    }
                    if (a.this.f2560k != null) {
                        a.this.f2560k.postDelayed(a.this.G, 100L);
                    }
                    a.this.D();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder) {
        this.s = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceTexture surfaceTexture) {
        this.s = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        int c2;
        if (F() && this.M != (c2 = u.c(context))) {
            if (!this.A) {
                d(2);
            }
            this.M = c2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.e eVar) {
        this.C = new WeakReference<>(eVar);
    }

    private void a(Runnable runnable) {
        if (runnable != null) {
            if (!this.f2558i.k() || !this.s) {
                b(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.a aVar) {
        this.o = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(boolean z) {
        k();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        WeakReference<Context> weakReference;
        if (this.f2558i != null && message != null && (weakReference = this.f2550a) != null && weakReference.get() != null) {
            int i2 = message.what;
            if (i2 == 108) {
                Object obj = message.obj;
                if ((obj instanceof Long) && ((Long) obj).longValue() > 0) {
                    this.f2552c = ((Long) message.obj).longValue();
                }
            } else if (i2 == 109) {
                Object obj2 = message.obj;
                if (obj2 instanceof Long) {
                    this.p = ((Long) obj2).longValue();
                    long j2 = this.q;
                    long j3 = this.p;
                    if (j2 <= j3) {
                        j2 = j3;
                    }
                    this.q = j2;
                    a(this.p, this.f2552c);
                }
            } else if (i2 == 308) {
                a(g.k0.i.k.HTTP_PERM_REDIRECT, 0);
            } else if (i2 == 311) {
                H();
            } else if (i2 != 314) {
                switch (i2) {
                    case 302:
                        b(i2);
                        return;
                    case 303:
                        a(message.arg1, message.arg2);
                        this.f2560k.removeCallbacks(this.H);
                        h hVar = this.f2558i;
                        if (hVar != null) {
                            hVar.w();
                        }
                        c.a aVar = this.o;
                        if (aVar != null) {
                            aVar.b(this.m, com.bytedance.sdk.openadsdk.core.video.c.a.a(this.p, this.f2552c));
                            return;
                        }
                        return;
                    case 304:
                        int i3 = message.arg1;
                        h hVar2 = this.f2558i;
                        if (hVar2 != null) {
                            if (i3 == 3 || i3 == 702) {
                                this.f2558i.w();
                                this.f2560k.removeCallbacks(this.H);
                                this.E = false;
                            } else if (i3 == 701) {
                                hVar2.t();
                                C();
                                this.E = true;
                            }
                        }
                        if (this.t && i3 == 3 && !this.u) {
                            this.f2555f = SystemClock.elapsedRealtime() - this.f2554e;
                            e();
                            this.u = true;
                            return;
                        }
                        return;
                    case 305:
                        ai aiVar = this.f2560k;
                        if (aiVar != null) {
                            aiVar.removeCallbacks(this.H);
                        }
                        if (!this.t && !this.u) {
                            this.f2555f = SystemClock.elapsedRealtime() - this.f2554e;
                            f();
                            this.u = true;
                        }
                        h hVar3 = this.f2558i;
                        if (hVar3 != null) {
                            hVar3.w();
                            return;
                        }
                        return;
                    case 306:
                        this.f2560k.removeCallbacks(this.H);
                        h hVar4 = this.f2558i;
                        if (hVar4 != null) {
                            hVar4.w();
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } else {
                try {
                    ((Boolean) message.obj).booleanValue();
                } catch (Throwable unused) {
                }
                this.f2554e = SystemClock.elapsedRealtime();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        if (this.n != null && F()) {
            if (this.n.g()) {
                h();
                this.f2558i.b(true, false);
                this.f2558i.c();
            } else if (!this.n.i()) {
                h hVar = this.f2558i;
                if (hVar != null) {
                    hVar.c(this.f2559j);
                }
                d(this.p);
                h hVar2 = this.f2558i;
                if (hVar2 != null) {
                    hVar2.b(false, false);
                }
            } else {
                j();
                h hVar3 = this.f2558i;
                if (hVar3 != null) {
                    hVar3.b(false, false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i2) {
        if (this.n != null) {
            D();
            a(this.K, c(i2));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i2, boolean z) {
        if (F()) {
            long l = (((float) (i2 * this.f2552c)) * 1.0f) / z.l(this.f2550a.get(), m1691("頿鐯蕡ﾉ頢鐿蕛ﾐ頔鐫蕌ﾐ頬鐩蕛ﾌ頸鐄蕓ﾞ頳").intern());
            if (this.f2552c > 0) {
                this.K = (int) l;
            } else {
                this.K = 0L;
            }
            h hVar = this.f2558i;
            if (hVar != null) {
                hVar.a(this.K);
            }
        }
    }

    private void a(long j2, long j3) {
        this.p = j2;
        this.f2552c = j3;
        this.f2558i.a(j2, j3);
        this.f2558i.a(com.bytedance.sdk.openadsdk.core.video.c.a.a(j2, j3));
        try {
            if (this.o != null) {
                this.o.a(j2, j3);
            }
        } catch (Throwable th) {
            s.c(m1691("頉鐺蕍ﾚ頝鐲蕚ﾚ頤鐘蕑ﾑ頿鐩蕑ﾓ頧鐾蕌").intern(), m1691("頤鐵蕮ﾍ頤鐼蕌ﾚ頸鐨蕫ﾏ頯鐺蕊ﾚ顫鐾蕌ﾍ頤鐩蔄\uffdf").intern(), th);
        }
    }

    public void a(int i2) {
        if (F()) {
            boolean z = i2 == 0 || i2 == 8;
            Context context = this.f2550a.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i2);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z, boolean z2) {
        if (this.w) {
            h();
        }
        if (z && !this.w && !y()) {
            this.f2558i.b(!z(), false);
            this.f2558i.a(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar == null || !dVar.g()) {
            this.f2558i.c();
            return;
        }
        this.f2558i.c();
        this.f2558i.b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder) {
        this.s = true;
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.a(surfaceHolder);
            G();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceTexture surfaceTexture) {
        this.s = true;
        com.bytedance.sdk.openadsdk.core.video.b.d dVar = this.n;
        if (dVar != null) {
            dVar.a(surfaceTexture);
            G();
        }
    }

    private void a(long j2, boolean z) {
        if (this.n != null) {
            if (z) {
                J();
            }
            this.n.a(j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.d
    public void a(e.a aVar, String str) {
        int i2 = AnonymousClass6.f2566a[aVar.ordinal()];
        if (i2 == 1) {
            h();
        } else if (i2 == 2) {
            a(true);
        } else if (i2 == 3) {
            j();
            this.z = false;
            this.A = true;
        }
    }
}
