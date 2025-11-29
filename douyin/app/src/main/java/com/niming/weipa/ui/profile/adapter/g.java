package com.niming.weipa.ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.b;
import com.niming.baseadapter.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.profile.widget.LongVideoItemView;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: LongVideoAdapter.java */
/* loaded from: classes2.dex */
public class g extends b<VideoInfo2> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LongVideoAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        final /* synthetic */ int o0;

        a(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.niming.baseadapter.a) g.this).listener.a(this.o0, 0, view.getId());
        }
    }

    public g(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new LongVideoItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof LongVideoItemView) {
            LongVideoItemView longVideoItemView = (LongVideoItemView) view;
            longVideoItemView.setOnClickListener(new a(i));
            longVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull c cVar) {
        super.onViewRecycled(cVar);
        View view = cVar.itemView;
        if (view instanceof LongVideoItemView) {
            LongVideoItemView longVideoItemView = (LongVideoItemView) view;
            ImageView imageView = (ImageView) longVideoItemView.findViewById(R.id.iv_cover);
            ImageView imageView2 = (ImageView) longVideoItemView.findViewById(R.id.ivAvatar);
            if (imageView != null) {
                LogUtils.b("wulawula", "释放长视频图片内存");
                if (!com.niming.weipa.c.a.a(getContext())) {
                    com.niming.framework.image.a.c(getContext()).a((View) imageView);
                    com.niming.framework.image.a.c(getContext()).a((View) imageView2);
                }
            }
        }
    }
}
