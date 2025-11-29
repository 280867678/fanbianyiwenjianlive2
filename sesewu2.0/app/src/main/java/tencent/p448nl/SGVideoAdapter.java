package tencent.p448nl;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoWrapper;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p049at.C0969e;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1559v;
import tencent.p417ml.SGHandler;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.nl.e */
/* loaded from: classes.dex */
public final class SGVideoAdapter extends CommonVideoAdapter<SGVideoWrapper, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f14934q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGVideoAdapter(Fragment mVar, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f14934q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        String str;
        SGVideoWrapper sGVideoWrapper = (SGVideoWrapper) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(sGVideoWrapper, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(sGVideoWrapper.getVideoName());
        Fragment mVar = this.f14934q;
        RequestOptions fVar = C1559v.f7744a;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.video_img);
        SGHandler iVar = SGHandler.f13909a;
        String s = C0969e.m9833s(sGVideoWrapper.getCover(), ".", null, 2);
        C5964j.m2153e(s, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        int ordinal = SGHandler.f13910b.ordinal();
        if (ordinal == 30 || ordinal == 33) {
            str = "QK20210831:" + (SGHandler.m7004a() + '/' + s);
            C5964j.m2154d(str, "pack(fetchCurrentImgUrl() + \"/\" + url)");
        } else {
            str = "BL210526:" + (SGHandler.m7004a() + '/' + s);
            C5964j.m2154d(str, "pack(fetchCurrentImgUrl() + \"/\" + url)");
        }
        GlideUtil.m2234a(mVar, fVar, imageView, str);
    }
}
