package com.one.cucumber.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class DownloadHolder extends BaseViewHolder {

    /* renamed from: a */
    public TextView f28145a;

    /* renamed from: b */
    public TextView f28146b;

    /* renamed from: c */
    public TextView f28147c;

    /* renamed from: d */
    public TextView f28148d;

    /* renamed from: e */
    public ProgressBar f28149e;

    /* renamed from: f */
    public ImageView f28150f;

    /* renamed from: g */
    public ImageView f28151g;

    /* renamed from: h */
    public TextView f28152h;

    public DownloadHolder(View view) {
        super(view);
        this.f28145a = (TextView) view.findViewById(C8607R.C8610id.tv_title_first);
        this.f28146b = (TextView) view.findViewById(C8607R.C8610id.tv_title);
        this.f28147c = (TextView) view.findViewById(C8607R.C8610id.tv_status);
        this.f28148d = (TextView) view.findViewById(C8607R.C8610id.tv_length);
        this.f28149e = (ProgressBar) view.findViewById(C8607R.C8610id.pb_loading);
        this.f28150f = (ImageView) view.findViewById(C8607R.C8610id.iv_img);
        this.f28151g = (ImageView) view.findViewById(C8607R.C8610id.iv_check);
        this.f28152h = (TextView) view.findViewById(C8607R.C8610id.tv_download_num);
    }
}
