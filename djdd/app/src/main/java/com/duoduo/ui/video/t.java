package com.duoduo.ui.video;

import android.graphics.Color;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTImage;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.v;
import com.duoduo.data.model.y.f;
import com.duoduo.data.model.y.i;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.s;
import d.e.d.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoAdapter.java */
/* loaded from: classes.dex */
class t extends d.e.d.v0.a.a<Video> {

    /* renamed from: i  reason: collision with root package name */
    private int f4326i;

    /* renamed from: j  reason: collision with root package name */
    private int f4327j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoAdapter.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ًًًًٍٍٍََََُُِِّّْٜٟٖٕٟٖٜٜٜٛٞٚ٘ٞٛٔٓٓٓٝٝٚ  reason: not valid java name and contains not printable characters */
        private static String m3433(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11768));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35135));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57610));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍََُُُِِّْْٖٖٜٜٖٖٟٕٕٗٛٗٛٝٔٚٛ٘ٛٛٓٞٓٔ  reason: not valid java name and contains not printable characters */
        private static int m3434(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1305119325;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Video f2 = t.this.f(((Integer) view.getTag(R.id.iv_user_header)).intValue());
            if (f2 != null) {
                t.this.a(f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoAdapter.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Video f4329a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4330b;

        /* compiled from: VideoAdapter.java */
        /* loaded from: classes.dex */
        class a implements d.e {
            a() {
            }

            /* renamed from: ًٌٌٌٌٍَُِِِّْْْٖٟٕٜٜٕٕٝٞٛٗٛٔٛٓٗٙٔٓٓٗٛ٘ٗٓ  reason: not valid java name and contains not printable characters */
            private static int m3437(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1543832016);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٍٍََُُِِِّْْٟٖٕٕٜٟٗٔ٘٘٘ٓٗٚٛٗٙٓٔٔٝٗٗٓ  reason: not valid java name and contains not printable characters */
            private static String m3438(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 26193));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 30983));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 52587));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.duoduo.ui.widgets.d.e
            public void a() {
                d.e.d.u0.c.b(b.this.f4329a);
                ((d.e.d.v0.a.b) t.this).f9175d.remove(b.this.f4330b);
                t.this.d();
            }

            @Override // com.duoduo.ui.widgets.d.e
            public void onCancel() {
            }
        }

        b(Video video, int i2) {
            this.f4329a = video;
            this.f4330b = i2;
        }

        /* renamed from: ًًٌٌٌٌٍٍََِِِِّْْْْْٜٕٕٜ٘ٔٔٝٝٓٓٙٝٝٛٚٝٛٓٙ  reason: not valid java name and contains not printable characters */
        private static String m3435(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15918));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4085));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31055));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍٍََََُِِِّْْْٜٟٕٜٟٕٕٜٝٙٝ٘٘ٓٞٚٓٔٚٞٓ٘  reason: not valid java name and contains not printable characters */
        private static int m3436(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-414617924);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = new d();
            dVar.f(m3435("瀥煊\u1a9f蛅").intern());
            dVar.d(m3435("䙀呯\uf0ce뇴䂑寢虐").intern());
            dVar.a(new a());
            dVar.a(((d.e.d.v0.a.b) t.this).f9174c.getSupportFragmentManager(), m3435("㹃ྒ礽ﾠ㹁ྒྷ礩ﾓ㹇ྛ礪ﾠ㹘ྜ礫ﾚ㹁").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoAdapter.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4333a;

        c(int i2) {
            this.f4333a = i2;
        }

        /* renamed from: ًًًًٌٌٍَََََُُُٜٟٖٜ٘٘ٙٔٙٓٔٙ٘ٗٝٙٓٝ٘ٓٞٔٙٚٔ  reason: not valid java name and contains not printable characters */
        private static String m3439(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21009));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51675));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30527));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: َُُِِّّْْٟٟٟٟٜٟٜٜٜٖٕٓ٘ٓٛٓٞٛٝٙٓٗٗٞٗٞٚٔ٘ٛٗ  reason: not valid java name and contains not printable characters */
        private static int m3440(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2057917338);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = this.f4333a;
            String intern = m3439("剐즿睼ﾓ剸즸睔ﾠ則즲睛ﾚ剾즗睖ﾌ剥").intern();
            if (i2 == 1) {
                o0.d(m3439("剖즟睫ﾩ剸즿睚ﾐ剗즾睚ﾛ剐즟").intern(), intern);
            } else {
                o0.d(m3439("剅즏睩ﾖ創즾睐ﾹ剴즾睛ﾾ剕").intern(), intern);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(FragmentActivity fragmentActivity) {
        super(fragmentActivity, m3432(761156240), new ArrayList());
    }

    private int k() {
        List<T> list = this.f9175d;
        if (list == 0 || list.size() <= 0) {
            return 0;
        }
        this.f4327j = 0;
        int size = this.f9175d.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == d.e.b.g.a.L().X || (i3 - d.e.b.g.a.L().X) % (d.e.b.g.a.L().Y - 1) == 0) {
                int i4 = i3 + i2;
                if (i4 >= this.f9175d.size()) {
                    break;
                }
                this.f4327j++;
                Video f2 = f(i4);
                if (f2 != null) {
                    if (f2.w != 2) {
                        Video video = new Video();
                        video.w = 2;
                        f k2 = d.e.b.g.a.L().k();
                        if (k2 == null || k0.e(k2.c())) {
                            com.duoduo.util.v0.a.b(m3431("Ⲱ绔\uddf7ﾩⲞ维\uddc6ﾐⲱ绵\uddc6ﾛⲶ绔").intern(), m3431("ⲹ绿\uddf0ﾗⲘ继").intern());
                        } else {
                            video.x = k2;
                            this.f9175d.add(i4, video);
                            d(i4);
                        }
                    }
                    i2++;
                }
            }
        }
        return i2;
    }

    /* renamed from: ًٌٌٍََُُِّْْٟٟٕ٘ٔٔٗٗٙٚٝٓٝٝٓٗٙٛٗ٘ٞٗ٘ٞٛٛٔٛ  reason: not valid java name and contains not printable characters */
    private static String m3431(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11511));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32400));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56739));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍَُُِِْٜٟٖٕٜٟٖٓٛٞٞٝ٘ٚٙ٘ٞٙٞٚ٘ٚٛٓٗٔ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m3432(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-605987758);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void h() {
        List<T> list;
        if (this.f4326i != 0 && !d.e.b.g.a.L().t() && (list = this.f9175d) != 0 && list.size() > 0) {
            int i2 = 0;
            while (i2 < this.f9175d.size()) {
                Video video = (Video) this.f9175d.get(i2);
                if (video.w == 2) {
                    this.f9175d.remove(video);
                    e(i2);
                    i2--;
                }
                i2++;
            }
            this.f4326i = 0;
            this.f4327j = 0;
        }
    }

    public void i() {
        if (d.e.b.g.a.L().t()) {
            j();
        } else {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        List<T> list = this.f9175d;
        if (list != 0 && list.size() > 0) {
            int i2 = this.f4326i;
            if (i2 == 0 || i2 < this.f4327j) {
                this.f4326i = k();
            }
        }
    }

    @Override // d.e.d.v0.a.b
    public void b(List<Video> list) {
        super.b(list);
        if ((d.e.b.g.a.L().u1 || d.e.b.g.a.L().x1) && d.e.b.g.a.L().t()) {
            this.f4326i = k();
        }
    }

    public void a(d.e.d.v0.a.c.c cVar, Video video, int i2) {
        f fVar;
        int i3;
        int i4;
        int i5;
        int i6;
        f k2;
        if (video.w != 2) {
            cVar.c(R.id.frame_info, true);
            cVar.c(R.id.frame_ad_info, false);
            cVar.c(R.id.iv_user_header, true);
            cVar.c(R.id.ad_container, false);
            cVar.c(R.id.list_cover, true);
            cVar.c(R.id.tt_ad_container, false);
            cVar.c(R.id.frame_tt_ad_info, false);
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.d0) cVar).a.getLayoutParams();
            int i7 = h.WIDTH;
            layoutParams.width = i7 / 2;
            double d2 = i7 / 2;
            double d3 = video.f3586j;
            Double.isNaN(d2);
            layoutParams.height = ((int) (d2 * d3)) + s.a(27.0f);
            ((RecyclerView.d0) cVar).a.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = cVar.c(R.id.list_cover).getLayoutParams();
            int i8 = h.WIDTH;
            layoutParams2.width = i8 / 2;
            double d4 = i8 / 2;
            double d5 = video.f3586j;
            Double.isNaN(d4);
            layoutParams2.height = (int) (d4 * d5);
            cVar.c(R.id.list_cover).setLayoutParams(layoutParams2);
            String d6 = video.d();
            ImageView imageView = (ImageView) cVar.c(R.id.list_cover);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setBackgroundColor(Color.parseColor(video.f3587k));
            com.duoduo.util.u0.b.a(d6, imageView, layoutParams2.width, layoutParams2.height);
            com.duoduo.util.u0.b.a(video.g(), (ImageView) cVar.c(R.id.iv_user_header));
            cVar.c(R.id.iv_user_header).setTag(R.id.iv_user_header, Integer.valueOf(i2));
            cVar.a(R.id.list_video_play, "" + video.l);
            cVar.a(R.id.list_video_comment, "" + video.o);
            cVar.a(R.id.iv_user_header, (View.OnClickListener) new a());
            if (q.k().g()) {
                cVar.c(R.id.iv_del_video, true);
                cVar.a(R.id.iv_del_video, (View.OnClickListener) new b(video, i2));
                return;
            }
            cVar.c(R.id.iv_del_video, false);
            return;
        }
        cVar.c(R.id.frame_info, false);
        cVar.c(R.id.iv_user_header, false);
        cVar.c(R.id.iv_del_video, false);
        cVar.c(R.id.list_cover, false);
        f fVar2 = (f) video.x;
        if (!fVar2.k() || (k2 = d.e.b.g.a.L().k()) == null) {
            fVar = fVar2;
        } else {
            fVar2.l();
            video.x = k2;
            fVar = k2;
        }
        int g2 = fVar.g();
        if (g2 == 1) {
            cVar.c(R.id.frame_ad_info, true);
            cVar.c(R.id.frame_tt_ad_info, false);
            cVar.c(R.id.ad_container, true);
            cVar.c(R.id.tt_ad_container, false);
        } else {
            cVar.c(R.id.frame_ad_info, false);
            cVar.c(R.id.frame_tt_ad_info, true);
            cVar.c(R.id.tt_ad_container, true);
            cVar.c(R.id.ad_container, false);
        }
        ViewGroup.LayoutParams layoutParams3 = ((RecyclerView.d0) cVar).a.getLayoutParams();
        if (g2 == 1) {
            layoutParams3.width = h.WIDTH / 2;
            layoutParams3.height = ((int) (((i5 / 2) * 1280) / 720.0f)) + s.a(30.0f);
            ((RecyclerView.d0) cVar).a.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = cVar.c(R.id.list_cover).getLayoutParams();
            layoutParams4.width = h.WIDTH / 2;
            layoutParams4.height = (int) (((i6 / 2) * 1280) / 720.0f);
            cVar.c(R.id.ad_container).setLayoutParams(layoutParams4);
            cVar.a(R.id.list_ad_title, fVar.h());
            cVar.a(R.id.list_ad_content, fVar.a());
            ImageView imageView2 = (ImageView) cVar.c(R.id.ad_cover);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            com.duoduo.util.u0.b.a(fVar.c(), imageView2, layoutParams4.width, layoutParams4.height);
        } else {
            TTImage n = ((i) fVar).n();
            float height = n.getHeight();
            float width = n.getWidth();
            layoutParams3.width = h.WIDTH / 2;
            layoutParams3.height = ((int) (((i3 / 2) * height) / width)) + s.a(30.0f);
            ((RecyclerView.d0) cVar).a.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams5 = cVar.c(R.id.list_cover).getLayoutParams();
            layoutParams5.width = h.WIDTH / 2;
            layoutParams5.height = (int) (((i4 / 2) * height) / width);
            cVar.c(R.id.tt_ad_container).setLayoutParams(layoutParams5);
            cVar.a(R.id.list_tt_ad_title, fVar.h());
            cVar.a(R.id.list_tt_ad_content, fVar.a());
            ImageView imageView3 = (ImageView) cVar.c(R.id.tt_ad_cover);
            imageView3.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            com.duoduo.util.u0.b.a(n.getImageUrl(), imageView3, layoutParams5.width, layoutParams5.height);
        }
        fVar.a(new c(g2));
        if (g2 == 1) {
            fVar.a(this.f9174c, (ViewGroup) cVar.c(R.id.ad_container), cVar.c(R.id.ad_cover), m3431("Ⲱ绔\uddf7ﾩⲞ维\uddc6ﾐⲱ绵\uddc6ﾛⲶ绔").intern(), m3431("Ⲷ维\uddf0ﾗⲘ继\uddfcﾩⲞ维\uddc6ﾐⲻ绹\uddd0ﾋ").intern());
            return;
        }
        fVar.a(cVar.c(R.id.tt_ad_container), m3431("ⲣ组\uddf5ﾖⲓ绵\uddccﾹⲒ绵\uddc7ﾾⲳ").intern(), m3431("Ⲷ维\uddf0ﾗⲘ继\uddfcﾩⲞ维\uddc6ﾐⲻ绹\uddd0ﾋ").intern());
        fVar.a((ImageView) cVar.c(R.id.iv_ad_src));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Video video) {
        if (video != null && video.f3579c != 0) {
            v vVar = new v();
            vVar.f3717a = video.f3579c;
            vVar.f3720d = video.f3580d;
            o.a(this.f9174c, vVar, true);
        }
    }

    @Override // d.e.d.v0.a.b
    public void a(List<Video> list) {
        super.a(list);
        if (d.e.b.g.a.L().t()) {
            this.f4326i = k();
        }
    }
}
