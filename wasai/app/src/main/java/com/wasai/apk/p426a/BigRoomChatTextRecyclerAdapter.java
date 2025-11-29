package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.BigRoomTextBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.g */
/* loaded from: classes2.dex */
public class BigRoomChatTextRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19879a;

    /* renamed from: b */
    private List<BigRoomTextBean> f19880b = new ArrayList();

    public BigRoomChatTextRecyclerAdapter(BaseActivity baseActivity) {
        this.f19879a = baseActivity;
    }

    /* renamed from: a */
    public void m4875a(BigRoomTextBean bigRoomTextBean) {
        this.f19880b.add(bigRoomTextBean);
        notifyItemChanged(this.f19880b.size() - 1);
    }

    /* renamed from: a */
    public int m4876a() {
        return this.f19880b.size() - 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4738a(LayoutInflater.from(this.f19879a).inflate(R.layout.item_big_room_chat_text_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        BigRoomTextBean bigRoomTextBean = this.f19880b.get(i);
        C4738a aVar = (C4738a) xVar;
        if (bigRoomTextBean != null) {
            String str = bigRoomTextBean.nickName;
            if (bigRoomTextBean.type == 1) {
                if (!TextUtils.isEmpty(str)) {
                    str = str + this.f19879a.getString(R.string.sign_one);
                }
                aVar.f19881a.setTextColor(this.f19879a.getResources().getColor(R.color.white));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + bigRoomTextBean.content);
                if (!TextUtils.isEmpty(str)) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f19879a.getResources().getColor(R.color.green_00ffd8)), 0, str.length(), 33);
                }
                aVar.f19881a.setText(spannableStringBuilder);
            } else if (bigRoomTextBean.type == 2) {
                aVar.f19881a.setTextColor(this.f19879a.getResources().getColor(R.color.yellow_f9fb44));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str + this.f19879a.getString(R.string.come_welcome));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(this.f19879a.getResources().getColor(R.color.green_00ffd8)), 0, str.length(), 33);
                aVar.f19881a.setText(spannableStringBuilder2);
            } else {
                aVar.f19881a.setTextColor(this.f19879a.getResources().getColor(R.color.green_aaffc4));
                aVar.f19881a.setText(bigRoomTextBean.content);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<BigRoomTextBean> list = this.f19880b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: BigRoomChatTextRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.g$a */
    /* loaded from: classes2.dex */
    class C4738a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19881a;

        C4738a(View view) {
            super(view);
            this.f19881a = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
