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
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.shoujiduoduo.dj.R;
import d.e.b.g.k;
import d.e.d.h1.p;
import d.e.d.o;
import j.a.e.a.d;

/* compiled from: ExpendCommentAdapter.java */
/* loaded from: classes.dex */
public class e extends p<f> implements View.OnClickListener {
    public static final int GROUP_ID_HOT = 0;
    public static final int GROUP_ID_NEW = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final String f8455d = "CommentAdapter";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExpendCommentAdapter.java */
    /* loaded from: classes.dex */
    public class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8456a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f8457b;

        a(int i2, v vVar) {
            this.f8456a = i2;
            this.f8457b = vVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            o.b(((p) e.this).f8706a, this.f8457b);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f8456a);
            textPaint.setUnderlineText(false);
        }
    }

    /* compiled from: ExpendCommentAdapter.java */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f8459a;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExpendCommentAdapter.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8460a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8461b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8462c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8463d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8464e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8465f;

        /* renamed from: g  reason: collision with root package name */
        ImageView f8466g;

        /* renamed from: h  reason: collision with root package name */
        RadioButton f8467h;

        /* renamed from: i  reason: collision with root package name */
        View f8468i;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public e(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private int c() {
        int a2 = f0.a(g.SP_CUR_THEME_ID, 1);
        if (a2 == 2) {
            return this.f8706a.getResources().getColor(R.color.mine_list_item_title_black);
        }
        if (a2 == 3) {
            return this.f8706a.getResources().getColor(R.color.mine_list_item_title_classic);
        }
        return this.f8706a.getResources().getColor(R.color.mine_list_item_title);
    }

    private int d() {
        int a2 = f0.a(g.SP_CUR_THEME_ID, 1);
        if (a2 == 2) {
            return this.f8706a.getResources().getColor(R.color.mine_list_item_title_playing_black);
        }
        if (a2 == 3) {
            return this.f8706a.getResources().getColor(R.color.mine_list_item_title_playing_classic);
        }
        return this.f8706a.getResources().getColor(R.color.mine_list_item_title_playing);
    }

    @Override // d.e.d.h1.p, android.widget.ExpandableListAdapter
    public View getChildView(int i2, int i3, boolean z, View view, ViewGroup viewGroup) {
        c cVar;
        f child = getChild(i2, i3);
        if (view == null) {
            view = this.f8706a.getLayoutInflater().inflate(R.layout.list_item_comment, viewGroup, false);
            cVar = new c(null);
            cVar.f8460a = (ImageView) view.findViewById(R.id.cmt_user_header);
            cVar.f8463d = (TextView) view.findViewById(R.id.list_cmt_user_name);
            cVar.f8464e = (TextView) view.findViewById(R.id.list_cmt_time);
            cVar.f8461b = (TextView) view.findViewById(R.id.list_cmt_content);
            cVar.f8462c = (TextView) view.findViewById(R.id.list_reply_src_cmt_content);
            cVar.f8467h = (RadioButton) view.findViewById(R.id.list_btn_zan);
            cVar.f8465f = (TextView) view.findViewById(R.id.list_cmt_user_location);
            cVar.f8466g = (ImageView) view.findViewById(R.id.cmt_user_vip_icon);
            cVar.f8467h.setOnClickListener(this);
            cVar.f8460a.setOnClickListener(this);
            cVar.f8468i = view;
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        a(cVar, child, getGroup(i2));
        return view;
    }

    @Override // d.e.d.h1.p, android.widget.ExpandableListAdapter
    public View getGroupView(int i2, boolean z, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = this.f8706a.getLayoutInflater().inflate(R.layout.list_item_group, (ViewGroup) null);
            bVar = new b();
            bVar.f8459a = (TextView) view.findViewById(R.id.tv_group_name);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f8459a.setText(getGroup(i2).f3606b);
        return view;
    }

    @Override // d.e.d.h1.p, android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i2, int i3) {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.list_btn_zan) {
            int intValue = ((Integer) view.getTag()).intValue();
            RadioButton radioButton = (RadioButton) view;
            k a2 = k.a();
            String name = e.class.getName();
            if (!a2.e(name, "" + intValue)) {
                d.e.d.u0.c.b(e.class.getName(), intValue);
                radioButton.setChecked(true);
                int parseInt = Integer.parseInt("" + ((Object) radioButton.getText()));
                radioButton.setText("" + (parseInt + 1));
                radioButton.setTextColor(this.f8706a.getResources().getColor(R.color.comment_praised));
            }
        } else if (id == R.id.cmt_user_header) {
            f fVar = (f) view.getTag(R.id.tag);
            v vVar = new v();
            vVar.f3717a = fVar.f3623h;
            vVar.f3720d = fVar.f3625j;
            vVar.f3723g = fVar.f3626k;
            o.b(this.f8706a, vVar);
        }
    }

    private void a(c cVar, f fVar, com.duoduo.data.model.c cVar2) {
        cVar.f8461b.setTextColor(this.f8706a.getResources().getColor(R.color.mine_list_item_title));
        if (fVar.m == null) {
            cVar.f8462c.setVisibility(8);
            cVar.f8461b.setText(fVar.f3617b);
        } else {
            cVar.f8462c.setTextColor(d.e().a(R.color.mine_list_item_title));
            cVar.f8462c.setVisibility(0);
            cVar.f8461b.setMovementMethod(ClickableTextView.a.getInstance());
            cVar.f8461b.setFocusable(false);
            cVar.f8462c.setMovementMethod(ClickableTextView.a.getInstance());
            cVar.f8462c.setFocusable(false);
            SpannableString spannableString = new SpannableString(k0.b((int) R.string.ugc_reply) + "@" + fVar.m.f3625j.trim() + ": " + fVar.f3617b);
            StringBuilder sb = new StringBuilder();
            sb.append(fVar.m.f3625j.trim());
            sb.append(": ");
            sb.append(fVar.m.f3617b);
            SpannableString spannableString2 = new SpannableString(sb.toString());
            int color = this.f8706a.getResources().getColor(R.color.clickable_user_name_color);
            v vVar = new v();
            f fVar2 = fVar.m;
            vVar.f3717a = fVar2.f3623h;
            vVar.f3720d = fVar2.f3625j;
            a aVar = new a(color, vVar);
            spannableString.setSpan(aVar, 2, ("@" + fVar.m.f3625j.trim()).length() + 2, 17);
            spannableString2.setSpan(aVar, 0, fVar.m.f3625j.trim().length(), 17);
            cVar.f8462c.setText(spannableString2);
            cVar.f8462c.setVisibility(0);
            cVar.f8461b.setText(spannableString);
        }
        if (!k0.e(fVar.f3626k)) {
            com.duoduo.util.u0.b.c(fVar.a(), cVar.f8460a, R.drawable.default_user);
        } else {
            cVar.f8460a.setImageResource(R.drawable.default_user);
        }
        cVar.f8460a.setTag(R.id.tag, fVar);
        cVar.f8463d.setText(fVar.f3625j.trim());
        cVar.f8464e.setText(t.f(fVar.f3618c));
        cVar.f8465f.setVisibility(8);
        if (fVar.f3624i > 0) {
            cVar.f8466g.setVisibility(0);
            cVar.f8461b.setTextColor(d());
        } else {
            cVar.f8466g.setVisibility(8);
            cVar.f8461b.setTextColor(c());
        }
        RadioButton radioButton = cVar.f8467h;
        radioButton.setText("" + fVar.f3620e);
        cVar.f8467h.setTag(Integer.valueOf(fVar.f3616a));
        k a2 = k.a();
        String name = e.class.getName();
        if (a2.e(name, "" + fVar.f3616a)) {
            cVar.f8467h.setChecked(true);
            RadioButton radioButton2 = cVar.f8467h;
            radioButton2.setText("" + (fVar.f3620e + 1));
            cVar.f8467h.setTextColor(this.f8706a.getResources().getColor(R.color.comment_praised));
        } else {
            cVar.f8467h.setChecked(false);
            cVar.f8467h.setTextColor(this.f8706a.getResources().getColor(R.color.song_comment_name));
        }
        if (fVar.n <= 0 || cVar2.f3605a != 0) {
            cVar.f8463d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            cVar.f8463d.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_comment_top, 0, 0, 0);
        }
    }
}
