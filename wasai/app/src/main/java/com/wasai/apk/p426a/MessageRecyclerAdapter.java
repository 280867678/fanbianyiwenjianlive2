package com.wasai.apk.p426a;

import android.app.Activity;
import android.content.Intent;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.ext.message.TIMManagerExt;
import com.wasai.apk.R;
import com.wasai.apk.activity.CallListActivity;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.activity.SearchActivity;
import com.wasai.apk.activity.SystemMessageActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.MessageBean;
import com.wasai.apk.bean.UnReadBean;
import com.wasai.apk.bean.UnReadMessageBean;
import com.wasai.apk.p429d.FloatingMessageManager;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.CodeUtil;
import com.wasai.apk.p436j.TimeUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.af */
/* loaded from: classes2.dex */
public class MessageRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19397a;

    /* renamed from: b */
    private List<MessageBean> f19398b = new ArrayList();

    /* renamed from: c */
    private final int f19399c = 0;

    /* renamed from: d */
    private UnReadBean<UnReadMessageBean> f19400d;

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    public MessageRecyclerAdapter(BaseActivity baseActivity) {
        this.f19397a = baseActivity;
    }

    /* renamed from: a */
    public void m5008a(List<MessageBean> list) {
        this.f19398b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m5009a(UnReadBean<UnReadMessageBean> unReadBean) {
        this.f19400d = unReadBean;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C4625b(LayoutInflater.from(this.f19397a).inflate(R.layout.item_system_messgae_layout, viewGroup, false));
        }
        return new C4624a(LayoutInflater.from(this.f19397a).inflate(R.layout.item_message_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final MessageBean messageBean = this.f19398b.get(i);
        if (xVar instanceof C4625b) {
            ((C4625b) xVar).m5005a();
            return;
        }
        C4624a aVar = (C4624a) xVar;
        if (messageBean != null) {
            aVar.f19408d.setText(messageBean.lastMessage);
            if (TextUtils.isEmpty(messageBean.headImg) || messageBean.headImg.contains("null")) {
                aVar.f19406b.setImageResource(R.drawable.default_head_img);
            } else {
                ImageLoadHelper.m4390c(this.f19397a, messageBean.headImg, aVar.f19406b);
            }
            String str = messageBean.nickName;
            if (TextUtils.isEmpty(str) || str.contains("null")) {
                aVar.f19407c.setText(this.f19397a.getResources().getString(R.string.chat_user) + messageBean.t_id);
            } else {
                aVar.f19407c.setText(str);
            }
            String a = TimeUtil.m3826a(messageBean.t_create_time);
            if (!TextUtils.isEmpty(a)) {
                aVar.f19409e.setText(a);
                aVar.f19409e.setVisibility(0);
            } else {
                aVar.f19409e.setVisibility(8);
            }
            if (messageBean.unReadCount > 0) {
                if (messageBean.unReadCount <= 99) {
                    aVar.f19410f.setText(String.valueOf(messageBean.unReadCount));
                    aVar.f19410f.setBackgroundResource(R.drawable.shape_unread_count_big_text_back);
                } else {
                    aVar.f19410f.setText(this.f19397a.getResources().getString(R.string.nine_nine));
                    aVar.f19410f.setBackgroundResource(R.drawable.shape_unread_count_nine_nine_text_back);
                }
                aVar.f19410f.setVisibility(0);
            } else {
                aVar.f19410f.setVisibility(8);
            }
            aVar.f19405a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.af.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int parseInt;
                    String str2 = messageBean.t_id;
                    if (!TextUtils.isEmpty(str2) && TextUtils.isDigitsOnly(str2) && (parseInt = Integer.parseInt(str2)) > 0) {
                        String str3 = messageBean.nickName;
                        if (TextUtils.isEmpty(str3) || str3.contains("null")) {
                            str3 = MessageRecyclerAdapter.this.f19397a.getString(R.string.chat_user) + messageBean.t_id;
                        }
                        IMHelper.m4422a(MessageRecyclerAdapter.this.f19397a, str3, parseInt);
                        FloatingMessageManager.m4437a(messageBean.t_id);
                    }
                }
            });
            aVar.f19411g.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.af.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TIMManagerExt.getInstance().deleteConversationAndLocalMsgs(TIMConversationType.C2C, messageBean.t_id);
                    MessageRecyclerAdapter.this.f19398b.remove(messageBean);
                    MessageRecyclerAdapter.this.notifyDataSetChanged();
                    if (MessageRecyclerAdapter.this.f19397a.getClass() == MainActivity.class) {
                        ((MainActivity) MessageRecyclerAdapter.this.f19397a).dealUnReadCount();
                    }
                    FloatingMessageManager.m4437a(messageBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<MessageBean> list = this.f19398b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: MessageRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.af$b */
    /* loaded from: classes2.dex */
    class C4625b extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19412a;

        /* renamed from: b */
        TextView f19413b;

        C4625b(View view) {
            super(view);
            this.f19412a = (TextView) view.findViewById(R.id.sys_tv);
            this.f19413b = (TextView) view.findViewById(R.id.sys_count_tv);
            view.findViewById(R.id.search_btn).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.af.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    MessageRecyclerAdapter.this.f19397a.startActivity(new Intent(MessageRecyclerAdapter.this.f19397a, SearchActivity.class));
                }
            });
            view.findViewById(R.id.sys_btn).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.af.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    MessageRecyclerAdapter.this.f19397a.startActivity(new Intent(MessageRecyclerAdapter.this.f19397a, SystemMessageActivity.class));
                }
            });
            view.findViewById(R.id.call_btn).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.af.b.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    MessageRecyclerAdapter.this.f19397a.startActivity(new Intent(MessageRecyclerAdapter.this.f19397a, CallListActivity.class));
                }
            });
            view.findViewById(R.id.serve_btn).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.af.b.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    CodeUtil.m3881a((Activity) MessageRecyclerAdapter.this.f19397a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m5005a() {
            this.f19413b.setVisibility(8);
            if (MessageRecyclerAdapter.this.f19400d != null) {
                if (MessageRecyclerAdapter.this.f19400d.totalCount > 0) {
                    int i = MessageRecyclerAdapter.this.f19400d.totalCount;
                    this.f19413b.setText(i <= 99 ? String.valueOf(i) : "99+");
                    this.f19413b.setBackgroundResource(i <= 99 ? R.drawable.shape_unread_count_big_text_back : R.drawable.shape_unread_count_nine_nine_text_back);
                    this.f19413b.setVisibility(0);
                }
                UnReadMessageBean unReadMessageBean = (UnReadMessageBean) MessageRecyclerAdapter.this.f19400d.data;
                if (unReadMessageBean == null || TextUtils.isEmpty(unReadMessageBean.t_message_content)) {
                    this.f19412a.setText(MessageRecyclerAdapter.this.f19397a.getResources().getString(R.string.click_to_see));
                } else {
                    this.f19412a.setText(unReadMessageBean.t_message_content);
                }
            } else {
                this.f19412a.setText(MessageRecyclerAdapter.this.f19397a.getResources().getString(R.string.click_to_see));
            }
        }
    }

    /* compiled from: MessageRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.af$a */
    /* loaded from: classes2.dex */
    static class C4624a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19405a;

        /* renamed from: b */
        ImageView f19406b;

        /* renamed from: c */
        TextView f19407c;

        /* renamed from: d */
        TextView f19408d;

        /* renamed from: e */
        TextView f19409e;

        /* renamed from: f */
        TextView f19410f;

        /* renamed from: g */
        View f19411g;

        C4624a(View view) {
            super(view);
            this.f19411g = view.findViewById(R.id.delete);
            this.f19405a = view.findViewById(R.id.content_ll);
            this.f19406b = (ImageView) view.findViewById(R.id.header_iv);
            this.f19407c = (TextView) view.findViewById(R.id.title_tv);
            this.f19408d = (TextView) view.findViewById(R.id.content_tv);
            this.f19409e = (TextView) view.findViewById(R.id.time_tv);
            this.f19410f = (TextView) view.findViewById(R.id.red_count_tv);
        }
    }
}
