package com.limit.shortvideo.common;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0453b;
import com.blankj.utilcode.util.C3414z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p348dc.Comment;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p242k.p243a.C3134a;
import p063c.p242k.p243a.C3135b;
import p063c.p242k.p243a.C3136c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class CommentAdapter extends BaseQuickAdapter<Comment, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAdapter(List<Comment> list) {
        super(C3136c.f13165a, list);
        C7234l.m30617e(list, "commentList");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Comment comment) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(comment, "item");
        int i = C3135b.f13163c;
        baseViewHolder.setText(i, comment.getNick_name());
        if (comment.getVip() == 1) {
            Drawable m2468d = C0453b.m2468d(this.mContext, C3134a.f13160b);
            View view = baseViewHolder.getView(i);
            Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, m2468d, (Drawable) null);
        } else {
            View view2 = baseViewHolder.getView(i);
            Objects.requireNonNull(view2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view2).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        baseViewHolder.setText(C3135b.f13162b, comment.getContent());
        ImageView imageView = (ImageView) baseViewHolder.getView(C3135b.f13161a);
        C1427c.C1428a c1428a = C1427c.f6839a;
        String avatar = comment.getAvatar();
        C7234l.m30616d(imageView, "head");
        c1428a.mo6738b(avatar, imageView, C3134a.f13159a);
        baseViewHolder.setText(C3135b.f13164d, C1444i.m7372e(C3414z.m15628c(comment.getCreate_time()), false));
    }
}
