package tencent.p173eq;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.youth.banner.adapter.BannerAdapter;
import tencent.p676v1.C5708a;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.eq.d */
/* loaded from: classes.dex */
public final class ADBannerAdapter extends BannerAdapter<ADBanner, ADBannerImageHolder> {

    /* renamed from: a */
    public final Fragment f8578a;

    /* renamed from: b */
    public final Activity f8579b;

    public ADBannerAdapter(Fragment mVar, Activity activity) {
        super(null);
        this.f8578a = mVar;
        this.f8579b = activity;
    }

    @Override // com.youth.banner.holder.IViewHolder
    public void onBindView(Object obj, Object obj2, int i, int i2) {
        ADBannerImageHolder eVar = (ADBannerImageHolder) obj;
        final ADBanner cVar = (ADBanner) obj2;
        C5964j.m2153e(eVar, "holder");
        C5964j.m2153e(cVar, "data");
        Fragment mVar = this.f8578a;
        if (mVar != null) {
            GlideUtil.m2232c(mVar, eVar.f8580a, cVar.f8576a);
            eVar.f8580a.setOnClickListener(new View.OnClickListener() { // from class: tencent.eq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ADBannerAdapter dVar = ADBannerAdapter.this;
                    ADBanner cVar2 = cVar;
                    C5964j.m2153e(dVar, "this$0");
                    C5964j.m2153e(cVar2, "$data");
                    C5708a.m2935B0(dVar.f8578a.m950K0(), cVar2.f8577b);
                }
            });
            return;
        }
        Activity activity = this.f8579b;
        C5964j.m2155c(activity);
        GlideUtil.m2233b(activity, eVar.f8580a, cVar.f8576a);
        eVar.f8580a.setOnClickListener(new View.OnClickListener() { // from class: tencent.eq.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ADBannerAdapter dVar = ADBannerAdapter.this;
                ADBanner cVar2 = cVar;
                C5964j.m2153e(dVar, "this$0");
                C5964j.m2153e(cVar2, "$data");
                C5708a.m2935B0(dVar.f8579b, cVar2.f8577b);
            }
        });
    }

    @Override // com.youth.banner.holder.IViewHolder
    public Object onCreateHolder(ViewGroup viewGroup, int i) {
        C5964j.m2155c(viewGroup);
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return new ADBannerImageHolder(imageView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADBannerAdapter(Fragment mVar, Activity activity, int i) {
        super(null);
        int i2 = i & 2;
        this.f8578a = mVar;
        this.f8579b = null;
    }
}
