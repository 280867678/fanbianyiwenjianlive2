package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

public class MsgDetailListAdapter extends BaseMultiItemQuickAdapter<MsgDetailListEntity, BaseViewHolder> {
    private static final int MAX_ITEM_COUNT = 150;
    private static final long OUT_TIME = 10000;
    public static final int TYPE_MY_MSG = 1;
    public static final int TYPE_OTHER_MSG = 2;

    public MsgDetailListAdapter(List<MsgDetailListEntity> list) {
        super(list);
        addItemType();
    }

    private void addItemType() {
        addItemType(1, R.layout.fq_item_my_msg);
        addItemType(2, R.layout.fq_item_other_msg);
    }

    protected void convert(BaseViewHolder baseViewHolder, MsgDetailListEntity msgDetailListEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        TextView textView;
        if (itemViewType == 1) {
            int i = 0;
            if (msgDetailListEntity.status == -1 && System.currentTimeMillis() - NumberUtils.string2long(msgDetailListEntity.time) > OUT_TIME) {
                msgDetailListEntity.status = 0;
            }
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.fq_loading_img);
            imageView.setImageResource(msgDetailListEntity.status == -1 ? R.drawable.fq_ic_private_msg_loading_anim : R.drawable.fq_ic_private_msg_send_fail);
            if (msgDetailListEntity.status == 1) {
                i = 4;
            }
            imageView.setVisibility(i);
            textView = (TextView) baseViewHolder.getView(R.id.tv_my_msg_content);
            if (msgDetailListEntity.isRedLabelFlag()) {
                textView.setText(getSpannableString(msgDetailListEntity));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                textView.setText(msgDetailListEntity.msg);
            }
        } else if (itemViewType == 2) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_avatar), msgDetailListEntity.targetAvatar, 6, ContextCompat.getColor(this.mContext, R.color.fq_colorWhite));
            textView = (TextView) baseViewHolder.getView(R.id.tv_other_msg_content);
            if (msgDetailListEntity.isRedLabelFlag()) {
                textView.setText(getSpannableString(msgDetailListEntity));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                textView.setText(msgDetailListEntity.msg);
            }
        }
    }

    private void ensureMessageListNotOver(MsgDetailListEntity msgDetailListEntity) {
        if (this.mData.size() + 1 >= MAX_ITEM_COUNT) {
            this.mData.removeAll(new ArrayList(this.mData.subList(0, 50)));
            notifyItemRangeRemoved(getHeaderLayoutCount() + 0, 50);
            DBUtils.deleteOldPrivateMsgDetailList(msgDetailListEntity.targetId);
        }
    }

    public void addMsg(MsgDetailListEntity msgDetailListEntity) {
        synchronized (this) {
            ensureMessageListNotOver(msgDetailListEntity);
            this.mData.add(msgDetailListEntity);
            notifyItemInserted(this.mData.size());
            if (getRecyclerView().canScrollVertically(1) == null) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    public void changeMsgStatus(String str, int i) {
        synchronized (this) {
            for (int i2 = 0; i2 < this.mData.size(); i2++) {
                MsgDetailListEntity msgDetailListEntity = (MsgDetailListEntity) this.mData.get(i2);
                if (TextUtils.equals(msgDetailListEntity.messageId, str)) {
                    msgDetailListEntity.status = i;
                    notifyItemChanged(i2 + getHeaderLayoutCount());
                    break;
                }
            }
        }
    }

    private android.text.SpannableString getSpannableString(com.slzhibo.library.model.db.MsgDetailListEntity r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r5.msg;
        r1 = new android.text.SpannableString;
        r1.<init>(r0);
        r5 = r5.flagContent;	 Catch:{ Exception -> 0x001c }
        r0 = r0.indexOf(r5);	 Catch:{ Exception -> 0x001c }
        r5 = r5.length();	 Catch:{ Exception -> 0x001c }
        r5 = r5 + r0;	 Catch:{ Exception -> 0x001c }
        r2 = new com.slzhibo.library.ui.adapter.MsgDetailListAdapter$1;	 Catch:{ Exception -> 0x001c }
        r2.<init>();	 Catch:{ Exception -> 0x001c }
        r3 = 33;	 Catch:{ Exception -> 0x001c }
        r1.setSpan(r2, r0, r5, r3);	 Catch:{ Exception -> 0x001c }
    L_0x001c:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.MsgDetailListAdapter.getSpannableString(com.slzhibo.library.model.db.MsgDetailListEntity):android.text.SpannableString");
    }
}
