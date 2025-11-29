package com.duoduo.ui.widgets;

import a.b.a.h0;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.k;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: PrivacyPolicyDialog.java */
/* loaded from: classes.dex */
public class n extends k {
    protected b s0;
    protected TextView t0;
    protected TextView u0;
    protected TextView v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivacyPolicyDialog.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ًًًٌٌٌُُِّّٜٕٖٜٜٖٕٜٖٜٜٗٓٓ٘ٚ٘ٞٞٝٙٞٔٚٙٗٓٗٞ  reason: not valid java name and contains not printable characters */
        private static int m3815(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-706292109);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌََُِِِّّْْْٟٟٖٖٟٕٕٖٞ٘ٓٔ٘٘ٗٗٗٓٞٚٞٗٗٛ  reason: not valid java name and contains not printable characters */
        private static String m3816(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62908));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19485));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9361));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b bVar = n.this.s0;
            if (bVar != null) {
                bVar.a();
            }
            n.this.D0();
        }
    }

    /* compiled from: PrivacyPolicyDialog.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًٌٍٍُُُُُِِْْٕٕٟٕٕٖٟٙٔٝٚٗٝٝٞٙٚٞٗٛٔٚٛٚٚٔٞ  reason: not valid java name and contains not printable characters */
        private static String m3817(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17590));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12571));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36891));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍَََِِِِّْٜٖٟٟٖٖٖٟٞٛٞٛٞٝٓٞٙٓٓٙٔٗٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3818(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 160961892;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void onCancel();
    }

    /* renamed from: ًًٌٌٍٍٍََََُُّّّْٟٖٖٜٕٔٔٙٗٗٝٗٚٚٔٓٗٛٗٔٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m3813(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1509731197;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍَََُُِِّّْْٟٖٟٜٟٖٕٜٖ٘ٚٞٓٗٞٛٙٔ٘ٞٚٓٚ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m3814(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16088));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23328));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61159));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected void D0() {
        E0();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public void E0() {
        InputMethodManager inputMethodManager;
        if (!(this.t0 == null || (inputMethodManager = (InputMethodManager) App.d().getSystemService(m3814("㺱孎\uee97ﾊ㺬孿\uee8aﾚ㺬孈\uee88ﾛ").intern())) == null)) {
            inputMethodManager.hideSoftInputFromWindow(this.t0.getWindowToken(), 0);
        }
        x0();
    }

    protected int F0() {
        return m3813(40992213);
    }

    protected void G0() {
        this.t0.setOnClickListener(new a());
    }

    public void a(b bVar) {
        this.s0 = bVar;
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        n.super.c(bundle);
        if (!(z0() == null || z0().getWindow() == null)) {
            z0().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        return layoutInflater.inflate(F0(), viewGroup, false);
    }

    public void a(View view, @h0 Bundle bundle) {
        n.super.a(view, bundle);
        this.t0 = (TextView) view.findViewById(R.id.btn_positive);
        this.u0 = (TextView) view.findViewById(R.id.btn_negative);
        G0();
        this.v0 = (TextView) view.findViewById(R.id.tv_content);
        this.v0.setText(Html.fromHtml(m3814("㻤孈\uee93ﾒ㺴嬞\ueedbﾝ㺷孄\uee9e\uffc1㻤子\ueed9\uffd9㺶孂\uee94ﾏ㻣嬆\uee89ﾝ㺫子\ueedc\uffd9㺶孂\uee94ﾏ㻣嬆\uee89ﾝ㺫子\ueedc黠닺㮈ꄆ넄悮ᔫ憚낀䯰孤\ueeadꛥ柂孡\ueeb7ﾯ㻤嬏\uee97\uffc1㻤子\ueed9\uffd9㺶孂\uee94ﾏ㻣嬆\uee89ﾝ㺫子\ueedc\uffd9㺶孂\uee94ﾏ㻣嬆\uee89ﾝ㺫子\ueedc鷮瀴㛑餂뇕灢ᓁ躈ꐆ幰\udb2c擧襻꼕튡軀ó烘ⷔ缠갩烽㌜顣ꑶ澰ᓽ豃鱕孥㱅ꄺ楣幰ⶤꃍ녅焹㭏땮꺗\u0eda㰊逨齗䡜㢨覤ó峉ᗌꃪ냥櫉ᗛꆲ蓓烑㺙贷끤幰ⶤꃍ녅焹㭏\udee5齗槰ᑟ鯏ﾻ㺒Ⱥ럽ﾾ㺈孰謑ó峉ᗌ秧百幰㢨覤넚烓ᓁ躈\uab73妛쵰ᇽￃ㺫孔\uee95ﾐ㺶孇\ueed9꒧湰嬜\ueec8ﾌ㺬孒\uee88ﾑ㺿嬞컳\udfeb斀ஈ覤榯䯰ᖮ釴꒧喔㷒\ueec8꤁䲟嬏朡杮䖑ᓁ躈쿽㻤孓\uee93ﾍ㺷孎\uee80\uffc1땦ȧꄆ龐㻤嬏\uee94ﾋ㺪孏\uee89ﾘ㻦笴컳螑敂킞럠ﾶ㺜\u2069ꄆ龐쇔ےꄺ琾돾\u08d7颜ꂪ䡜©뾏\u9fd8\u0eda㤱ꀋ瀧꧘튡浐갩幰ⶤ\ueedbﾌ㺬孒\uee88ﾑ㺿嬞ꆪ肑焹㭏\ueedb\uffd0㺫孔\uee95ﾐ㺶孇\ueed9ó孡ᒟ蹏녹뜻㥠맏꠱惚ⶤ鲞綍姕ঁᇫ꙽烕༬迨複澫㢨覤ó瀽ᔪ觪굞姑\u08cf渚騟刍ぃ냟낀䯰欢\ueedb\uffd0㺨嬞\ueedbﾏ㻦嬆\uee89ﾝ㺫子\ueedc\uffd9㺶孂\uee94ﾏ㻣嬆\uee89ﾝ㺫子\ueedc\uffd9㺶孂\uee94ﾏ㻣嬜\uee94ﾋ㺪孏\uee89ﾘ㻦탗ꆇ꣗熧⸈\ueea3ﾵ柂Ⱥ\ueea6ﾯ㺈७敃裠\ua8dd탛賶갇敔㹔顣ￃ㺾孏\uee89ﾋ㻸孃\uee88ﾓ㺷孒\ueeda\uffdd㺪孅\uee83\uffdd㻦欪\ueea3ﾵ柂Ⱥ\ueea6ﾯ㺈⸈賐楯䜙㸟閱쿴㻤嬏\uee81ﾐ㺶孔\ueed9ￃ㻷孓\uee93ﾍ㺷孎\uee80\uffc1㻰\u2b99뼜欁嵽嬉ᇫꆉ䚶킄뫫黰\u0edaʢ蹏꯳志ꐬ攐轆漣笼뫫黰ễР뜬낀䯰孡\ueeb7ﾯ㻤嬏\uee97\uffc1㻤嬏\uee85ﾐ㺼孙\ueed9ￃ㻷孈\uee93ﾒ㺴嬞").intern()));
    }
}
