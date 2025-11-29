package com.toad.jccustomer.holder;

import android.os.Handler;
import android.support.p019v4.app.FragmentActivity;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.gson.Gson;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import com.tomatolive.library.utils.LogConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class WelcomeViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public LinearLayout layout_problems;
    public TextView messageMeta;
    public TextView messageText;
    public TextView tv_service;

    public WelcomeViewHolder(View view) {
        super(view);
    }

    public WelcomeViewHolder(View view, boolean z) {
        super(view);
        this.layout_problems = (LinearLayout) view.findViewById(C14030R.C14033id.layout_problems);
        this.tv_service = (TextView) view.findViewById(C14030R.C14033id.tv_service);
        this.messageText = (TextView) view.findViewById(C14030R.C14033id.messageText);
        this.messageMeta = (TextView) view.findViewById(C14030R.C14033id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C14030R.C14033id.avatar);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((WelcomeViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        StoredMessage storedMessage = (StoredMessage) message;
        if (!(storedMessage == null || (messageActivity = MessageActivity.f48816C) == null || messageActivity.isDestroyed() || MessageActivity.f48816C.isFinishing() || MessageActivity.f48816C.f48836s == null)) {
            this.messageMeta.setText(JCCustomerUiUtils.m25338a(storedMessage.f3987ts));
            TextView textView = this.messageText;
            StringBuilder sb = new StringBuilder();
            String str = "";
            sb.append(str);
            sb.append(storedMessage.getJsonString("welcome"));
            textView.setText(sb.toString());
            this.layout_problems.removeAllViews();
            JSONArray jsonArray = storedMessage.getJsonArray("problemCategoryMaps");
            if (jsonArray != null) {
                for (int i2 = 0; i2 < jsonArray.length(); i2++) {
                    try {
                        JSONObject jSONObject = jsonArray.getJSONObject(i2);
                        TextView textView2 = new TextView(MessageActivity.f48816C);
                        textView2.setTextSize(15.0f);
                        textView2.setGravity(16);
                        textView2.setSingleLine(true);
                        textView2.setBackgroundColor(-1);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) JCUtil.dp2px(MessageActivity.f48816C, 40.0f));
                        layoutParams.setMargins(0, 0, 0, 1);
                        textView2.setLayoutParams(layoutParams);
                        final int i3 = jSONObject.isNull("id") ? 0 : jSONObject.getInt("id");
                        final String string = jSONObject.isNull("name") ? str : jSONObject.getString("name");
                        textView2.setText((i2 + 1) + "、" + string);
                        if (((MessagePresenterImpl) MessageActivity.f48816C.f48836s).m25350f()) {
                            textView2.setTextColor(JCCustomerInterface.getProblemColor());
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.WelcomeViewHolder.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageActivity messageActivity2 = MessageActivity.f48816C;
                                    if (messageActivity2 != null && !messageActivity2.isDestroyed() && !MessageActivity.f48816C.isFinishing()) {
                                        final MessageActivity messageActivity3 = MessageActivity.f48816C;
                                        if (messageActivity3.f48836s != null) {
                                            int i4 = i3;
                                            String str2 = string;
                                            if (messageActivity3 == null) {
                                                throw null;
                                            } else if (!NetUtil.isNetConnect()) {
                                                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                            } else {
                                                messageActivity3.m25295h();
                                                final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity3.f48836s;
                                                if (messagePresenterImpl != null) {
                                                    HashMap hashMap = new HashMap();
                                                    hashMap.put("categoryId", Integer.valueOf(i4));
                                                    hashMap.put("msgType", 21);
                                                    hashMap.put("categoryName", str2);
                                                    hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
                                                    final Drafty parseWorkOrder = Drafty.parseWorkOrder(messagePresenterImpl.f48670f, 6, new Gson().toJson(hashMap));
                                                    Topic topic = messagePresenterImpl.f48665a;
                                                    if (topic != null) {
                                                        if (!topic.isAttached()) {
                                                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                                            messagePresenterImpl.m25346j();
                                                        } else {
                                                            try {
                                                                messagePresenterImpl.f48665a.publish(parseWorkOrder, true).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.10
                                                                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                                        Map<String, Object> map;
                                                                        if (MessagePresenterImpl.this.f48665a == null) {
                                                                            return null;
                                                                        }
                                                                        MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                                                                        if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                                                                            Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                                                                            if (obj instanceof Integer) {
                                                                                MessagePresenterImpl.this.f48665a.setContent(((Integer) obj).intValue(), parseWorkOrder);
                                                                                MessagePresenterImpl.this.f48665a.setMsgTime(serverMessage.ctrl.f3985ts);
                                                                            }
                                                                        }
                                                                        final MessageActivity messageActivity4 = (MessageActivity) MessagePresenterImpl.this.f48668d;
                                                                        if (messageActivity4 != null) {
                                                                            messageActivity4.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.35
                                                                                @Override // java.lang.Runnable
                                                                                public void run() {
                                                                                    MessagePresenterImpl messagePresenterImpl2 = (MessagePresenterImpl) MessageActivity.this.f48836s;
                                                                                    Topic topic2 = messagePresenterImpl2.f48665a;
                                                                                    if (topic2 != null) {
                                                                                        Queue<Long> sendQueueSuccess = messagePresenterImpl2.f48665a.getSendQueueSuccess();
                                                                                        while (true) {
                                                                                            Long poll = sendQueueSuccess.poll();
                                                                                            if (poll != null) {
                                                                                                StoredMessage loadMessageById = MessageDb.loadMessageById(topic2, poll.longValue());
                                                                                                if (loadMessageById.msgType != 21) {
                                                                                                    MessageActivity.this.m25304b(topic2, loadMessageById);
                                                                                                    MessageActivity.this.m25311a(topic2, loadMessageById);
                                                                                                    MessageActivity.this.m25310a(loadMessageById);
                                                                                                }
                                                                                            } else {
                                                                                                new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.35.1
                                                                                                    @Override // java.lang.Runnable
                                                                                                    public void run() {
                                                                                                        MessageActivity.this.f48826i.getMessageListView().smoothScrollToPosition(0);
                                                                                                    }
                                                                                                }, 100L);
                                                                                                topic2.cleanSendingkey();
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            });
                                                                            return null;
                                                                        }
                                                                        throw null;
                                                                    }
                                                                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.11
                                                                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                                                                    public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                                                                        Log.e("发送消息", "失败");
                                                                        return null;
                                                                    }
                                                                });
                                                            } catch (Exception e) {
                                                                e.printStackTrace();
                                                            }
                                                        }
                                                    }
                                                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.45
                                                        @Override // java.lang.Runnable
                                                        public void run() {
                                                            MessageActivity.this.m25307b();
                                                        }
                                                    }, 800L);
                                                    return;
                                                }
                                                throw null;
                                            }
                                        }
                                    }
                                }
                            });
                        } else {
                            textView2.setTextColor(JCCustomerInterface.getGrayColor());
                            textView2.setOnClickListener(null);
                        }
                        this.layout_problems.addView(textView2);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (((MessagePresenterImpl) MessageActivity.f48816C.f48836s).m25351e()) {
                this.tv_service.setTextColor(JCCustomerInterface.getLinkServiceColor());
                this.tv_service.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.WelcomeViewHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        MessageActivity messageActivity2 = MessageActivity.f48816C;
                        if (messageActivity2 != null && !messageActivity2.isDestroyed() && !MessageActivity.f48816C.isFinishing()) {
                            MessageActivity messageActivity3 = MessageActivity.f48816C;
                            if (messageActivity3.f48836s != null) {
                                if (!NetUtil.isNetConnect()) {
                                    JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                } else {
                                    ((MessagePresenterImpl) messageActivity3.f48836s).m25359a(1);
                                }
                            }
                        }
                    }
                });
            } else {
                this.tv_service.setTextColor(JCCustomerInterface.getGrayColor());
                this.tv_service.setOnClickListener(null);
            }
            RequestManager with = Glide.with((FragmentActivity) MessageActivity.f48816C);
            OrderWorkBean orderWorkBean = ((MessagePresenterImpl) MessageActivity.f48816C.f48836s).f48671g;
            if (orderWorkBean != null) {
                str = orderWorkBean.getAssistantLogo();
            }
            with.load(str).apply(new RequestOptions().placeholder(C14030R.C14032drawable.jccustomer_photo_ai).error(C14030R.C14032drawable.jccustomer_photo_ai)).into(this.avatar);
        }
    }
}
