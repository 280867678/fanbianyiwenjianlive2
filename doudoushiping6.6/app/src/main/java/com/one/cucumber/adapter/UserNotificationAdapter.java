package com.one.cucumber.adapter;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.PlacardBean;
import com.one.cucumber.p281db.DataDB;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.placard.PlacardInfoActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10708m;

/* loaded from: classes4.dex */
public class UserNotificationAdapter extends BaseRecyclerViewAdapter<PlacardBean> {

    /* renamed from: a */
    private Context f28434a;

    /* renamed from: b */
    private String f28435b;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo35595b(int i) {
    }

    public UserNotificationAdapter(Context context) {
        super(context, C8607R.C8611layout.item_user_notification_notice);
        this.f28434a = context;
    }

    /* renamed from: a */
    public void m41689a(long j) {
        this.f28435b = String.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, PlacardBean placardBean) {
        TextView textView = (TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.tv_content);
        baseViewHolder.setText(C8607R.C8610id.tv_title, placardBean.getTitle());
        baseViewHolder.setText(C8607R.C8610id.tv_time, placardBean.getGmtCreate());
        int i = C8607R.C8610id.tv_new;
        boolean z = true;
        if (placardBean.getIsNew() != 1) {
            z = false;
        }
        baseViewHolder.setVisible(i, z);
        String a = C10708m.m36155a(placardBean.getContent());
        if (placardBean.getType() == 10) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(Html.fromHtml(a + "<a href='" + C10633an.m36595a().m36558l().getPotato_url() + "'>Potato交流群</a>"));
            return;
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(a);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo36967a(baseQuickAdapter, view, i);
        C8932e.m41311a("我的", "通知", C9025c.C9102z.C9113k.f30171c);
        PlacardBean item = getItem(i);
        String content = item.getContent();
        if (item.getType() == 10) {
            content = content + "<a href='http://potato-intent'>Potato交流群</a>";
        }
        PlacardInfoActivity.m38216a(this.f28434a, content, item.getTitle());
        if (item.getIsNew() == 1) {
            item.setIsNew(0);
            DataDB.m41330a().m41328a(String.valueOf(item.getId()), "1");
            notifyItemChanged(i);
        }
    }
}
