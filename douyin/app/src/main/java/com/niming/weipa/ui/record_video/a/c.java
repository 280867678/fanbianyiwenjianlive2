package com.niming.weipa.ui.record_video.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.SelectedCoverModel;
import com.niming.weipa.ui.record_video.widget.ImageCoverItemView;

/* compiled from: SelectCoverAdapter.java */
/* loaded from: classes2.dex */
public class c extends com.niming.baseadapter.a<SelectedCoverModel> {
    int o0 = 0;
    b p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelectCoverAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ImageCoverItemView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9097a;

        a(int i) {
            this.f9097a = i;
        }

        @Override // com.niming.weipa.ui.record_video.widget.ImageCoverItemView.b
        public void a(SelectedCoverModel selectedCoverModel) {
            c.this.p0.a(selectedCoverModel.getPath());
            c.this.notifyItemChanged(this.f9097a);
            c cVar = c.this;
            cVar.notifyItemChanged(cVar.o0);
            c.this.o0 = this.f9097a;
        }
    }

    /* compiled from: SelectCoverAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(String str);
    }

    public c(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, SelectedCoverModel selectedCoverModel) {
        if (view instanceof ImageCoverItemView) {
            ImageCoverItemView imageCoverItemView = (ImageCoverItemView) view;
            imageCoverItemView.setListener(new a(i));
            imageCoverItemView.setData(selectedCoverModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        ImageCoverItemView imageCoverItemView = new ImageCoverItemView(context);
        imageCoverItemView.addAdapterReference(this);
        return imageCoverItemView;
    }

    /* renamed from: a */
    public void add(int i, SelectedCoverModel selectedCoverModel) {
        super.add(i, selectedCoverModel, false);
        if (i == 0) {
            this.p0.a(selectedCoverModel.getPath());
        }
    }

    public void a(b bVar) {
        this.p0 = bVar;
    }
}
