package p013c.p059c.p060a.p072g.p077c.p176U.p180d;

import android.widget.TextView;
import com.donkingliang.labels.LabelsView;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDHotWord;
import com.hex.wanshiwu.v2.nidongde.zyd.search.ZYDSearchFragment;

/* compiled from: lambda */
/* renamed from: c.c.a.g.c.U.d.j */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1641j implements LabelsView.LabelTextProvider {

    /* renamed from: a */
    public static final /* synthetic */ C1641j f7672a = new C1641j();

    private /* synthetic */ C1641j() {
    }

    @Override // com.donkingliang.labels.LabelsView.LabelTextProvider
    /* renamed from: a */
    public final CharSequence mo31642a(TextView textView, int i, Object obj) {
        return ZYDSearchFragment.m9206a(textView, i, (ZYDHotWord) obj);
    }
}
