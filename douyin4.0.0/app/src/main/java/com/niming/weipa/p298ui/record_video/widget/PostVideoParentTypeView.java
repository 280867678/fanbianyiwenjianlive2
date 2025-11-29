package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.model.VideoParentType;
import com.niming.weipa.model.VideoType;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.record_video.widget.PostVideoParentTypeView */
/* loaded from: classes2.dex */
public class PostVideoParentTypeView extends RelativeLayout {

    /* renamed from: a */
    private Context f31890a;

    /* renamed from: b */
    private RecyclerView f31891b;

    /* renamed from: c */
    private ChipsLayoutManager f31892c;

    /* renamed from: d */
    private PostVideoTypeAdapter f31893d;

    /* renamed from: e */
    private TextView f31894e;

    public PostVideoParentTypeView(Context context) {
        this(context, null);
    }

    public PostVideoParentTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PostVideoParentTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31890a = context;
        m7481a();
    }

    /* renamed from: a */
    private void m7481a() {
        LayoutInflater.from(this.f31890a).inflate(R.layout.view_post_video_parent_type, this);
        this.f31894e = (TextView) findViewById(R.id.tv_title);
        this.f31891b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f31892c = ChipsLayoutManager.m32304a(getContext()).m32267a();
        this.f31891b.setLayoutManager(this.f31892c);
        this.f31891b.addItemDecoration(new SpacingItemDecoration(ConvertUtils.m29091a(10.0f), ConvertUtils.m29091a(12.0f)));
        this.f31893d = new PostVideoTypeAdapter(this.f31890a, 1);
        this.f31891b.setAdapter(this.f31893d);
    }

    public void setData(VideoParentType videoParentType) {
        List<VideoType> b = this.f31893d.m7468b();
        for (VideoType videoType : videoParentType.getTypeList()) {
            if (b.contains(videoType)) {
                videoType.setSelect(true);
            }
        }
        this.f31894e.setText(videoParentType.getTitle());
        this.f31893d.replaceAll(videoParentType.getTypeList());
    }

    public List<String> getSelectedKeys() {
        List<VideoType> b = this.f31893d.m7468b();
        ArrayList arrayList = new ArrayList();
        for (VideoType videoType : b) {
            arrayList.add(videoType.getId());
        }
        return arrayList;
    }
}
