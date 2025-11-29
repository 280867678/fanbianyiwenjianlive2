package com.slzhibo.library.p018ui.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.p018ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p099b.p100a.p102b.ImageUtils;
import p067e.p304t.p305a.p312f.CarDownLoadManager;
import p067e.p304t.p305a.p316h.p328f.p342h.NetImageSpan;
import p067e.p304t.p305a.p316h.p328f.p342h.VerticalImageSpan;
import p067e.p304t.p305a.p432i.C6014k;

/* renamed from: com.slzhibo.library.ui.adapter.ChatMsgListAdapter */
/* loaded from: classes2.dex */
public class ChatMsgListAdapter extends BaseQuickAdapter<ChatEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5666a = false;

    /* renamed from: b */
    public AbstractC2245a f5667b;

    /* renamed from: com.slzhibo.library.ui.adapter.ChatMsgListAdapter$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2245a {
        /* renamed from: a */
        void mo17049a(ChatEntity chatEntity);
    }

    public ChatMsgListAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m17055a(boolean z) {
        this.f5666a = z;
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public final boolean m17053b(String str) {
        return AppUtils.isAnchor(str) || AppUtils.isHouseManager(str) || AppUtils.isHouseSuperManager(str);
    }

    @ColorRes
    /* renamed from: c */
    public final int m17052c(int i) {
        return R$color.fq_live_msg_audience_color;
    }

    @DrawableRes
    /* renamed from: d */
    public final int m17051d(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R$drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R$drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R$drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R$drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R$drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R$drawable.fq_ic_nobility_badge_msg_7;
            default:
                return -1;
        }
    }

    /* renamed from: e */
    public final VerticalImageSpan m17050e(@DrawableRes int i) {
        return new VerticalImageSpan(m17066a(ContextCompat.getDrawable(this.mContext, i)));
    }

    public void setOnItemClickListener(AbstractC2245a aVar) {
        this.f5667b = aVar;
    }

    /* renamed from: a */
    public void m17064a(ChatEntity chatEntity) {
        if (chatEntity != null) {
            if (this.mData == null) {
                this.mData = new LinkedList();
            }
            m17068a(1);
            this.mData.add(chatEntity);
            notifyItemInserted(this.mData.size());
            if (!getRecyclerView().canScrollVertically(1)) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    @DrawableRes
    /* renamed from: b */
    public final int m17054b(int i) {
        if (i == 0) {
            return -1;
        }
        if (i == 1 || i == 2) {
            boolean z = this.f5666a;
            return R$drawable.fq_ic_live_msg_mouth_guard_big;
        } else if (i != 3) {
            return -1;
        } else {
            boolean z2 = this.f5666a;
            return R$drawable.fq_ic_live_msg_year_guard_big;
        }
    }

    /* renamed from: a */
    public void m17056a(List<ChatEntity> list) {
        if (list != null && list.size() != 0) {
            if (this.mData == null) {
                this.mData = new LinkedList();
            }
            m17068a(list.size());
            this.mData.addAll(list);
            notifyDataSetChanged();
            if (!getRecyclerView().canScrollVertically(1)) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    /* renamed from: a */
    public final void m17068a(int i) {
        if (i + this.mData.size() > 400) {
            this.mData.removeAll(new ArrayList<>(this.mData.subList(100, 200)));
            notifyItemRangeRemoved(100, 100);
        }
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final ChatEntity chatEntity) {
        Drawable a;
        int i;
        int indexOf;
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.ll_msg_bg);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_chat_text);
        UserGradeView userGradeView = (UserGradeView) baseViewHolder.getView(R$id.user_grade_view);
        userGradeView.setVisibility(8);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_mark);
        imageView.setVisibility(8);
        if (chatEntity != null && !TextUtils.isEmpty(chatEntity.getMsgText())) {
            linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
            textView.setTextSize(2, this.f5666a ? 18.0f : 12.0f);
            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
            textView.setMovementMethod(null);
            String str = "  ";
            boolean z = false;
            switch (chatEntity.getMsgType()) {
                case 0:
                    IconEntity a2 = m17062a(chatEntity, userGradeView);
                    String msgSendName = chatEntity.getMsgSendName();
                    int length = a2.value.length();
                    int length2 = msgSendName.length() + length;
                    StringBuilder sb = new StringBuilder();
                    sb.append(a2.value);
                    sb.append(msgSendName);
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(chatEntity.getMsgText());
                    if (!TextUtils.isEmpty(chatEntity.getCarIcon())) {
                        sb.append(str);
                    }
                    String sb2 = sb.toString();
                    a2.value = sb2;
                    SpannableString spannableString = new SpannableString(sb2);
                    m17061a(a2, spannableString, textView);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, m17052c(chatEntity.getNobilityType()))), length, length2, 33);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length2, a2.value.length(), 33);
                    if (!TextUtils.isEmpty(chatEntity.getCarIcon())) {
                        File b = CarDownLoadManager.m4420c().m4421b(chatEntity.getCarIcon());
                        int length3 = a2.value.length() - 1;
                        int length4 = a2.value.length();
                        if (b == null || !C6014k.m1344d(b)) {
                            NetImageSpan bVar = new NetImageSpan(textView);
                            bVar.m2950a(chatEntity.getCarIcon());
                            bVar.m2955a(ConvertUtils.m10356a(30.0f));
                            spannableString.setSpan(bVar, length3, length4, 33);
                        } else {
                            Bitmap a3 = ImageUtils.m10343a(ImageUtils.m10333c(b), ConvertUtils.m10356a(35.0f), ConvertUtils.m10356a(30.0f));
                            if (!(a3 == null || (a = m17066a(ImageUtils.m10344a(a3))) == null)) {
                                spannableString.setSpan(new VerticalImageSpan(a), length3, length4, 33);
                            }
                        }
                    }
                    textView.setText(spannableString);
                    break;
                case 1:
                case 3:
                    if (chatEntity.getGuardType() > 0) {
                        linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, chatEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_guard_year_chat_bg_shape : R$drawable.fq_guard_week_chat_bg_shape));
                    }
                    IconEntity a4 = m17062a(chatEntity, userGradeView);
                    String msgSendName2 = chatEntity.getMsgSendName();
                    int length5 = a4.value.length();
                    int length6 = msgSendName2.length() + length5 + m17057a(chatEntity.getRole(), chatEntity.getMsgType()).length();
                    String str2 = a4.value + msgSendName2 + m17057a(chatEntity.getRole(), chatEntity.getMsgType()) + chatEntity.getMsgText();
                    a4.value = str2;
                    SpannableString spannableString2 = new SpannableString(str2);
                    m17061a(a4, spannableString2, textView);
                    spannableString2.setSpan(new ForegroundColorSpan(m17067a(chatEntity.getMsgType(), chatEntity.getRole())), length5, length6, 33);
                    if (chatEntity.getMsgType() == 1) {
                        try {
                            String giftName = chatEntity.getGiftName();
                            String giftNum = chatEntity.getGiftNum();
                            int length7 = this.mContext.getString(R$string.fq_give_to_anchor).length() + length6;
                            if (TextUtils.equals("1", giftNum)) {
                                i = giftName.length() + length7;
                            } else {
                                i = giftName.length() + length7 + giftNum.length() + 1;
                            }
                            if (i > a4.value.length()) {
                                i = a4.value.length();
                            }
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length6, length7, 33);
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_gift_color)), length7, i, 33);
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), i, a4.value.length(), 33);
                        } catch (Exception unused) {
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length6, a4.value.length(), 33);
                        }
                    } else {
                        spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, AppUtils.isHouseSuperManager(chatEntity.getRole()) ? R$color.fq_live_msg_red_dark_color : R$color.fq_live_msg_white_color)), length6, a4.value.length(), 33);
                    }
                    if (m17053b(chatEntity.getRole()) && (indexOf = a4.value.indexOf(chatEntity.getMsgText())) >= 2) {
                        spannableString2.setSpan(new ForegroundColorSpan(m17067a(chatEntity.getMsgType(), chatEntity.getRole())), indexOf - 2, indexOf, 33);
                    }
                    textView.setText(spannableString2);
                    break;
                case 2:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_socket_reconnet_click)));
                    break;
                case 4:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    if (!AppUtils.isHouseSuperManager(chatEntity.getRole()) || TextUtils.equals(chatEntity.getUid(), chatEntity.getAnchorId())) {
                        textView.setText(Html.fromHtml(this.mContext.getString(chatEntity.isSomeoneBanPost() ? R$string.fq_banned : R$string.fq_banned_cancel, chatEntity.getTargetName(), chatEntity.getMsgSendName())));
                        break;
                    } else {
                        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_banned_forever, chatEntity.getTargetName(), chatEntity.getMsgSendName())));
                        return;
                    }
                case 5:
                    textView.setText(AppUtils.getLiveSysMsgStr() + chatEntity.getMsgText());
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    break;
                case 6:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(chatEntity.isSetManager() ? R$string.fq_appoint_house_manage : R$string.fq_cancel_appoint_house_manage, chatEntity.getTargetName())));
                    break;
                case 7:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(chatEntity.getMsgText());
                    break;
                case 8:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(this.mContext.getString(R$string.fq_modify_title_tip, chatEntity.getMsgText()));
                    break;
                case 9:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(AppUtils.isHouseSuperManager(chatEntity.getRole()) ? R$string.fq_warn_content_out_room_forever : R$string.fq_warn_content_out_room, chatEntity.getTargetName(), chatEntity.getMsgSendName())));
                    break;
                case 10:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(chatEntity.getMsgText());
                    break;
                case 11:
                    String expGrade = chatEntity.getExpGrade();
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_speak_level_tip_for_socket, expGrade)));
                    break;
                case 12:
                    int i2 = AppUtils.isYearGuard(chatEntity.getGuardType()) ? R$drawable.fq_guard_year_bg_shape : R$drawable.fq_guard_mouth_bg_shape;
                    int i3 = AppUtils.isYearGuard(chatEntity.getGuardType()) ? R$color.fq_guard_year_text_bg : R$color.fq_guard_mouth_text_bg;
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, i2));
                    IconEntity a5 = m17062a(chatEntity, userGradeView);
                    String str3 = chatEntity.getMsgSendName() + ConstantUtils.PLACEHOLDER_STR_ONE;
                    String string = this.mContext.getString(R$string.fq_open_guard_tip);
                    int length8 = a5.value.length() + str3.length() + string.length();
                    String str4 = a5.value + str3 + string + chatEntity.getMsgText();
                    a5.value = str4;
                    SpannableString spannableString3 = new SpannableString(str4);
                    m17061a(a5, spannableString3, textView);
                    spannableString3.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, i3)), length8, a5.value.length(), 33);
                    textView.setText(spannableString3);
                    break;
                case 13:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_gift_box_broadcast_tips, chatEntity.getMsgSendName(), chatEntity.getTargetName(), chatEntity.getPropNum(), chatEntity.getPropName())));
                    break;
                case 14:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
                    IconEntity a6 = m17062a(chatEntity, userGradeView);
                    String msgSendName3 = chatEntity.getMsgSendName();
                    int length9 = a6.value.length();
                    int length10 = msgSendName3.length() + length9;
                    String str5 = a6.value + msgSendName3 + ConstantUtils.PLACEHOLDER_STR_ONE + chatEntity.getMsgText() + str;
                    a6.value = str5;
                    SpannableString spannableString4 = new SpannableString(str5);
                    m17061a(a6, spannableString4, textView);
                    spannableString4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, m17052c(chatEntity.getNobilityType()))), length9, length10, 33);
                    spannableString4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length10, a6.value.length(), 33);
                    int d = m17051d(chatEntity.getNobilityType());
                    if (d != -1) {
                        spannableString4.setSpan(new VerticalImageSpan(m17066a(ContextCompat.getDrawable(this.mContext, d))), a6.value.length() - 1, a6.value.length(), 33);
                    }
                    textView.setText(spannableString4);
                    break;
                case 15:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(this.mContext.getString(R$string.fq_congratulations_exp_grade_update, chatEntity.getMsgSendName(), chatEntity.getExpGrade()));
                    break;
                case 16:
                    String msgText = chatEntity.getMsgText();
                    try {
                        msgText = msgText.substring(0, msgText.indexOf("${")) + "#{" + AppUtils.formatGameDisplayPrice(msgText.substring(msgText.indexOf("${") + 2, msgText.indexOf("}$")), false) + "}#" + msgText.substring(msgText.indexOf("}$") + 2) + str + "<font color='#FF7676'>" + this.mContext.getString(R$string.fq_game_play_btn_tips) + "</font>";
                        if (msgText.contains("#{") && msgText.contains("}#")) {
                            msgText = msgText.replace("#{", "<font color='#FFD349'>").replace("}#", "</font>");
                        }
                    } catch (Exception unused2) {
                    }
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_chess);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(msgText));
                    break;
                case 17:
                case 18:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    if (chatEntity.getMsgType() == 17) {
                        z = true;
                    }
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(chatEntity.getMsgText());
                    if (!z) {
                        str = "   ";
                    }
                    sb3.append(str);
                    String sb4 = sb3.toString();
                    SpannableString spannableString5 = new SpannableString(sb4);
                    int length11 = sb4.length() - 1;
                    int length12 = sb4.length();
                    if (TextUtils.isEmpty(chatEntity.getTargetId())) {
                        imageView.setImageResource(z ? R$drawable.fq_ic_live_msg_nobility : R$drawable.fq_ic_live_msg_attention);
                        spannableString5.setSpan(m17050e(z ? R$drawable.fq_ic_live_msg_yellow_arrow : R$drawable.fq_ic_live_msg_attention_add), length11, length12, 33);
                    } else if (!z) {
                        imageView.setImageResource(R$drawable.fq_ic_live_msg_attention_gray);
                        spannableString5 = new SpannableString(chatEntity.getMsgText());
                    }
                    textView.setText(spannableString5);
                    break;
                case 19:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_turntable);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_msg_luck_notice_tips_1, chatEntity.getMsgSendName(), chatEntity.getPropId(), chatEntity.getPropName(), chatEntity.getPropNum())));
                    break;
                case 20:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_horn);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_msg_nobility_horn, chatEntity.getMsgSendName(), chatEntity.getMsgText(), chatEntity.getTargetName())));
                    break;
                case 21:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(this.mContext.getString(R$string.fq_msg_sys_broadcast, chatEntity.getMsgText()));
                    break;
                case 22:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_product_buy);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_hj_msg_user_buy, chatEntity.getMsgSendName(), chatEntity.getMsgText())));
                    break;
                case 23:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_ly_bluetooth);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(1))) {
                        if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(2))) {
                            if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(3))) {
                                if (TextUtils.equals(chatEntity.getTargetId(), String.valueOf(4))) {
                                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_ly_free_model_tips, chatEntity.getMsgText())));
                                    break;
                                }
                            } else {
                                textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_ly_bluetooth_connection_msg_tips_3, chatEntity.getMsgSendName(), chatEntity.getMsgText())));
                                break;
                            }
                        } else {
                            textView.setText(chatEntity.getMsgText());
                            break;
                        }
                    } else {
                        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_ly_bluetooth_connection_msg_tips, chatEntity.getMsgText())));
                        break;
                    }
                    break;
            }
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.b.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatMsgListAdapter.this.m17063a(chatEntity, view);
                }
            });
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17063a(ChatEntity chatEntity, View view) {
        AbstractC2245a aVar = this.f5667b;
        if (aVar != null) {
            aVar.mo17049a(chatEntity);
        }
    }

    /* renamed from: a */
    public final void m17061a(IconEntity iconEntity, SpannableString spannableString, TextView textView) {
        m17060a(iconEntity, spannableString, "", textView);
    }

    /* renamed from: a */
    public final void m17060a(IconEntity iconEntity, SpannableString spannableString, String str, TextView textView) {
        List<String> markUrls = iconEntity.getMarkUrls();
        int length = TextUtils.isEmpty(str) ? 0 : str.length();
        for (int i = 0; i < markUrls.size(); i++) {
            String str2 = markUrls.get(i);
            int i2 = (length + 2) - 1;
            char c = 65535;
            switch (str2.hashCode()) {
                case -2082608924:
                    if (str2.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                        c = 3;
                        break;
                    }
                    break;
                case -1962995782:
                    if (str2.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                        c = 0;
                        break;
                    }
                    break;
                case -186628225:
                    if (str2.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3506294:
                    if (str2.equals(ConstantUtils.ROLE_ICON_KEY)) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                Drawable drawable = iconEntity.userGradeDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable), length, i2, 33);
                }
            } else if (c == 1) {
                Drawable drawable2 = iconEntity.roleDrawable;
                if (drawable2 != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable2), length, i2, 33);
                }
            } else if (c == 2) {
                Drawable drawable3 = iconEntity.guardDrawable;
                if (drawable3 != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable3), length, i2, 33);
                }
            } else if (c == 3) {
                Drawable drawable4 = iconEntity.nobilityDrawable;
                if (drawable4 != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable4), length, i2, 33);
                }
            } else if (textView != null) {
                NetImageSpan bVar = new NetImageSpan(textView);
                bVar.m2950a(str2);
                bVar.m2955a(ConvertUtils.m10356a(21.0f));
                spannableString.setSpan(bVar, length, i2, 33);
            }
            length = i2 + 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final IconEntity m17062a(ChatEntity chatEntity, UserGradeView userGradeView) {
        char c;
        List<String> markUrls = chatEntity.getMarkUrls();
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        if (markUrls != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < markUrls.size(); i++) {
                String str = markUrls.get(i);
                switch (str.hashCode()) {
                    case -2082608924:
                        if (str.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1962995782:
                        if (str.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -186628225:
                        if (str.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3506294:
                        if (str.equals(ConstantUtils.ROLE_ICON_KEY)) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    userGradeView.m16060a(chatEntity.getExpGrade(), true);
                    Bitmap a = m17065a(userGradeView);
                    if (a != null) {
                        iconEntity.userGradeDrawable = m17066a(ImageUtils.m10344a(a));
                        if (iconEntity.userGradeDrawable != null) {
                            sb.append("  ");
                            iconEntity.urls.add(str);
                        }
                    }
                } else if (c != 1) {
                    if (c == 2) {
                        int b = m17054b(chatEntity.getGuardType());
                        if (b != -1) {
                            iconEntity.guardDrawable = m17066a(ContextCompat.getDrawable(this.mContext, b));
                            if (iconEntity.guardDrawable != null) {
                                sb.append("  ");
                                iconEntity.urls.add(str);
                            }
                        }
                    } else if (c != 3) {
                        if (!TextUtils.isEmpty(str)) {
                            iconEntity.urls.add(str);
                            sb.append("  ");
                        }
                    } else if (chatEntity.getMsgType() == 14) {
                        iconEntity.nobilityDrawable = null;
                    } else {
                        int d = m17051d(chatEntity.getNobilityType());
                        if (d != -1) {
                            iconEntity.nobilityDrawable = m17066a(ContextCompat.getDrawable(this.mContext, d));
                            if (iconEntity.nobilityDrawable != null) {
                                sb.append("  ");
                                iconEntity.urls.add(str);
                            }
                        }
                    }
                } else if (m17058a(chatEntity.getRole()) != -1) {
                    iconEntity.roleDrawable = m17066a(ContextCompat.getDrawable(this.mContext, m17058a(chatEntity.getRole())));
                    if (iconEntity.roleDrawable != null) {
                        sb.append("  ");
                        iconEntity.urls.add(str);
                    }
                }
            }
            iconEntity.value = sb.toString();
        }
        return iconEntity;
    }

    /* renamed from: a */
    public final Bitmap m17065a(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return Bitmap.createBitmap(view.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final int m17067a(int i, String str) {
        if (AppUtils.isAnchor(str)) {
            return ContextCompat.getColor(this.mContext, R$color.fq_live_msg_anchor_color);
        }
        if (AppUtils.isHouseSuperManager(str)) {
            return ContextCompat.getColor(this.mContext, R$color.fq_live_msg_super_color);
        }
        if (AppUtils.isHouseManager(str)) {
            return ContextCompat.getColor(this.mContext, i == 1 ? R$color.fq_live_msg_gift_manager_color : R$color.fq_live_msg_manager_color);
        }
        return ContextCompat.getColor(this.mContext, i == 1 ? R$color.fq_live_msg_gift_audience_color : R$color.fq_live_msg_audience_color);
    }

    /* renamed from: a */
    public final String m17057a(String str, int i) {
        return m17053b(str) ? i == 1 ? ConstantUtils.PLACEHOLDER_STR_ONE : " : " : i == 1 ? ConstantUtils.PLACEHOLDER_STR_ONE : " : ";
    }

    @DrawableRes
    /* renamed from: a */
    public final int m17058a(String str) {
        if (AppUtils.isAnchor(str)) {
            boolean z = this.f5666a;
            return R$drawable.fq_ic_live_msg_anchor_big;
        } else if (AppUtils.isHouseManager(str)) {
            boolean z2 = this.f5666a;
            return R$drawable.fq_ic_live_msg_manager_big;
        } else if (!AppUtils.isHouseSuperManager(str)) {
            return -1;
        } else {
            boolean z3 = this.f5666a;
            return R$drawable.fq_ic_live_msg_super_big_2;
        }
    }

    /* renamed from: a */
    public final Drawable m17066a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }
}
