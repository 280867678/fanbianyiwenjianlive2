package com.wasai.apk.p426a;

import android.app.Activity;
import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.CommentBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* renamed from: com.wasai.apk.a.z */
/* loaded from: classes2.dex */
public class InfoCommentRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f20111a;

    /* renamed from: b */
    private List<CommentBean> f20112b = new ArrayList();

    public InfoCommentRecyclerAdapter(Activity activity) {
        this.f20111a = activity;
    }

    /* renamed from: a */
    public void m4797a(List<CommentBean> list) {
        this.f20112b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4788a(LayoutInflater.from(this.f20111a).inflate(R.layout.item_info_comment_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        CommentBean commentBean = this.f20112b.get(i);
        C4788a aVar = (C4788a) xVar;
        if (commentBean != null) {
            String str = commentBean.t_user_hand;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f20111a, str, aVar.f20113a, DevicesUtil.m3873a(this.f20111a, 40.0f), DevicesUtil.m3873a(this.f20111a, 40.0f));
            } else {
                aVar.f20113a.setBackgroundResource(R.drawable.default_head_img);
            }
            String str2 = commentBean.t_user_nick;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f20114b.setText(str2);
            }
            String str3 = commentBean.t_label_name;
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            if (str3.contains(",")) {
                String[] split = str3.split(",");
                if (split.length <= 3) {
                    m4796a(split, aVar.f20115c);
                } else {
                    m4796a(new String[]{split[0], split[1], split[2]}, aVar.f20115c);
                }
            } else {
                m4796a(new String[]{str3}, aVar.f20115c);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<CommentBean> list = this.f20112b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: InfoCommentRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.z$a */
    /* loaded from: classes2.dex */
    class C4788a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f20113a;

        /* renamed from: b */
        TextView f20114b;

        /* renamed from: c */
        LinearLayout f20115c;

        C4788a(View view) {
            super(view);
            this.f20113a = (ImageView) view.findViewById(R.id.head_iv);
            this.f20114b = (TextView) view.findViewById(R.id.nick_tv);
            this.f20115c = (LinearLayout) view.findViewById(R.id.tag_ll);
        }
    }

    /* renamed from: a */
    private void m4796a(String[] strArr, LinearLayout linearLayout) {
        linearLayout.removeAllViews();
        int[] iArr = {R.drawable.shape_tag_one, R.drawable.shape_tag_two, R.drawable.shape_tag_three};
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                TextView textView = (TextView) LayoutInflater.from(this.f20111a).inflate(R.layout.item_tag_user_info_layout, (ViewGroup) null).findViewById(R.id.content_tv);
                textView.setText(strArr[i]);
                textView.setBackgroundResource(iArr[new Random().nextInt(iArr.length)]);
                if (i != 0) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = 20;
                    textView.setLayoutParams(layoutParams);
                }
                linearLayout.addView(textView);
            }
            if (linearLayout.getChildCount() > 0) {
                linearLayout.setVisibility(0);
            }
        }
    }
}
