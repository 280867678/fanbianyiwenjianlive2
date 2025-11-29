package com.duoduo.dj;

import android.app.Activity;
import android.os.Bundle;
import android.os.PowerManager;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.h;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.media.j;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.stub.StubApp;
import d.e.b.f.b0.f;
import d.e.b.g.d;
import d.e.b.g.n;
import d.e.b.g.q;
import d.e.c.c;
import i.b.a.o;
import java.util.List;

/* loaded from: classes.dex */
public class DrivingActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: i  reason: collision with root package name */
    private static final String f3831i = "Driving";

    /* renamed from: j  reason: collision with root package name */
    private static int f3832j = -1;

    /* renamed from: a  reason: collision with root package name */
    private ImageView f3833a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f3834b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f3835c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f3836d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f3837e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f3838f;

    /* renamed from: g  reason: collision with root package name */
    private r f3839g;

    /* renamed from: h  reason: collision with root package name */
    private PowerManager.WakeLock f3840h;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3841a = new int[j.values().length];

        static {
            try {
                f3841a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3841a[j.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3841a[j.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3841a[j.PREPARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3841a[j.SEEKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3841a[j.BUFFERING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3841a[j.COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }

        /* renamed from: ًًًٌٌٌٌٍََُُِِّّْٜٜٟٕٜٜٖٝٚٚٙ٘ٚٓٙٔٔ٘ٔٔٙٗٝ  reason: not valid java name and contains not printable characters */
        private static String m2699(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23754));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32319));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26471));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌَُُُّّّّْْْٜٕٕٜٕٕٖٖٕٖٝٞٓ٘ٞٞ٘ٙٞٝٞٙٚٝٗ  reason: not valid java name and contains not printable characters */
        private static int m2700(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1266855502;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    static {
        StubApp.interface11(4884);
    }

    private void a() {
        findViewById((int) R.id.iv_vehicle_mounted_cancel).setOnClickListener(this);
        findViewById((int) R.id.iv_vehicle_mounted_next).setOnClickListener(this);
        findViewById((int) R.id.iv_vehicle_mounted_pre).setOnClickListener(this);
        this.f3834b = (ImageView) findViewById((int) R.id.iv_vehicle_mounted_collect);
        this.f3833a = (ImageView) findViewById((int) R.id.iv_vehicle_mounted_play);
        this.f3836d = (ImageView) findViewById((int) R.id.iv_vehicle_mounted_local);
        this.f3835c = (ImageView) findViewById((int) R.id.iv_vehicle_mounted_download);
        this.f3837e = (TextView) findViewById((int) R.id.tv_vehicle_mounted_title);
        this.f3838f = (TextView) findViewById((int) R.id.tv_vehicle_mounted_author);
        this.f3834b.setOnClickListener(this);
        this.f3833a.setOnClickListener(this);
        this.f3835c.setOnClickListener(this);
        this.f3836d.setOnClickListener(this);
    }

    private boolean b() {
        List<h> a2 = c.e().a();
        if (!(a2 == null || a2.size() == 0)) {
            for (int i2 = 0; i2 < a2.size(); i2++) {
                h d2 = c.e().d(a2.get(i2).a());
                if (p.p(d2.f3637g)) {
                    e.x().a(c.a(a2), d2.f3631a.f3687a);
                    d.e.b.a.CUR_SRC = m2698("ꛫꤎ艸ﾉꛆꤒ艶").intern();
                    f3832j = 1;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean c() {
        List<r> b2 = n.h().b();
        if (b2 == null || b2.size() <= 0) {
            return false;
        }
        d.e.d.u0.c.a((Activity) this, "", b2, 0, m2698("ꛫꤎ艸ﾉꛆꤒ艶").intern(), m2698("ꛫꤎ艸ﾉꛆꤒ艶").intern());
        f3832j = 0;
        return true;
    }

    private void d() {
        this.f3839g = e.x().m();
        r rVar = this.f3839g;
        if (rVar != null) {
            if (!k0.e(rVar.f3688b)) {
                this.f3837e.setText(this.f3839g.f3688b);
            }
            if (!k0.e(this.f3839g.f3691e)) {
                this.f3838f.setText(this.f3839g.f3691e);
            }
            if (this.f3839g.f3687a <= 0) {
                return;
            }
            if (!d.c().c(this.f3839g.f3687a)) {
                this.f3834b.setImageResource(m2697(-1780290655));
            } else {
                this.f3834b.setImageResource(m2697(-1780290650));
            }
        }
    }

    /* renamed from: ًٌٌٍٍٍَََِِِّّّْٜٟٖٖٜٟٖٕٜٓٗ٘ٔٔٗ٘ٔٗٛٚٚٝٚٔ  reason: not valid java name and contains not printable characters */
    private static int m2697(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-583623190);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍُِّّْْْٟٖٕٕٖٜٟٞٔٞٗٝ٘ٞٔٔٔٛٗٔٞٚ٘ٝٓٚ  reason: not valid java name and contains not printable characters */
    private static String m2698(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42671));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43388));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33297));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_vehicle_mounted_cancel /* 2131296747 */:
                finish();
                return;
            case R.id.iv_vehicle_mounted_collect /* 2131296748 */:
                if (q.k().f8059c == null) {
                    n0.a(m2698("ⵘ\uf834\uf46aꂪ").intern());
                    return;
                }
                r rVar = this.f3839g;
                if (rVar == null || rVar.f3687a <= 0) {
                    n0.a(k0.b(m2697(-1780094568)));
                    return;
                } else if (!d.c().c(this.f3839g.f3687a)) {
                    r rVar2 = this.f3839g;
                    String valueOf = String.valueOf(d.e.b.a.CUR_SRC_TYPE);
                    String intern = m2698("ꛫꤎ艸ﾉꛆꤒ艶").intern();
                    d.e.d.u0.c.a(rVar2, valueOf, intern, intern);
                    this.f3834b.setImageResource(m2697(-1780290650));
                    return;
                } else {
                    d.e.d.u0.c.c(this.f3839g.f3687a);
                    this.f3834b.setImageResource(m2697(-1780290655));
                    return;
                }
            case R.id.iv_vehicle_mounted_download /* 2131296749 */:
                if (f3832j != 1) {
                    if (b()) {
                        this.f3835c.setImageResource(m2697(-1780290649));
                        this.f3836d.setImageResource(m2697(-1780290629));
                        return;
                    }
                    n0.a(m2698("쀭천찚炂췣쾎퇾넚숂챂").intern());
                    return;
                }
                return;
            case R.id.iv_vehicle_mounted_icon /* 2131296750 */:
            default:
                return;
            case R.id.iv_vehicle_mounted_local /* 2131296751 */:
                if (f3832j != 0) {
                    if (c()) {
                        this.f3836d.setImageResource(m2697(-1780290630));
                        this.f3835c.setImageResource(m2697(-1780290652));
                        return;
                    }
                    n0.a(m2698("쀭천\ue53d꣏췣쾎퇾넚숂챂").intern());
                    return;
                }
                return;
            case R.id.iv_vehicle_mounted_next /* 2131296752 */:
                e.x().s();
                return;
            case R.id.iv_vehicle_mounted_play /* 2131296753 */:
                e.x().v();
                return;
            case R.id.iv_vehicle_mounted_pre /* 2131296754 */:
                e.x().w();
                return;
        }
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
        i.b.a.c.e().g(this);
        DrivingActivity.super.onDestroy();
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(f fVar) {
        switch (a.f3841a[fVar.f7831b.ordinal()]) {
            case 1:
                this.f3833a.setSelected(true);
                return;
            case 2:
            case 3:
                this.f3833a.setSelected(false);
                return;
            case 4:
                this.f3833a.setSelected(false);
                d();
                return;
            case 5:
            case 6:
            case 7:
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        DrivingActivity.super.onPause();
        PowerManager.WakeLock wakeLock = this.f3840h;
        if (wakeLock != null) {
            wakeLock.release();
        }
        o0.a((Activity) this);
        o0.b(m2698("ꛫꤎ艸ﾉꛆꤒ艶ﾾꛌ꤈艸ﾉꛆ꤈艨").intern());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        DrivingActivity.super.onResume();
        PowerManager powerManager = (PowerManager) getSystemService(m2698("ꛟꤓ艦ﾚꛝ").intern());
        if (powerManager != null) {
            this.f3840h = powerManager.newWakeLock(26, m2698("ꛫꤎ艸ﾉꛆꤒ艶").intern());
            this.f3840h.setReferenceCounted(false);
            this.f3840h.acquire();
        }
        o0.b((Activity) this);
        o0.c(m2698("ꛫꤎ艸ﾉꛆꤒ艶ﾾꛌ꤈艸ﾉꛆ꤈艨").intern());
    }
}
