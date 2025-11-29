package com.ali.auth.third.ui.iv;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.widget.Button;
import com.ali.auth.third.ui.R;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class CountDownButton extends Button {

    /* renamed from: a  reason: collision with root package name */
    private b f1178a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1179b;
    protected a mCountListener;
    protected int mGetCodeTitleRes;
    protected int mTickTitleRes;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًٌٌٌٍٍٍَََُِّّْٜٕٖٜٟٟٕٜٔٚٗٛٝٔٙٝٔٓٚٔٙٓٝٓٞ  reason: not valid java name and contains not printable characters */
        private static int m442(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2122120746);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍُُِِّٕٟٖٟٜٜٔٚٙٚٝٞٓٔ٘ٝٗٓٚٝ٘ٔٚ٘ٛٓ٘ٙ٘٘  reason: not valid java name and contains not printable characters */
        private static String m443(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37304));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2248));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55307));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(long j2);
    }

    /* loaded from: classes.dex */
    private class b extends CountDownTimer {
        b(long j2, long j3) {
            super(j2, j3);
        }

        /* renamed from: ًًٌٍٍَُِِّْْْٕٟٜٟٜٖٕٟٖٝٝٔٙٓٓٗٚٝٗٝٛ٘ٗٞٛ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m444(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3103));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32162));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27503));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍٍَِّّْٜٖٟٕٜٝٓٝ٘ٞٓٓٓٞ٘ٝٗ٘ٔٚٙٔ٘ٔٚٛٗ  reason: not valid java name and contains not printable characters */
        private static int m445(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-443261358);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            int i2;
            Context context;
            CountDownButton countDownButton = CountDownButton.this;
            if (countDownButton.mGetCodeTitleRes != 0) {
                context = countDownButton.getContext();
                i2 = CountDownButton.this.mGetCodeTitleRes;
            } else {
                context = countDownButton.getContext();
                i2 = R.string.ali_auth_verification_reGetCode;
            }
            countDownButton.setText(context.getString(i2));
            CountDownButton.this.setEnabled(true);
            CountDownButton.this.f1179b = false;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            String str;
            long j3 = (j2 / 1000) + 1;
            CountDownButton countDownButton = CountDownButton.this;
            if (countDownButton.mTickTitleRes != 0) {
                str = countDownButton.getResources().getString(CountDownButton.this.mTickTitleRes, String.valueOf(j3));
            } else {
                str = String.valueOf(j3) + CountDownButton.this.getContext().getString(R.string.ali_auth_verification_reGetCode);
            }
            countDownButton.setText(str);
            CountDownButton.this.setEnabled(false);
            a aVar = CountDownButton.this.mCountListener;
            if (aVar != null) {
                aVar.a(j2);
            }
        }
    }

    public CountDownButton(Context context) {
        super(context);
        this.f1179b = false;
        this.f1179b = false;
    }

    public CountDownButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1179b = false;
        this.f1179b = false;
    }

    /* renamed from: ًًًًٌٌٌََُُُُِِّّْْٜٕٖٞٚٗٚٚٝٚٙٗ٘ٛٗٗٔٛٞٙٙ  reason: not valid java name and contains not printable characters */
    private static String m440(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 863));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 283));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9900));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌَُُُُِِّّّْْٟٕٖٟٕٜٖٖٖٖٚ٘ٗٚ٘ٚٚٞٗٓٞٞ٘ٗ٘  reason: not valid java name and contains not printable characters */
    private static int m441(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1058046757;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void cancelCountDown() {
        b bVar = this.f1178a;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f1179b = false;
    }

    public boolean isCountDowning() {
        return this.f1179b;
    }

    public void setGetCodeTitle(int i2) {
        this.mGetCodeTitleRes = i2;
    }

    public void setTickListener(a aVar) {
        this.mCountListener = aVar;
    }

    public void setTickTitleRes(int i2) {
        this.mTickTitleRes = i2;
    }

    public void startCountDown(long j2, long j3) {
        this.f1178a = new b(j2, j3);
        this.f1178a.start();
        this.f1179b = true;
    }
}
