package com.toad.jccustomer.holder;

import android.os.Handler;
import android.support.p019v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p482d.AbstractC18848f;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class ProblemListViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public LinearLayout layout_problems;
    public TextView messageMeta;
    public TextView tv_change;
    public TextView tv_service;

    public ProblemListViewHolder(View view) {
        super(view);
    }

    public ProblemListViewHolder(View view, boolean z) {
        super(view);
        this.layout_problems = (LinearLayout) view.findViewById(C14030R.C14033id.layout_problems);
        this.tv_service = (TextView) view.findViewById(C14030R.C14033id.tv_service);
        this.tv_change = (TextView) view.findViewById(C14030R.C14033id.tv_change);
        this.messageMeta = (TextView) view.findViewById(C14030R.C14033id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C14030R.C14033id.avatar);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((ProblemListViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        int i2;
        LinearLayout linearLayout;
        final StoredMessage storedMessage = (StoredMessage) message;
        if (!(storedMessage == null || (messageActivity = MessageActivity.f48816C) == null || messageActivity.isDestroyed() || MessageActivity.f48816C.isFinishing() || MessageActivity.f48816C.f48836s == null)) {
            this.messageMeta.setText(JCCustomerUiUtils.m25338a(storedMessage.f3987ts));
            final String jsonString = storedMessage.getJsonString("categoryId");
            final String jsonString2 = storedMessage.getJsonString("categoryName");
            final int jsonInteger = storedMessage.getJsonInteger("total");
            final int jsonInteger2 = storedMessage.getJsonInteger("page") == 0 ? 1 : storedMessage.getJsonInteger("page");
            JSONArray jsonArray = storedMessage.getJsonArray("problemMaps");
            this.layout_problems.removeAllViews();
            if (((MessagePresenterImpl) MessageActivity.f48816C.f48836s).m25350f()) {
                this.tv_change.setTextColor(JCCustomerInterface.getProblemColor());
                this.tv_change.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.ProblemListViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        final MessageActivity messageActivity2 = MessageActivity.f48816C;
                        final long j = storedMessage.f3951id;
                        final String str = jsonString;
                        int i3 = jsonInteger;
                        int i4 = jsonInteger2;
                        if (messageActivity2 == null) {
                            throw null;
                        } else if (!NetUtil.isNetConnect()) {
                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        } else {
                            messageActivity2.m25295h();
                            final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity2.f48836s;
                            if (messagePresenterImpl != null) {
                                int i5 = (i4 >= 1 && i4 < (i3 / 6) + (i3 % 6 > 0 ? 1 : 0)) ? i4 + 1 : 1;
                                final int i6 = i5;
                                new C18821d().m14673a("", str, i5, 6, new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.18
                                    @Override // co.tinode.tinodesdk.http.RequestCallback
                                    public void onFailure(int i7, String str2, ResponseBean responseBean) {
                                    }

                                    @Override // co.tinode.tinodesdk.http.RequestCallback
                                    public void onSuccess(ResponseBean responseBean) {
                                        StoredMessage storedMessage2;
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("msgType", 22);
                                        hashMap.put("categoryId", str);
                                        hashMap.put("page", Integer.valueOf(i6));
                                        hashMap.put("total", Integer.valueOf(responseBean.getSourceValue("total")));
                                        hashMap.put("problemMaps", (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<ProblemBean>>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.18.1
                                        }.getType()));
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (store != null && store.isReady() && (storedMessage2 = (StoredMessage) store.getMessageById(MessagePresenterImpl.this.f48665a, j)) != null) {
                                            Drafty drafty = storedMessage2.content;
                                            drafty.txt = new Gson().toJson(hashMap);
                                            store.msgDraftUpdate(MessagePresenterImpl.this.f48665a, j, drafty);
                                            AbstractC18848f fVar = MessagePresenterImpl.this.f48668d;
                                            long j2 = j;
                                            MessageActivity messageActivity3 = (MessageActivity) fVar;
                                            if (messageActivity3 != null) {
                                                messageActivity3.runOnUiThread(new MessageActivity.RunnableC1425940(j2));
                                                return;
                                            }
                                            throw null;
                                        }
                                    }
                                });
                                new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.46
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
                });
            } else {
                this.tv_change.setTextColor(JCCustomerInterface.getGrayColor());
                this.tv_change.setOnClickListener(null);
            }
            this.tv_change.setVisibility(jsonInteger <= 6 ? 8 : 0);
            JCUtil.dp2px(MessageActivity.f48816C, 12.0f);
            String str = "";
            if (jsonArray != null) {
                for (int i3 = 0; i3 < jsonArray.length(); i3++) {
                    try {
                        JSONObject jSONObject = jsonArray.getJSONObject(i3);
                        View inflate = LayoutInflater.from(MessageActivity.f48816C).inflate(C14030R.C14034layout.jccustomer_message_chat_left_problemlist_item, (ViewGroup) null);
                        TextView textView = (TextView) inflate.findViewById(C14030R.C14033id.tv_title);
                        final String string = jSONObject.isNull("id") ? str : jSONObject.getString("id");
                        final String string2 = jSONObject.isNull("name") ? str : jSONObject.getString("name");
                        textView.setText((i3 + 1) + "、" + string2);
                        if (((MessagePresenterImpl) MessageActivity.f48816C.f48836s).m25350f()) {
                            textView.setTextColor(JCCustomerInterface.getProblemColor());
                            textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.ProblemListViewHolder.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageActivity.f48816C.m25308a(string);
                                }
                            });
                        } else {
                            textView.setTextColor(JCCustomerInterface.getGrayColor());
                            textView.setOnClickListener(null);
                        }
                        this.layout_problems.addView(inflate);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (jsonInteger >= 6) {
                linearLayout = this.layout_problems;
                i2 = MessageActivity.f48816C.f48837t;
            } else {
                linearLayout = this.layout_problems;
                i2 = -1;
            }
            linearLayout.setMinimumHeight(i2);
            if (((MessagePresenterImpl) MessageActivity.f48816C.f48836s).m25351e()) {
                this.tv_service.setTextColor(JCCustomerInterface.getLinkServiceColor());
                this.tv_service.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.ProblemListViewHolder.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        MessageActivity messageActivity2 = MessageActivity.f48816C;
                        if (messageActivity2 == null) {
                            throw null;
                        } else if (!NetUtil.isNetConnect()) {
                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        } else {
                            ((MessagePresenterImpl) messageActivity2.f48836s).m25359a(1);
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
