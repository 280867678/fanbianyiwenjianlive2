package com.duoduo.ui.widgets;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.DialogFragment;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.dj.WebViewActivity;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PermissionTipsDialog.java */
/* loaded from: classes.dex */
public class m extends DialogFragment {

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f4706b;

    /* renamed from: c  reason: collision with root package name */
    protected e f4707c;

    /* renamed from: d  reason: collision with root package name */
    protected TextView f4708d;

    /* renamed from: e  reason: collision with root package name */
    protected LinearLayout f4709e;

    /* renamed from: a  reason: collision with root package name */
    private List<String> f4705a = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private SpannableStringBuilder f4710f = null;

    /* compiled from: PermissionTipsDialog.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ٌٍَََََِِِّّٟٖٖٜٕٖٕٜٗٗٓٗٔٔٞٓٝٚٚٓٛٛٓٚٝٞٚٛ  reason: not valid java name and contains not printable characters */
        private static String m3803(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47598));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31302));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46397));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍََُُُِِّْْٕٕٖٜٕٟٖٕٜٜٙٛٚٛٝٛ٘ٙٛ٘ٞٛٝٚ٘  reason: not valid java name and contains not printable characters */
        private static int m3804(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-875104350);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n0.a(k0.b(m3804(-575823782)));
        }
    }

    /* compiled from: PermissionTipsDialog.java */
    /* loaded from: classes.dex */
    class b extends ClickableSpan {
        b() {
        }

        /* renamed from: ًًًًًٌٍٍٍََََّّّّْْٕٟٖٕٕٖٖٗٞٔٙٙٔٙٓٝٔٙٓٝ٘  reason: not valid java name and contains not printable characters */
        private static int m3805(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-643100859);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍََِِِّّْْْٟٕٕٕٕٜٟٖٕٛٝٞٙٚٚ٘ٗٙٗٓٝٛٚٞٚٝٞ  reason: not valid java name and contains not printable characters */
        private static String m3806(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45482));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35607));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44024));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@g0 View view) {
            WebViewActivity.a(m.this.getActivity(), m3806("쒂\ue920\uf8b7瑑").intern(), m3806("뇂譣\uab8cﾏ놐謸ꯗﾈ뇝譠ꯖﾛ뇀譳\uab8dﾐ뇎譢\uab97\uffd1뇉譸\uab95\uffd0뇉譸\uab96ﾋ뇏譹\uab8c\uffd0뇙譲\uab8aﾉ뇃譴\uab9dﾠ뇚譸\uab94ﾖ뇉譮\uaba7ﾛ뇀謹\uab90ﾋ뇇譻").intern());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(Color.parseColor(m3806("놉謥\uab99ￆ놚譳ꯏ").intern()));
            textPaint.setUnderlineText(true);
        }
    }

    /* compiled from: PermissionTipsDialog.java */
    /* loaded from: classes.dex */
    class c extends ClickableSpan {
        c() {
        }

        /* renamed from: ًًًٍٍٍٍَُُُُِِِِّّْٖٕٜٕٟٗٝٛٓٙٗٚٞٞٞٓٛٛ٘ٙٝ  reason: not valid java name and contains not printable characters */
        private static String m3807(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43574));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31782));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37825));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍَُِِِِْْْٕٜٟٖٕٟٕٕٕٟٙٚ٘ٔٙٞٗٙٛٞ٘ٚٚ٘ٚٗ  reason: not valid java name and contains not printable characters */
        private static int m3808(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1791416175);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@g0 View view) {
            Activity activity = m.this.getActivity();
            String b2 = k0.b(m3808(-291597314));
            WebViewActivity.a(activity, b2, d.e.b.a.d() + m3807("ꨙ籅鎮ﾑꩂ籃鎯ﾋꨙ籖鎳ﾖꩀ籇鎵ﾚꩩ籖鎮ﾓ꩟籅鎸ﾠ꩒籌鏯ﾏ꩞籖").intern());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(Color.parseColor(m3807("ꨕ簔鎠ￆꨆ籂鏶").intern()));
            textPaint.setUnderlineText(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionTipsDialog.java */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        /* renamed from: ًًًًٌٌٍٍٍُِِّّْْْْٖٖٖٟٜٟٜٛٞٙٙٔٝٗٓٙٔٙٙٗٞٓ  reason: not valid java name and contains not printable characters */
        private static int m3809(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2001609647);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍُِِِِِّّْٜٕٕٕٕٖٖٕٖٜٛٔ٘ٞٔٗ٘ٓٗٚٞٔٛٙٛٞٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3810(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56238));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49163));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1323));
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
            e eVar = m.this.f4707c;
            if (eVar != null) {
                eVar.a();
            }
            m.this.a();
        }
    }

    /* compiled from: PermissionTipsDialog.java */
    /* loaded from: classes.dex */
    public interface e {
        /* renamed from: ًًًٌٌٍٍَُُّّّّّّْْْٕٜٛٞٚٝٔٝ٘ٝٔٓٚٝ٘ٛٔٞٛٝٝ  reason: not valid java name and contains not printable characters */
        private static int m3811(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1747429415;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍَُُُِِِّْْْٟٟٕٖٖٜٟٟ٘ٞٔٚٞٓٛ٘ٓٛٝٓٙٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3812(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46445));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53915));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4523));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void onCancel();
    }

    /* renamed from: ًًٌٌٌٌٌٍٍُُُُُُُّْٜٕٕٕٟٖٕٟٜٚٙٚ٘٘ٙٙٓٛٙٓٙٛ  reason: not valid java name and contains not printable characters */
    private static int m3801(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1517927380;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍَُُُُِّْْْْٖٟٕٕٖٟٟٛٔٚ٘ٙٓٝٝٝٞٔٝٓٚٞٚٛ  reason: not valid java name and contains not printable characters */
    private static String m3802(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49801));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27273));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17123));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(e eVar) {
        this.f4707c = eVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    public void b() {
        InputMethodManager inputMethodManager;
        if (!(this.f4708d == null || (inputMethodManager = (InputMethodManager) App.d().getSystemService(m3802("신櫧䊓ﾊ싽櫖䊎ﾚ싽櫡䊌ﾛ").intern())) == null)) {
            inputMethodManager.hideSoftInputFromWindow(this.f4708d.getWindowToken(), 0);
        }
        dismiss();
    }

    protected int c() {
        return m3801(-1411853197);
    }

    protected void d() {
        this.f4708d.setOnClickListener(new d());
    }

    public void e() {
        String str = com.duoduo.util.b.UMENG_CHANNEL;
        String intern = m3802("싘櫘").intern();
        String intern2 = intern.equals(str) ? m3802("吙ፈം龐嗗㒱팮百㶅\ue17e≋굞鵌\u245d㰥槺䥲櫍䊩ꛥ鮓媃푳蘾\ua7b6ᇟ狨쿾\uf283ᾡ⃔결䤧媂뷯轆鍲ዧ\u1979瞗ꒇਡᛯ黰䥬ﰙ㬢髀맟媋").intern() : m3802("吙ፈം龐嗗㒱팮百㶅\ue17e≋굞鵌\u245d㰥槺䥲櫍䊩ꛥ鮓媃푳蘾\ua7b6ᇟ狨ó눰㭲㪍ꑥ䫡ಇ≋꯳ꎆ\ue16c푳蘾\ua7b6ᇟ狡").intern();
        b bVar = new b();
        c cVar = new c();
        this.f4710f = new SpannableStringBuilder(intern2);
        this.f4710f.setSpan(cVar, 21, 27, 33);
        if (intern.equals(com.duoduo.util.b.UMENG_CHANNEL)) {
            this.f4710f.setSpan(bVar, 28, 34, 33);
        }
    }

    @Override // android.app.Fragment
    @h0
    public View onCreateView(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        super.onCreate(bundle);
        if (!(getDialog() == null || getDialog().getWindow() == null)) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        return layoutInflater.inflate(c(), viewGroup, false);
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, @h0 Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f4708d = (TextView) view.findViewById(R.id.btn_ok);
        d();
        this.f4709e = (LinearLayout) view.findViewById(R.id.layout_content);
        for (int i2 = 0; i2 < this.f4705a.size(); i2++) {
            View inflate = LayoutInflater.from(getActivity()).inflate(m3801(-1411853187), (ViewGroup) this.f4709e, false);
            ((TextView) inflate.findViewById(R.id.tv_name)).setText(this.f4705a.get(i2));
            a((TextView) inflate.findViewById(R.id.tv_purpose), (ImageView) inflate.findViewById(R.id.iv_icon), this.f4705a.get(i2));
            this.f4709e.addView(inflate);
        }
        if (this.f4710f != null) {
            TextView textView = (TextView) view.findViewById(R.id.tv_privacy_link);
            textView.setVisibility(0);
            textView.setText(this.f4710f);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            View findViewById = view.findViewById(R.id.iv_close);
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new a());
        }
    }

    private void a(TextView textView, ImageView imageView, String str) {
        String str2;
        if (k0.b(m3801(-1411655993)).equals(str)) {
            str2 = k0.b(m3801(-1411655969));
            imageView.setImageResource(m3801(-1411590605));
        } else if (k0.b(m3801(-1411655994)).equals(str)) {
            str2 = k0.b(m3801(-1411655970));
            imageView.setImageResource(m3801(-1411590606));
        } else if (k0.b(m3801(-1411655974)).equals(str)) {
            str2 = k0.b(m3801(-1411655971));
            imageView.setImageResource(m3801(-1411590607));
        } else {
            str2 = null;
        }
        Map<String, String> map = this.f4706b;
        if (map != null && map.containsKey(str)) {
            str2 = this.f4706b.get(str);
        }
        textView.setText(str2);
    }

    public void a(List<String> list) {
        if (list != null) {
            this.f4705a.addAll(list);
        }
    }

    public void a(Map<String, String> map) {
        this.f4706b = map;
    }

    protected void a() {
        b();
    }
}
