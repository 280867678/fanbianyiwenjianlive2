package d.e.d.g1;

import android.support.v4.app.FragmentActivity;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.f;
import com.duoduo.data.model.v;
import com.duoduo.ui.widgets.ClickableTextView;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.shoujiduoduo.dj.R;
import d.e.b.g.k;
import d.e.d.o;
import j.a.e.a.d;

/* compiled from: CommentAdapter.java */
/* loaded from: classes.dex */
class c extends d.e.d.h1.b<f> implements View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    private static final String f8441e = "CommentAdapter";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentAdapter.java */
    /* loaded from: classes.dex */
    public class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8442a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f8443b;

        a(int i2, v vVar) {
            this.f8442a = i2;
            this.f8443b = vVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            o.b(((d.e.d.h1.b) c.this).f8639c, this.f8443b);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f8442a);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CommentAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8445a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8446b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8447c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8448d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8449e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8450f;

        /* renamed from: g  reason: collision with root package name */
        ImageView f8451g;

        /* renamed from: h  reason: collision with root package name */
        RadioButton f8452h;

        /* renamed from: i  reason: collision with root package name */
        View f8453i;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        f item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_comment, viewGroup, false);
            bVar = new b(null);
            bVar.f8445a = (ImageView) view.findViewById(R.id.cmt_user_header);
            bVar.f8446b = (TextView) view.findViewById(R.id.list_cmt_content);
            bVar.f8448d = (TextView) view.findViewById(R.id.list_cmt_user_name);
            bVar.f8449e = (TextView) view.findViewById(R.id.list_cmt_time);
            bVar.f8452h = (RadioButton) view.findViewById(R.id.list_btn_zan);
            bVar.f8450f = (TextView) view.findViewById(R.id.list_cmt_user_location);
            bVar.f8447c = (TextView) view.findViewById(R.id.list_reply_src_cmt_content);
            bVar.f8451g = (ImageView) view.findViewById(R.id.cmt_user_vip_icon);
            bVar.f8452h.setOnClickListener(this);
            bVar.f8445a.setOnClickListener(this);
            bVar.f8453i = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a(i2, bVar, item);
        return view;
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
            o.b(this.f8639c, vVar);
        }
    }

    private void a(int i2, b bVar, f fVar) {
        bVar.f8446b.setTextColor(d.e().a(R.color.mine_list_item_title));
        if (fVar.m == null) {
            bVar.f8447c.setVisibility(8);
            bVar.f8446b.setText(fVar.f3617b);
        } else {
            bVar.f8447c.setTextColor(d.e().a(R.color.mine_list_item_sub_title));
            bVar.f8447c.setVisibility(0);
            bVar.f8446b.setMovementMethod(ClickableTextView.a.getInstance());
            bVar.f8446b.setFocusable(false);
            bVar.f8447c.setMovementMethod(ClickableTextView.a.getInstance());
            bVar.f8447c.setFocusable(false);
            SpannableString spannableString = new SpannableString(k0.b((int) R.string.ugc_reply) + "@" + fVar.m.f3625j.trim() + ": " + fVar.f3617b);
            StringBuilder sb = new StringBuilder();
            sb.append(fVar.m.f3625j.trim());
            sb.append(": ");
            sb.append(fVar.m.f3617b);
            SpannableString spannableString2 = new SpannableString(sb.toString());
            int a2 = d.e().a(R.color.clickable_user_name_color);
            v vVar = new v();
            f fVar2 = fVar.m;
            vVar.f3717a = fVar2.f3623h;
            vVar.f3720d = fVar2.f3625j;
            a aVar = new a(a2, vVar);
            spannableString.setSpan(aVar, 2, ("@" + fVar.m.f3625j.trim()).length() + 2, 17);
            spannableString2.setSpan(aVar, 0, fVar.m.f3625j.trim().length(), 17);
            bVar.f8447c.setText(spannableString2);
            bVar.f8447c.setVisibility(0);
            bVar.f8446b.setText(spannableString);
        }
        if (!k0.e(fVar.f3626k)) {
            com.duoduo.util.u0.b.c(fVar.a(), bVar.f8445a, R.drawable.default_user);
        } else {
            bVar.f8445a.setImageResource(R.drawable.default_user);
        }
        bVar.f8445a.setTag(R.id.tag, fVar);
        bVar.f8448d.setText(fVar.f3625j.trim());
        bVar.f8449e.setText(t.f(fVar.f3618c));
        RadioButton radioButton = bVar.f8452h;
        radioButton.setText("" + fVar.f3620e);
        bVar.f8452h.setTag(Integer.valueOf(fVar.f3616a));
        if (fVar.f3624i > 0) {
            bVar.f8451g.setVisibility(0);
            bVar.f8446b.setTextColor(this.f8639c.getResources().getColor(R.color.mine_list_item_title_playing));
        } else {
            bVar.f8451g.setVisibility(8);
            bVar.f8446b.setTextColor(this.f8639c.getResources().getColor(R.color.mine_list_item_sub_title));
        }
        bVar.f8450f.setVisibility(8);
        k a3 = k.a();
        String name = c.class.getName();
        if (a3.e(name, "" + fVar.f3616a)) {
            bVar.f8452h.setChecked(true);
            RadioButton radioButton2 = bVar.f8452h;
            radioButton2.setText("" + (fVar.f3620e + 1));
            return;
        }
        bVar.f8452h.setChecked(false);
    }
}
