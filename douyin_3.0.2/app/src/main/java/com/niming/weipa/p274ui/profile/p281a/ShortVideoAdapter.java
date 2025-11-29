package com.niming.weipa.p274ui.profile.p281a;

import android.app.Activity;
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
import com.niming.weipa.p274ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.utils.L;

/* renamed from: com.niming.weipa.ui.profile.a.k */
/* loaded from: classes2.dex */
public class ShortVideoAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    long f28258c;

    public ShortVideoAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new ShortVideoItemView(context);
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
        } else if (view instanceof ShortVideoItemView) {
            ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view;
            shortVideoItemView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.a.k.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - ShortVideoAdapter.this.f28258c > 600) {
                        ShortVideoAdapter.this.listener.mo6642a(i, 0, view2.getId());
                        ShortVideoAdapter.this.f28258c = currentTimeMillis;
                    }
                }
            });
            shortVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.f6243a instanceof ShortVideoItemView) {
            ShortVideoItemView shortVideoItemView = (ShortVideoItemView) cVar.f6243a;
            if (shortVideoItemView.f28451c != null) {
                L.m6387a("onViewRecycled", "onViewRecycled");
                Activity activity = (Activity) getContext();
                if (!ImageLoaderUtils.m9167a(activity)) {
                    LogUtils.m27671b("wulawula", "释放短视频图片内存");
                    GlideApp.m9654a(activity).m25347a((View) shortVideoItemView.f28451c);
                    GlideApp.m9654a(activity).m25347a((View) shortVideoItemView.f28450b);
                }
            }
        }
    }
}
