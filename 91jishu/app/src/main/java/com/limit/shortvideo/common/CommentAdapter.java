package com.limit.shortvideo.common;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.blankj.utilcode.util.C3432z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p347dc.Comment;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p242k.p243a.C3152a;
import p063c.p242k.p243a.C3153b;
import p063c.p242k.p243a.C3154c;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class CommentAdapter extends BaseQuickAdapter<Comment, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAdapter(List<Comment> list) {
        super(C3154c.f13171a, list);
        C7261l.m1863e(list, "commentList");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Comment comment) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(comment, "item");
        int i = C3153b.f13169c;
        baseViewHolder.setText(i, comment.getNick_name());
        if (comment.getVip() == 1) {
            Drawable m24645d = C0464b.m24645d(this.mContext, C3152a.f13166b);
            View view = baseViewHolder.getView(i);
            Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, m24645d, (Drawable) null);
        } else {
            View view2 = baseViewHolder.getView(i);
            Objects.requireNonNull(view2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view2).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        baseViewHolder.setText(C3153b.f13168b, comment.getContent());
        ImageView imageView = (ImageView) baseViewHolder.getView(C3153b.f13167a);
        C1445c.C1446a c1446a = C1445c.f6845a;
        String avatar = comment.getAvatar();
        C7261l.m1864d(imageView, "head");
        c1446a.m20706b(avatar, imageView, C3152a.f13165a);
        baseViewHolder.setText(C3153b.f13170d, C1462i.m20668e(C3432z.m14198c(comment.getCreate_time()), false));
    }
}
