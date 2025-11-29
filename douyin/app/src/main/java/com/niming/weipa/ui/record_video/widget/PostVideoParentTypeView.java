package com.niming.weipa.ui.record_video.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.m;
import com.blankj.utilcode.util.t;
import com.niming.weipa.model.VideoParentType;
import com.niming.weipa.model.VideoType;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PostVideoParentTypeView extends RelativeLayout {
    private Context o0;
    private RecyclerView p0;
    private ChipsLayoutManager q0;
    private b r0;
    private TextView s0;

    public PostVideoParentTypeView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_post_video_parent_type, this);
        this.s0 = (TextView) findViewById(R.id.tv_title);
        this.p0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.q0 = ChipsLayoutManager.a(getContext()).a();
        this.p0.setLayoutManager(this.q0);
        this.p0.addItemDecoration(new m(t.a(10.0f), t.a(12.0f)));
        this.r0 = new b(this.o0, 1);
        this.p0.setAdapter(this.r0);
    }

    public List<String> getSelectedKeys() {
        List<VideoType> e = this.r0.e();
        ArrayList arrayList = new ArrayList();
        for (VideoType videoType : e) {
            arrayList.add(videoType.getId());
        }
        return arrayList;
    }

    public void setData(VideoParentType videoParentType) {
        List<VideoType> e = this.r0.e();
        for (VideoType videoType : videoParentType.getTypeList()) {
            if (e.contains(videoType)) {
                videoType.setSelect(true);
            }
        }
        this.s0.setText(videoParentType.getTitle());
        this.r0.replaceAll(videoParentType.getTypeList());
    }

    public PostVideoParentTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PostVideoParentTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
