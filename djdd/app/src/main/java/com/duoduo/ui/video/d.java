package com.duoduo.ui.video;

import android.support.v4.app.FragmentActivity;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.f;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.ClickableTextView;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.g.k;
import d.e.b.g.q;
import d.e.d.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CommentListAdapter.java */
/* loaded from: classes.dex */
public class d extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private List<f> f4208a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private FragmentActivity f4209b;

    /* renamed from: c  reason: collision with root package name */
    private Runnable f4210c;

    /* compiled from: CommentListAdapter.java */
    /* loaded from: classes.dex */
    class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4211a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f4212b;

        a(int i2, v vVar) {
            this.f4211a = i2;
            this.f4212b = vVar;
        }

        /* renamed from: ًًًًٌٌٌٍَََُُُّّْْٟٜٜٓٞٞٔٝٛٓٚٛٚٞٚٛٞٗٝٔٛٙ  reason: not valid java name and contains not printable characters */
        private static String m3217(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17543));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12440));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15004));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍََُِّْٟٖٟٕٕٖٔٛٚٚٔٛٗ٘ٓٓٙٓٞٙٚٚٚٚٚٚٗٞٓٛٓ  reason: not valid java name and contains not printable characters */
        private static int m3218(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1502535793;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (d.this.f4210c != null) {
                d.this.f4210c.run();
            }
            o.b(d.this.f4209b, this.f4212b);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f4211a);
            textPaint.setUnderlineText(false);
        }
    }

    /* compiled from: CommentListAdapter.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f4214a;

        b(v vVar) {
            this.f4214a = vVar;
        }

        /* renamed from: ٌٌٌٌٍٍَََُُُِِِّّّّّٟٟٟٕٓ٘ٚٗٛٓٝٗ٘ٛٙٓٓٞ٘٘  reason: not valid java name and contains not printable characters */
        private static int m3219(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 727044444;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍَََِِِِْٖٖٖٟٟٜٖٜٝٔٙٓٞٙٙٗٗ٘ٛٓٝٞٓٓٚ٘ٗٞ  reason: not valid java name and contains not printable characters */
        private static String m3220(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47059));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44173));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64488));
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
            if (d.this.f4210c != null) {
                d.this.f4210c.run();
            }
            o.b(d.this.f4209b, this.f4214a);
        }
    }

    /* compiled from: CommentListAdapter.java */
    /* loaded from: classes.dex */
    private class c {

        /* renamed from: a  reason: collision with root package name */
        ImageView f4216a;

        /* renamed from: b  reason: collision with root package name */
        TextView f4217b;

        /* renamed from: c  reason: collision with root package name */
        TextView f4218c;

        /* renamed from: d  reason: collision with root package name */
        TextView f4219d;

        /* renamed from: e  reason: collision with root package name */
        TextView f4220e;

        /* renamed from: f  reason: collision with root package name */
        TextView f4221f;

        /* renamed from: g  reason: collision with root package name */
        ImageView f4222g;

        /* renamed from: h  reason: collision with root package name */
        RadioButton f4223h;

        private c() {
        }

        /* renamed from: ًًٌٌٌٌٌٌٍٍَََََِّّّْٕٖٜٜٟٕٟٖٜٖٓٞٛٙٝٗٚٞٛٗ  reason: not valid java name and contains not printable characters */
        private static int m3221(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1558658259;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًََُُُِِِِِّّّْْْٜٖٜٕٖٕٕٗٓٝٓٙٚٗٓٙٝ٘ٚٛٝٔٗ  reason: not valid java name and contains not printable characters */
        private static String m3222(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10025));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5214));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41697));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* synthetic */ c(d dVar, a aVar) {
            this();
        }
    }

    public d(FragmentActivity fragmentActivity) {
        this.f4209b = fragmentActivity;
    }

    /* renamed from: ًٌٌٌٌٍََُُِِّّّّْْْْٖٖٕٜٖٜٟٝٞٞٝٞ٘ٗٚٔٗٚٛٛ  reason: not valid java name and contains not printable characters */
    private static String m3215(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16711));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22456));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60929));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍٍُِِِِْْٖٕٖٜٜٟٕٖٕٕٖٖٙٓٝٚٗٚٛٗٞٗٛٝٞٗٓ٘ٓٓ  reason: not valid java name and contains not printable characters */
    private static int m3216(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1735442562;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f4208a.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    /* JADX WARN: Type inference failed for: r5v9, types: [android.app.Application, com.duoduo.dj.App] */
    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        c cVar;
        f fVar = this.f4208a.get(i2);
        if (view == null) {
            cVar = new c(this, null);
            view2 = LayoutInflater.from(viewGroup.getContext()).inflate(m3216(-40992153), viewGroup, false);
            cVar.f4216a = (ImageView) view2.findViewById(R.id.cmt_user_header);
            cVar.f4217b = (TextView) view2.findViewById(R.id.list_cmt_user_name);
            cVar.f4218c = (TextView) view2.findViewById(R.id.list_cmt_time);
            cVar.f4219d = (TextView) view2.findViewById(R.id.list_cmt_content);
            cVar.f4220e = (TextView) view2.findViewById(R.id.list_reply_src_cmt_content);
            cVar.f4221f = (TextView) view2.findViewById(R.id.list_cmt_user_location);
            cVar.f4222g = (ImageView) view2.findViewById(R.id.cmt_user_vip_icon);
            cVar.f4223h = (RadioButton) view2.findViewById(R.id.list_btn_zan);
            view2.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
            view2 = view;
        }
        cVar.f4223h.setOnClickListener(this);
        if (fVar.m == null) {
            cVar.f4220e.setVisibility(8);
            cVar.f4219d.setText(fVar.f3617b);
        } else {
            cVar.f4220e.setVisibility(0);
            cVar.f4219d.setMovementMethod(ClickableTextView.a.getInstance());
            cVar.f4219d.setFocusable(false);
            cVar.f4220e.setMovementMethod(ClickableTextView.a.getInstance());
            cVar.f4220e.setFocusable(false);
            StringBuilder sb = new StringBuilder();
            sb.append(k0.b(m3216(-41057832)));
            String intern = m3215("䄇").intern();
            sb.append(intern);
            sb.append(fVar.m.f3625j.trim());
            String intern2 = m3215("䅽垘").intern();
            sb.append(intern2);
            sb.append(fVar.f3617b);
            SpannableString spannableString = new SpannableString(sb.toString());
            SpannableString spannableString2 = new SpannableString(fVar.m.f3625j.trim() + intern2 + fVar.m.f3617b);
            int color = App.d().getResources().getColor(m3216(-41647387));
            v vVar = new v();
            f fVar2 = fVar.m;
            vVar.f3717a = fVar2.f3623h;
            vVar.f3720d = fVar2.f3625j;
            a aVar = new a(color, vVar);
            spannableString.setSpan(aVar, 2, (intern + fVar.m.f3625j.trim()).length() + 2, 17);
            spannableString2.setSpan(aVar, 0, fVar.m.f3625j.trim().length(), 17);
            cVar.f4220e.setText(spannableString2);
            cVar.f4220e.setVisibility(0);
            cVar.f4219d.setText(spannableString);
        }
        v vVar2 = new v();
        vVar2.f3717a = fVar.f3623h;
        vVar2.f3720d = fVar.f3625j;
        cVar.f4216a.setOnClickListener(new b(vVar2));
        boolean e2 = k0.e(fVar.f3626k);
        int i3 = m3216(-41253988);
        if (!e2) {
            com.duoduo.util.u0.b.b(fVar.a(), cVar.f4216a, i3);
        } else {
            cVar.f4216a.setImageResource(i3);
        }
        cVar.f4221f.setVisibility(8);
        if (fVar.f3624i > 0) {
            cVar.f4222g.setVisibility(0);
        } else {
            cVar.f4222g.setVisibility(8);
        }
        cVar.f4216a.setTag(R.id.tag, fVar);
        cVar.f4217b.setText(fVar.f3625j.trim());
        cVar.f4218c.setText(t.f(fVar.f3618c));
        cVar.f4223h.setText("" + fVar.f3620e);
        cVar.f4223h.setTag(Integer.valueOf(fVar.f3616a));
        if (k.a().e(m3215("䄄埗\uee6cﾒ䄢埖\uee75ﾴ䄢埁").intern() + q.k().c(), "" + fVar.f3616a)) {
            cVar.f4223h.setSelected(true);
        } else {
            cVar.f4223h.setSelected(false);
        }
        return view2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_btn_zan) {
            int intValue = ((Integer) view.getTag()).intValue();
            k a2 = k.a();
            StringBuilder sb = new StringBuilder();
            String intern = m3215("䄄埗\uee6cﾒ䄢埖\uee75ﾴ䄢埁").intern();
            sb.append(intern);
            sb.append(q.k().c());
            String sb2 = sb.toString();
            if (!a2.e(sb2, "" + intValue)) {
                view.setSelected(true);
                d.e.d.u0.c.b(intern + q.k().c(), intValue);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("");
                RadioButton radioButton = (RadioButton) view;
                sb3.append((Object) radioButton.getText());
                int parseInt = Integer.parseInt(sb3.toString());
                radioButton.setText("" + (parseInt + 1));
            }
        }
    }

    public void a(Runnable runnable) {
        this.f4210c = runnable;
    }

    @Override // android.widget.Adapter
    public f getItem(int i2) {
        return this.f4208a.get(i2);
    }

    public void a(List<f> list) {
        this.f4208a.addAll(list);
        notifyDataSetChanged();
    }
}
