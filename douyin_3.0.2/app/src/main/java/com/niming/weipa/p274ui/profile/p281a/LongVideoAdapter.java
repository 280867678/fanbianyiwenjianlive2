package com.niming.weipa.p274ui.profile.p281a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p274ui.profile.widget.LongVideoItemView;

/* renamed from: com.niming.weipa.ui.profile.a.e */
/* loaded from: classes2.dex */
public class LongVideoAdapter extends BaseEmptyAdapter<VideoInfo2> {
    public LongVideoAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new LongVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof LongVideoItemView) {
            LongVideoItemView longVideoItemView = (LongVideoItemView) view;
            longVideoItemView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.a.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    LongVideoAdapter.this.listener.mo6642a(i, 0, view2.getId());
                }
            });
            longVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.f6243a instanceof LongVideoItemView) {
            LongVideoItemView longVideoItemView = (LongVideoItemView) cVar.f6243a;
            if (longVideoItemView.f28427c != null) {
                LogUtils.m27671b("wulawula", "释放长视频图片内存");
                if (!ImageLoaderUtils.m9167a(getContext())) {
                    GlideApp.m9644c(getContext()).m25347a((View) longVideoItemView.f28427c);
                    GlideApp.m9644c(getContext()).m25347a((View) longVideoItemView.f28426b);
                }
            }
        }
    }
}
