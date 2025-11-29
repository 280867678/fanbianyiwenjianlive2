package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.model.VideoType;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.record_video.widget.PostVideoTypeView */
/* loaded from: classes2.dex */
public class PostVideoTypeView extends RelativeLayout {

    /* renamed from: a */
    private Context f31897a;

    /* renamed from: b */
    private RecyclerView f31898b;

    /* renamed from: c */
    private ChipsLayoutManager f31899c;

    /* renamed from: d */
    private PostVideoTypeAdapter f31900d;

    public PostVideoTypeView(Context context) {
        this(context, null);
    }

    public PostVideoTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PostVideoTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31897a = context;
        m7480a();
    }

    /* renamed from: a */
    private void m7480a() {
        LayoutInflater.from(this.f31897a).inflate(R.layout.view_post_video_type, this);
        this.f31898b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f31899c = ChipsLayoutManager.m32304a(getContext()).m32267a();
        this.f31898b.setLayoutManager(this.f31899c);
        this.f31898b.addItemDecoration(new SpacingItemDecoration(ConvertUtils.m29091a(9.0f), ConvertUtils.m29091a(11.0f)));
        this.f31900d = new PostVideoTypeAdapter(this.f31897a, 0);
        this.f31898b.setAdapter(this.f31900d);
    }

    public void setData(List<VideoType> list) {
        List<VideoType> b = this.f31900d.m7468b();
        for (VideoType videoType : list) {
            if (b.contains(videoType)) {
                videoType.setSelect(true);
            }
        }
        this.f31900d.replaceAll(list);
    }

    public List<String> getSelectedKeys() {
        List<VideoType> b = this.f31900d.m7468b();
        ArrayList arrayList = new ArrayList();
        for (VideoType videoType : b) {
            arrayList.add(videoType.getId());
        }
        return arrayList;
    }

    public List<VideoType> getData() {
        return this.f31900d.getData();
    }
}
