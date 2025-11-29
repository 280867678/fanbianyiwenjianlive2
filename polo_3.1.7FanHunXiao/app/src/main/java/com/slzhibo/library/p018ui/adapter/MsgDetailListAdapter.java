package com.slzhibo.library.p018ui.adapter;

import android.content.Intent;
import android.graphics.Color;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.p017db.MsgDetailListEntity;
import com.slzhibo.library.p018ui.activity.mylive.AwardHistoryActivity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p432i.DBUtils;

/* renamed from: com.slzhibo.library.ui.adapter.MsgDetailListAdapter */
/* loaded from: classes2.dex */
public class MsgDetailListAdapter extends BaseMultiItemQuickAdapter<MsgDetailListEntity, BaseViewHolder> {

    /* renamed from: com.slzhibo.library.ui.adapter.MsgDetailListAdapter$a */
    /* loaded from: classes2.dex */
    public class C2247a extends ClickableSpan {
        public C2247a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            Intent intent = new Intent(MsgDetailListAdapter.this.mContext, AwardHistoryActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, true);
            MsgDetailListAdapter.this.mContext.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#FF5F52"));
            textPaint.setUnderlineText(false);
        }
    }

    public MsgDetailListAdapter(List<MsgDetailListEntity> list) {
        super(list);
        m16974a();
    }

    /* renamed from: c */
    public final SpannableString m16967c(MsgDetailListEntity msgDetailListEntity) {
        String str = msgDetailListEntity.msg;
        SpannableString spannableString = new SpannableString(str);
        try {
            String str2 = msgDetailListEntity.flagContent;
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new C2247a(), indexOf, str2.length() + indexOf, 33);
        } catch (Exception unused) {
        }
        return spannableString;
    }

    /* renamed from: a */
    public final void m16974a() {
        addItemType(1, R$layout.fq_item_my_msg);
        addItemType(2, R$layout.fq_item_other_msg);
    }

    /* renamed from: b */
    public final void m16969b(MsgDetailListEntity msgDetailListEntity) {
        if (this.mData.size() + 1 >= 150) {
            this.mData.removeAll(new ArrayList<>(this.mData.subList(0, 50)));
            notifyItemRangeRemoved(getHeaderLayoutCount() + 0, 50);
            DBUtils.m1534d(msgDetailListEntity.targetId);
        }
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MsgDetailListEntity msgDetailListEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 1) {
            int i = 0;
            if (msgDetailListEntity.status == -1 && System.currentTimeMillis() - NumberUtils.string2long(msgDetailListEntity.time) > 10000) {
                msgDetailListEntity.status = 0;
            }
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.fq_loading_img);
            imageView.setImageResource(msgDetailListEntity.status == -1 ? R$drawable.fq_ic_private_msg_loading_anim : R$drawable.fq_ic_private_msg_send_fail);
            if (msgDetailListEntity.status == 1) {
                i = 4;
            }
            imageView.setVisibility(i);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_my_msg_content);
            if (msgDetailListEntity.isRedLabelFlag()) {
                textView.setText(m16967c(msgDetailListEntity));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            textView.setText(msgDetailListEntity.msg);
        } else if (itemViewType == 2) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), msgDetailListEntity.targetAvatar, 6, ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_other_msg_content);
            if (msgDetailListEntity.isRedLabelFlag()) {
                textView2.setText(m16967c(msgDetailListEntity));
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            textView2.setText(msgDetailListEntity.msg);
        }
    }

    /* renamed from: a */
    public void m16973a(MsgDetailListEntity msgDetailListEntity) {
        synchronized (this) {
            m16969b(msgDetailListEntity);
            this.mData.add(msgDetailListEntity);
            notifyItemInserted(this.mData.size());
            if (!getRecyclerView().canScrollVertically(1)) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    /* renamed from: a */
    public void m16970a(String str, int i) {
        synchronized (this) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.mData.size()) {
                    break;
                }
                MsgDetailListEntity msgDetailListEntity = (MsgDetailListEntity) this.mData.get(i2);
                if (TextUtils.equals(msgDetailListEntity.messageId, str)) {
                    msgDetailListEntity.status = i;
                    notifyItemChanged(i2 + getHeaderLayoutCount());
                    break;
                }
                i2++;
            }
        }
    }
}
