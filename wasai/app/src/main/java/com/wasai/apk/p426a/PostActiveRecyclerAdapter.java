package com.wasai.apk.p426a;

import android.net.Uri;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ActiveLocalBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.DevicesUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.al */
/* loaded from: classes2.dex */
public class PostActiveRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19480a;

    /* renamed from: b */
    private List<ActiveLocalBean> f19481b = new ArrayList();

    /* renamed from: c */
    private AbstractC4647b f19482c;

    /* compiled from: PostActiveRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.al$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4647b {
        /* renamed from: a */
        void mo4685a(int i);

        /* renamed from: a */
        void mo4684a(ActiveLocalBean activeLocalBean, int i);

        /* renamed from: b */
        void mo4683b(ActiveLocalBean activeLocalBean, int i);
    }

    public PostActiveRecyclerAdapter(BaseActivity baseActivity) {
        this.f19480a = baseActivity;
    }

    /* renamed from: a */
    public void m4986a(List<ActiveLocalBean> list) {
        this.f19481b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4646a(LayoutInflater.from(this.f19480a).inflate(R.layout.item_post_active_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        BaseActivity baseActivity;
        final ActiveLocalBean activeLocalBean = this.f19481b.get(i);
        C4646a aVar = (C4646a) xVar;
        if (activeLocalBean != null) {
            String str = activeLocalBean.localPath;
            if (!TextUtils.isEmpty(str)) {
                aVar.f19492b.setVisibility(0);
                aVar.f19493c.setVisibility(0);
                File file = new File(str);
                if (file.exists() && (baseActivity = this.f19480a) != null) {
                    try {
                        Uri a = C6043h.m3868a(baseActivity, file);
                        int a2 = DevicesUtil.m3873a(this.f19480a, 105.0f);
                        ImageLoadHelper.m4397a(this.f19480a, a, aVar.f19491a, a2, a2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                int i2 = activeLocalBean.gold;
                if (i2 > 0) {
                    aVar.f19493c.setText(String.format("%s金币", Integer.valueOf(i2)));
                } else {
                    aVar.f19493c.setText(this.f19480a.getResources().getString(R.string.free_one));
                }
                aVar.f19492b.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.al.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (PostActiveRecyclerAdapter.this.f19482c != null) {
                            PostActiveRecyclerAdapter.this.f19482c.mo4684a(activeLocalBean, i);
                        }
                    }
                });
                aVar.f19493c.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.al.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (PostActiveRecyclerAdapter.this.f19482c != null) {
                            PostActiveRecyclerAdapter.this.f19482c.mo4683b(activeLocalBean, i);
                        }
                    }
                });
                aVar.f19494d.setOnClickListener(null);
                return;
            }
            aVar.f19492b.setVisibility(8);
            aVar.f19493c.setVisibility(8);
            aVar.f19491a.setImageResource(R.drawable.add_post);
            aVar.f19494d.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.al.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (PostActiveRecyclerAdapter.this.f19482c != null) {
                        PostActiveRecyclerAdapter.this.f19482c.mo4685a(i);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActiveLocalBean> list = this.f19481b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: PostActiveRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.al$a */
    /* loaded from: classes2.dex */
    static class C4646a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19491a;

        /* renamed from: b */
        ImageView f19492b;

        /* renamed from: c */
        TextView f19493c;

        /* renamed from: d */
        View f19494d;

        C4646a(View view) {
            super(view);
            this.f19491a = (ImageView) view.findViewById(R.id.content_iv);
            this.f19492b = (ImageView) view.findViewById(R.id.delete_iv);
            this.f19493c = (TextView) view.findViewById(R.id.charge_tv);
            this.f19494d = view.findViewById(R.id.content_fl);
        }
    }

    /* renamed from: a */
    public void m4988a(AbstractC4647b bVar) {
        this.f19482c = bVar;
    }
}
