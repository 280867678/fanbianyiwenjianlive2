package com.wasai.apk.p426a;

import android.graphics.Bitmap;
import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.ext.message.TIMManagerExt;
import com.wasai.apk.R;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.MessageBean;
import com.wasai.apk.bean.UnReadBean;
import com.wasai.apk.bean.UnReadMessageBean;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.FloatingMessageManager;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.TimeUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ag */
/* loaded from: classes2.dex */
public class MessageRecyclerAdapter2 extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19423a;

    /* renamed from: b */
    private List<MessageBean> f19424b = new ArrayList();

    /* renamed from: c */
    private final int f19425c = 0;

    /* renamed from: d */
    private UnReadBean<UnReadMessageBean> f19426d;

    public MessageRecyclerAdapter2(BaseActivity baseActivity) {
        this.f19423a = baseActivity;
    }

    /* renamed from: a */
    public void m5001a(List<MessageBean> list) {
        this.f19424b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m5002a(UnReadBean<UnReadMessageBean> unReadBean) {
        this.f19426d = unReadBean;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4632a(LayoutInflater.from(this.f19423a).inflate(R.layout.item_message_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final MessageBean messageBean = this.f19424b.get(i);
        C4632a aVar = (C4632a) xVar;
        if (messageBean != null) {
            aVar.f19434d.setText(messageBean.lastMessage);
            if (TextUtils.isEmpty(messageBean.headImg) || messageBean.headImg.contains("null")) {
                Glide.m11477a((FragmentActivity) this.f19423a).m11134a(Integer.valueOf((int) R.drawable.default_head)).m11406a((int) R.drawable.default_head).m11385c(aVar.f19432b.getWidth(), aVar.f19432b.getHeight()).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.f19423a)).m11167a(aVar.f19432b);
            } else {
                ImageLoadHelper.m4390c(this.f19423a, messageBean.headImg, aVar.f19432b);
            }
            String str = messageBean.nickName;
            if (TextUtils.isEmpty(str) || str.contains("null")) {
                aVar.f19433c.setText(this.f19423a.getResources().getString(R.string.chat_user) + messageBean.t_id);
            } else {
                aVar.f19433c.setText(str);
            }
            String a = TimeUtil.m3826a(messageBean.t_create_time);
            if (!TextUtils.isEmpty(a)) {
                aVar.f19435e.setText(a);
                aVar.f19435e.setVisibility(0);
            } else {
                aVar.f19435e.setVisibility(8);
            }
            if (messageBean.unReadCount > 0) {
                if (messageBean.unReadCount <= 99) {
                    aVar.f19436f.setText(String.valueOf(messageBean.unReadCount));
                    aVar.f19436f.setBackgroundResource(R.drawable.shape_unread_count_big_text_back);
                } else {
                    aVar.f19436f.setText(this.f19423a.getResources().getString(R.string.nine_nine));
                    aVar.f19436f.setBackgroundResource(R.drawable.shape_unread_count_nine_nine_text_back);
                }
                aVar.f19436f.setVisibility(0);
            } else {
                aVar.f19436f.setVisibility(8);
            }
            aVar.f19431a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ag.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int parseInt;
                    String str2 = messageBean.t_id;
                    if (!TextUtils.isEmpty(str2) && TextUtils.isDigitsOnly(str2) && (parseInt = Integer.parseInt(str2)) > 0) {
                        String str3 = messageBean.nickName;
                        if (TextUtils.isEmpty(str3) || str3.contains("null")) {
                            str3 = MessageRecyclerAdapter2.this.f19423a.getString(R.string.chat_user) + messageBean.t_id;
                        }
                        IMHelper.m4422a(MessageRecyclerAdapter2.this.f19423a, str3, parseInt);
                        FloatingMessageManager.m4437a(messageBean.t_id);
                    }
                }
            });
            aVar.f19437g.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ag.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TIMManagerExt.getInstance().deleteConversationAndLocalMsgs(TIMConversationType.C2C, messageBean.t_id);
                    MessageRecyclerAdapter2.this.f19424b.remove(messageBean);
                    MessageRecyclerAdapter2.this.notifyDataSetChanged();
                    if (MessageRecyclerAdapter2.this.f19423a.getClass() == MainActivity.class) {
                        ((MainActivity) MessageRecyclerAdapter2.this.f19423a).dealUnReadCount();
                    }
                    FloatingMessageManager.m4437a(messageBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<MessageBean> list = this.f19424b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: MessageRecyclerAdapter2.java */
    /* renamed from: com.wasai.apk.a.ag$a */
    /* loaded from: classes2.dex */
    static class C4632a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19431a;

        /* renamed from: b */
        ImageView f19432b;

        /* renamed from: c */
        TextView f19433c;

        /* renamed from: d */
        TextView f19434d;

        /* renamed from: e */
        TextView f19435e;

        /* renamed from: f */
        TextView f19436f;

        /* renamed from: g */
        View f19437g;

        C4632a(View view) {
            super(view);
            this.f19437g = view.findViewById(R.id.delete);
            this.f19431a = view.findViewById(R.id.content_ll);
            this.f19432b = (ImageView) view.findViewById(R.id.header_iv);
            this.f19433c = (TextView) view.findViewById(R.id.title_tv);
            this.f19434d = (TextView) view.findViewById(R.id.content_tv);
            this.f19435e = (TextView) view.findViewById(R.id.time_tv);
            this.f19436f = (TextView) view.findViewById(R.id.red_count_tv);
        }
    }
}
