package com.niming.weipa.ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoParentType;
import com.niming.weipa.model.VideoType;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PostVideoParentTypeAdapter.java */
/* loaded from: classes2.dex */
public class a extends com.niming.baseadapter.a<VideoParentType> {
    private int o0 = 1;
    AbstractC0334a p0;

    /* compiled from: PostVideoParentTypeAdapter.java */
    /* renamed from: com.niming.weipa.ui.record_video.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0334a {
        void a(List<VideoType> list);
    }

    public a(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoParentType videoParentType) {
        if (view instanceof PostVideoParentTypeView) {
            ((PostVideoParentTypeView) view).setData(videoParentType);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PostVideoParentTypeView(context);
    }

    public int d() {
        return this.o0;
    }

    public List<VideoType> e() {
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

    private void a(PostVideoTypeItemView postVideoTypeItemView, VideoType videoType) {
        if (videoType.isSelect()) {
            videoType.setSelect(!videoType.isSelect());
            postVideoTypeItemView.getTvTag().setSelected(videoType.isSelect());
        } else if (e().size() < this.o0) {
            videoType.setSelect(!videoType.isSelect());
            postVideoTypeItemView.getTvTag().setSelected(videoType.isSelect());
        }
        AbstractC0334a aVar = this.p0;
        if (aVar != null) {
            aVar.a(e());
        }
    }

    public void a(AbstractC0334a aVar) {
        this.p0 = aVar;
    }
}
