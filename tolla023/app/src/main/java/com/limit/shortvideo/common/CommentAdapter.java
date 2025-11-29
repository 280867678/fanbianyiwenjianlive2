package com.limit.shortvideo.common;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.blankj.utilcode.util.C3505z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p352dc.Comment;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p244l.p245a.C3176a;
import p063c.p244l.p245a.C3177b;
import p063c.p244l.p245a.C3178c;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class CommentAdapter extends BaseQuickAdapter<Comment, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAdapter(List<Comment> list) {
        super(C3178c.f13215c, list);
        C7603l.m1980e(list, "commentList");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Comment comment) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(comment, "item");
        int i = C3177b.f13211p;
        baseViewHolder.setText(i, comment.getNick_name());
        if (comment.getVip() == 1) {
            Drawable m25680d = C0464b.m25680d(this.mContext, C3176a.f13195c);
            View view = baseViewHolder.getView(i);
            Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, m25680d, (Drawable) null);
        } else {
            View view2 = baseViewHolder.getView(i);
            Objects.requireNonNull(view2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view2).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        baseViewHolder.setText(C3177b.f13210o, comment.getContent());
        ImageView imageView = (ImageView) baseViewHolder.getView(C3177b.f13198c);
        C1457d.C1458a c1458a = C1457d.f6844a;
        String avatar = comment.getAvatar();
        C7603l.m1981d(imageView, "head");
        c1458a.m21749b(avatar, imageView, C3176a.f13194b);
        baseViewHolder.setText(C3177b.f13212q, C1478j.m21685i(C3505z.m15109c(comment.getCreate_time()), false));
    }
}
