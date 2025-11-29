package com.wasai.apk.p426a;

import android.content.Context;
import android.net.Uri;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.view.FullScreenVideoView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ba */
/* loaded from: classes2.dex */
public class UserRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19707a;

    /* renamed from: b */
    private List<String> f19708b = new ArrayList();

    /* renamed from: c */
    private int[] f19709c = new int[0];

    /* renamed from: d */
    private int[] f19710d = new int[0];

    public UserRecyclerAdapter(Context context) {
        this.f19707a = context;
    }

    /* renamed from: a */
    public void m4932a(List<String> list) {
        this.f19708b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4698a(LayoutInflater.from(this.f19707a).inflate(R.layout.item_quick_user_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        C4698a aVar = (C4698a) xVar;
        aVar.f19713c.setText(this.f19708b.get(i));
        int i2 = i % 2;
        aVar.f19712b.setImageResource(this.f19709c[i2]);
        FullScreenVideoView fullScreenVideoView = aVar.f19711a;
        fullScreenVideoView.setVideoURI(Uri.parse("android.resource://" + this.f19707a.getPackageName() + "/" + this.f19710d[i2]));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<String> list = this.f19708b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: UserRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ba$a */
    /* loaded from: classes2.dex */
    class C4698a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        FullScreenVideoView f19711a;

        /* renamed from: b */
        ImageView f19712b;

        /* renamed from: c */
        TextView f19713c;

        C4698a(View view) {
            super(view);
            this.f19711a = (FullScreenVideoView) view.findViewById(R.id.video_view);
            this.f19712b = (ImageView) view.findViewById(R.id.thumb_iv);
            this.f19713c = (TextView) view.findViewById(R.id.title_tv);
        }
    }
}
