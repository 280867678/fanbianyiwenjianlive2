package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.text.SpannableString;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.Star;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class StarMatchKeywordsAdapter extends BaseQuickAdapter<Star, BaseViewHolder> {

    /* renamed from: a */
    private final String f22940a;

    /* renamed from: b */
    private final List<Star> f22941b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarMatchKeywordsAdapter(String str, List<Star> list) {
        super(R.layout.item_star_list, list);
        C7603l.m1980e(str, "keywords");
        C7603l.m1980e(list, "list");
        this.f22940a = str;
        this.f22941b = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Star star) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(star, "item");
        View view = baseViewHolder.itemView;
        SpannableString m21680n = C1478j.m21680n(C5677p.m7640f(view.getContext(), R.color.colorPrimary), star.getUname(), m8594b());
        C7603l.m1981d(m21680n, "matcherSearchText(getColor(context, R.color.colorPrimary),\n                    item.uname, keywords)");
        ((TextView) view.findViewById(R$id.tvName)).setText(m21680n);
        C1457d.C1458a c1458a = C1457d.f6844a;
        String avatar = star.getAvatar();
        CircleImageView circleImageView = (CircleImageView) view.findViewById(R$id.image);
        C7603l.m1981d(circleImageView, "image");
        c1458a.m21749b(avatar, circleImageView, R.drawable.girl_default);
        TextView textView = (TextView) view.findViewById(R$id.tvCountry);
        String country = star.getCountry();
        String str = "";
        if (country == null) {
            country = str;
        }
        textView.setText(country);
        TextView textView2 = (TextView) view.findViewById(R$id.tvJob);
        String job = star.getJob();
        if (job == null) {
            job = str;
        }
        textView2.setText(job);
        TextView textView3 = (TextView) view.findViewById(R$id.tvCup);
        String boobs = star.getBoobs();
        if (boobs != null) {
            str = boobs;
        }
        textView3.setText(str);
        TextView textView4 = (TextView) view.findViewById(R$id.tvHeat);
        String click_num = star.getClick_num();
        String str2 = "0";
        if (click_num == null) {
            click_num = str2;
        }
        textView4.setText(click_num);
        TextView textView5 = (TextView) view.findViewById(R$id.tvFocus);
        Integer follow_num = star.getFollow_num();
        textView5.setText(String.valueOf(follow_num == null ? 0 : follow_num.intValue()));
        TextView textView6 = (TextView) view.findViewById(R$id.tvVideoAmount);
        String movie_num = star.getMovie_num();
        if (movie_num != null) {
            str2 = movie_num;
        }
        textView6.setText(C7603l.m1974k(str2, "部"));
        int i = R$id.btnAction;
        ((Button) view.findViewById(i)).setBackgroundResource(star.is_subscrib() == 1 ? R.drawable.shape_gay_f5f5f5_r15 : R.drawable.shape_pink_r15);
        ((Button) view.findViewById(i)).setTextColor(C0464b.m25682b(view.getContext(), star.is_subscrib() == 1 ? R.color.color_999999 : R.color.white));
        ((Button) view.findViewById(i)).setText(star.is_subscrib() == 1 ? "已关注" : "+ 关注");
        baseViewHolder.addOnClickListener(R.id.rootView);
        baseViewHolder.addOnClickListener(R.id.btnAction);
    }

    /* renamed from: b */
    public final String m8594b() {
        return this.f22940a;
    }

    /* renamed from: c */
    public final List<Star> m8593c() {
        return this.f22941b;
    }
}
