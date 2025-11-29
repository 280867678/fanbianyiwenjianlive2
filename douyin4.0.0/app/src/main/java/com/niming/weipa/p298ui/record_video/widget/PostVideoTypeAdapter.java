package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoType;
import com.niming.weipa.p298ui.record_video.widget.PostVideoTypeItemView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.record_video.widget.b */
/* loaded from: classes2.dex */
public class PostVideoTypeAdapter extends BaseAdapter<VideoType> {

    /* renamed from: a */
    AbstractC6281a f31903a;

    /* renamed from: b */
    private int f31904b;

    /* compiled from: PostVideoTypeAdapter.java */
    /* renamed from: com.niming.weipa.ui.record_video.widget.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6281a {
        /* renamed from: a */
        void m7466a(List<VideoType> list);
    }

    /* renamed from: a */
    public int m7473a() {
        return this.f31904b;
    }

    public PostVideoTypeAdapter(Context context, int i) {
        super(context);
        this.f31904b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PostVideoTypeItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoType videoType) {
        if (view instanceof PostVideoTypeItemView) {
            PostVideoTypeItemView postVideoTypeItemView = (PostVideoTypeItemView) view;
            postVideoTypeItemView.setPostVideoTypeItemViewListener(new PostVideoTypeItemView.AbstractC6278a() { // from class: com.niming.weipa.ui.record_video.widget.b.1
                @Override // com.niming.weipa.p298ui.record_video.widget.PostVideoTypeItemView.AbstractC6278a
                /* renamed from: a */
                public void mo7467a(PostVideoTypeItemView postVideoTypeItemView2, VideoType videoType2) {
                    PostVideoTypeAdapter.this.m7471a(postVideoTypeItemView2, videoType2);
                }
            });
            postVideoTypeItemView.setData(videoType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7471a(PostVideoTypeItemView postVideoTypeItemView, VideoType videoType) {
        if (videoType.isSelect()) {
            videoType.setSelect(!videoType.isSelect());
            postVideoTypeItemView.getTvTag().setSelected(videoType.isSelect());
        } else if (m7468b().size() < this.f31904b) {
            videoType.setSelect(!videoType.isSelect());
            postVideoTypeItemView.getTvTag().setSelected(videoType.isSelect());
        }
        AbstractC6281a aVar = this.f31903a;
        if (aVar != null) {
            aVar.m7466a(m7468b());
        }
    }

    /* renamed from: b */
    public List<VideoType> m7468b() {
        ArrayList arrayList = new ArrayList();
        for (VideoType videoType : getData()) {
            if (videoType.isSelect()) {
                arrayList.add(videoType);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m7470a(AbstractC6281a aVar) {
        this.f31903a = aVar;
    }
}
