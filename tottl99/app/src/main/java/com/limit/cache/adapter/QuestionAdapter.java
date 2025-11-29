package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Question;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p093l.C1444i;

/* loaded from: classes.dex */
public class QuestionAdapter extends BaseQuickAdapter<Question, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ Drawable mo19293c(String str) {
        return this.mContext.getResources().getDrawable(R.drawable.empty_drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Question question) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.text_notification_content);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.text_notificaiton_date);
        ((ImageView) baseViewHolder.getView(R.id.image_user_message_red)).setVisibility(8);
        C1444i.m7378k(question.getTitle(), (TextView) baseViewHolder.getView(R.id.text_notification_title));
        textView.setText(!TextUtils.isEmpty(question.getContent()) ? Html.fromHtml(question.getContent(), new Html.ImageGetter() { // from class: com.limit.cache.adapter.m
            @Override // android.text.Html.ImageGetter
            public final Drawable getDrawable(String str) {
                return QuestionAdapter.this.mo19293c(str);
            }
        }, null) : "");
        C1444i.m7378k(question.getCreate_time(), textView2);
    }
}
