package com.duoduo.ui.widgets;

import a.b.a.h0;
import android.os.Bundle;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.bean.SHARE_MEDIA;

/* compiled from: LoginDialog.java */
/* loaded from: classes.dex */
public class j extends d implements View.OnClickListener {
    private a G0;

    /* compiled from: LoginDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٍُّّّّّْٟٕٖٜٕٜٖٖ٘ٛٞٓٓٝٞٗٙٛٝٝٛٚٔٓٙٙٙ  reason: not valid java name and contains not printable characters */
        private static int m3765(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-829092403);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٍٍٍََُِِّّْْْْٕٛٞٓٚٙٝٛٛٗٔٝٗٚ٘ٔٝٙٙ  reason: not valid java name and contains not printable characters */
        private static String m3766(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6617));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43040));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31906));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(SHARE_MEDIA share_media);
    }

    /* renamed from: ًٌٌٌٌٍٍٍََََِِِّٕٜٜٕٕٜٕٜٟٔٓٓٓٙٗٓ٘ٛٙٙٗ٘ٙٗ  reason: not valid java name and contains not printable characters */
    private static String m3763(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44914));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48386));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61162));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍَََِّْْْْٜٖٟٜٟٜٜٖٖٕٙٙٓٙٝٛٔٓٙٓٙٙ٘ٙٚٝ  reason: not valid java name and contains not printable characters */
    private static int m3764(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 629440689;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.ui.widgets.d
    protected int F0() {
        return m3764(-826429158);
    }

    public void a(a aVar) {
        this.G0 = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SHARE_MEDIA share_media;
        if (view.getId() == R.id.iv_qq) {
            share_media = SHARE_MEDIA.QQ;
        } else {
            share_media = SHARE_MEDIA.WEIXIN;
        }
        a aVar = this.G0;
        if (aVar != null) {
            aVar.a(share_media);
        }
        E0();
    }

    @Override // com.duoduo.ui.widgets.d
    public void a(View view, @h0 Bundle bundle) {
        view.findViewById(R.id.iv_qq).setOnClickListener(this);
        view.findViewById(R.id.iv_wx).setOnClickListener(this);
        int f2 = d.e.b.a.f();
        if (f2 == 1) {
            view.findViewById(R.id.tv_prelogin_qq).setVisibility(0);
        } else if (f2 == 2) {
            view.findViewById(R.id.tv_prelogin_wx).setVisibility(0);
        }
    }
}
