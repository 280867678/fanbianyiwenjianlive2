package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Notice;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class NoticeAdapter extends BaseQuickAdapter<Notice, BaseViewHolder> {

    /* renamed from: a */
    private int f22928a = 0;

    public NoticeAdapter(int i, List<Notice> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ Drawable m8640c(String str) {
        return this.mContext.getResources().getDrawable(R.drawable.empty_drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Notice notice) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.image_user_message_red);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_icon);
        TextView textView = (TextView) baseViewHolder.getView(R.id.text_notification_title);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.text_notification_content);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.text_notificaiton_date);
        imageView2.setImageResource(this.f22928a == 0 ? R.drawable.user_notice : R.drawable.user_msg);
        imageView.setVisibility(notice.getIs_read() == 1 ? 0 : 8);
        C1478j.m21679o(notice.getTitle(), textView);
        textView2.setText(!TextUtils.isEmpty(notice.getContent()) ? Html.fromHtml(notice.getContent(), new Html.ImageGetter() { // from class: com.limit.cache.adapter.m
            @Override // android.text.Html.ImageGetter
            public final Drawable getDrawable(String str) {
                return NoticeAdapter.this.m8640c(str);
            }
        }, null) : "");
        C1478j.m21679o(notice.getCreate_time(), textView3);
    }

    /* renamed from: d */
    public void m8639d(int i) {
        this.f22928a = i;
    }
}
