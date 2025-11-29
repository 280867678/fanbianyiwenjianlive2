package com.toad.jccustomer.holder;

import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Color;
import android.support.annotation.AbstractC0208af;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.view.FeedbackActivity;
import com.toad.jccustomer.view.MessageActivity;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class MetaLineUpViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public TextView messageText;
    public TextView tv_html;

    /* loaded from: classes5.dex */
    public class HrefClickSpan extends ClickableSpan {
        public String href;

        public HrefClickSpan(String str) {
            this.href = "";
            this.href = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (((BaseMessageViewHolder) MetaLineUpViewHolder.this).mContext != null) {
                ((ClipboardManager) ((BaseMessageViewHolder) MetaLineUpViewHolder.this).mContext.getSystemService("clipboard")).setText(this.href);
                JCCoreApplication.showJcToast("复制成功");
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(true);
            super.updateDrawState(textPaint);
        }
    }

    public MetaLineUpViewHolder(View view) {
        super(view);
    }

    public MetaLineUpViewHolder(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C14030R.C14033id.messageText);
        this.tv_html = (TextView) view.findViewById(C14030R.C14033id.tv_html);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((MetaLineUpViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        String str;
        ForegroundColorSpan[] foregroundColorSpanArr;
        UnderlineSpan underlineSpan;
        StoredMessage storedMessage = (StoredMessage) message;
        if (!(storedMessage == null || (messageActivity = MessageActivity.f48816C) == null || messageActivity.isDestroyed() || MessageActivity.f48816C.isFinishing() || MessageActivity.f48816C.f48836s == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("当前排队人数：");
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.f48816C.f48836s;
            OrderWorkBean orderWorkBean = messagePresenterImpl.f48671g;
            sb.append((orderWorkBean != null && orderWorkBean.getSolveWay() == 1) ? messagePresenterImpl.f48671g.getWaitingCount() : 0);
            sb.append("  \n抱歉，当前客服坐席全忙，请耐心等候\n我们将尽快为您服务。\n您也可以先反馈问题，客服空闲后会联系");
            String sb2 = sb.toString();
            SpannableString spannableString = new SpannableString(sb2);
            if (sb2.contains("：") && sb2.contains("抱歉")) {
                int indexOf = sb2.indexOf("：");
                int indexOf2 = sb2.indexOf("抱歉");
                if (indexOf > -1 && indexOf2 > -1 && indexOf2 > indexOf) {
                    JCCustomerInterface.getInstance().richTextSub(spannableString, sb2, sb2.substring(indexOf + 1, indexOf2), Color.parseColor("#FFAC48"));
                }
            }
            if (sb2.contains("反馈问题")) {
                int indexOf3 = sb2.indexOf("反馈问题");
                int i2 = indexOf3 + 4;
                spannableString.setSpan(new UnderlineSpan(), indexOf3, i2, 17);
                spannableString.setSpan(new ClickableSpan() { // from class: com.toad.jccustomer.holder.MetaLineUpViewHolder.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@AbstractC0208af View view) {
                        MessageActivity messageActivity2 = MessageActivity.f48816C;
                        if (messageActivity2 != null && !messageActivity2.isDestroyed() && !MessageActivity.f48816C.isFinishing()) {
                            MessageActivity messageActivity3 = MessageActivity.f48816C;
                            if (messageActivity3.f48836s != null) {
                                messageActivity3.startActivity(new Intent(messageActivity3, FeedbackActivity.class));
                            }
                        }
                    }
                }, indexOf3, i2, 17);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFAC48")), indexOf3, i2, 17);
                this.messageText.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.messageText.setText(spannableString);
            Drafty drafty = storedMessage.content;
            if (!(drafty == null || (str = drafty.txt) == null || !JCCoreHttpInterface.isJson(str))) {
                JSONObject parJson = JCCoreHttpInterface.parJson(storedMessage.content.txt);
                if (!parJson.isNull("queueMessage")) {
                    String str2 = null;
                    try {
                        str2 = parJson.getString("queueMessage");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (JCCoreHttpInterface.isNull(str2)) {
                        this.tv_html.setVisibility(8);
                        return;
                    }
                    this.tv_html.setVisibility(0);
                    this.tv_html.setText(Html.fromHtml(str2));
                    this.tv_html.setMovementMethod(LinkMovementMethod.getInstance());
                    CharSequence text = this.tv_html.getText();
                    if (text instanceof Spannable) {
                        int length = text.length();
                        Spannable spannable = (Spannable) this.tv_html.getText();
                        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, length, URLSpan.class);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                        spannableStringBuilder.clearSpans();
                        for (URLSpan uRLSpan : uRLSpanArr) {
                            String url = uRLSpan.getURL();
                            if (url == null || !url.startsWith("copy://")) {
                                spannableStringBuilder.setSpan(new URLSpan(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                                underlineSpan = new UnderlineSpan();
                            } else {
                                spannableStringBuilder.setSpan(new HrefClickSpan(url.substring(7, url.length())), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                                underlineSpan = new UnderlineSpan();
                            }
                            spannableStringBuilder.setSpan(underlineSpan, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                            this.tv_html.setText(spannableStringBuilder);
                        }
                        for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannable.getSpans(0, length, ForegroundColorSpan.class)) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpan.getForegroundColor()), spannable.getSpanStart(foregroundColorSpan), spannable.getSpanEnd(foregroundColorSpan), 33);
                            this.tv_html.setText(spannableStringBuilder);
                        }
                        return;
                    }
                    return;
                }
            }
            this.tv_html.setVisibility(8);
        }
    }
}
