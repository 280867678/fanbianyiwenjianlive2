package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Notice;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1444i;

/* loaded from: classes.dex */
public class NoticeAdapter extends BaseQuickAdapter<Notice, BaseViewHolder> {
    public NoticeAdapter(int i, List<Notice> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ Drawable mo19286c(String str) {
        return this.mContext.getResources().getDrawable(R.drawable.empty_drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Notice notice) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.image_user_message_red);
        TextView textView = (TextView) baseViewHolder.getView(R.id.text_notification_title);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.text_notification_content);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.text_notificaiton_date);
        imageView.setVisibility(notice.getIs_read() == 1 ? 0 : 8);
        C1444i.m7378k(notice.getTitle(), textView);
        textView2.setText(!TextUtils.isEmpty(notice.getContent()) ? Html.fromHtml(notice.getContent(), new Html.ImageGetter() { // from class: com.limit.cache.adapter.l
            @Override // android.text.Html.ImageGetter
            public final Drawable getDrawable(String str) {
                return NoticeAdapter.this.mo19286c(str);
            }
        }, null) : "");
        C1444i.m7378k(notice.getCreate_time(), textView3);
    }
}
