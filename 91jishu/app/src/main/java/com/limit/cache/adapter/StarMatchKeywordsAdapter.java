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
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class StarMatchKeywordsAdapter extends BaseQuickAdapter<Star, BaseViewHolder> {

    /* renamed from: a */
    private final String f22733a;

    /* renamed from: b */
    private final List<Star> f22734b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarMatchKeywordsAdapter(String str, List<Star> list) {
        super(R.layout.item_star_list, list);
        C7261l.m1863e(str, "keywords");
        C7261l.m1863e(list, "list");
        this.f22733a = str;
        this.f22734b = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Star star) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(star, "item");
        View view = baseViewHolder.itemView;
        SpannableString m20663j = C1462i.m20663j(C5534k.m6985f(view.getContext(), R.color.colorPrimary), star.getUname(), m7726b());
        C7261l.m1864d(m20663j, "matcherSearchText(getColor(context, R.color.colorPrimary),\n                    item.uname, keywords)");
        ((TextView) view.findViewById(R$id.tvName)).setText(m20663j);
        C1445c.C1446a c1446a = C1445c.f6845a;
        String avatar = star.getAvatar();
        CircleImageView circleImageView = (CircleImageView) view.findViewById(R$id.image);
        C7261l.m1864d(circleImageView, "image");
        c1446a.m20706b(avatar, circleImageView, R.drawable.girl_default);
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
        textView6.setText(C7261l.m1857k(str2, "部"));
        int i = R$id.btnAction;
        ((Button) view.findViewById(i)).setBackgroundResource(star.is_subscrib() == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) view.findViewById(i)).setTextColor(C0464b.m24647b(view.getContext(), star.is_subscrib() == 1 ? R.color.color_33 : R.color.white));
        ((Button) view.findViewById(i)).setText(star.is_subscrib() == 1 ? "已关注" : "+ 关注");
        baseViewHolder.addOnClickListener(R.id.rootView);
        baseViewHolder.addOnClickListener(R.id.btnAction);
    }

    /* renamed from: b */
    public final String m7726b() {
        return this.f22733a;
    }

    /* renamed from: c */
    public final List<Star> m7725c() {
        return this.f22734b;
    }
}
