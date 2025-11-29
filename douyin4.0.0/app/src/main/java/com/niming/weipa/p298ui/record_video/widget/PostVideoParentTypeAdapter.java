package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoParentType;
import com.niming.weipa.model.VideoType;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.record_video.widget.a */
/* loaded from: classes2.dex */
public class PostVideoParentTypeAdapter extends BaseAdapter<VideoParentType> {

    /* renamed from: a */
    AbstractC6279a f31901a;

    /* renamed from: b */
    private int f31902b = 1;

    /* compiled from: PostVideoParentTypeAdapter.java */
    /* renamed from: com.niming.weipa.ui.record_video.widget.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6279a {
        /* renamed from: a */
        void m7474a(List<VideoType> list);
    }

    /* renamed from: a */
    public int m7479a() {
        return this.f31902b;
    }

    public PostVideoParentTypeAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PostVideoParentTypeView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoParentType videoParentType) {
        if (view instanceof PostVideoParentTypeView) {
            ((PostVideoParentTypeView) view).setData(videoParentType);
        }
    }

    /* renamed from: a */
    private void m7477a(PostVideoTypeItemView postVideoTypeItemView, VideoType videoType) {
        if (videoType.isSelect()) {
            videoType.setSelect(!videoType.isSelect());
            postVideoTypeItemView.getTvTag().setSelected(videoType.isSelect());
        } else if (m7475b().size() < this.f31902b) {
            videoType.setSelect(!videoType.isSelect());
            postVideoTypeItemView.getTvTag().setSelected(videoType.isSelect());
        }
        AbstractC6279a aVar = this.f31901a;
        if (aVar != null) {
            aVar.m7474a(m7475b());
        }
    }

    /* renamed from: b */
    public List<VideoType> m7475b() {
        ArrayList arrayList = new ArrayList();
        for (VideoParentType videoParentType : getData()) {
            for (VideoType videoType : videoParentType.getTypeList()) {
                if (videoType.isSelect()) {
                    arrayList.add(videoType);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m7476a(AbstractC6279a aVar) {
        this.f31901a = aVar;
    }
}
