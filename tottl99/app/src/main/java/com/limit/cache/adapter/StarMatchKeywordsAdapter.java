package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.text.SpannableString;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.C0453b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.Star;
import com.limit.cache.p341h.C5508k;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p417de.hdodenhof.circleimageview.CircleImageView;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class StarMatchKeywordsAdapter extends BaseQuickAdapter<Star, BaseViewHolder> {

    /* renamed from: a */
    private final String f20580a;

    /* renamed from: b */
    private final List<Star> f20581b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarMatchKeywordsAdapter(String str, List<Star> list) {
        super(R.layout.item_star_list, list);
        C7234l.m30617e(str, "keywords");
        C7234l.m30617e(list, "list");
        this.f20580a = str;
        this.f20581b = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Star star) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(star, "item");
        View view = baseViewHolder.itemView;
        SpannableString m7377j = C1444i.m7377j(C5508k.m24456f(view.getContext(), R.color.colorPrimary), star.getUname(), mo19313b());
        C7234l.m30616d(m7377j, "matcherSearchText(getColor(context, R.color.colorPrimary),\n                    item.uname, keywords)");
        ((TextView) view.findViewById(R$id.tvName)).setText(m7377j);
        C1427c.C1428a c1428a = C1427c.f6839a;
        String avatar = star.getAvatar();
        CircleImageView circleImageView = (CircleImageView) view.findViewById(R$id.image);
        C7234l.m30616d(circleImageView, "image");
        c1428a.mo6738b(avatar, circleImageView, R.drawable.girl_default);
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
        textView6.setText(C7234l.m30623k(str2, "部"));
        int i = R$id.btnAction;
        ((Button) view.findViewById(i)).setBackgroundResource(star.is_subscrib() == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) view.findViewById(i)).setTextColor(C0453b.m2466b(view.getContext(), star.is_subscrib() == 1 ? R.color.color_33 : R.color.white));
        ((Button) view.findViewById(i)).setText(star.is_subscrib() == 1 ? "已关注" : "+ 关注");
        baseViewHolder.addOnClickListener(R.id.rootView);
        baseViewHolder.addOnClickListener(R.id.btnAction);
    }

    /* renamed from: b */
    public final String mo19313b() {
        return this.f20580a;
    }

    /* renamed from: c */
    public final List<Star> mo19314c() {
        return this.f20581b;
    }
}
