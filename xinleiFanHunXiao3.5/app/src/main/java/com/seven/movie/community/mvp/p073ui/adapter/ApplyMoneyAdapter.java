package com.seven.movie.community.mvp.p073ui.adapter;

import android.content.Context;
import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.community.C4334R;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/ApplyMoneyAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "setContentText", "textview", "Landroid/widget/TextView;", "askType", "", "bounty", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.ApplyMoneyAdapter */
/* loaded from: classes11.dex */
public final class ApplyMoneyAdapter extends HLWBaseAdapter<AskVideoItemp, HLWBaseViewHolder> {
    public ApplyMoneyAdapter() {
        super(C4334R.C4341layout.item_apply_money);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @NotNull AskVideoItemp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4334R.C4339id.tv_name, data.getNickName());
        }
        TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C4334R.C4339id.tv_money) : null;
        if (textView != null) {
            setContentText(textView, data.getAskType(), data.getRealBounty());
        }
    }

    public final void setContentText(@NotNull TextView textview, int i, int i2) {
        Intrinsics.checkNotNullParameter(textview, "textview");
        textview.setText("");
        if (i == 0) {
            textview.append("悬赏");
        } else if (i == 1) {
            textview.append("追加");
        } else if (i == 2) {
            textview.append("退款");
        }
        textview.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        Context context = this.mContext;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append((char) 20803);
        textview.append(TextStyleUtils.specifyColorAndBoldStyle(context, sb.toString(), C4334R.C4337color.color_main));
        textview.append(" 赏金");
    }
}
