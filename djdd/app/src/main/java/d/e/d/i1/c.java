package d.e.d.i1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.v;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.util.f;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.s;
import d.e.d.o;
import j.a.e.a.d;

/* compiled from: GiftAdapter.java */
/* loaded from: classes.dex */
class c extends d.e.d.h1.b<v> implements View.OnClickListener {

    /* renamed from: f  reason: collision with root package name */
    private static final String f8780f = "GiftAdapter";

    /* renamed from: e  reason: collision with root package name */
    boolean f8781e = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GiftAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f8782a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f8783b;

        /* renamed from: c  reason: collision with root package name */
        RoundImageView f8784c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8785d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f8786e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8787f;

        /* renamed from: g  reason: collision with root package name */
        TextView f8788g;

        /* renamed from: h  reason: collision with root package name */
        TextView f8789h;

        /* renamed from: i  reason: collision with root package name */
        ImageView f8790i;

        /* renamed from: j  reason: collision with root package name */
        ImageView f8791j;

        /* renamed from: k  reason: collision with root package name */
        View f8792k;

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, v vVar) {
        String str;
        if (!k0.e(vVar.r)) {
            bVar.f8787f.setText(vVar.r);
        } else {
            bVar.f8787f.setText(g.NO_USER_INTRO);
        }
        if (this.f8781e) {
            bVar.f8782a.setVisibility(0);
            if (i2 == 0) {
                bVar.f8782a.setText("");
                bVar.f8782a.setBackgroundResource(R.drawable.ic_user_no1);
            } else if (i2 == 1) {
                bVar.f8782a.setText("");
                bVar.f8782a.setBackgroundResource(R.drawable.ic_user_no2);
            } else if (i2 == 2) {
                bVar.f8782a.setText("");
                bVar.f8782a.setBackgroundResource(R.drawable.ic_user_no3);
            } else if (i2 > 2) {
                bVar.f8782a.setText("" + (i2 + 1));
                bVar.f8782a.setBackgroundResource(R.color.transparent);
            }
        } else {
            bVar.f8782a.setVisibility(8);
        }
        if (!k0.e(vVar.f3723g)) {
            com.duoduo.util.u0.b.c(vVar.b(), bVar.f8784c, R.drawable.default_user);
        } else {
            bVar.f8784c.setImageResource(R.drawable.default_user);
        }
        bVar.f8790i.setVisibility(0);
        if (vVar.f3722f == 1) {
            bVar.f8790i.setImageResource(R.drawable.ic_male);
        } else {
            bVar.f8790i.setImageResource(R.drawable.ic_female);
        }
        if (vVar.j()) {
            if (vVar.v == 5) {
                bVar.f8783b.setImageResource(R.drawable.icon_svip_user_bottom);
                bVar.f8791j.setImageResource(R.drawable.icon_svip_crown);
                bVar.f8791j.setVisibility(0);
            } else {
                bVar.f8783b.setImageResource(R.drawable.icon_vip_user_bottom);
                bVar.f8791j.setVisibility(8);
            }
            bVar.f8783b.setVisibility(0);
            bVar.f8788g.setTextColor(d.e().a(R.color.app_active_color));
        } else {
            bVar.f8783b.setVisibility(8);
            bVar.f8791j.setVisibility(8);
            bVar.f8788g.setTextColor(d.e().a(R.color.mine_list_item_title));
        }
        bVar.f8784c.setTag(R.id.tag, vVar);
        if (vVar.d()) {
            bVar.f8785d.setVisibility(0);
        } else {
            bVar.f8785d.setVisibility(8);
        }
        if (vVar.h()) {
            bVar.f8786e.setVisibility(0);
        } else {
            bVar.f8786e.setVisibility(8);
        }
        bVar.f8788g.setText(vVar.f3720d);
        if (vVar.x > 0 && vVar.y > 0) {
            str = "<img src='ic_coin'/>" + vVar.x + "\t" + g.FLOWER_IMG + vVar.y;
        } else if (vVar.x <= 0 || vVar.y > 0) {
            str = g.FLOWER_IMG + vVar.y;
        } else {
            str = "<img src='ic_coin'/>" + vVar.x;
        }
        bVar.f8789h.setText(f.a(str, 0.84f));
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        int i3;
        int i4;
        v item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_user, viewGroup, false);
            bVar = new b();
            bVar.f8782a = (TextView) view.findViewById(R.id.tv_user_index);
            bVar.f8783b = (ImageView) view.findViewById(R.id.hot_user_vip_icon);
            bVar.f8784c = (RoundImageView) view.findViewById(R.id.cmt_user_header);
            bVar.f8785d = (ImageView) view.findViewById(R.id.iv_user_cert);
            bVar.f8786e = (ImageView) view.findViewById(R.id.iv_user_original);
            bVar.f8787f = (TextView) view.findViewById(R.id.list_cmt_content);
            bVar.f8788g = (TextView) view.findViewById(R.id.list_song_info);
            bVar.f8789h = (TextView) view.findViewById(R.id.list_cmt_time);
            bVar.f8790i = (ImageView) view.findViewById(R.id.iv_user_gender);
            bVar.f8791j = (ImageView) view.findViewById(R.id.iv_vip_crown);
            bVar.f8784c.setOnClickListener(this);
            bVar.f8792k = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        if (i2 >= 3 || !this.f8781e) {
            i4 = s.a(8.0f);
            i3 = s.a(40.0f);
            bVar.f8784c.setmBorderWidthAndColor(1, -2132943395);
        } else {
            i4 = s.a(12.0f);
            i3 = s.a(60.0f);
            bVar.f8784c.setmBorderWidthAndColor(3, this.f8639c.getResources().getColor(R.color.round_avater_border));
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bVar.f8784c.getLayoutParams();
        layoutParams.topMargin = i4;
        layoutParams.bottomMargin = i4;
        layoutParams.width = i3;
        layoutParams.height = i3;
        bVar.f8784c.setLayoutParams(layoutParams);
        a(i2, bVar, item);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.cmt_user_header) {
            o.b(this.f8639c, (v) view.getTag(R.id.tag));
        }
    }
}
