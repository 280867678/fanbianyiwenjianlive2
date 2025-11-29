package d.e.d.g1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.data.model.v;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.s;
import d.e.d.o;
import j.a.e.a.d;

/* compiled from: UserAdapter.java */
/* loaded from: classes.dex */
public class r extends d.e.d.h1.b<v> implements View.OnClickListener {

    /* renamed from: f  reason: collision with root package name */
    private static final String f8584f = "UserAdapter";

    /* renamed from: e  reason: collision with root package name */
    boolean f8585e = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UserAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f8586a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f8587b;

        /* renamed from: c  reason: collision with root package name */
        RoundImageView f8588c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f8589d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f8590e;

        /* renamed from: f  reason: collision with root package name */
        TextView f8591f;

        /* renamed from: g  reason: collision with root package name */
        TextView f8592g;

        /* renamed from: h  reason: collision with root package name */
        TextView f8593h;

        /* renamed from: i  reason: collision with root package name */
        ImageView f8594i;

        /* renamed from: j  reason: collision with root package name */
        ImageView f8595j;

        /* renamed from: k  reason: collision with root package name */
        View f8596k;

        private b() {
        }
    }

    public r(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, v vVar) {
        if (!k0.e(vVar.r)) {
            bVar.f8591f.setText(vVar.r);
        } else {
            bVar.f8591f.setText(g.NO_USER_INTRO);
        }
        if (this.f8585e) {
            bVar.f8586a.setVisibility(0);
            if (i2 == 0) {
                bVar.f8586a.setText("");
                bVar.f8586a.setBackgroundResource(R.drawable.ic_user_no1);
            } else if (i2 == 1) {
                bVar.f8586a.setText("");
                bVar.f8586a.setBackgroundResource(R.drawable.ic_user_no2);
            } else if (i2 == 2) {
                bVar.f8586a.setText("");
                bVar.f8586a.setBackgroundResource(R.drawable.ic_user_no3);
            } else if (i2 > 2) {
                TextView textView = bVar.f8586a;
                textView.setText("" + (i2 + 1));
                bVar.f8586a.setBackgroundResource(R.color.transparent);
            }
        } else {
            bVar.f8586a.setVisibility(8);
        }
        if (!k0.e(vVar.f3723g)) {
            com.duoduo.util.u0.b.c(vVar.b(), bVar.f8588c, R.drawable.default_user);
        } else {
            bVar.f8588c.setImageResource(R.drawable.default_user);
        }
        if (vVar.f3722f == 1) {
            bVar.f8594i.setImageResource(R.drawable.ic_male);
        } else {
            bVar.f8594i.setImageResource(R.drawable.ic_female);
        }
        if (vVar.j()) {
            if (vVar.v == 5) {
                bVar.f8587b.setImageResource(R.drawable.icon_svip_user_bottom);
                bVar.f8595j.setImageResource(R.drawable.icon_svip_crown);
                bVar.f8595j.setVisibility(0);
            } else {
                bVar.f8587b.setImageResource(R.drawable.icon_vip_user_bottom);
                bVar.f8595j.setVisibility(8);
            }
            bVar.f8587b.setVisibility(0);
            bVar.f8592g.setTextColor(d.e().a(R.color.app_active_color));
        } else {
            bVar.f8587b.setVisibility(8);
            bVar.f8595j.setVisibility(8);
            bVar.f8592g.setTextColor(d.e().a(R.color.mine_list_item_title));
        }
        if (vVar.d()) {
            bVar.f8589d.setVisibility(0);
        } else {
            bVar.f8589d.setVisibility(8);
        }
        if (vVar.h()) {
            bVar.f8590e.setVisibility(0);
        } else {
            bVar.f8590e.setVisibility(8);
        }
        bVar.f8588c.setTag(R.id.tag, vVar);
        bVar.f8592g.setText(vVar.f3720d);
        bVar.f8593h.setText(String.format(k0.b((int) R.string.ugc_fans_num), Integer.valueOf(vVar.m)));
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
            bVar.f8586a = (TextView) view.findViewById(R.id.tv_user_index);
            bVar.f8587b = (ImageView) view.findViewById(R.id.hot_user_vip_icon);
            bVar.f8588c = (RoundImageView) view.findViewById(R.id.cmt_user_header);
            bVar.f8589d = (ImageView) view.findViewById(R.id.iv_user_cert);
            bVar.f8590e = (ImageView) view.findViewById(R.id.iv_user_original);
            bVar.f8591f = (TextView) view.findViewById(R.id.list_cmt_content);
            bVar.f8592g = (TextView) view.findViewById(R.id.list_song_info);
            bVar.f8593h = (TextView) view.findViewById(R.id.list_cmt_time);
            bVar.f8594i = (ImageView) view.findViewById(R.id.iv_user_gender);
            bVar.f8595j = (ImageView) view.findViewById(R.id.iv_vip_crown);
            bVar.f8588c.setOnClickListener(this);
            bVar.f8596k = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        if (i2 >= 3 || !this.f8585e) {
            i4 = s.a(8.0f);
            i3 = s.a(40.0f);
            bVar.f8588c.setmBorderWidthAndColor(1, -2132943395);
        } else {
            i4 = s.a(12.0f);
            i3 = s.a(60.0f);
            bVar.f8588c.setmBorderWidthAndColor(3, this.f8639c.getResources().getColor(R.color.round_avater_border));
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bVar.f8588c.getLayoutParams();
        layoutParams.topMargin = i4;
        layoutParams.bottomMargin = i4;
        layoutParams.width = i3;
        layoutParams.height = i3;
        bVar.f8588c.setLayoutParams(layoutParams);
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
