package com.duoduo.ui.widgets;

import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.SoftReference;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: CountdownDialog.java */
/* loaded from: classes.dex */
public class e extends d {
    protected Timer G0;
    protected int H0 = 0;
    protected int I0 = 0;
    protected SoftReference<TextView> J0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountdownDialog.java */
    /* loaded from: classes.dex */
    public class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f4651a;

        /* compiled from: CountdownDialog.java */
        /* renamed from: com.duoduo.ui.widgets.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0106a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f4653a;

            RunnableC0106a(int i2) {
                this.f4653a = i2;
            }

            /* renamed from: ًًًًٌٌَََُُِِّّّٟٕٕٖٖٜٜٟٜٜٓٛٓٔٔٛٛٓٗ٘ٔٝ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m3741(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-500716407);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍَُِِِِّٖٕٜٖٕٕٖٕٜٖٞٔٞٓٞ٘ٛ٘ٔٝٛٚٙٝٚٗٗٓٚ  reason: not valid java name and contains not printable characters */
            private static String m3742(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 49409));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47904));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 58161));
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
                TextView textView;
                SoftReference<TextView> softReference = e.this.J0;
                if (softReference != null && (textView = softReference.get()) != null) {
                    textView.setText(e.this.B0 + m3742("섩").intern() + this.f4653a + m3742("셒묉").intern());
                }
            }
        }

        a(TextView textView) {
            this.f4651a = textView;
        }

        /* renamed from: ًًًٌٌٌٍٍٍَِّّْْْٖٕٜٕٟٕٕٖ٘ٗٚٙٓ٘ٝٞٛٞٞٙٚٛٔٔ  reason: not valid java name and contains not printable characters */
        private static String m3739(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9180));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42080));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47496));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍُُِِِّْْْٖٟٖٜٖٟٟٟٟٜٞٚٙٓ٘ٔٞٔٞٝٛٛٝٙ  reason: not valid java name and contains not printable characters */
        private static int m3740(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-64036568);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            e eVar;
            eVar.I0--;
            this.f4651a.post(new RunnableC0106a(e.this.I0));
            e eVar2 = e.this;
            if (eVar2.I0 <= 0) {
                eVar2.I0();
                e.this.G0.cancel();
                e.this.G0 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountdownDialog.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        /* renamed from: ٍٍٍََُّْْْْٖٟٖٟٖٕٞٞٝٚٚٔٗٗٚٗ٘ٗٛٛٔٓٔٔٚٔٝٝٛ  reason: not valid java name and contains not printable characters */
        private static int m3743(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1843660510);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَََُُُُِِِّْْْٖٜٟٕٖٜٜٜٕٞٛ٘٘ٙٝ٘ٚٔٗٚٚٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3744(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52037));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2452));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14402));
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
            e eVar = e.this;
            int i2 = eVar.D0;
            if (i2 == 0) {
                eVar.t0.setTextColor(eVar.x().getColor(m3743(1562649244)));
            } else {
                eVar.t0.setTextColor(i2);
            }
            e eVar2 = e.this;
            eVar2.t0.setText(eVar2.B0);
            e.this.t0.setEnabled(true);
        }
    }

    /* renamed from: ًٌٌٌٍََُُِّّّّْٖٕٟٟٜٜٖٟ٘ٓ٘ٛٝٝٗٗٚٔٝٝٚٔٗٛٓ  reason: not valid java name and contains not printable characters */
    private static String m3737(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49561));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24576));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46102));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍَََِِْْٕٜٖٜٜٜٞٝٛ٘ٙٗٓٔٛ٘ٓٞ٘ٝٗٛٗٞٗٓٙٝٔٓ  reason: not valid java name and contains not printable characters */
    private static int m3738(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-201581244);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.ui.widgets.d
    public void E0() {
        super.E0();
        Timer timer = this.G0;
        if (timer != null) {
            timer.cancel();
            this.G0 = null;
        }
    }

    protected void I0() {
        this.t0.post(new b());
    }

    protected boolean a(TextView textView) {
        this.J0 = new SoftReference<>(textView);
        if (this.G0 != null || textView == null) {
            return false;
        }
        this.I0 = this.H0;
        this.G0 = new Timer();
        this.G0.schedule(new a(textView), 0L, 1000L);
        return true;
    }

    @Override // com.duoduo.ui.widgets.d
    public void g0() {
        super.g0();
        this.t0.setTextColor(x().getColor(m3738(994198582)));
        this.t0.setEnabled(false);
        a(this.t0);
    }

    public void h(int i2) {
        this.H0 = i2;
    }
}
