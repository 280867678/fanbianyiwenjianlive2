package com.wasai.openlive.p444ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.openlive.Constants;
import io.agora.rtc.video.VideoEncoderConfiguration;
import java.util.ArrayList;

/* renamed from: com.wasai.openlive.ui.a */
/* loaded from: classes2.dex */
public class ResolutionAdapter extends RecyclerView.AbstractC0647a {

    /* renamed from: a */
    private Context f23631a;

    /* renamed from: b */
    private int f23632b;

    /* renamed from: c */
    private ArrayList<C6170b> f23633c = new ArrayList<>();

    public ResolutionAdapter(Context context, int i) {
        this.f23631a = context;
        this.f23632b = i;
        m3256a(context);
    }

    /* renamed from: a */
    private void m3256a(Context context) {
        int length = Constants.f23586b.length;
        String[] stringArray = context.getResources().getStringArray(R.array.string_array_resolutions);
        for (int i = 0; i < length; i++) {
            this.f23633c.add(new C6170b(stringArray[i], Constants.f23586b[i]));
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C6169a(LayoutInflater.from(this.f23631a).inflate(R.layout.dimension_item, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, @SuppressLint({"RecyclerView"}) final int i) {
        TextView textView = ((C6169a) xVar).f23636a;
        textView.setText(this.f23633c.get(i).f23638a);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.openlive.ui.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ResolutionAdapter.this.f23632b = i;
                ResolutionAdapter.this.notifyDataSetChanged();
            }
        });
        if (i == this.f23632b) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        return this.f23633c.size();
    }

    /* compiled from: ResolutionAdapter.java */
    /* renamed from: com.wasai.openlive.ui.a$a */
    /* loaded from: classes2.dex */
    public class C6169a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f23636a;

        C6169a(View view) {
            super(view);
            this.f23636a = (TextView) view.findViewById(R.id.resolution);
        }
    }

    /* renamed from: a */
    public int m3257a() {
        return this.f23632b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResolutionAdapter.java */
    /* renamed from: com.wasai.openlive.ui.a$b */
    /* loaded from: classes2.dex */
    public static class C6170b {

        /* renamed from: a */
        String f23638a;

        /* renamed from: b */
        VideoEncoderConfiguration.VideoDimensions f23639b;

        C6170b(String str, VideoEncoderConfiguration.VideoDimensions videoDimensions) {
            this.f23638a = str;
            this.f23639b = videoDimensions;
        }
    }
}
