package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.ui.view.custom.SJMsgUnlockView;
import com.slzhibo.library.ui.view.span.FDynamicDrawableSpan;
import com.slzhibo.library.ui.view.span.NetImageSpan;
import com.slzhibo.library.ui.view.span.VerticalImageSpan;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ChatMsgListAdapter extends BaseQuickAdapter<ChatEntity, BaseViewHolder> {
    private static final int MAX_ITEM_COUNT = 400;
    private final String GIFT_NUM_1 = "1";
    private final int invalidImgResID = -1;
    private boolean isBig = false;
    private OnItemClickListener listener;
    private SJMsgUnlockView msgUnlockView;

    public interface OnItemClickListener {
        void onItemClick(ChatEntity chatEntity);

        void onItemTextClick(ChatEntity chatEntity, Object obj);
    }

    public ChatMsgListAdapter(int i) {
        super(i);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }

    public void setTextSize(boolean z) {
        this.isBig = z;
        notifyDataSetChanged();
    }

    public void addMsg(ChatEntity chatEntity) {
        if (chatEntity != null) {
            if (this.mData == null) {
                this.mData = new LinkedList();
            }
            ensureMessageListNotOver(1);
            this.mData.add(chatEntity);
            notifyItemInserted(this.mData.size());
            if (getRecyclerView().canScrollVertically(1) == null) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    public void addMsgs(List<ChatEntity> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            if (this.mData == null) {
                this.mData = new LinkedList();
            }
            ensureMessageListNotOver(list.size());
            this.mData.addAll(list);
            notifyDataSetChanged();
            if (getRecyclerView().canScrollVertically(1) == null) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    private void ensureMessageListNotOver(int i) {
        if (i + this.mData.size() > 400) {
            this.mData.removeAll(new ArrayList(this.mData.subList(100, 200)));
            notifyItemRangeRemoved(100, 100);
        }
    }

    public void convert(com.slzhibo.library.utils.adapter.BaseViewHolder r18, com.slzhibo.library.model.ChatEntity r19) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r17 = this;
        r0 = r17;
        r1 = r18;
        r2 = r19;
        r3 = "</font>";
        r4 = com.slzhibo.library.R.id.ll_msg_bg;
        r4 = r1.getView(r4);
        r4 = (android.widget.LinearLayout) r4;
        r5 = com.slzhibo.library.R.id.tv_chat_text;
        r5 = r1.getView(r5);
        r5 = (android.widget.TextView) r5;
        r6 = com.slzhibo.library.R.id.user_grade_view;
        r6 = r1.getView(r6);
        r6 = (com.slzhibo.library.ui.view.custom.UserGradeView) r6;
        r7 = 8;
        r6.setVisibility(r7);
        r8 = com.slzhibo.library.R.id.iv_mark;
        r8 = r1.getView(r8);
        r8 = (android.widget.ImageView) r8;
        r8.setVisibility(r7);
        if (r2 != 0) goto L_0x0033;
    L_0x0032:
        return;
    L_0x0033:
        r7 = r19.getMsgText();
        r7 = android.text.TextUtils.isEmpty(r7);
        if (r7 == 0) goto L_0x003e;
    L_0x003d:
        return;
    L_0x003e:
        r7 = r0.mContext;
        r9 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_gray;
        r7 = androidx.core.content.ContextCompat.getDrawable(r7, r9);
        r4.setBackground(r7);
        r7 = r0.isBig;
        if (r7 == 0) goto L_0x0050;
    L_0x004d:
        r7 = 1099956224; // 0x41900000 float:18.0 double:5.43450582E-315;
        goto L_0x0052;
    L_0x0050:
        r7 = 1094713344; // 0x41400000 float:12.0 double:5.408602553E-315;
    L_0x0052:
        r9 = 2;
        r5.setTextSize(r9, r7);
        r7 = r0.mContext;
        r10 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r7 = androidx.core.content.ContextCompat.getColor(r7, r10);
        r5.setTextColor(r7);
        r7 = 0;
        r5.setMovementMethod(r7);
        r7 = r19.getMsgType();
        r10 = "   ";
        r12 = "  ";
        r13 = " ";
        r15 = 33;
        r11 = 1;
        r14 = 0;
        switch(r7) {
            case 0: goto L_0x08d5;
            case 1: goto L_0x0767;
            case 2: goto L_0x074b;
            case 3: goto L_0x0767;
            case 4: goto L_0x06de;
            case 5: goto L_0x06b7;
            case 6: goto L_0x0689;
            case 7: goto L_0x0675;
            case 8: goto L_0x0654;
            case 9: goto L_0x061b;
            case 10: goto L_0x0607;
            case 11: goto L_0x05e2;
            case 12: goto L_0x054e;
            case 13: goto L_0x0514;
            case 14: goto L_0x0473;
            case 15: goto L_0x0440;
            case 16: goto L_0x03a4;
            case 17: goto L_0x0321;
            case 18: goto L_0x0321;
            case 19: goto L_0x02d5;
            case 20: goto L_0x0290;
            case 21: goto L_0x0264;
            case 22: goto L_0x0226;
            case 23: goto L_0x0160;
            case 24: goto L_0x0078;
            default: goto L_0x0076;
        };
    L_0x0076:
        goto L_0x09b3;
    L_0x0078:
        r3 = r0.msgUnlockView;
        if (r3 != 0) goto L_0x0085;
    L_0x007c:
        r3 = new com.slzhibo.library.ui.view.custom.SJMsgUnlockView;
        r6 = r0.mContext;
        r3.<init>(r6);
        r0.msgUnlockView = r3;
    L_0x0085:
        r8.setVisibility(r14);
        r3 = com.slzhibo.library.R.drawable.fq_ic_live_msg_horn;
        r8.setImageResource(r3);
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_sj_sys_notification;
        r3 = r3.getString(r4);
        r4 = r19.getTargetName();
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r3);
        r7 = r19.getTargetId();
        r7 = android.text.TextUtils.isEmpty(r7);
        if (r7 == 0) goto L_0x00be;
    L_0x00b6:
        r7 = r19.getMsgText();
        r6.append(r7);
        goto L_0x00cb;
    L_0x00be:
        r6.append(r4);
        r6.append(r13);
        r7 = r19.getMsgText();
        r6.append(r7);
    L_0x00cb:
        r6.append(r10);
        r6 = r6.toString();
        r7 = new android.text.SpannableString;
        r7.<init>(r6);
        r8 = r6.length();
        r8 = r8 - r11;
        r9 = r6.length();
        r10 = r0.msgUnlockView;
        r10 = r0.getViewBitmap(r10);
        if (r10 == 0) goto L_0x015b;
    L_0x00e8:
        r10 = com.blankj.utilcode.util.ImageUtils.bitmap2Drawable(r10);
        r10 = r0.formatDrawableBounds(r10);
        if (r10 == 0) goto L_0x015b;
    L_0x00f2:
        r12 = r19.getTargetId();
        r12 = android.text.TextUtils.isEmpty(r12);
        if (r12 != 0) goto L_0x0142;
    L_0x00fc:
        r12 = new android.text.style.ForegroundColorSpan;
        r13 = r0.mContext;
        r14 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r13 = androidx.core.content.ContextCompat.getColor(r13, r14);
        r12.<init>(r13);
        r3 = r3.length();
        r3 = r3 + r11;
        r11 = 0;
        r7.setSpan(r12, r11, r3, r15);
        r3 = r6.indexOf(r4);
        r4 = r4.length();
        r4 = r4 + r3;
        r11 = new android.text.style.ForegroundColorSpan;
        r12 = r0.mContext;
        r13 = com.slzhibo.library.R.color.fq_live_msg_audience_color;
        r12 = androidx.core.content.ContextCompat.getColor(r12, r13);
        r11.<init>(r12);
        r12 = r4 + 1;
        r7.setSpan(r11, r3, r12, r15);
        r3 = new android.text.style.ForegroundColorSpan;
        r11 = r0.mContext;
        r12 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r11 = androidx.core.content.ContextCompat.getColor(r11, r12);
        r3.<init>(r11);
        r6 = r6.length();
        r7.setSpan(r3, r4, r6, r15);
        goto L_0x0153;
    L_0x0142:
        r3 = new android.text.style.ForegroundColorSpan;
        r4 = r0.mContext;
        r6 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r4 = androidx.core.content.ContextCompat.getColor(r4, r6);
        r3.<init>(r4);
        r4 = 0;
        r7.setSpan(r3, r4, r9, r15);
    L_0x0153:
        r3 = new com.slzhibo.library.ui.view.span.VerticalImageSpan;
        r3.<init>(r10);
        r7.setSpan(r3, r8, r9, r15);
    L_0x015b:
        r5.setText(r7);
        goto L_0x09b3;
    L_0x0160:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = 0;
        r8.setVisibility(r3);
        r3 = com.slzhibo.library.R.drawable.fq_ic_ly_bluetooth;
        r8.setImageResource(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r19.getTargetId();
        r4 = java.lang.String.valueOf(r11);
        r3 = android.text.TextUtils.equals(r3, r4);
        if (r3 == 0) goto L_0x01af;
    L_0x018d:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_ly_bluetooth_connection_msg_tips;
        r6 = new java.lang.Object[r9];
        r7 = r19.getMsgText();
        r8 = 0;
        r6[r8] = r7;
        r7 = r0.mContext;
        r7 = com.slzhibo.library.utils.AppUtils.getBluetoothDeviceText(r7);
        r6[r11] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x01af:
        r3 = r19.getTargetId();
        r4 = java.lang.String.valueOf(r9);
        r3 = android.text.TextUtils.equals(r3, r4);
        if (r3 == 0) goto L_0x01c6;
    L_0x01bd:
        r3 = r19.getMsgText();
        r5.setText(r3);
        goto L_0x09b3;
    L_0x01c6:
        r3 = r19.getTargetId();
        r4 = 3;
        r6 = java.lang.String.valueOf(r4);
        r3 = android.text.TextUtils.equals(r3, r6);
        if (r3 == 0) goto L_0x01fd;
    L_0x01d5:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.string.fq_ly_bluetooth_connection_msg_tips_3;
        r4 = new java.lang.Object[r4];
        r7 = r19.getMsgSendName();
        r8 = 0;
        r4[r8] = r7;
        r7 = r0.mContext;
        r7 = com.slzhibo.library.utils.AppUtils.getBluetoothDeviceText(r7);
        r4[r11] = r7;
        r7 = r19.getMsgText();
        r4[r9] = r7;
        r3 = r3.getString(r6, r4);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x01fd:
        r3 = r19.getTargetId();
        r4 = 4;
        r4 = java.lang.String.valueOf(r4);
        r3 = android.text.TextUtils.equals(r3, r4);
        if (r3 == 0) goto L_0x09b3;
    L_0x020c:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_ly_free_model_tips;
        r6 = new java.lang.Object[r11];
        r7 = r19.getMsgText();
        r10 = 0;
        r6[r10] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0226:
        r10 = 0;
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r8.setVisibility(r10);
        r3 = com.slzhibo.library.R.drawable.fq_ic_live_msg_product_buy;
        r8.setImageResource(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_hj_msg_user_buy;
        r6 = new java.lang.Object[r9];
        r7 = r19.getMsgSendName();
        r6[r10] = r7;
        r7 = r19.getMsgText();
        r6[r11] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0264:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_gray;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_msg_sys_broadcast;
        r6 = new java.lang.Object[r11];
        r7 = r19.getMsgText();
        r10 = 0;
        r6[r10] = r7;
        r3 = r3.getString(r4, r6);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0290:
        r10 = 0;
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r8.setVisibility(r10);
        r3 = com.slzhibo.library.R.drawable.fq_ic_live_msg_horn;
        r8.setImageResource(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_msg_nobility_horn;
        r6 = 3;
        r6 = new java.lang.Object[r6];
        r7 = r19.getMsgSendName();
        r6[r10] = r7;
        r7 = r19.getMsgText();
        r6[r11] = r7;
        r7 = r19.getTargetName();
        r6[r9] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x02d5:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = 0;
        r8.setVisibility(r3);
        r4 = com.slzhibo.library.R.drawable.fq_ic_live_msg_turntable;
        r8.setImageResource(r4);
        r4 = r0.mContext;
        r6 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r4 = androidx.core.content.ContextCompat.getColor(r4, r6);
        r5.setTextColor(r4);
        r4 = r0.mContext;
        r6 = com.slzhibo.library.R.string.fq_msg_luck_notice_tips_1;
        r7 = 4;
        r7 = new java.lang.Object[r7];
        r8 = r19.getMsgSendName();
        r7[r3] = r8;
        r3 = r19.getPropId();
        r7[r11] = r3;
        r3 = r19.getPropName();
        r7[r9] = r3;
        r3 = r19.getPropNum();
        r8 = 3;
        r7[r8] = r3;
        r3 = r4.getString(r6, r7);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0321:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = 0;
        r8.setVisibility(r3);
        r3 = r19.getMsgType();
        r4 = 17;
        if (r3 != r4) goto L_0x033b;
    L_0x0338:
        r16 = 1;
        goto L_0x033d;
    L_0x033b:
        r16 = 0;
    L_0x033d:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = r19.getMsgText();
        r3.append(r4);
        if (r16 == 0) goto L_0x0357;
    L_0x0356:
        r10 = r12;
    L_0x0357:
        r3.append(r10);
        r3 = r3.toString();
        r4 = new android.text.SpannableString;
        r4.<init>(r3);
        r6 = r3.length();
        r6 = r6 - r11;
        r3 = r3.length();
        r7 = r19.getTargetId();
        r7 = android.text.TextUtils.isEmpty(r7);
        if (r7 == 0) goto L_0x038f;
    L_0x0376:
        if (r16 == 0) goto L_0x037b;
    L_0x0378:
        r7 = com.slzhibo.library.R.drawable.fq_ic_live_msg_nobility;
        goto L_0x037d;
    L_0x037b:
        r7 = com.slzhibo.library.R.drawable.fq_ic_live_msg_attention;
    L_0x037d:
        r8.setImageResource(r7);
        if (r16 == 0) goto L_0x0385;
    L_0x0382:
        r7 = com.slzhibo.library.R.drawable.fq_ic_live_msg_yellow_arrow;
        goto L_0x0387;
    L_0x0385:
        r7 = com.slzhibo.library.R.drawable.fq_ic_live_msg_attention_add;
    L_0x0387:
        r7 = r0.getVerticalImageSpan(r7);
        r4.setSpan(r7, r6, r3, r15);
        goto L_0x039f;
    L_0x038f:
        if (r16 != 0) goto L_0x039f;
    L_0x0391:
        r3 = com.slzhibo.library.R.drawable.fq_ic_live_msg_attention_gray;
        r8.setImageResource(r3);
        r3 = r19.getMsgText();
        r4 = new android.text.SpannableString;
        r4.<init>(r3);
    L_0x039f:
        r5.setText(r4);
        goto L_0x09b3;
    L_0x03a4:
        r6 = "#{";
        r7 = "}#";
        r10 = "${";
        r11 = "}$";
        r13 = r19.getMsgText();
        r14 = r13.indexOf(r10);	 Catch:{ Exception -> 0x0418 }
        r15 = 0;	 Catch:{ Exception -> 0x0418 }
        r14 = r13.substring(r15, r14);	 Catch:{ Exception -> 0x0418 }
        r10 = r13.indexOf(r10);	 Catch:{ Exception -> 0x0418 }
        r10 = r10 + r9;	 Catch:{ Exception -> 0x0418 }
        r9 = r13.indexOf(r11);	 Catch:{ Exception -> 0x0418 }
        r9 = r13.substring(r10, r9);	 Catch:{ Exception -> 0x0418 }
        r9 = com.slzhibo.library.utils.AppUtils.formatGameDisplayPrice(r9, r15);	 Catch:{ Exception -> 0x0418 }
        r10 = r13.indexOf(r11);	 Catch:{ Exception -> 0x0418 }
        r11 = 2;	 Catch:{ Exception -> 0x0418 }
        r10 = r10 + r11;	 Catch:{ Exception -> 0x0418 }
        r10 = r13.substring(r10);	 Catch:{ Exception -> 0x0418 }
        r11 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0418 }
        r11.<init>();	 Catch:{ Exception -> 0x0418 }
        r11.append(r14);	 Catch:{ Exception -> 0x0418 }
        r11.append(r6);	 Catch:{ Exception -> 0x0418 }
        r11.append(r9);	 Catch:{ Exception -> 0x0418 }
        r11.append(r7);	 Catch:{ Exception -> 0x0418 }
        r11.append(r10);	 Catch:{ Exception -> 0x0418 }
        r11.append(r12);	 Catch:{ Exception -> 0x0418 }
        r9 = "<font color='#FF7676'>";	 Catch:{ Exception -> 0x0418 }
        r11.append(r9);	 Catch:{ Exception -> 0x0418 }
        r9 = r0.mContext;	 Catch:{ Exception -> 0x0418 }
        r10 = com.slzhibo.library.R.string.fq_game_play_btn_tips;	 Catch:{ Exception -> 0x0418 }
        r9 = r9.getString(r10);	 Catch:{ Exception -> 0x0418 }
        r11.append(r9);	 Catch:{ Exception -> 0x0418 }
        r11.append(r3);	 Catch:{ Exception -> 0x0418 }
        r13 = r11.toString();	 Catch:{ Exception -> 0x0418 }
        r9 = r13.contains(r6);	 Catch:{ Exception -> 0x0418 }
        if (r9 == 0) goto L_0x0418;	 Catch:{ Exception -> 0x0418 }
    L_0x0408:
        r9 = r13.contains(r7);	 Catch:{ Exception -> 0x0418 }
        if (r9 == 0) goto L_0x0418;	 Catch:{ Exception -> 0x0418 }
    L_0x040e:
        r9 = "<font color='#FFD349'>";	 Catch:{ Exception -> 0x0418 }
        r13 = r13.replace(r6, r9);	 Catch:{ Exception -> 0x0418 }
        r13 = r13.replace(r7, r3);	 Catch:{ Exception -> 0x0418 }
    L_0x0418:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_notice;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = 0;
        r8.setVisibility(r3);
        r3 = com.slzhibo.library.R.drawable.fq_ic_live_msg_chess;
        r8.setImageResource(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = android.text.Html.fromHtml(r13);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0440:
        r3 = r0.mContext;
        r6 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_gray;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r6);
        r4.setBackground(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_congratulations_exp_grade_update;
        r6 = 2;
        r6 = new java.lang.Object[r6];
        r7 = r19.getMsgSendName();
        r8 = 0;
        r6[r8] = r7;
        r7 = r19.getExpGrade();
        r6[r11] = r7;
        r3 = r3.getString(r4, r6);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0473:
        r3 = r0.mContext;
        r7 = com.slzhibo.library.R.drawable.fq_shape_msg_bg_gray;
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r7);
        r4.setBackground(r3);
        r3 = r0.getIconEntity(r2, r6);
        r4 = r19.getMsgSendName();
        r6 = r3.value;
        r6 = r6.length();
        r7 = r4.length();
        r7 = r7 + r6;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = r3.value;
        r8.append(r9);
        r8.append(r4);
        r8.append(r13);
        r4 = r19.getMsgText();
        r8.append(r4);
        r8.append(r12);
        r4 = new android.text.SpannableString;
        r8 = r8.toString();
        r3.value = r8;
        r4.<init>(r8);
        r0.setIcon(r3, r4, r5);
        r8 = new android.text.style.ForegroundColorSpan;
        r9 = r0.mContext;
        r10 = r19.getNobilityType();
        r10 = r0.getMsgTextJoinColorRes(r10);
        r9 = androidx.core.content.ContextCompat.getColor(r9, r10);
        r8.<init>(r9);
        r4.setSpan(r8, r6, r7, r15);
        r6 = new android.text.style.ForegroundColorSpan;
        r8 = r0.mContext;
        r9 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r9);
        r6.<init>(r8);
        r8 = r3.value;
        r8 = r8.length();
        r4.setSpan(r6, r7, r8, r15);
        r6 = r19.getNobilityType();
        r6 = r0.getNobilityBadgeDrawableRes(r6);
        r7 = -1;
        if (r6 == r7) goto L_0x050f;
    L_0x04f0:
        r7 = r0.mContext;
        r6 = androidx.core.content.ContextCompat.getDrawable(r7, r6);
        r6 = r0.formatDrawableBounds(r6);
        r7 = new com.slzhibo.library.ui.view.span.VerticalImageSpan;
        r7.<init>(r6);
        r6 = r3.value;
        r6 = r6.length();
        r6 = r6 - r11;
        r3 = r3.value;
        r3 = r3.length();
        r4.setSpan(r7, r6, r3, r15);
    L_0x050f:
        r5.setText(r4);
        goto L_0x09b3;
    L_0x0514:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_gift_box_broadcast_tips;
        r6 = 4;
        r6 = new java.lang.Object[r6];
        r7 = r19.getMsgSendName();
        r8 = 0;
        r6[r8] = r7;
        r7 = r19.getTargetName();
        r6[r11] = r7;
        r7 = r19.getPropNum();
        r8 = 2;
        r6[r8] = r7;
        r7 = r19.getPropName();
        r8 = 3;
        r6[r8] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x054e:
        r3 = r19.getGuardType();
        r3 = com.slzhibo.library.utils.AppUtils.isYearGuard(r3);
        if (r3 == 0) goto L_0x055b;
    L_0x0558:
        r3 = com.slzhibo.library.R.drawable.fq_guard_year_bg_shape;
        goto L_0x055d;
    L_0x055b:
        r3 = com.slzhibo.library.R.drawable.fq_guard_mouth_bg_shape;
    L_0x055d:
        r7 = r19.getGuardType();
        r7 = com.slzhibo.library.utils.AppUtils.isYearGuard(r7);
        if (r7 == 0) goto L_0x056a;
    L_0x0567:
        r7 = com.slzhibo.library.R.color.fq_guard_year_text_bg;
        goto L_0x056c;
    L_0x056a:
        r7 = com.slzhibo.library.R.color.fq_guard_mouth_text_bg;
    L_0x056c:
        r8 = r0.mContext;
        r3 = androidx.core.content.ContextCompat.getDrawable(r8, r3);
        r4.setBackground(r3);
        r3 = r0.getIconEntity(r2, r6);
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r6 = r19.getMsgSendName();
        r4.append(r6);
        r4.append(r13);
        r4 = r4.toString();
        r6 = r0.mContext;
        r8 = com.slzhibo.library.R.string.fq_open_guard_tip;
        r6 = r6.getString(r8);
        r8 = r3.value;
        r8 = r8.length();
        r9 = r4.length();
        r8 = r8 + r9;
        r9 = r6.length();
        r8 = r8 + r9;
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r10 = r3.value;
        r9.append(r10);
        r9.append(r4);
        r9.append(r6);
        r4 = r19.getMsgText();
        r9.append(r4);
        r4 = new android.text.SpannableString;
        r6 = r9.toString();
        r3.value = r6;
        r4.<init>(r6);
        r0.setIcon(r3, r4, r5);
        r6 = new android.text.style.ForegroundColorSpan;
        r9 = r0.mContext;
        r7 = androidx.core.content.ContextCompat.getColor(r9, r7);
        r6.<init>(r7);
        r3 = r3.value;
        r3 = r3.length();
        r4.setSpan(r6, r8, r3, r15);
        r5.setText(r4);
        goto L_0x09b3;
    L_0x05e2:
        r3 = r19.getExpGrade();
        r4 = r0.mContext;
        r6 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r4 = androidx.core.content.ContextCompat.getColor(r4, r6);
        r5.setTextColor(r4);
        r4 = r0.mContext;
        r6 = com.slzhibo.library.R.string.fq_speak_level_tip_for_socket;
        r7 = new java.lang.Object[r11];
        r8 = 0;
        r7[r8] = r3;
        r3 = r4.getString(r6, r7);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0607:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r19.getMsgText();
        r5.setText(r3);
        goto L_0x09b3;
    L_0x061b:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = r19.getRole();
        r4 = com.slzhibo.library.utils.AppUtils.isHouseSuperManager(r4);
        if (r4 == 0) goto L_0x0635;
    L_0x0632:
        r4 = com.slzhibo.library.R.string.fq_warn_content_out_room_forever;
        goto L_0x0637;
    L_0x0635:
        r4 = com.slzhibo.library.R.string.fq_warn_content_out_room;
    L_0x0637:
        r6 = 2;
        r6 = new java.lang.Object[r6];
        r7 = r19.getTargetName();
        r8 = 0;
        r6[r8] = r7;
        r7 = r19.getMsgSendName();
        r6[r11] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0654:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_modify_title_tip;
        r6 = new java.lang.Object[r11];
        r7 = r19.getMsgText();
        r8 = 0;
        r6[r8] = r7;
        r3 = r3.getString(r4, r6);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0675:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r19.getMsgText();
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0689:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = r19.isSetManager();
        if (r4 == 0) goto L_0x069f;
    L_0x069c:
        r4 = com.slzhibo.library.R.string.fq_appoint_house_manage;
        goto L_0x06a1;
    L_0x069f:
        r4 = com.slzhibo.library.R.string.fq_cancel_appoint_house_manage;
    L_0x06a1:
        r6 = new java.lang.Object[r11];
        r7 = r19.getTargetName();
        r8 = 0;
        r6[r8] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x06b7:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = com.slzhibo.library.utils.AppUtils.getLiveSysMsgStr();
        r3.append(r4);
        r4 = r19.getMsgText();
        r3.append(r4);
        r3 = r3.toString();
        r5.setText(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        goto L_0x09b3;
    L_0x06de:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r19.getRole();
        r3 = com.slzhibo.library.utils.AppUtils.isHouseSuperManager(r3);
        if (r3 == 0) goto L_0x0721;
    L_0x06f3:
        r3 = r19.getUid();
        r4 = r19.getAnchorId();
        r3 = android.text.TextUtils.equals(r3, r4);
        if (r3 != 0) goto L_0x0721;
    L_0x0701:
        r1 = r0.mContext;
        r3 = com.slzhibo.library.R.string.fq_banned_forever;
        r4 = 2;
        r4 = new java.lang.Object[r4];
        r6 = r19.getTargetName();
        r7 = 0;
        r4[r7] = r6;
        r2 = r19.getMsgSendName();
        r4[r11] = r2;
        r1 = r1.getString(r3, r4);
        r1 = android.text.Html.fromHtml(r1);
        r5.setText(r1);
        return;
    L_0x0721:
        r3 = r0.mContext;
        r4 = r19.isSomeoneBanPost();
        if (r4 == 0) goto L_0x072c;
    L_0x0729:
        r4 = com.slzhibo.library.R.string.fq_banned;
        goto L_0x072e;
    L_0x072c:
        r4 = com.slzhibo.library.R.string.fq_banned_cancel;
    L_0x072e:
        r6 = 2;
        r6 = new java.lang.Object[r6];
        r7 = r19.getTargetName();
        r8 = 0;
        r6[r8] = r7;
        r7 = r19.getMsgSendName();
        r6[r11] = r7;
        r3 = r3.getString(r4, r6);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x074b:
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.color.fq_live_msg_notice_color;
        r3 = androidx.core.content.ContextCompat.getColor(r3, r4);
        r5.setTextColor(r3);
        r3 = r0.mContext;
        r4 = com.slzhibo.library.R.string.fq_socket_reconnet_click;
        r3 = r3.getString(r4);
        r3 = android.text.Html.fromHtml(r3);
        r5.setText(r3);
        goto L_0x09b3;
    L_0x0767:
        r3 = r19.getGuardType();
        if (r3 <= 0) goto L_0x0787;
    L_0x076d:
        r3 = r0.mContext;
        r7 = r19.getGuardType();
        r8 = "3";
        r8 = com.slzhibo.library.utils.NumberUtils.string2int(r8);
        if (r7 != r8) goto L_0x077e;
    L_0x077b:
        r7 = com.slzhibo.library.R.drawable.fq_guard_year_chat_bg_shape;
        goto L_0x0780;
    L_0x077e:
        r7 = com.slzhibo.library.R.drawable.fq_guard_week_chat_bg_shape;
    L_0x0780:
        r3 = androidx.core.content.ContextCompat.getDrawable(r3, r7);
        r4.setBackground(r3);
    L_0x0787:
        r3 = r0.getIconEntity(r2, r6);
        r4 = r19.getMsgSendName();
        r6 = r3.value;
        r6 = r6.length();
        r7 = r4.length();
        r7 = r7 + r6;
        r8 = r19.getRole();
        r9 = r19.getMsgType();
        r8 = r0.getColonStr(r8, r9);
        r8 = r8.length();
        r7 = r7 + r8;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = r3.value;
        r8.append(r9);
        r8.append(r4);
        r4 = r19.getRole();
        r9 = r19.getMsgType();
        r4 = r0.getColonStr(r4, r9);
        r8.append(r4);
        r4 = r19.getMsgText();
        r8.append(r4);
        r4 = new android.text.SpannableString;
        r8 = r8.toString();
        r3.value = r8;
        r4.<init>(r8);
        r0.setIcon(r3, r4, r5);
        r8 = new android.text.style.ForegroundColorSpan;
        r9 = r19.getMsgType();
        r10 = r19.getRole();
        r9 = r0.getRoleMsgColor(r9, r10);
        r8.<init>(r9);
        r4.setSpan(r8, r6, r7, r15);
        r6 = r19.getMsgType();
        if (r6 != r11) goto L_0x0880;
    L_0x07f6:
        r6 = r19.getGiftName();	 Catch:{ Exception -> 0x0869 }
        r8 = r19.getGiftNum();	 Catch:{ Exception -> 0x0869 }
        r9 = r0.mContext;	 Catch:{ Exception -> 0x0869 }
        r10 = com.slzhibo.library.R.string.fq_give_to_anchor;	 Catch:{ Exception -> 0x0869 }
        r9 = r9.getString(r10);	 Catch:{ Exception -> 0x0869 }
        r9 = r9.length();	 Catch:{ Exception -> 0x0869 }
        r9 = r9 + r7;	 Catch:{ Exception -> 0x0869 }
        r10 = "1";	 Catch:{ Exception -> 0x0869 }
        r10 = android.text.TextUtils.equals(r10, r8);	 Catch:{ Exception -> 0x0869 }
        if (r10 == 0) goto L_0x0819;	 Catch:{ Exception -> 0x0869 }
    L_0x0813:
        r6 = r6.length();	 Catch:{ Exception -> 0x0869 }
        r6 = r6 + r9;	 Catch:{ Exception -> 0x0869 }
        goto L_0x0824;	 Catch:{ Exception -> 0x0869 }
    L_0x0819:
        r6 = r6.length();	 Catch:{ Exception -> 0x0869 }
        r6 = r6 + r9;	 Catch:{ Exception -> 0x0869 }
        r8 = r8.length();	 Catch:{ Exception -> 0x0869 }
        r6 = r6 + r8;	 Catch:{ Exception -> 0x0869 }
        r6 = r6 + r11;	 Catch:{ Exception -> 0x0869 }
    L_0x0824:
        r8 = r3.value;	 Catch:{ Exception -> 0x0869 }
        r8 = r8.length();	 Catch:{ Exception -> 0x0869 }
        if (r6 <= r8) goto L_0x0832;	 Catch:{ Exception -> 0x0869 }
    L_0x082c:
        r6 = r3.value;	 Catch:{ Exception -> 0x0869 }
        r6 = r6.length();	 Catch:{ Exception -> 0x0869 }
    L_0x0832:
        r8 = new android.text.style.ForegroundColorSpan;	 Catch:{ Exception -> 0x0869 }
        r10 = r0.mContext;	 Catch:{ Exception -> 0x0869 }
        r11 = com.slzhibo.library.R.color.fq_live_msg_white_color;	 Catch:{ Exception -> 0x0869 }
        r10 = androidx.core.content.ContextCompat.getColor(r10, r11);	 Catch:{ Exception -> 0x0869 }
        r8.<init>(r10);	 Catch:{ Exception -> 0x0869 }
        r4.setSpan(r8, r7, r9, r15);	 Catch:{ Exception -> 0x0869 }
        r8 = new android.text.style.ForegroundColorSpan;	 Catch:{ Exception -> 0x0869 }
        r10 = r0.mContext;	 Catch:{ Exception -> 0x0869 }
        r11 = com.slzhibo.library.R.color.fq_live_msg_gift_color;	 Catch:{ Exception -> 0x0869 }
        r10 = androidx.core.content.ContextCompat.getColor(r10, r11);	 Catch:{ Exception -> 0x0869 }
        r8.<init>(r10);	 Catch:{ Exception -> 0x0869 }
        r4.setSpan(r8, r9, r6, r15);	 Catch:{ Exception -> 0x0869 }
        r8 = new android.text.style.ForegroundColorSpan;	 Catch:{ Exception -> 0x0869 }
        r9 = r0.mContext;	 Catch:{ Exception -> 0x0869 }
        r10 = com.slzhibo.library.R.color.fq_live_msg_white_color;	 Catch:{ Exception -> 0x0869 }
        r9 = androidx.core.content.ContextCompat.getColor(r9, r10);	 Catch:{ Exception -> 0x0869 }
        r8.<init>(r9);	 Catch:{ Exception -> 0x0869 }
        r9 = r3.value;	 Catch:{ Exception -> 0x0869 }
        r9 = r9.length();	 Catch:{ Exception -> 0x0869 }
        r4.setSpan(r8, r6, r9, r15);	 Catch:{ Exception -> 0x0869 }
        goto L_0x08a3;
    L_0x0869:
        r6 = new android.text.style.ForegroundColorSpan;
        r8 = r0.mContext;
        r9 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r9);
        r6.<init>(r8);
        r8 = r3.value;
        r8 = r8.length();
        r4.setSpan(r6, r7, r8, r15);
        goto L_0x08a3;
    L_0x0880:
        r6 = new android.text.style.ForegroundColorSpan;
        r8 = r0.mContext;
        r9 = r19.getRole();
        r9 = com.slzhibo.library.utils.AppUtils.isHouseSuperManager(r9);
        if (r9 == 0) goto L_0x0891;
    L_0x088e:
        r9 = com.slzhibo.library.R.color.fq_live_msg_red_dark_color;
        goto L_0x0893;
    L_0x0891:
        r9 = com.slzhibo.library.R.color.fq_live_msg_white_color;
    L_0x0893:
        r8 = androidx.core.content.ContextCompat.getColor(r8, r9);
        r6.<init>(r8);
        r8 = r3.value;
        r8 = r8.length();
        r4.setSpan(r6, r7, r8, r15);
    L_0x08a3:
        r6 = r19.getRole();
        r6 = r0.isSendNameDrawableRight(r6);
        if (r6 == 0) goto L_0x08d0;
    L_0x08ad:
        r3 = r3.value;
        r6 = r19.getMsgText();
        r3 = r3.indexOf(r6);
        r6 = 2;
        if (r3 < r6) goto L_0x08d0;
    L_0x08ba:
        r6 = new android.text.style.ForegroundColorSpan;
        r7 = r19.getMsgType();
        r8 = r19.getRole();
        r7 = r0.getRoleMsgColor(r7, r8);
        r6.<init>(r7);
        r7 = r3 + -2;
        r4.setSpan(r6, r7, r3, r15);
    L_0x08d0:
        r5.setText(r4);
        goto L_0x09b3;
    L_0x08d5:
        r3 = r0.getIconEntity(r2, r6);
        r4 = r19.getMsgSendName();
        r6 = r3.value;
        r6 = r6.length();
        r7 = r4.length();
        r7 = r7 + r6;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = r3.value;
        r8.append(r9);
        r8.append(r4);
        r8.append(r13);
        r4 = r19.getMsgText();
        r8.append(r4);
        r4 = r19.getCarIcon();
        r4 = android.text.TextUtils.isEmpty(r4);
        if (r4 != 0) goto L_0x090c;
    L_0x0909:
        r8.append(r12);
    L_0x090c:
        r4 = new android.text.SpannableString;
        r8 = r8.toString();
        r3.value = r8;
        r4.<init>(r8);
        r0.setIcon(r3, r4, r5);
        r8 = new android.text.style.ForegroundColorSpan;
        r9 = r0.mContext;
        r10 = r19.getNobilityType();
        r10 = r0.getMsgTextJoinColorRes(r10);
        r9 = androidx.core.content.ContextCompat.getColor(r9, r10);
        r8.<init>(r9);
        r4.setSpan(r8, r6, r7, r15);
        r6 = new android.text.style.ForegroundColorSpan;
        r8 = r0.mContext;
        r9 = com.slzhibo.library.R.color.fq_live_msg_white_color;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r9);
        r6.<init>(r8);
        r8 = r3.value;
        r8 = r8.length();
        r4.setSpan(r6, r7, r8, r15);
        r6 = r19.getCarIcon();
        r6 = android.text.TextUtils.isEmpty(r6);
        if (r6 != 0) goto L_0x09b0;
    L_0x0950:
        r6 = com.slzhibo.library.download.CarDownLoadManager.getInstance();
        r7 = r19.getCarIcon();
        r6 = r6.getDownloadFile(r7);
        r7 = r3.value;
        r7 = r7.length();
        r7 = r7 - r11;
        r3 = r3.value;
        r3 = r3.length();
        r8 = 1106247680; // 0x41f00000 float:30.0 double:5.465589745E-315;
        if (r6 == 0) goto L_0x099a;
    L_0x096d:
        r9 = com.slzhibo.library.utils.FileUtils.isFile(r6);
        if (r9 == 0) goto L_0x099a;
    L_0x0973:
        r6 = com.blankj.utilcode.util.ImageUtils.getBitmap(r6);
        r9 = 1108082688; // 0x420c0000 float:35.0 double:5.47465589E-315;
        r9 = com.blankj.utilcode.util.ConvertUtils.dp2px(r9);
        r8 = com.blankj.utilcode.util.ConvertUtils.dp2px(r8);
        r6 = com.blankj.utilcode.util.ImageUtils.scale(r6, r9, r8);
        if (r6 == 0) goto L_0x09b0;
    L_0x0987:
        r6 = com.blankj.utilcode.util.ImageUtils.bitmap2Drawable(r6);
        r6 = r0.formatDrawableBounds(r6);
        if (r6 == 0) goto L_0x09b0;
    L_0x0991:
        r8 = new com.slzhibo.library.ui.view.span.VerticalImageSpan;
        r8.<init>(r6);
        r4.setSpan(r8, r7, r3, r15);
        goto L_0x09b0;
    L_0x099a:
        r6 = new com.slzhibo.library.ui.view.span.NetImageSpan;
        r6.<init>(r5);
        r9 = r19.getCarIcon();
        r6.setUrl(r9);
        r8 = com.blankj.utilcode.util.ConvertUtils.dp2px(r8);
        r6.setHeight(r8);
        r4.setSpan(r6, r7, r3, r15);
    L_0x09b0:
        r5.setText(r4);
    L_0x09b3:
        r1 = r1.itemView;
        r3 = new com.slzhibo.library.ui.adapter.-$$Lambda$ChatMsgListAdapter$StoJU_xr4_P8HeK72IUIhCxF6I0;
        r3.<init>(r0, r2);
        r1.setOnClickListener(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.ChatMsgListAdapter.convert(com.slzhibo.library.utils.adapter.BaseViewHolder, com.slzhibo.library.model.ChatEntity):void");
    }

    public /* synthetic */ void lambda$convert$0$ChatMsgListAdapter(ChatEntity chatEntity, View view) {
        view = this.listener;
        if (view != null) {
            view.onItemClick(chatEntity);
        }
    }

    private void setIcon(IconEntity iconEntity, SpannableString spannableString, TextView textView) {
        setIcon(iconEntity, spannableString, "", textView);
    }

    private void setIcon(IconEntity iconEntity, SpannableString spannableString, String str, TextView textView) {
        List markUrls = iconEntity.getMarkUrls();
        int length = TextUtils.isEmpty(str) ? null : str.length();
        for (str = null; str < markUrls.size(); str++) {
            String str2 = (String) markUrls.get(str);
            int i = (length + 2) - 1;
            int i2 = -1;
            switch (str2.hashCode()) {
                case -2082608924:
                    if (str2.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                        i2 = 3;
                        break;
                    }
                    break;
                case -1962995782:
                    if (str2.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                        i2 = 0;
                        break;
                    }
                    break;
                case -186628225:
                    if (str2.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                        i2 = 2;
                        break;
                    }
                    break;
                case 3506294:
                    if (str2.equals(ConstantUtils.ROLE_ICON_KEY)) {
                        i2 = 1;
                        break;
                    }
                    break;
                default:
                    break;
            }
            Drawable drawable;
            if (i2 == 0) {
                drawable = iconEntity.userGradeDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable), length, i, 33);
                }
            } else if (i2 == 1) {
                drawable = iconEntity.roleDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable), length, i, 33);
                }
            } else if (i2 == 2) {
                drawable = iconEntity.guardDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable), length, i, 33);
                }
            } else if (i2 == 3) {
                drawable = iconEntity.nobilityDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable), length, i, 33);
                }
            } else if (textView != null) {
                FDynamicDrawableSpan netImageSpan = new NetImageSpan(textView);
                netImageSpan.setUrl(str2);
                netImageSpan.setHeight(ConvertUtils.dp2px(21.0f));
                spannableString.setSpan(netImageSpan, length, i, 33);
            }
            length = i + 1;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.slzhibo.library.model.IconEntity getIconEntity(com.slzhibo.library.model.ChatEntity r13, com.slzhibo.library.ui.view.custom.UserGradeView r14) {
        /*
        r12 = this;
        r0 = r13.getMarkUrls();
        r1 = new com.slzhibo.library.model.IconEntity;
        r1.<init>();
        r2 = new java.util.ArrayList;
        r2.<init>();
        r1.urls = r2;
        if (r0 == 0) goto L_0x011f;
    L_0x0012:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = 0;
        r4 = 0;
    L_0x0019:
        r5 = r0.size();
        if (r4 >= r5) goto L_0x0119;
    L_0x001f:
        r5 = r0.get(r4);
        r5 = (java.lang.String) r5;
        r6 = r5.hashCode();
        r7 = 3;
        r8 = 2;
        r9 = 1;
        r10 = -1;
        switch(r6) {
            case -2082608924: goto L_0x004f;
            case -1962995782: goto L_0x0045;
            case -186628225: goto L_0x003b;
            case 3506294: goto L_0x0031;
            default: goto L_0x0030;
        };
    L_0x0030:
        goto L_0x0059;
    L_0x0031:
        r6 = "role";
        r6 = r5.equals(r6);
        if (r6 == 0) goto L_0x0059;
    L_0x0039:
        r6 = 1;
        goto L_0x005a;
    L_0x003b:
        r6 = "guardType";
        r6 = r5.equals(r6);
        if (r6 == 0) goto L_0x0059;
    L_0x0043:
        r6 = 2;
        goto L_0x005a;
    L_0x0045:
        r6 = "expGrade";
        r6 = r5.equals(r6);
        if (r6 == 0) goto L_0x0059;
    L_0x004d:
        r6 = 0;
        goto L_0x005a;
    L_0x004f:
        r6 = "nobilityType";
        r6 = r5.equals(r6);
        if (r6 == 0) goto L_0x0059;
    L_0x0057:
        r6 = 3;
        goto L_0x005a;
    L_0x0059:
        r6 = -1;
    L_0x005a:
        r11 = "  ";
        if (r6 == 0) goto L_0x00f2;
    L_0x005e:
        if (r6 == r9) goto L_0x00c7;
    L_0x0060:
        if (r6 == r8) goto L_0x00a4;
    L_0x0062:
        if (r6 == r7) goto L_0x0074;
    L_0x0064:
        r6 = android.text.TextUtils.isEmpty(r5);
        if (r6 != 0) goto L_0x0115;
    L_0x006a:
        r6 = r1.urls;
        r6.add(r5);
        r2.append(r11);
        goto L_0x0115;
    L_0x0074:
        r6 = r13.getMsgType();
        r7 = 14;
        if (r6 != r7) goto L_0x0081;
    L_0x007c:
        r5 = 0;
        r1.nobilityDrawable = r5;
        goto L_0x0115;
    L_0x0081:
        r6 = r13.getNobilityType();
        r6 = r12.getNobilityBadgeDrawableRes(r6);
        if (r6 == r10) goto L_0x0115;
    L_0x008b:
        r7 = r12.mContext;
        r6 = androidx.core.content.ContextCompat.getDrawable(r7, r6);
        r6 = r12.formatDrawableBounds(r6);
        r1.nobilityDrawable = r6;
        r6 = r1.nobilityDrawable;
        if (r6 == 0) goto L_0x0115;
    L_0x009b:
        r2.append(r11);
        r6 = r1.urls;
        r6.add(r5);
        goto L_0x0115;
    L_0x00a4:
        r6 = r13.getGuardType();
        r6 = r12.getGuardIconRes(r6);
        if (r6 == r10) goto L_0x0115;
    L_0x00ae:
        r7 = r12.mContext;
        r6 = androidx.core.content.ContextCompat.getDrawable(r7, r6);
        r6 = r12.formatDrawableBounds(r6);
        r1.guardDrawable = r6;
        r6 = r1.guardDrawable;
        if (r6 == 0) goto L_0x0115;
    L_0x00be:
        r2.append(r11);
        r6 = r1.urls;
        r6.add(r5);
        goto L_0x0115;
    L_0x00c7:
        r6 = r13.getRole();
        r6 = r12.getRoleMsgIconRes(r6);
        if (r6 == r10) goto L_0x0115;
    L_0x00d1:
        r6 = r12.mContext;
        r7 = r13.getRole();
        r7 = r12.getRoleMsgIconRes(r7);
        r6 = androidx.core.content.ContextCompat.getDrawable(r6, r7);
        r6 = r12.formatDrawableBounds(r6);
        r1.roleDrawable = r6;
        r6 = r1.roleDrawable;
        if (r6 == 0) goto L_0x0115;
    L_0x00e9:
        r2.append(r11);
        r6 = r1.urls;
        r6.add(r5);
        goto L_0x0115;
    L_0x00f2:
        r6 = r13.getExpGrade();
        r14.initUserGradeMsg(r6, r9);
        r6 = r12.getViewBitmap(r14);
        if (r6 == 0) goto L_0x0115;
    L_0x00ff:
        r6 = com.blankj.utilcode.util.ImageUtils.bitmap2Drawable(r6);
        r6 = r12.formatDrawableBounds(r6);
        r1.userGradeDrawable = r6;
        r6 = r1.userGradeDrawable;
        if (r6 == 0) goto L_0x0115;
    L_0x010d:
        r2.append(r11);
        r6 = r1.urls;
        r6.add(r5);
    L_0x0115:
        r4 = r4 + 1;
        goto L_0x0019;
    L_0x0119:
        r13 = r2.toString();
        r1.value = r13;
    L_0x011f:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.ChatMsgListAdapter.getIconEntity(com.slzhibo.library.model.ChatEntity, com.slzhibo.library.ui.view.custom.UserGradeView):com.slzhibo.library.model.IconEntity");
    }

    private android.graphics.Bitmap getViewBitmap(android.view.View r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0);	 Catch:{ Exception -> 0x0023 }
        r2 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0);	 Catch:{ Exception -> 0x0023 }
        r4.measure(r1, r2);	 Catch:{ Exception -> 0x0023 }
        r1 = r4.getMeasuredWidth();	 Catch:{ Exception -> 0x0023 }
        r2 = r4.getMeasuredHeight();	 Catch:{ Exception -> 0x0023 }
        r4.layout(r0, r0, r1, r2);	 Catch:{ Exception -> 0x0023 }
        r4.buildDrawingCache();	 Catch:{ Exception -> 0x0023 }
        r4 = r4.getDrawingCache();	 Catch:{ Exception -> 0x0023 }
        r4 = android.graphics.Bitmap.createBitmap(r4);	 Catch:{ Exception -> 0x0023 }
        return r4;
    L_0x0023:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.ChatMsgListAdapter.getViewBitmap(android.view.View):android.graphics.Bitmap");
    }

    private int getRoleMsgColor(int i, String str) {
        if (AppUtils.isAnchor(str)) {
            return ContextCompat.getColor(this.mContext, R.color.fq_live_msg_anchor_color);
        }
        if (AppUtils.isHouseSuperManager(str)) {
            return ContextCompat.getColor(this.mContext, R.color.fq_live_msg_super_color);
        }
        if (AppUtils.isHouseManager(str) != null) {
            return ContextCompat.getColor(this.mContext, i == 1 ? R.color.fq_live_msg_gift_manager_color : R.color.fq_live_msg_manager_color);
        }
        return ContextCompat.getColor(this.mContext, i == 1 ? R.color.fq_live_msg_gift_audience_color : R.color.fq_live_msg_audience_color);
    }

    private String getColonStr(String str, int i) {
        str = isSendNameDrawableRight(str);
        String str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
        String str3 = " : ";
        if (str != null) {
            if (i != 1) {
                str2 = str3;
            }
            return str2;
        }
        if (i != 1) {
            str2 = str3;
        }
        return str2;
    }

    private boolean isSendNameDrawableRight(String str) {
        if (!(AppUtils.isAnchor(str) || AppUtils.isHouseManager(str))) {
            if (AppUtils.isHouseSuperManager(str) == null) {
                return null;
            }
        }
        return true;
    }

    @DrawableRes
    private int getRoleMsgIconRes(String str) {
        if (AppUtils.isAnchor(str)) {
            str = this.isBig;
            return R.drawable.fq_ic_live_msg_anchor_big;
        } else if (AppUtils.isHouseManager(str)) {
            str = this.isBig;
            return R.drawable.fq_ic_live_msg_manager_big;
        } else if (AppUtils.isHouseSuperManager(str) == null) {
            return -1;
        } else {
            str = this.isBig;
            return R.drawable.fq_ic_live_msg_super_big_2;
        }
    }

    @DrawableRes
    private int getGuardIconRes(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                i = this.isBig;
                return R.drawable.fq_ic_live_msg_mouth_guard_big;
            } else if (i == 3) {
                i = this.isBig;
                return R.drawable.fq_ic_live_msg_year_guard_big;
            }
        }
        return -1;
    }

    private Drawable formatDrawableBounds(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    @DrawableRes
    private int getNobilityBadgeDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R.drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R.drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R.drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R.drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R.drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R.drawable.fq_ic_nobility_badge_msg_7;
            default:
                return -1;
        }
    }

    @ColorRes
    private int getMsgTextJoinColorRes(int i) {
        return R.color.fq_live_msg_audience_color;
    }

    private VerticalImageSpan getVerticalImageSpan(@DrawableRes int i) {
        return new VerticalImageSpan(formatDrawableBounds(ContextCompat.getDrawable(this.mContext, i)));
    }
}
