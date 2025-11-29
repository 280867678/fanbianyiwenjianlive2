package com.seven.movie.user.mvp.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.EditToolsInfo;
import com.seven.movie.user.C5753R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u001c\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J!\u0010\f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/EditingToolsAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/EditToolsInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "setName", "name", "", "setType", "type", "", "(Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;Ljava/lang/Integer;)V", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class EditingToolsAdapter extends HLWBaseAdapter<EditToolsInfo, HLWBaseViewHolder> {
    public EditingToolsAdapter() {
        super(C5753R.C5760layout.item_edit_tools);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final EditToolsInfo editToolsInfo) {
        HImageConfig hImageConfig;
        String str;
        Integer num;
        RatingBar ratingBar;
        View view;
        Integer num2;
        String str2;
        String str3 = null;
        ImageView imageView = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_card) : null;
        if (hLWBaseViewHolder != null) {
            hImageConfig = hLWBaseViewHolder.getmHImageConfig();
        } else {
            hImageConfig = null;
        }
        if (hImageConfig != null) {
            Intrinsics.checkNotNull(imageView);
            if (editToolsInfo == null || (str2 = editToolsInfo.getIconUrl()) == null) {
                str2 = "";
            }
            hImageConfig.loadGifImg(imageView, str2);
        }
        if (editToolsInfo != null) {
            str = editToolsInfo.getTitle();
        } else {
            str = null;
        }
        setName(hLWBaseViewHolder, str);
        if (editToolsInfo != null) {
            num = Integer.valueOf(editToolsInfo.getType());
        } else {
            num = null;
        }
        setType(hLWBaseViewHolder, num);
        if (hLWBaseViewHolder != null) {
            ratingBar = (RatingBar) hLWBaseViewHolder.getView(C5753R.C5758id.rb_bar);
        } else {
            ratingBar = null;
        }
        if (ratingBar != null) {
            if (editToolsInfo != null) {
                num2 = Integer.valueOf(editToolsInfo.getDifficulty());
            } else {
                num2 = null;
            }
            Intrinsics.checkNotNull(num2);
            ratingBar.setNumStars(num2.intValue());
        }
        if (hLWBaseViewHolder != null) {
            int i = C5753R.C5758id.tv_content;
            if (editToolsInfo != null) {
                str3 = editToolsInfo.getRemark();
            }
            hLWBaseViewHolder.setText(i, str3);
        }
        if (hLWBaseViewHolder != null && (view = hLWBaseViewHolder.itemView) != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.adapter.EditingToolsAdapter$convert$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ApiConstant.WEB_URL, EditToolsInfo.this.getLinkUrl());
                    EditToolsInfo editToolsInfo2 = EditToolsInfo.this;
                    bundle.putString("title", editToolsInfo2 != null ? editToolsInfo2.getTitle() : null);
                    bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                    StartActivityUtils.normalWebviewActivity(bundle);
                }
            });
        }
    }

    private final void setName(HLWBaseViewHolder hLWBaseViewHolder, String str) {
        TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C5753R.C5758id.tv_name) : null;
        if (textView != null) {
            textView.setText("");
        }
        if (textView != null) {
            textView.append("名称：");
        }
        if (textView != null) {
            textView.append(TextStyleUtils.specifyColorStyle(this.mContext, str, C5753R.C5756color.color_333));
        }
    }

    private final void setType(HLWBaseViewHolder hLWBaseViewHolder, Integer num) {
        TextView textView = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C5753R.C5758id.tv_type) : null;
        if (textView != null) {
            textView.setText("");
        }
        if (textView != null) {
            textView.append("类型：");
        }
        String str = (num != null && num.intValue() == 1) ? "手机剪辑" : "电脑剪辑";
        if (textView != null) {
            textView.append(TextStyleUtils.specifyColorStyle(this.mContext, str, C5753R.C5756color.color_333));
        }
    }
}
