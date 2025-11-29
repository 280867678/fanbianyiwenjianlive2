package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ChatMessageBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.bb */
/* loaded from: classes2.dex */
public class VideoChatTextRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19715a;

    /* renamed from: b */
    private List<ChatMessageBean> f19716b = new ArrayList();

    /* renamed from: c */
    private String f19717c;

    public VideoChatTextRecyclerAdapter(BaseActivity baseActivity) {
        this.f19715a = baseActivity;
    }

    /* renamed from: a */
    public void m4930a(ChatMessageBean chatMessageBean) {
        this.f19716b.add(chatMessageBean);
        notifyItemChanged(this.f19716b.size() - 1);
    }

    /* renamed from: a */
    public void m4929a(String str) {
        this.f19716b.add(null);
        this.f19717c = str;
        notifyItemChanged(this.f19716b.size() - 1);
    }

    /* renamed from: a */
    public int m4931a() {
        return this.f19716b.size() - 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4699a(LayoutInflater.from(this.f19715a).inflate(R.layout.item_video_chat_text_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        ChatMessageBean chatMessageBean = this.f19716b.get(i);
        C4699a aVar = (C4699a) xVar;
        if (chatMessageBean != null) {
            String str = chatMessageBean.textContent;
            if (chatMessageBean.isSelf) {
                aVar.f19718a.setTextColor(this.f19715a.getResources().getColor(R.color.white));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f19715a.getString(R.string.me_one) + str);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f19715a.getResources().getColor(R.color.yellow_f9fb44)), 0, 3, 33);
                aVar.f19718a.setText(spannableStringBuilder);
                return;
            }
            aVar.f19718a.setTextColor(this.f19715a.getResources().getColor(R.color.green_00ffd8));
            aVar.f19718a.setText(str);
            return;
        }
        aVar.f19718a.setTextColor(this.f19715a.getResources().getColor(R.color.yellow_f9fb44));
        aVar.f19718a.setText(this.f19717c);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ChatMessageBean> list = this.f19716b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: VideoChatTextRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.bb$a */
    /* loaded from: classes2.dex */
    class C4699a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19718a;

        C4699a(View view) {
            super(view);
            this.f19718a = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
