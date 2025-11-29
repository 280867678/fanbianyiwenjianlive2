package com.duoduo.ui.video;

import android.support.v4.app.FragmentActivity;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.f;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.ClickableTextView;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.duoduo.util.u0.b;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.g.k;
import d.e.d.o;
import j.a.e.a.d;

/* compiled from: VideoCommentAdapter.java */
/* loaded from: classes.dex */
class c implements d.e.d.v0.a.c.a<Object>, View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4203b = "CommentAdapter";

    /* renamed from: a  reason: collision with root package name */
    private FragmentActivity f4204a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCommentAdapter.java */
    /* loaded from: classes.dex */
    public class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4205a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f4206b;

        a(int i2, v vVar) {
            this.f4205a = i2;
            this.f4206b = vVar;
        }

        /* renamed from: ًًٌٌٌٍُُُُِِِِِّّّْْْْٟٜٜٕٟٔٝٛٗٛٞٞٚٙ٘ٓٛ٘  reason: not valid java name and contains not printable characters */
        private static String m3213(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12257));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1277));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33536));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍُُِِّّْٟٟٖٟٕٜٖٖٖٖٕٟٖٟٜٜٞ٘ٓٔٙٛٞ٘ٝٙ٘٘  reason: not valid java name and contains not printable characters */
        private static int m3214(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 484022597;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            o.b(c.this.f4204a, this.f4206b);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f4205a);
            textPaint.setUnderlineText(false);
        }
    }

    public c(FragmentActivity fragmentActivity) {
        this.f4204a = fragmentActivity;
    }

    /* renamed from: ًًًًٌَُُُِِِّّّْْْْٖٕٖٜٟٕٕٜٖٙٔ٘٘ٔٝٝٙٚٝٔٔ  reason: not valid java name and contains not printable characters */
    private static int m3211(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1773556800;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌٌَََََُِِِّْْْٟٟٖٜٕٟٕٕٟٖٗٙ٘٘ٗ٘ٝٙٙ  reason: not valid java name and contains not printable characters */
    private static String m3212(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61265));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42780));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.v0.a.c.a
    public int a() {
        return m3211(1061961982);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.list_btn_zan) {
            int intValue = ((Integer) view.getTag()).intValue();
            RadioButton radioButton = (RadioButton) view;
            k a2 = k.a();
            String name = c.class.getName();
            if (!a2.e(name, "" + intValue)) {
                d.e.d.u0.c.b(c.class.getName(), intValue);
                radioButton.setChecked(true);
                int parseInt = Integer.parseInt("" + ((Object) radioButton.getText()));
                radioButton.setText("" + (parseInt + 1));
            }
        } else if (id == R.id.cmt_user_header) {
            f fVar = (f) view.getTag(R.id.tag);
            v vVar = new v();
            vVar.f3717a = fVar.f3623h;
            vVar.f3720d = fVar.f3625j;
            vVar.f3723g = fVar.f3626k;
            o.b(this.f4204a, vVar);
        }
    }

    @Override // d.e.d.v0.a.c.a
    public boolean a(Object obj, int i2) {
        return obj instanceof f;
    }

    @Override // d.e.d.v0.a.c.a
    public void a(d.e.d.v0.a.c.c cVar, Object obj, int i2) {
        a(cVar, (f) obj);
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v24, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r3v23, types: [android.app.Application, com.duoduo.dj.App] */
    private void a(d.e.d.v0.a.c.c cVar, f fVar) {
        RadioButton radioButton;
        ImageView imageView = (ImageView) cVar.c(R.id.cmt_user_header);
        TextView textView = (TextView) cVar.c(R.id.list_cmt_user_name);
        TextView textView2 = (TextView) cVar.c(R.id.list_cmt_time);
        TextView textView3 = (TextView) cVar.c(R.id.list_cmt_content);
        TextView textView4 = (TextView) cVar.c(R.id.list_reply_src_cmt_content);
        TextView textView5 = (TextView) cVar.c(R.id.list_cmt_user_location);
        ImageView imageView2 = (ImageView) cVar.c(R.id.cmt_user_vip_icon);
        RadioButton radioButton2 = (RadioButton) cVar.c(R.id.list_btn_zan);
        cVar.a(R.id.cmt_user_header, (View.OnClickListener) this);
        cVar.a(R.id.list_btn_zan, (View.OnClickListener) this);
        textView3.setTextColor(d.e().a(m3211(1061568774)));
        f fVar2 = fVar.m;
        int i2 = m3211(1061568771);
        if (fVar2 == null) {
            textView4.setVisibility(8);
            textView3.setText(fVar.f3617b);
            radioButton = radioButton2;
        } else {
            textView4.setTextColor(d.e().a(i2));
            textView4.setVisibility(0);
            textView3.setMovementMethod(ClickableTextView.a.getInstance());
            textView3.setFocusable(false);
            textView4.setMovementMethod(ClickableTextView.a.getInstance());
            textView4.setFocusable(false);
            StringBuilder sb = new StringBuilder();
            sb.append(k0.b(m3211(1062159130)));
            String intern = m3212("\uef11").intern();
            sb.append(intern);
            sb.append(fVar.m.f3625j.trim());
            String intern2 = m3212("\uef6b٠").intern();
            sb.append(intern2);
            sb.append(fVar.f3617b);
            SpannableString spannableString = new SpannableString(sb.toString());
            SpannableString spannableString2 = new SpannableString(fVar.m.f3625j.trim() + intern2 + fVar.m.f3617b);
            int color = App.d().getResources().getColor(m3211(1061568551));
            v vVar = new v();
            f fVar3 = fVar.m;
            radioButton = radioButton2;
            vVar.f3717a = fVar3.f3623h;
            vVar.f3720d = fVar3.f3625j;
            a aVar = new a(color, vVar);
            spannableString.setSpan(aVar, 2, (intern + fVar.m.f3625j.trim()).length() + 2, 17);
            spannableString2.setSpan(aVar, 0, fVar.m.f3625j.trim().length(), 17);
            textView4.setText(spannableString2);
            textView4.setVisibility(0);
            textView3.setText(spannableString);
        }
        boolean e2 = k0.e(fVar.f3626k);
        int i3 = m3211(1061699934);
        if (!e2) {
            b.c(fVar.a(), imageView, i3);
        } else {
            imageView.setImageResource(i3);
        }
        textView5.setVisibility(8);
        if (fVar.f3624i > 0) {
            imageView2.setVisibility(0);
            textView3.setTextColor(App.d().getResources().getColor(m3211(1061568780)));
        } else {
            imageView2.setVisibility(8);
            textView3.setTextColor(App.d().getResources().getColor(m3211(1061568771)));
        }
        imageView.setTag(R.id.tag, fVar);
        textView.setText(fVar.f3625j.trim());
        textView2.setText(t.f(fVar.f3618c));
        radioButton.setText("" + fVar.f3620e);
        radioButton.setTag(Integer.valueOf(fVar.f3616a));
        k a2 = k.a();
        String name = c.class.getName();
        if (a2.e(name, "" + fVar.f3616a)) {
            radioButton.setChecked(true);
            radioButton.setText("" + (fVar.f3620e + 1));
            return;
        }
        radioButton.setChecked(false);
    }
}
