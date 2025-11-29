package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Question;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class QuestionAdapter extends BaseQuickAdapter<Question, BaseViewHolder> {
    public QuestionAdapter(int i, List<Question> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ Drawable m8630c(String str) {
        return this.mContext.getResources().getDrawable(R.drawable.empty_drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Question question) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.text_notification_content);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.text_notificaiton_date);
        ((ImageView) baseViewHolder.getView(R.id.image_user_message_red)).setVisibility(8);
        C1478j.m21679o(question.getTitle(), (TextView) baseViewHolder.getView(R.id.text_notification_title));
        textView.setText(!TextUtils.isEmpty(question.getContent()) ? Html.fromHtml(question.getContent(), new Html.ImageGetter() { // from class: com.limit.cache.adapter.n
            @Override // android.text.Html.ImageGetter
            public final Drawable getDrawable(String str) {
                return QuestionAdapter.this.m8630c(str);
            }
        }, null) : "");
        C1478j.m21679o(question.getCreate_time(), textView2);
    }
}
