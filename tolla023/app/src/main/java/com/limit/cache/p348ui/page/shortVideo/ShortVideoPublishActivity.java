package com.limit.cache.p348ui.page.shortVideo;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.C0464b;
import androidx.core.content.FileProvider;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.dialog.DialogC3392b;
import com.basics.frame.widget.ProgressCircle;
import com.blankj.utilcode.util.C3460l;
import com.blankj.utilcode.util.C3476p;
import com.blankj.utilcode.util.ToastUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.limit.cache.R$id;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p346h.C5662g0;
import com.limit.shortvideo.p352dc.UpLoadConfig;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import com.limit.shortvideo.p352dc.UpLoadVideoResult;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p091j.C1453b;
import p063c.p089d.p090a.p091j.C1454c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p091j.C1460e;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1483n;
import p063c.p089d.p090a.p093l.C1484o;
import p063c.p089d.p090a.p093l.C1488r;
import p063c.p089d.p090a.p093l.C1491u;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1494x;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p120j.p189c.C2807f;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p397d.p398a.p402o.AbstractC7270b;
import p426f.C7487r;
import p426f.p429c0.C7464p;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.C7924y;
import p451h.C7926z;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity */
/* loaded from: classes.dex */
public final class ShortVideoPublishActivity extends BaseActivity {

    /* renamed from: u */
    public static final C6367a f25015u = new C6367a(null);

    /* renamed from: v */
    private static String f25016v = "ShortVideoPublishActivity";

    /* renamed from: w */
    private static final String f25017w = C1483n.m21665c() + System.currentTimeMillis() + ".mp4";

    /* renamed from: A */
    private Uri f25018A;

    /* renamed from: C */
    private int f25020C;

    /* renamed from: D */
    private double f25021D;

    /* renamed from: M */
    private boolean f25028M;

    /* renamed from: z */
    private DialogC3392b f25031z;

    /* renamed from: x */
    private String f25029x = "";

    /* renamed from: y */
    private String f25030y = "";

    /* renamed from: B */
    private String f25019B = "";

    /* renamed from: G */
    private int f25022G = 20;

    /* renamed from: H */
    private int f25023H = 2;

    /* renamed from: I */
    private double f25024I = 1000.0d;

    /* renamed from: J */
    private double f25025J = 1.0d;

    /* renamed from: K */
    private int f25026K = 10;

    /* renamed from: L */
    private int f25027L = 6000;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$a */
    /* loaded from: classes.dex */
    public static final class C6367a {
        private C6367a() {
        }

        public /* synthetic */ C6367a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$b */
    /* loaded from: classes.dex */
    public static final class C6368b implements C3476p.AbstractC3478b {

        /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6369a extends AbstractC3139b {

            /* renamed from: a */
            final /* synthetic */ ShortVideoPublishActivity f25033a;

            C6369a(ShortVideoPublishActivity shortVideoPublishActivity) {
                this.f25033a = shortVideoPublishActivity;
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                C7603l.m1980e(arrayList, "photos");
                DialogC3392b dialogC3392b = this.f25033a.f25031z;
                if (dialogC3392b != null) {
                    dialogC3392b.dismiss();
                }
                this.f25033a.f25018A = arrayList.get(0).f13121a;
                ShortVideoPublishActivity shortVideoPublishActivity = this.f25033a;
                String str = arrayList.get(0).f13123c;
                C7603l.m1981d(str, "photos[0].path");
                shortVideoPublishActivity.f25019B = str;
                this.f25033a.m5672G1();
            }
        }

