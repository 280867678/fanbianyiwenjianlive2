package com.niming.weipa.f.b.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.search.view.FinallySearchItemView;

/* compiled from: FinallySearchAdapter.java */
/* loaded from: classes2.dex */
public class c extends com.niming.baseadapter.a<VideoInfo2> {
    b o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FinallySearchAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements FinallySearchItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8430a;

        a(int i) {
            this.f8430a = i;
        }

        @Override // com.niming.weipa.ui.search.view.FinallySearchItemView.a
        public void a(VideoInfo2 videoInfo2) {
            b bVar = c.this.o0;
            if (bVar != null) {
                bVar.a(videoInfo2, this.f8430a);
            }
        }
    }

    /* compiled from: FinallySearchAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(VideoInfo2 videoInfo2, int i);
    }

    public c(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (view instanceof FinallySearchItemView) {
            FinallySearchItemView finallySearchItemView = (FinallySearchItemView) view;
            finallySearchItemView.setVideoItemViewListener(new a(i));
            finallySearchItemView.setData(videoInfo2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new FinallySearchItemView(context);
    }

    public void a(b bVar) {
        this.o0 = bVar;
    }
}
