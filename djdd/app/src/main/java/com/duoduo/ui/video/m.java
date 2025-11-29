package com.duoduo.ui.video;

import android.media.MediaPlayer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.bean.SHARE_MEDIA;
import d.e.b.g.f;
import d.e.b.g.k;
import d.e.b.g.q;
import d.e.d.o;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SubmitVideoFragment.java */
/* loaded from: classes.dex */
public class m extends d.e.d.h1.e implements View.OnClickListener {
    private static final String I0 = "UGCSubmitFragment";
    private EditText B0;
    private VideoView C0;
    private View D0;
    private TextView E0;
    private TextView F0;
    private ProgressBar G0;
    private int H0;

    /* compiled from: SubmitVideoFragment.java */
    /* loaded from: classes.dex */
    class a implements MediaPlayer.OnCompletionListener {
        a() {
        }

        /* renamed from: ٌٌٍََُُِِِِّّّْْٕٟٕٖٕٜٜٕٜٔٞٚٙٞٙٗٞٗ٘ٛٔٛٝٛ  reason: not valid java name and contains not printable characters */
        private static String m3371(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64837));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21544));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19559));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍٍَُُُُُِّْٕٖٜٜٟٕٟٖٟٟٟٜ٘ٞٔٝٛٞٚٗٛٝ٘  reason: not valid java name and contains not printable characters */
        private static int m3372(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1522725780;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (mediaPlayer != null) {
                mediaPlayer.start();
                mediaPlayer.setLooping(true);
            }
        }
    }

    /* compiled from: SubmitVideoFragment.java */
    /* loaded from: classes.dex */
    class b implements MediaPlayer.OnErrorListener {
        b() {
        }

        /* renamed from: ًًًٍٍٍََُُّّّْْْٕٜٟٟٖٖٟٕٙٗٞٔٗٗٛٝٓٞ٘ٞٚٓٗٚ  reason: not valid java name and contains not printable characters */
        private static String m3373(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7270));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24539));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46310));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍٍَُِِِِِّْْٕٜٖٜٖٜٕٞٔٝٗٗ٘ٔٓٛٗٚ٘ٔٙٞٔٔ  reason: not valid java name and contains not printable characters */
        private static int m3374(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1534051951;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            n0.a(m3373("閠읊큋髁西퐴").intern());
            o.a(m.this.b(), d.e.b.a.CurTabIdx, 1);
            return false;
        }
    }

    /* compiled from: SubmitVideoFragment.java */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        /* renamed from: ٌٍٍَُِِِّّّّّّْٖٟٖٖٖٖٜٟٚ٘ٓ٘ٙٔٔٚٔٔٓٗٗٓٔٙٓ  reason: not valid java name and contains not printable characters */
        private static String m3375(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29460));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11580));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9192));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍَََُُِِّْْٖٖٖٕٜٕٜٟٚٔٞٗ٘ٗٗٗٝٔٞ٘ٞٚٗٓٔٝٛٞ  reason: not valid java name and contains not printable characters */
        private static int m3376(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 58222437;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m.this.C0.isPlaying()) {
                m mVar = m.this;
                mVar.H0 = mVar.C0.getCurrentPosition();
                m.this.C0.pause();
                m.this.E0.setBackgroundResource(m3376(443377337));
                return;
            }
            m.this.C0.seekTo(m.this.H0);
            m.this.C0.start();
            m.this.E0.setBackgroundResource(m3376(443377323));
        }
    }

    /* compiled from: SubmitVideoFragment.java */
    /* loaded from: classes.dex */
    class d implements TextWatcher {
        d() {
        }

        /* renamed from: ًٌٌٌٍَََُِِّّْٕٜٕٕٜٖٙٞ٘٘ٛٔٛ٘ٚٛٗٗ٘ٛٝٞٗٙٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3377(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 631615748;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍََُُِِِِْْٖٟٕٖٕٟٝٚٞٞٝٚٝٓٚٛٓٔ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m3378(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37615));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18697));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13286));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            d.e.b.a.CurSelVideoInfo = m.this.B0.getText().toString();
        }
    }

    public m() {
        this.f0 = k0.b(m3370(876890592));
    }

    /* renamed from: ٌٌٍٍٍُُُِِّّّْْٕٟٖٜٖٟٜٕٔٔٞٗٓٞٞٗٗٛٙٝٚٚٓٔٝ  reason: not valid java name and contains not printable characters */
    private static String m3369(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63289));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61248));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50274));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََُِِّْٟٟٕٕٟٟٖٖٛٓٙٛٛٙٔٞٝ٘ٚٙٗ٘ٓٞ٘ٝٛٝٓٞ  reason: not valid java name and contains not printable characters */
    private static int m3370(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 28273227;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_only_upload_video || id == R.id.tv_only_upload) {
            a((SHARE_MEDIA) null);
            return;
        }
        switch (id) {
            case R.id.tv_share_qq_btn /* 2131297457 */:
                a(SHARE_MEDIA.QQ);
                return;
            case R.id.tv_share_qqzone_btn /* 2131297458 */:
                a(SHARE_MEDIA.QZONE);
                return;
            case R.id.tv_share_weixin_btn /* 2131297459 */:
                a(SHARE_MEDIA.WEIXIN);
                return;
            case R.id.tv_share_wxcircle_btn /* 2131297460 */:
                a(SHARE_MEDIA.WEIXIN_CIRCLE);
                return;
            default:
                return;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return m3370(877087694);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.D0 = view.findViewById(R.id.state_loading);
        this.F0 = (TextView) view.findViewById(R.id.tv_progress);
        this.G0 = (ProgressBar) view.findViewById(R.id.pb_progress);
        this.C0 = (VideoView) view.findViewById(R.id.media_player_view);
        this.C0.setVideoPath(d.e.b.a.CurSelUploadVideo.u);
        this.C0.start();
        this.C0.setOnCompletionListener(new a());
        this.C0.setOnErrorListener(new b());
        this.E0 = (TextView) view.findViewById(R.id.tv_btn_play_pause);
        this.E0.setOnClickListener(new c());
        this.B0 = (EditText) view.findViewById(R.id.et_upload_info);
        String b2 = f.b().b(m3369("\uf76a\uef16쐋ﾛ\uf75c\uef2f").intern(), m3369("\uf76c\uef33쐇ﾍ\uf76c\uef30쐎ﾐ\uf758\uef24쐡ﾓ\uf758\uef29쐏ﾶ\uf757\uef26쐍").intern(), k0.b(m3370(876891987)));
        if (b2 != null) {
            this.B0.setHint(b2);
        }
        if (!k0.e(d.e.b.a.CurSongDesc)) {
            this.B0.setText(d.e.b.a.CurSongDesc);
        }
        this.B0.addTextChangedListener(new d());
        view.findViewById(R.id.btn_only_upload_video).setOnClickListener(this);
        view.findViewById(R.id.tv_only_upload).setOnClickListener(this);
        view.findViewById(R.id.tv_share_weixin_btn).setOnClickListener(this);
        view.findViewById(R.id.tv_share_wxcircle_btn).setOnClickListener(this);
        view.findViewById(R.id.tv_share_qq_btn).setOnClickListener(this);
        view.findViewById(R.id.tv_share_qqzone_btn).setOnClickListener(this);
    }

    private void a(SHARE_MEDIA share_media) {
        String intern = m3369("\uf76f\uef29쐆ﾚ\uf756").intern();
        if (q.k().f8059c.f3725i < 5) {
            n0.a(n0.e.Warning, g.TIP_NO_UPLOAD_ACCESS);
        } else if (q.k().h()) {
            n0.b(n0.e.Warning, g.TIP_USERNAME_IS_ILLEGAL);
        } else if (q.k().f8059c.f3727k < 1) {
            n0.a(g.TIP_HAS_NO_UPLOAD_LEFT);
        } else if (d.e.b.a.CurSelUploadVideo == null) {
            o.a(b(), d.e.b.a.CurTabIdx, 3);
        } else {
            int a2 = f.b().a(m3369("\uf76a\uef16쐋ﾛ\uf75c\uef2f").intern(), m3369("\uf774\uef21쐚ﾹ\uf750\uef2c쐇ﾬ\uf750\uef3a쐇").intern(), 20);
            if (com.duoduo.util.o.e(new File(d.e.b.a.CurSelUploadVideo.u)) > a2 * 1024 * 1024) {
                n0.a(String.format(c(m3370(876890143)), Integer.valueOf(a2)));
                return;
            }
            String obj = this.B0.getText().toString();
            if (k0.e(obj) || obj.trim().length() < 5 || obj.trim().length() > 50) {
                n0.b(n0.e.Warning, k0.b(m3370(876891986)));
            } else if (k0.d(obj)) {
                n0.c(g.TIP_DESC_IS_ILLEGAL);
            } else {
                HashMap hashMap = new HashMap();
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(m3369("\uf76d\uef21쐑ﾔ\uf76d\uef39쐒ﾚ").intern(), intern);
                    jSONObject2.put(m3369("\uf77a\uef2f쐌ﾉ\uf75c\uef32쐖").intern(), false);
                    jSONObject2.put(m3369("\uf777\uef21쐏ﾚ").intern(), "");
                    jSONObject2.put(m3369("\uf76a\uef32쐁").intern(), d.e.b.a.CurSelUploadVideo.v);
                    jSONObject2.put(m3369("\uf77d\uef25쐑ﾜ").intern(), obj);
                    jSONObject2.put(m3369("\uf76c\uef33쐇ﾍ\uf770\uef24").intern(), q.k().f8059c.f3717a);
                    jSONObject2.put(m3369("\uf76c\uef33쐇ﾍ").intern(), q.k().f8059c.f3720d.trim());
                    jSONObject2.put(m3369("\uf76c\uef33쐇ﾍ\uf770\uef23쐍ﾑ").intern(), q.k().f8059c.f3723g);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(m3369("\uf76f\uef25쐐ﾌ\uf750\uef2f쐌").intern(), com.duoduo.util.b.VERSION_NAME);
                    jSONObject3.put(m3369("\uf76f\uef25쐐ﾌ\uf750\uef2f쐌ﾼ\uf756\uef24쐇").intern(), com.duoduo.util.b.VERSION_CODE);
                    jSONObject3.put(m3369("\uf77d\uef29쐆").intern(), h.c());
                    jSONObject3.put(m3369("\uf77a\uef28쐃ﾑ\uf757\uef25쐎").intern(), com.duoduo.util.b.UMENG_CHANNEL);
                    jSONObject.put(intern, jSONObject2);
                    jSONObject.put(m3369("\uf77a\uef32쐇ﾞ\uf74d\uef25쐫ﾑ\uf75f\uef2f").intern(), jSONObject3);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                hashMap.put(m3369("\uf75d\uef21쐖ﾞ").intern(), jSONObject.toString());
                HashMap hashMap2 = new HashMap();
                File file = new File(d.e.b.a.CurSelUploadVideo.u);
                try {
                    if (file.exists()) {
                        hashMap2.put(m3369("\uf77f\uef29쐎ﾚ\uf77d\uef21쐖ﾞ").intern(), file);
                        File file2 = new File(d.e.b.a.CurSelUploadVideo.r);
                        if (file2.exists()) {
                            hashMap2.put(m3369("\uf77a\uef2f쐔ﾚ\uf74b\uef04쐃ﾋ\uf758").intern(), file2);
                            d.e.b.a.IsUploading = true;
                            hashMap.put(m3369("\uf77d\uef25쐔ﾖ\uf75a\uef25쐫ﾛ").intern(), h.DEVICE_ID);
                            hashMap.put(m3369("\uf778\uef30쐒ﾩ\uf75c\uef32쐑ﾖ\uf756\uef2e").intern(), "" + com.duoduo.util.b.VERSION_CODE);
                            com.duoduo.util.q.a(d.e.b.c.H(), hashMap, hashMap2, new e());
                            this.D0.setVisibility(0);
                        }
                    }
                } catch (SecurityException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SubmitVideoFragment.java */
    /* loaded from: classes.dex */
    public class e implements com.duoduo.util.w0.c {

        /* renamed from: a  reason: collision with root package name */
        int f4304a = 0;

        e() {
        }

        /* renamed from: ًٌٌَُُُُِِّّْٜٟٟٜٜٜٞٝٚٓٞٚٔٔٓٛٞ٘ٚ٘٘ٛٞٗٝٓٞ  reason: not valid java name and contains not printable characters */
        private static String m3379(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42091));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62781));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6575));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍَُُُِِّْٜٜٖٕٕٜٟٖٕٟٛ٘ٝٛٛٞٙٞ٘ٝٝٝٝٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3380(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1998509786);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.w0.c
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(m3379("ꐾ\uf57a᧬ﾬꐞ\uf55fᧂﾖꐟ\uf57b\u19ddﾞꐌ\uf550\u19caﾑꐟ").intern(), iOException.getMessage());
            d.e.b.a.IsUploading = false;
            m.this.D0.setVisibility(8);
            if (this.f4304a > 95) {
                n0.b(n0.e.Success, k0.b(m3380(1495869412)));
                q.k().f8059c.f3727k--;
                k.a().d(m3379("ꐾ\uf54dᧃﾐꐊ\uf559\u19caﾛꐽ\uf554\u19cbﾚꐄ").intern(), d.e.b.a.CurSelUploadVideo.u);
                d.e.b.a.CurSelUploadVideo = null;
                d.e.b.a.CurSelVideoInfo = "";
                o.a(m.this.b(), d.e.b.a.CurTabIdx, 1);
                return;
            }
            n0.b(n0.e.Error, String.format(m.this.c(m3380(1495869370)), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, String str) {
            String intern = m3379("ꐹ\uf558\u19dbﾼꐄ\uf559\u19ca").intern();
            d.e.b.a.IsUploading = false;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.has(intern) || !jSONObject.get(intern).equals(m3379("ꐸ\uf548\u19ccﾜꐎ\uf54e\u19dc").intern())) {
                    n0.b(n0.e.Error, k0.b(m3380(1495869373)) + str);
                } else {
                    n0.b(n0.e.Success, k0.b(m3380(1495869412)));
                    System.out.println(str);
                    q.k().f8059c.f3727k--;
                    k.a().d(m3379("ꐾ\uf54dᧃﾐꐊ\uf559\u19caﾛꐽ\uf554\u19cbﾚꐄ").intern(), d.e.b.a.CurSelUploadVideo.u);
                    d.e.b.a.CurSelUploadVideo = null;
                    d.e.b.a.CurSelVideoInfo = "";
                    o.a(m.this.b(), d.e.b.a.CurTabIdx, 1);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
                com.duoduo.util.v0.a.a(m3379("ꐾ\uf57a᧬ﾬꐞ\uf55fᧂﾖꐟ\uf57b\u19ddﾞꐌ\uf550\u19caﾑꐟ").intern(), m3379("썁苘貶琐孱").intern() + str);
                n0.b(n0.e.Error, k0.b(m3380(1495868868)) + str);
            }
            m.this.D0.setVisibility(8);
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, int i3) {
            double d2 = i2;
            double d3 = i3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            this.f4304a = (int) ((d2 / d3) * 100.0d);
            String format = String.format(m.this.c(m3380(1495869415)), com.duoduo.util.c.b(i2), com.duoduo.util.c.b(i3), Integer.valueOf(this.f4304a));
            com.duoduo.util.v0.a.a(m3379("ꐾ\uf57a᧬ﾬꐞ\uf55fᧂﾖꐟ\uf57b\u19ddﾞꐌ\uf550\u19caﾑꐟ").intern(), format);
            m.this.G0.setProgress((i2 * 100) / i3);
            m.this.F0.setText(format);
        }
    }
}