        C6368b() {
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C7603l.m1980e(list, "permissionsGranted");
            C3128b.m16052b(ShortVideoPublishActivity.this, true, C1484o.m21662e()).m16063j(1).m16061l(false).m16066g().m16058o(true).m16062k(C7603l.m1974k(C1478j.m21686h(ShortVideoPublishActivity.this), ".fileProvider")).m16060m(false).m16064i(false).m16056q(new C6369a(ShortVideoPublishActivity.this));
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "permissionsDeniedForever");
            C7603l.m1980e(list2, "permissionsDenied");
            C1467b0.m21713e(ShortVideoPublishActivity.this, "请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$c */
    /* loaded from: classes.dex */
    public static final class C6370c extends AbstractC3183d<Object> {
        C6370c() {
            super(ShortVideoPublishActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            super.mo5613e(str);
            ShortVideoPublishActivity.this.m5674E1(true);
            ShortVideoPublishActivity.this.m15554J0().setTextColor(C0464b.m25682b(ShortVideoPublishActivity.this, R.color.color_33));
            ShortVideoPublishActivity.this.m15554J0().setClickable(true);
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
            C7603l.m1980e(obj, "any");
            ShortVideoPublishActivity.m5673F1(ShortVideoPublishActivity.this, false, 1, null);
            ShortVideoPublishActivity shortVideoPublishActivity = ShortVideoPublishActivity.this;
            C1467b0.m21713e(shortVideoPublishActivity, shortVideoPublishActivity.getString(R.string.publish_success));
            ShortVideoPublishActivity.this.setResult(-1);
            ShortVideoPublishActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$d */
    /* loaded from: classes.dex */
    public static final class C6371d extends AbstractC7605m implements AbstractC7578l<C1460e, C7487r> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6372a extends AbstractC7605m implements AbstractC7578l<Editable, C7487r> {

            /* renamed from: b */
            final /* synthetic */ ShortVideoPublishActivity f25036b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6372a(ShortVideoPublishActivity shortVideoPublishActivity) {
                super(1);
                this.f25036b = shortVideoPublishActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Editable editable) {
                m5630d(editable);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m5630d(Editable editable) {
                C7603l.m1980e(editable, "it");
                StringBuilder sb = new StringBuilder();
                sb.append(editable.length());
                sb.append('/');
                sb.append(this.f25036b.f25022G);
                ((TextView) this.f25036b.findViewById(R$id.tvLeft)).setText(sb.toString());
                if (editable.length() > 0) {
                    if ((this.f25036b.f25019B.length() > 0) && editable.length() >= this.f25036b.f25023H) {
                        this.f25036b.m15554J0().setTextColor(C0464b.m25682b(this.f25036b, R.color.color_33));
                        this.f25036b.m15554J0().setClickable(true);
                        return;
                    }
                }
                this.f25036b.m15554J0().setTextColor(C0464b.m25682b(this.f25036b, R.color.color_grey99));
                this.f25036b.m15554J0().setClickable(false);
            }
        }

        C6371d() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C1460e c1460e) {
            m5631d(c1460e);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5631d(C1460e c1460e) {
            C7603l.m1980e(c1460e, "$this$addTextChangedListener");
            c1460e.m21735a(new C6372a(ShortVideoPublishActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$e */
    /* loaded from: classes.dex */
    public static final class C6373e implements C3476p.AbstractC3478b {
        C6373e() {
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            Uri fromFile;
            C7603l.m1980e(list, "granted");
            Intent intent = new Intent();
            intent.setAction("android.media.action.VIDEO_CAPTURE");
            intent.addCategory("android.intent.category.DEFAULT");
            File file = new File(ShortVideoPublishActivity.f25017w);
            if (file.exists()) {
                file.delete();
            } else {
                file.createNewFile();
            }
            if (Build.VERSION.SDK_INT >= 24) {
                ShortVideoPublishActivity shortVideoPublishActivity = ShortVideoPublishActivity.this;
                fromFile = FileProvider.getUriForFile(shortVideoPublishActivity, C7603l.m1974k(shortVideoPublishActivity.getPackageName(), ".fileProvider"), file);
            } else {
                fromFile = Uri.fromFile(file);
            }
            intent.putExtra("output", fromFile);
            ShortVideoPublishActivity.this.startActivityForResult(intent, 0);
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "deniedForever");
            C7603l.m1980e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1467b0.m21713e(ShortVideoPublishActivity.this, "请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$f */
    /* loaded from: classes.dex */
    public static final class C6374f extends AbstractC3183d<UpLoadLimit> {
        C6374f() {
            super(ShortVideoPublishActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            C7603l.m1980e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UpLoadLimit upLoadLimit) {
            UpLoadConfig uploading_config = upLoadLimit == null ? null : upLoadLimit.getUploading_config();
            ShortVideoPublishActivity shortVideoPublishActivity = ShortVideoPublishActivity.this;
            shortVideoPublishActivity.f25022G = uploading_config == null ? 20 : uploading_config.getVideo_title_max();
            shortVideoPublishActivity.f25023H = uploading_config == null ? 2 : uploading_config.getVideo_title_min();
            shortVideoPublishActivity.f25024I = uploading_config == null ? 1000.0d : uploading_config.getVideo_size_max();
            shortVideoPublishActivity.f25025J = uploading_config == null ? 1.0d : uploading_config.getVideo_size_min();
            shortVideoPublishActivity.f25026K = uploading_config == null ? 10 : uploading_config.getVideo_time_min();
            shortVideoPublishActivity.f25027L = uploading_config == null ? 6000 : uploading_config.getVideo_time_max();
            boolean z = true;
            ((EditText) shortVideoPublishActivity.findViewById(R$id.tvContent)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(shortVideoPublishActivity.f25022G)});
            if (uploading_config == null || uploading_config.getStatus() != 1) {
                z = false;
            }
            TextView m15554J0 = shortVideoPublishActivity.m15554J0();
            if (z) {
                m15554J0.setVisibility(0);
            } else {
                m15554J0.setVisibility(8);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$g */
    /* loaded from: classes.dex */
    public static final class C6375g extends AbstractC3183d<UpLoadVideoResult> {
        C6375g() {
            super(ShortVideoPublishActivity.this, false);
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d, p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            C7603l.m1980e(abstractC7270b, "d");
            super.mo247b(abstractC7270b);
            ((ImageView) ShortVideoPublishActivity.this.findViewById(R$id.flPicker)).setClickable(false);
            ((ImageView) ShortVideoPublishActivity.this.findViewById(R$id.ivPlay)).setVisibility(8);
            ((ImageView) ShortVideoPublishActivity.this.findViewById(R$id.ic_close)).setVisibility(8);
            ShortVideoPublishActivity.this.findViewById(R$id.ivShadow).setVisibility(0);
            ((ProgressCircle) ShortVideoPublishActivity.this.findViewById(R$id.pb)).setVisibility(0);
            ShortVideoPublishActivity.this.m15554J0().setTextColor(C0464b.m25682b(ShortVideoPublishActivity.this, R.color.color_grey99));
            ShortVideoPublishActivity.this.m15554J0().setClickable(false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            boolean m2270n;
            super.mo5613e(str);
            ToastUtils.m15413r(R.string.upload_fail);
            ((ProgressCircle) ShortVideoPublishActivity.this.findViewById(R$id.pb)).setVisibility(8);
            ShortVideoPublishActivity.this.findViewById(R$id.ivShadow).setVisibility(8);
            ((ImageView) ShortVideoPublishActivity.this.findViewById(R$id.ic_close)).setVisibility(0);
            ((ImageView) ShortVideoPublishActivity.this.findViewById(R$id.flPicker)).setClickable(true);
            ToastUtils.m15413r(R.string.upload_fail);
            ShortVideoPublishActivity.this.m15554J0().setTextColor(C0464b.m25682b(ShortVideoPublishActivity.this, R.color.color_33));
            ShortVideoPublishActivity.this.m15554J0().setClickable(true);
            m2270n = C7464p.m2270n(str, ShortVideoPublishActivity.this.getString(R.string.net_work_unavailable), false, 2, null);
            if (m2270n) {
                C5662g0.f23513a.m7671b(ShortVideoPublishActivity.this);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UpLoadVideoResult upLoadVideoResult) {
            C7603l.m1980e(upLoadVideoResult, C6817am.f26898aH);
            ShortVideoPublishActivity.this.m5669J1(upLoadVideoResult.getSrc());
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoPublishActivity$h */
    /* loaded from: classes.dex */
    public static final class C6376h extends AbstractC3183d<Object> {
        C6376h() {
            super(ShortVideoPublishActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            super.mo5613e(str);
            ShortVideoPublishActivity.this.m5674E1(true);
            ShortVideoPublishActivity.this.m15554J0().setTextColor(C0464b.m25682b(ShortVideoPublishActivity.this, R.color.color_33));
            ShortVideoPublishActivity.this.m15554J0().setClickable(true);
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
            C7603l.m1980e(obj, "any");
            C1495y.C1496a c1496a = C1495y.f6883a;
            StringBuilder sb = new StringBuilder();
            sb.append((Object) ((EditText) ShortVideoPublishActivity.this.findViewById(R$id.tvContent)).getText());
            sb.append(ShortVideoPublishActivity.this.f25020C);
            c1496a.m21624d(sb.toString(), ShortVideoPublishActivity.this.f25019B);
            ShortVideoPublishActivity.m5673F1(ShortVideoPublishActivity.this, false, 1, null);
            ShortVideoPublishActivity shortVideoPublishActivity = ShortVideoPublishActivity.this;
            C1467b0.m21713e(shortVideoPublishActivity, shortVideoPublishActivity.getString(R.string.publish_success));
            ShortVideoPublishActivity.this.setResult(-1);
            ShortVideoPublishActivity.this.finish();
        }
    }

    /* renamed from: B1 */
    private final void m5677B1() {
        int i = R$id.tvContent;
        if (TextUtils.isEmpty(((EditText) findViewById(i)).getText())) {
            C1467b0.m21713e(this, getString(R.string.title_empty));
            return;
        }
        C3460l.m15282c((EditText) findViewById(i));
        if (!this.f25028M) {
            m5671H1(this.f25019B);
        } else {
            m5649j1();
        }
    }

    /* renamed from: C1 */
    private final void m5676C1() {
        C3476p.m15173x("CAMERA", "STORAGE").m15183n(new C6373e()).m15171z();
    }

    /* renamed from: D1 */
    private final void m5675D1() {
        C3182c.m15947d().m15940A().m2583k(C1493w.m21634f(this)).mo2505d(new C6374f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E1 */
    public final void m5674E1(boolean z) {
        this.f25019B = "";
        if (!z) {
            ((ImageView) findViewById(R$id.videoThumb)).setImageBitmap(null);
        }
        ((ConstraintLayout) findViewById(R$id.clPreview)).setVisibility(8);
        findViewById(R$id.ivShadow).setVisibility(8);
        int i = R$id.flPicker;
        ((ImageView) findViewById(i)).setVisibility(0);
        ((ImageView) findViewById(R$id.ic_close)).setVisibility(0);
        m15554J0().setTextColor(C0464b.m25682b(this, R.color.color_grey99));
        m15554J0().setClickable(false);
        ((ImageView) findViewById(i)).setClickable(true);
    }

    /* renamed from: F1 */
    static /* synthetic */ void m5673F1(ShortVideoPublishActivity shortVideoPublishActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        shortVideoPublishActivity.m5674E1(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G1 */
    public final void m5672G1() {
        ((ConstraintLayout) findViewById(R$id.clPreview)).setVisibility(0);
        ((ImageView) findViewById(R$id.flPicker)).setVisibility(8);
        int i = R$id.tvContent;
        Editable text = ((EditText) findViewById(i)).getText();
        C7603l.m1981d(text, "tvContent.text");
        if ((text.length() > 0) && ((EditText) findViewById(i)).getText().length() >= this.f25023H) {
            if (this.f25019B.length() > 0) {
                m15554J0().setTextColor(C0464b.m25682b(this, R.color.color_33));
                m15554J0().setClickable(true);
            }
        }
        ((ImageView) findViewById(R$id.ivPlay)).setVisibility(0);
        C1495y.C1496a c1496a = C1495y.f6883a;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) ((EditText) findViewById(i)).getText());
        sb.append(this.f25020C);
        String valueOf = String.valueOf(c1496a.m21627a(sb.toString(), ""));
        if (TextUtils.isEmpty(valueOf)) {
            if (this.f25028M) {
                valueOf = C5479l.f23177a.m8246p() + '/' + this.f25019B;
            } else {
                valueOf = this.f25019B;
            }
        }
        C1457d.C1458a c1458a = C1457d.f6844a;
        ImageView imageView = (ImageView) findViewById(R$id.videoThumb);
        C7603l.m1981d(imageView, "videoThumb");
        c1458a.m21738m(valueOf, imageView);
    }

    /* renamed from: H1 */
    private final void m5671H1(String str) {
        ArrayList m2104c;
        List m2076J;
        String m2083C;
        HashMap<String, String> hashMap = new HashMap<>();
        String uuid = UUID.randomUUID().toString();
        C7603l.m1981d(uuid, "randomUUID().toString()");
        String m21692b = C1478j.m21692b();
        C7603l.m1981d(m21692b, "time");
        m2104c = C7512l.m2104c(uuid, "ENNISAPI", m21692b);
        m2076J = C7520t.m2076J(m2104c);
        m2083C = C7520t.m2083C(m2076J, "", null, null, 0, null, null, 62, null);
        String m21651d = C1488r.m21651d(C1494x.m21632a(m2083C));
        C7603l.m1981d(m21651d, "encrypt32(shaSign)");
        String upperCase = m21651d.toUpperCase();
        C7603l.m1981d(upperCase, "(this as java.lang.String).toUpperCase()");
        hashMap.put("strings", uuid);
        hashMap.put("time", m21692b);
        hashMap.put("videosign", upperCase);
        File file = new File(str);
        AbstractC7656d0.C7657a c7657a = AbstractC7656d0.f30130a;
        C7924y.C7925a c7925a = C7924y.f31064c;
        C3182c.m15948c().m15932g(hashMap, c7657a.m1743b("video", c7925a.m751a("text/plain;charset=utf-8")), C7926z.C7929c.f31086a.m736c("file", file.getName(), new C1454c(c7657a.m1744a(file, c7925a.m750b("video/" + ((Object) C1465a0.m21726e(str)) + ";charset=utf-8")), new C1454c.AbstractC1456b() { // from class: com.limit.cache.ui.page.shortVideo.b0
            @Override // p063c.p089d.p090a.p091j.C1454c.AbstractC1456b
            /* renamed from: a */
            public final void mo5574a(long j, long j2) {
                ShortVideoPublishActivity.m5670I1(ShortVideoPublishActivity.this, j, j2);
            }
        }))).m2583k(C1493w.m21634f(this)).mo2505d(new C6375g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I1 */
    public static final void m5670I1(ShortVideoPublishActivity shortVideoPublishActivity, long j, long j2) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        int i = (int) ((((float) j) / ((float) j2)) * 100);
        C1474g.f6864a.m21703b(f25016v, C7603l.m1974k("上传进度--->", Integer.valueOf(i)));
        ((ProgressCircle) shortVideoPublishActivity.findViewById(R$id.pb)).setProgress(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J1 */
    public final void m5669J1(String str) {
        C3182c.m15947d().m15913z(((EditText) findViewById(R$id.tvContent)).getText().toString(), str, this.f25020C, this.f25030y).m2583k(C1493w.m21634f(this)).mo2505d(new C6376h());
    }

    /* renamed from: h1 */
    private final boolean m5651h1() {
        if (this.f25028M) {
            return true;
        }
        double m21667a = C1483n.m21667a(C1483n.m21664d(new File(this.f25019B)), 3);
        this.f25020C = C1478j.m21687g(this.f25019B);
        this.f25021D = m21667a;
        if (C1478j.m21687g(this.f25019B) < this.f25026K) {
            C1467b0.m21713e(this, "视频时长不能小于" + this.f25026K + "秒,请重新上传");
            m5673F1(this, false, 1, null);
            return false;
        } else if (C1478j.m21687g(this.f25019B) > this.f25027L) {
            m5673F1(this, false, 1, null);
            C1467b0.m21713e(this, "视频时长不能大于" + this.f25027L + "秒,请重新上传");
            return false;
        } else if (m21667a > this.f25024I) {
            C1467b0.m21713e(this, "视频大小不能大于" + this.f25024I + "MB,请重新上传");
            m5673F1(this, false, 1, null);
            return false;
        } else if (m21667a >= this.f25025J) {
            return true;
        } else {
            C1467b0.m21713e(this, "视频大小不能小于" + this.f25025J + "MB,请重新上传");
            m5673F1(this, false, 1, null);
            return false;
        }
    }

    /* renamed from: i1 */
    private final void m5650i1() {
        C3476p.m15173x("CAMERA").m15183n(new C6368b()).m15171z();
    }

    /* renamed from: j1 */
    private final void m5649j1() {
        C3182c.m15947d().m15923p(this.f25029x, ((EditText) findViewById(R$id.tvContent)).getText().toString(), this.f25019B, this.f25020C).m2583k(C1493w.m21634f(this)).mo2505d(new C6370c());
    }

    /* renamed from: k1 */
    private final void m5648k1() {
        if (getIntent().getExtras() != null) {
            this.f25028M = true;
            Intent intent = getIntent();
            if (intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("videoId");
            String str = "";
            if (stringExtra == null) {
                stringExtra = str;
            }
            this.f25029x = stringExtra;
            String stringExtra2 = intent.getStringExtra("urlPath");
            if (stringExtra2 == null) {
                stringExtra2 = str;
            }
            this.f25019B = stringExtra2;
            String stringExtra3 = intent.getStringExtra("title");
            if (stringExtra3 == null) {
                stringExtra3 = str;
            }
            setTitle(stringExtra3);
            this.f25020C = intent.getIntExtra("videoTime", 0);
            String stringExtra4 = intent.getStringExtra("address");
            if (stringExtra4 != null) {
                str = stringExtra4;
            }
            this.f25030y = str;
            int i = R$id.tvContent;
            ((EditText) findViewById(i)).setText(getTitle());
            ((TextView) findViewById(R$id.tvAddress)).setText(this.f25030y);
            ((EditText) findViewById(i)).setSelection(getTitle().length());
            ((CheckBox) findViewById(R$id.cbLocation)).setChecked(TextUtils.isEmpty(this.f25030y));
            m5672G1();
        }
    }

    /* renamed from: l1 */
    private final UpLoadLimit m5647l1() {
        String str = (String) C1495y.f6883a.m21627a(C1452a.f6832d, "");
        return !TextUtils.isEmpty(str) ? (UpLoadLimit) new C2807f().m17050i(str, UpLoadLimit.class) : new UpLoadLimit(1, 0, 1, 0, new UpLoadConfig(null, 1000.0d, 1.0d, 20, 1, 6000, 10, null, 1, null, 641, null), 8, null);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: m1 */
    private final void m5646m1() {
        m15548P0(getString(R.string.publish_short_video));
        m15554J0().setVisibility(0);
        m15554J0().setText(getString(R.string.submit));
        m15554J0().setTextColor(C0464b.m25682b(this, R.color.color_grey99));
        this.f25031z = new DialogC3392b(this, 3);
        m5639t1();
        EditText editText = (EditText) findViewById(R$id.tvContent);
        C7603l.m1981d(editText, "tvContent");
        C1453b.m21755a(editText, new C6371d());
        ((ImageView) findViewById(R$id.flPicker)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoPublishActivity.m5645n1(ShortVideoPublishActivity.this, view);
            }
        });
        DialogC3392b dialogC3392b = this.f25031z;
        if (dialogC3392b != null) {
            dialogC3392b.m15521d(new DialogC3392b.AbstractC3393a() { // from class: com.limit.cache.ui.page.shortVideo.v
                @Override // com.basics.frame.dialog.DialogC3392b.AbstractC3393a
                /* renamed from: a */
                public final void mo5573a(String str) {
                    ShortVideoPublishActivity.m5644o1(ShortVideoPublishActivity.this, str);
                }
            });
        }
        ((ImageView) findViewById(R$id.ic_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoPublishActivity.m5643p1(ShortVideoPublishActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.videoThumb)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoPublishActivity.m5642q1(ShortVideoPublishActivity.this, view);
            }
        });
        m15554J0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoPublishActivity.m5641r1(ShortVideoPublishActivity.this, view);
            }
        });
        m15554J0().setClickable(false);
        ((CheckBox) findViewById(R$id.cbLocation)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.limit.cache.ui.page.shortVideo.x
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ShortVideoPublishActivity.m5640s1(ShortVideoPublishActivity.this, compoundButton, z);
            }
        });
        ((TextView) findViewById(R$id.hintShortVideo)).setText("小视频发布要求:\n\n1.视频内容主要以色为主外加黄段子，国产为佳;好的国外黄段子也可以最好有中文字幕。\n\n2.短视频尺寸比例要求为9:16；内容优质尺寸比列相差不大亦可接受\n\n3.禁止上传附加水印，内容夹带广告；幼女，血腥，暴力引起不安；内容不符，内容劣质（录屏，翻录，画质差）等视频；\n\n4.所上传的视频不可与本平台上的重复，最好上传原创视频；\n\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n1 */
    public static final void m5645n1(ShortVideoPublishActivity shortVideoPublishActivity, View view) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        DialogC3392b dialogC3392b = shortVideoPublishActivity.f25031z;
        if (dialogC3392b != null) {
            dialogC3392b.dismiss();
        }
        DialogC3392b dialogC3392b2 = shortVideoPublishActivity.f25031z;
        if (dialogC3392b2 == null) {
            return;
        }
        dialogC3392b2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o1 */
    public static final void m5644o1(ShortVideoPublishActivity shortVideoPublishActivity, String str) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        C7603l.m1980e(str, "item");
        if (C7603l.m1984a(str, shortVideoPublishActivity.getString(R.string.select_album))) {
            shortVideoPublishActivity.m5650i1();
        } else {
            shortVideoPublishActivity.m5676C1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p1 */
    public static final void m5643p1(ShortVideoPublishActivity shortVideoPublishActivity, View view) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        m5673F1(shortVideoPublishActivity, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q1 */
    public static final void m5642q1(ShortVideoPublishActivity shortVideoPublishActivity, View view) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        if (!C1465a0.m21721j(shortVideoPublishActivity.f25019B)) {
            C1491u.m21643a(shortVideoPublishActivity.f25019B, "", "", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r1 */
    public static final void m5641r1(ShortVideoPublishActivity shortVideoPublishActivity, View view) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        if (shortVideoPublishActivity.f25019B.length() == 0) {
            C1467b0.m21713e(shortVideoPublishActivity, shortVideoPublishActivity.getString(R.string.upload_tips));
        } else if (!shortVideoPublishActivity.m5651h1()) {
        } else {
            shortVideoPublishActivity.m5677B1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s1 */
    public static final void m5640s1(ShortVideoPublishActivity shortVideoPublishActivity, CompoundButton compoundButton, boolean z) {
        C7603l.m1980e(shortVideoPublishActivity, "this$0");
        if (z) {
            return;
        }
        ((TextView) shortVideoPublishActivity.findViewById(R$id.tvAddress)).setText("");
    }

    /* renamed from: t1 */
    private final void m5639t1() {
        UpLoadConfig uploading_config;
        UpLoadLimit m5647l1 = m5647l1();
        if (!((m5647l1 == null || (uploading_config = m5647l1.getUploading_config()) == null || uploading_config.getStatus() != 1) ? false : true)) {
            m15554J0().setVisibility(8);
        } else if (m5647l1.is_uploading() != 1) {
        } else {
            m15554J0().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        DialogC3392b dialogC3392b = this.f25031z;
        if (dialogC3392b != null) {
            dialogC3392b.dismiss();
        }
        C1474g.f6864a.m21703b(f25016v, C7603l.m1974k("系统相机拍照完成，resultCode=", Integer.valueOf(i2)));
        File file = new File(f25017w);
        if (i != 0 || i2 != -1) {
            file.deleteOnExit();
            return;
        }
        String path = file.getPath();
        C7603l.m1981d(path, "file.path");
        this.f25019B = path;
        this.f25028M = false;
        m5672G1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_short_video_publish);
        m15552L0(findViewById(R.id.toolbar));
        m5646m1();
        m5648k1();
        m5675D1();
    }
}
