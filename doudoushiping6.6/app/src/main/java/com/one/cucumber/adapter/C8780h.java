package com.one.cucumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.TagBean;
import com.one.cucumber.p292ui.video.ShortVideoTagSearchActivity;
import com.zhy.view.flowlayout.AbstractC17453b;
import com.zhy.view.flowlayout.FlowLayout;
import java.util.List;

/* renamed from: com.one.cucumber.adapter.h */
/* loaded from: classes4.dex */
public class C8780h extends AbstractC17453b<TagBean> {

    /* renamed from: a */
    private final Context f28561a;

    /* renamed from: b */
    private final LayoutInflater f28562b;

    public C8780h(Context context, List<TagBean> list) {
        super(list);
        this.f28561a = context;
        this.f28562b = LayoutInflater.from(this.f28561a);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public View mo18231a(FlowLayout flowLayout, int i, TagBean tagBean) {
        TextView textView = (TextView) this.f28562b.inflate(C8607R.C8611layout.item_tag_short_video, (ViewGroup) flowLayout, false);
        textView.setText(tagBean.getName());
        return textView;
    }

    @Override // com.zhy.view.flowlayout.AbstractC17453b
    /* renamed from: a */
    public void mo18233a(int i, View view) {
        super.mo18233a(i, view);
        TagBean a = m18234a(i);
        if (a != null) {
            ShortVideoTagSearchActivity.m37311a(this.f28561a, a);
        }
    }
}
